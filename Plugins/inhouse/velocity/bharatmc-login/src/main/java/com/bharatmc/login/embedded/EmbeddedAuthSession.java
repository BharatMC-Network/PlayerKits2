package com.bharatmc.login.embedded;

import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.proxy.protocol.StateRegistry;
import com.velocitypowered.proxy.protocol.netty.MinecraftDecoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftEncoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder;
import com.velocitypowered.proxy.protocol.packet.HandshakePacket;
import com.velocitypowered.proxy.protocol.packet.KeepAlivePacket;
import com.velocitypowered.proxy.protocol.packet.LoginAcknowledgedPacket;
import com.velocitypowered.proxy.protocol.packet.LoginPluginMessagePacket;
import com.velocitypowered.proxy.protocol.packet.LoginPluginResponsePacket;
import com.velocitypowered.proxy.protocol.packet.ServerLoginPacket;
import com.velocitypowered.proxy.protocol.MinecraftPacket;
import com.velocitypowered.proxy.protocol.packet.ClientSettingsPacket;
import com.velocitypowered.proxy.protocol.packet.PluginMessagePacket;
import com.velocitypowered.proxy.protocol.packet.ResourcePackResponsePacket;
import com.velocitypowered.proxy.protocol.packet.ServerboundCookieResponsePacket;
import com.velocitypowered.proxy.protocol.packet.ServerLoginSuccessPacket;
import com.velocitypowered.proxy.protocol.packet.config.FinishedUpdatePacket;
import com.velocitypowered.proxy.protocol.packet.config.KnownPacksPacket;
import com.bharatmc.login.embedded.protocol.ProtocolAdapter;
import com.bharatmc.login.embedded.protocol.ProtocolAdapterRegistry;
import com.bharatmc.login.embedded.PacketWriter;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.ScheduledFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

import com.mojang.brigadier.tree.RootCommandNode;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.velocitypowered.proxy.protocol.packet.AvailableCommandsPacket;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;

/**
 * Handles a single protocol session from Velocity to the embedded limbo backend.
 *
 * <h3>Architecture</h3>
 * <p>{@link EmbeddedAuthChannelInitializer} inserts Velocity's own
 * {@code MinecraftDecoder(SERVERBOUND)} and {@code MinecraftEncoder(CLIENTBOUND)} into the
 * Netty pipeline.  This handler therefore receives fully-typed
 * {@link com.velocitypowered.proxy.protocol.MinecraftPacket} objects (never raw
 * {@link ByteBuf}s) and writes typed packets back — Velocity's encoder assigns the correct
 * packet ID and handles every versioned field automatically.</p>
 *
 * <h3>State transitions</h3>
 * <p>After each protocol-state change the decoder and encoder are advanced in lock-step
 * via {@link #advanceState} so that packet IDs are looked up in the right
 * {@link StateRegistry} slice for the negotiated {@link ProtocolVersion}.</p>
 *
 * <h3>PLAY-state raw packets</h3>
 * <p>Complex PLAY-state packets (JoinGame, PlayerAbilities, SpawnPosition,
 * SynchronizePlayerPosition, SystemChat) are still written as raw {@link ByteBuf}s produced
 * by {@link EmbeddedAuthPacketCodec}.  Because {@code MinecraftEncoder} is a
 * {@code MessageToByteEncoder<MinecraftPacket>}, a raw {@code ByteBuf} simply bypasses it
 * and lands directly in {@code MinecraftVarintLengthEncoder}, which adds the correct
 * length prefix — so the wire format is identical to a typed packet.</p>
 */
public class EmbeddedAuthSession extends ChannelInboundHandlerAdapter {

    private static final Logger LOGGER = LoggerFactory.getLogger(EmbeddedAuthSession.class);

    // Velocity modern-forwarding plugin-channel identifier.
    private static final String VELOCITY_INFO_CHANNEL = "velocity:player_info";

    // -------------------------------------------------------------------------
    // Session state
    // -------------------------------------------------------------------------

    /**
     * Lightweight phase enum — used only for coordinator callbacks and logging.
     * The <em>actual</em> protocol state is owned by {@link MinecraftDecoder} /
     * {@link MinecraftEncoder} in the pipeline.
     */
    public enum State { HANDSHAKE, LOGIN, CONFIGURATION, PLAY }

    private final Channel channel;
    private final EmbeddedAuthServer server;

    private State state                          = State.HANDSHAKE;
    private ProtocolVersion protocolVersion      = ProtocolVersion.MINIMUM_VERSION;
    private String username;
    private UUID uuid;
    private int velocityMessageId                = -1;
    private ScheduledFuture<?> keepAliveTask;
    private ScheduledFuture<?> positionLockTask;
    private ScheduledFuture<?> loginFallbackTask;
    private ScheduledFuture<?> configFallbackTask;
    private volatile boolean configDataSent      = false;
    private volatile int positionLockTeleportId  = 0;
    private String closeReason                   = "normal / client disconnect";

    // Presentation image entity bounds & interaction state
    private int presentationMinEntityId          = -1;
    private int presentationMaxEntityId          = -1;
    private long lastBookOpenMs                  = 0L;
    private volatile boolean cachedRegistered    = false;
    private volatile boolean cachedHas2fa        = false;
    private volatile com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState currentAuthState = null;

    // -------------------------------------------------------------------------
    // Constructor + accessors
    // -------------------------------------------------------------------------
    private static MethodHandle ROOT_NODE_FIELD;

    static {
        try {
            ROOT_NODE_FIELD = MethodHandles.privateLookupIn(AvailableCommandsPacket.class, MethodHandles.lookup())
                    .findSetter(AvailableCommandsPacket.class, "rootNode", RootCommandNode.class);
        } catch (Exception e) {
            LOGGER.error("Failed to lookup rootNode setter in AvailableCommandsPacket", e);
        }
    }

    public EmbeddedAuthSession(Channel channel, EmbeddedAuthServer server) {
        this.channel = channel;
        this.server  = server;
    }

    public Channel getChannel()                  { return channel; }
    public State getState()                      { return state; }
    public String getUsername()                  { return username; }
    public UUID getUuid()                        { return uuid; }
    /** Returns the negotiated {@link ProtocolVersion} (set after the Handshake packet). */
    public ProtocolVersion getProtocolVersion()  { return protocolVersion; }
    /** Convenience: raw protocol version integer (e.g. 767 for 1.21.1). */
    public int getProtocolVersionInt()           { return protocolVersion.getProtocol(); }
    public String getCloseReason()               { return closeReason; }
    public boolean isCachedRegistered()          { return cachedRegistered; }
    public void setCachedRegistered(boolean r)   { this.cachedRegistered = r; }
    public boolean isCachedHas2fa()              { return cachedHas2fa; }
    public void setCachedHas2fa(boolean has2fa)  { this.cachedHas2fa = has2fa; }
    public void setCachedAuthDetails(boolean r, boolean has2fa) {
        this.cachedRegistered = r;
        this.cachedHas2fa = has2fa;
    }
    public com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState getCurrentAuthState() {
        return currentAuthState;
    }

    // -------------------------------------------------------------------------
    // Netty lifecycle
    // -------------------------------------------------------------------------

    @Override
    public void channelActive(ChannelHandlerContext ctx) {
        LOGGER.info("[EmbeddedAuth] Connection accepted from {}", ctx.channel().remoteAddress());
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) {
        LOGGER.info("[EmbeddedAuth] Connection closed for {} ({}) in state={} protocol={} (reason: {})",
                username, uuid, state, protocolVersion != null ? protocolVersion.getName() : "unknown", closeReason);
        cancelKeepAlive();
        cancelPositionLock();
        if (loginFallbackTask != null) {
            loginFallbackTask.cancel(false);
            loginFallbackTask = null;
        }
        if (configFallbackTask != null) {
            configFallbackTask.cancel(false);
            configFallbackTask = null;
        }
        if (server != null) server.unregisterSession(this);
    }

    /**
     * Dispatches typed {@link com.velocitypowered.proxy.protocol.MinecraftPacket} objects
     * decoded by {@code MinecraftDecoder(SERVERBOUND)}.
     *
     * <p>Packets not registered in the current state's serverbound registry arrive as raw
     * {@link ByteBuf} (MinecraftDecoder fires them through unmodified). We silently discard
     * those — they are either unimplemented or irrelevant to the auth handshake.</p>
     */
    @Override
    public void channelRead(ChannelHandlerContext ctx, Object msg) {
        try {
            LOGGER.debug("[EmbeddedAuth] Received packet {} (state={}, protocol={})",
                    msg != null ? msg.getClass().getSimpleName() : "null", state, protocolVersion);

            if (this.state == State.CONFIGURATION && msg != null) {
                int inboundPacketId = -1;
                if (msg instanceof MinecraftPacket pkt && protocolVersion != null) {
                    try {
                        inboundPacketId = StateRegistry.CONFIG.getProtocolRegistry(
                                com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.SERVERBOUND, protocolVersion)
                                .getPacketId(pkt);
                    } catch (Exception ignored) {}
                }
                int byteLength = (msg instanceof ByteBuf buf) ? buf.readableBytes() : 0;
                LOGGER.info("[EmbeddedAuth][TRACE-IN] state=CONFIGURATION packetId=0x{} packetName={} byteLength={}",
                        inboundPacketId >= 0 ? Integer.toHexString(inboundPacketId).toUpperCase() : "?",
                        msg.getClass().getSimpleName(),
                        byteLength);
            }

            // ── PLAY state raw ByteBuf interception ──────────────────────────────────
            // MinecraftDecoder does not register most serverbound PLAY packets that we
            // don't care about, so they arrive as raw ByteBuf. We peek at the packet ID
            // to detect use_entity interactions with presentation item frames.
            if (this.state == State.PLAY && msg instanceof ByteBuf rawBuf && protocolVersion != null) {
                handlePlayRawPacket(ctx, rawBuf);
                return; // handled (or ignored) — do NOT fall through to typed handlers
            }

            if      (msg instanceof HandshakePacket           pkt) handleHandshake(ctx, pkt);
            else if (msg instanceof ServerLoginPacket         pkt) handleLoginStart(ctx, pkt);
            else if (msg instanceof LoginPluginResponsePacket pkt) handleLoginPluginResponse(ctx, pkt);
            else if (msg instanceof LoginAcknowledgedPacket)       handleLoginAcknowledged(ctx);
            else if (msg instanceof KnownPacksPacket)              handleKnownPacks(ctx);
            else if (msg instanceof FinishedUpdatePacket)          handleFinishedUpdate(ctx);
            else if (msg instanceof ClientSettingsPacket)          { /* client settings in config — no-op */ }
            else if (msg instanceof PluginMessagePacket)           { /* brand or custom channel — no-op */ }
            else if (msg instanceof ServerboundCookieResponsePacket){ /* cookie response — no-op */ }
            else if (msg instanceof ResourcePackResponsePacket)    { /* pack response — no-op */ }
            else if (msg instanceof KeepAlivePacket)               { /* client alive — no-op */ }
            // Raw ByteBuf (unregistered packet IDs in CONFIG state): silently ignored.
        } finally {
            ReferenceCountUtil.release(msg);
        }
    }

    /**
     * Peeks at a raw serverbound PLAY-state ByteBuf to detect use_entity interactions
     * targeting the presentation item frames. If the player right-clicks any tile entity,
     * the tutorial book GUI is opened (with a 1.5 s debounce).
     *
     * <p>Wire format for Serverbound Use Entity (all supported versions):
     * <pre>
     *   VarInt  packetId
     *   VarInt  entityId
     *   VarInt  type  (0=INTERACT, 1=ATTACK, 2=INTERACT_AT)
     *   [if type == 2] Float x, Float y, Float z
     *   VarInt  hand  (0=MAIN_HAND, 1=OFF_HAND)  — only for INTERACT / INTERACT_AT
     *   Boolean sneaking
     * </pre>
     */
    private void handlePlayRawPacket(ChannelHandlerContext ctx, ByteBuf rawBuf) {
        if (!rawBuf.isReadable()) return;
        int savedReaderIndex = rawBuf.readerIndex();
        try {
            int packetId = readVarIntFromBuf(rawBuf);
            if (server == null || server.getCoordinator() == null) return;
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(protocolVersion);
            int useEntityId = adapter.getUseEntityPacketId();
            int playerCmdId = adapter.getPlayerCommandPacketId();
            int playerInputId = adapter.getPlayerInputPacketId();
            int playerDigId = adapter.getPlayerDiggingPacketId();

            int confirmTeleportId = adapter.getConfirmTeleportationPacketId();
            int chunkBatchReceivedId = adapter.getChunkBatchReceivedPacketId();

            // 0. Accept Teleportation (Confirm Teleport, all versions with teleportId >= 1.9)
            if (confirmTeleportId >= 0 && packetId == confirmTeleportId) {
                if (rawBuf.isReadable()) {
                    int teleportId = readVarIntFromBuf(rawBuf);
                    LOGGER.debug("[EmbeddedAuth] Received AcceptTeleportation for {} (teleportId={})", username, teleportId);
                }
                return;
            }

            // 0.1 Chunk Batch Received (1.20.2+)
            if (chunkBatchReceivedId >= 0 && packetId == chunkBatchReceivedId) {
                LOGGER.debug("[EmbeddedAuth] Received ChunkBatchReceived from {}", username);
                return;
            }

            // 1. Right-click on Presentation Item Frames (Use Entity) -> Tutorial Book
            if (useEntityId >= 0 && packetId == useEntityId) {
                if (presentationMinEntityId >= 0 && presentationMaxEntityId >= 0 && rawBuf.isReadable()) {
                    int entityId = readVarIntFromBuf(rawBuf);
                    if (entityId >= presentationMinEntityId && entityId <= presentationMaxEntityId && rawBuf.isReadable()) {
                        int type = readVarIntFromBuf(rawBuf); // 0=INTERACT, 1=ATTACK, 2=INTERACT_AT
                        if (type == 2 && rawBuf.readableBytes() >= 12) {
                            rawBuf.skipBytes(12);
                        }
                        int hand = 0;
                        if ((type == 0 || type == 2) && rawBuf.isReadable()) {
                            hand = readVarIntFromBuf(rawBuf);
                        }
                        if (type != 1 && hand == 0) {
                            triggerTutorialBook(ctx, "use_entity (item frame " + entityId + ")");
                        }
                    }
                }
            }
            // 2. Sneak / Shift keypress via Player Command (Entity Action, all MC versions) -> Tutorial Book
            // Wire: VarInt entityId, VarInt actionId (0 = PRESS_SHIFT_KEY / START_SNEAKING)
            else if (playerCmdId >= 0 && packetId == playerCmdId) {
                if (rawBuf.isReadable()) {
                    readVarIntFromBuf(rawBuf); // entityId (player's entity id)
                    if (rawBuf.isReadable()) {
                        int actionId = readVarIntFromBuf(rawBuf);
                        if (actionId == 0) { // 0 = start sneaking (pressing Shift)
                            triggerTutorialBook(ctx, "player_command (sneak/shift)");
                        }
                    }
                }
            }
            // 3. Player Input packet (1.21.2+): bit 5 (0x20) = Shift / Sneak -> Tutorial Book
            else if (playerInputId >= 0 && packetId == playerInputId) {
                if (rawBuf.isReadable()) {
                    int flags = rawBuf.readUnsignedByte();
                    if ((flags & 0x20) != 0) { // shift pressed
                        triggerTutorialBook(ctx, "player_input (shift)");
                    }
                }
            }
            // 4. Player Digging / Action packet (all versions):
            // Status 4 (DROP_ITEM) or 3 (DROP_ITEM_STACK) = Q key -> Website Book & Link
            // Status 6 (SWAP_ITEM_WITH_OFFHAND) = F key -> Discord Book & Link
            else if (playerDigId >= 0 && packetId == playerDigId) {
                if (rawBuf.isReadable()) {
                    int status = readVarIntFromBuf(rawBuf);
                    if (status == 4 || status == 3) {
                        triggerWebsiteBook(ctx, "player_digging (Q key / drop item)");
                    } else if (status == 6) {
                        triggerDiscordBook(ctx, "player_digging (F key / swap hand)");
                    }
                }
            }
        } catch (Exception e) {
            LOGGER.debug("[EmbeddedAuth] Error parsing raw PLAY packet for {}: {}", username, e.getMessage());
        } finally {
            rawBuf.readerIndex(savedReaderIndex); // always restore so release() can free the buffer
        }
    }

    private void triggerTutorialBook(ChannelHandlerContext ctx, String source) {
        long now = System.currentTimeMillis();
        if (now - lastBookOpenMs < 400L) return;
        lastBookOpenMs = now;

        LOGGER.info("[EmbeddedAuth] Tutorial book shortcut triggered by {} via {} — opening tutorial book instantly", username, source);
        sendTutorialBook(ctx, this.cachedRegistered);
    }

    private void triggerWebsiteBook(ChannelHandlerContext ctx, String source) {
        long now = System.currentTimeMillis();
        if (now - lastBookOpenMs < 400L) return;
        lastBookOpenMs = now;

        LOGGER.info("[EmbeddedAuth] Website book shortcut (Q) triggered by {} via {}", username, source);
        sendWebsiteBook(ctx);
    }

    private void triggerDiscordBook(ChannelHandlerContext ctx, String source) {
        long now = System.currentTimeMillis();
        if (now - lastBookOpenMs < 400L) return;
        lastBookOpenMs = now;

        LOGGER.info("[EmbeddedAuth] Discord book shortcut (F) triggered by {} via {}", username, source);
        sendDiscordBook(ctx);
    }

    /** Reads a VarInt from the buffer without throwing on underflow. */
    private static int readVarIntFromBuf(ByteBuf buf) {
        int value = 0, shift = 0;
        byte b;
        do {
            if (!buf.isReadable()) return value;
            b = buf.readByte();
            value |= (b & 0x7F) << shift;
            shift += 7;
        } while ((b & 0x80) != 0 && shift < 35);
        return value;
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        // Velocity's MinecraftDecoder throws QuietDecoderException("Unknown packet") when a client
        // sends an unmapped packet (e.g. cookie response, custom client packet) during LOGIN or CONFIG.
        // We must NOT disconnect the player for unknown optional packets.
        String msg = cause.getMessage();
        if (cause.getClass().getSimpleName().contains("QuietDecoderException") || (msg != null && msg.contains("Unknown packet"))) {
            LOGGER.warn("[EmbeddedAuth] Ignored non-fatal decoder exception for {} in state={} protocol={}: {}",
                    username, state, protocolVersion, msg);
            return;
        }

        this.closeReason = "exception: " + cause.getClass().getSimpleName() + ": " + cause.getMessage();
        LOGGER.error("[EmbeddedAuth] Pipeline exception for {} in state={} protocol={}: {}",
                username, state, protocolVersion, cause.getMessage(), cause);
        ctx.close();
    }

    // -------------------------------------------------------------------------
    // Pipeline state helpers
    // -------------------------------------------------------------------------

    /**
     * Advances both the {@link MinecraftDecoder} and {@link MinecraftEncoder} in the pipeline
     * to {@code newState} for {@code version}.
     *
     * <p>Call order: {@code setProtocolVersion} before {@code setState} so that
     * {@code setState}'s internal {@code setProtocolVersion(registry.version)} re-applies
     * the version we just set (rather than the previous registry's version).</p>
     */
    private void advanceState(ChannelHandlerContext ctx, StateRegistry newState, ProtocolVersion version) {
        LOGGER.debug("[EmbeddedAuth] Advancing pipeline state to {} for protocol {}", newState, version);
        // CRITICAL: advance the frame decoder FIRST so validateServerboundHandshakePacket()
        // is no longer called once we leave HANDSHAKE. Without this, every LOGIN/CONFIG/PLAY
        // serverbound packet (e.g. LoginPluginResponse 0x02) is validated against the HANDSHAKE
        // registry where it doesn't exist, throwing UNKNOWN_PACKET and closing the channel.
        MinecraftVarintFrameDecoder frameDecoder =
                (MinecraftVarintFrameDecoder) ctx.pipeline().get("frame-decoder");
        if (frameDecoder != null) { frameDecoder.setState(newState); }

        MinecraftDecoder decoder = (MinecraftDecoder) ctx.pipeline().get("minecraft-decoder");
        MinecraftEncoder encoder = (MinecraftEncoder) ctx.pipeline().get("minecraft-encoder");
        // CRITICAL: setState() in MinecraftDecoder / MinecraftEncoder sets 'this.state = newState'
        // and then internally executes: setProtocolVersion(this.registry.version);
        // Therefore, calling setState() FIRST and setProtocolVersion() SECOND ensures the
        // registry is correctly bound to the negotiated client version (e.g. 1.21.11).
        if (decoder != null) { decoder.setState(newState); decoder.setProtocolVersion(version); }
        if (encoder != null) { encoder.setState(newState); encoder.setProtocolVersion(version); }
    }

    // -------------------------------------------------------------------------
    // HANDSHAKE
    // -------------------------------------------------------------------------

    private void handleHandshake(ChannelHandlerContext ctx, HandshakePacket pkt) {
        this.protocolVersion = pkt.getProtocolVersion();
        LOGGER.debug("[EmbeddedAuth] Handshake: protocol={}, intent={}", protocolVersion, pkt.getNextStatus());

        if (pkt.getNextStatus() == 2) { // LOGIN intent
            LOGGER.info("[EmbeddedAuth] State transition: HANDSHAKE -> LOGIN for {} (protocol={})",
                    username != null ? username : "unknown", protocolVersion);
            this.state = State.LOGIN;
            advanceState(ctx, StateRegistry.LOGIN, protocolVersion);
        } else {
            this.closeReason = "rejected handshake intent: " + pkt.getNextStatus();
            ctx.close(); // STATUS or unexpected — reject
        }
    }

    // -------------------------------------------------------------------------
    // LOGIN
    // -------------------------------------------------------------------------

    public void handleLoginStartDirect(ChannelHandlerContext ctx, String username) {
        this.username = username;
        LOGGER.info("[EmbeddedAuth] LoginStart direct: user={}", username);

        // Ask Velocity for its modern-forwarding player-info payload.
        this.velocityMessageId = ThreadLocalRandom.current().nextInt(1, 999_999);
        ByteBuf versionByte = ctx.alloc().buffer(1).writeByte(1); // max forwarding version we support
        ctx.channel().writeAndFlush(new LoginPluginMessagePacket(velocityMessageId, VELOCITY_INFO_CHANNEL, versionByte))
                .addListener(f -> {
                    if (!f.isSuccess()) {
                        this.closeReason = "failed to send LoginPluginMessage: " + f.cause();
                        LOGGER.error("[EmbeddedAuth] Failed to send LoginPluginMessage for {}", username, f.cause());
                    }
                });

        // Fail-safe: If Velocity forwarding does not respond within 400ms (e.g. proxy packet drop or lag),
        // proceed directly with offline fallback so the player NEVER stays stuck on "Joining world..."!
        if (loginFallbackTask != null) {
            loginFallbackTask.cancel(false);
        }
        loginFallbackTask = ctx.channel().eventLoop().schedule(() -> {
            if (this.state == State.LOGIN && ctx.channel().isActive()) {
                LOGGER.warn("[EmbeddedAuth] Velocity forwarding query timed out for {} after 400ms — triggering immediate login success fallback", username);
                handleLoginPluginResponseDirect(ctx, this.velocityMessageId, false, null);
            }
        }, 400, TimeUnit.MILLISECONDS);
    }

    private void handleLoginStart(ChannelHandlerContext ctx, ServerLoginPacket pkt) {
        handleLoginStartDirect(ctx, pkt.getUsername());
    }

    public void handleLoginPluginResponseDirect(ChannelHandlerContext ctx, int messageId, boolean success, ByteBuf content) {
        if (loginFallbackTask != null) {
            loginFallbackTask.cancel(false);
            loginFallbackTask = null;
        }

        if (this.state != State.LOGIN) {
            if (content != null) ReferenceCountUtil.release(content);
            return;
        }

        try {
            if (success && messageId == this.velocityMessageId && content != null && content.readableBytes() >= 32) {
                // Modern forwarding payload layout (after the 32-byte HMAC signature):
                //   VarInt  forwarding-version
                //   String  remote-address
                //   UUID    (2 longs)
                //   String  player-name
                //   VarInt  property-count  + properties
                content.skipBytes(32); // HMAC signature
                readVarInt(content);   // forwarding version (ignored)
                String remoteAddress  = readString(content);
                this.uuid             = new UUID(content.readLong(), content.readLong());
                this.username         = readString(content); // authoritative name from Velocity
                LOGGER.info("[EmbeddedAuth] Velocity forwarding OK: {} ({}) from {}", username, uuid, remoteAddress);
            } else {
                // Forwarding unavailable or wrong message ID — derive UUID from proxy or offline fallback.
                if (server != null && server.getProxyServer() != null && username != null) {
                    this.uuid = server.getProxyServer().getPlayer(username)
                            .map(Player::getUniqueId).orElse(null);
                }
                if (this.uuid == null) {
                    this.uuid = UUID.nameUUIDFromBytes(
                            ("OfflinePlayer:" + (username != null ? username : "Player")).getBytes(StandardCharsets.UTF_8));
                }
                LOGGER.warn("[EmbeddedAuth] No Velocity forwarding for {}; using UUID={}", username, uuid);
            }
        } catch (Exception e) {
            LOGGER.error("[EmbeddedAuth] Error parsing Velocity forwarding payload for {}: {}", username, e.getMessage(), e);
            if (this.uuid == null) {
                this.uuid = UUID.nameUUIDFromBytes(
                        ("OfflinePlayer:" + (username != null ? username : "Player")).getBytes(StandardCharsets.UTF_8));
            }
        } finally {
            if (content != null) {
                ReferenceCountUtil.release(content);
            }
        }

        if (server != null) {
            server.registerSession(this);
            if (server.getCoordinator() != null && server.getCoordinator().getPlugin() != null) {
                final String userToQuery = this.username;
                server.getCoordinator().getPlugin().getServer().getScheduler()
                        .buildTask(server.getCoordinator().getPlugin(), () -> {
                            try {
                                this.cachedRegistered = server.getCoordinator().getPlugin()
                                        .getDatabaseManager().isRegistered(userToQuery);
                            } catch (Exception e) {
                                LOGGER.debug("[EmbeddedAuth] Registration prefetch failed for {}: {}", userToQuery, e.getMessage());
                            }
                        }).schedule();
            }
        }

        if (this.uuid == null) {
            this.uuid = UUID.nameUUIDFromBytes(
                    ("OfflinePlayer:" + (username != null ? username : "Player")).getBytes(StandardCharsets.UTF_8));
        }

        // ServerLoginSuccessPacket.encode() handles the strictErrorHandling boolean per-version
        // automatically. In 26.2+, it also writes sessionId (which must not be null).
        ServerLoginSuccessPacket successPkt = new ServerLoginSuccessPacket();
        successPkt.setUuid(uuid);
        successPkt.setUsername(username != null ? username : "Player");
        if (protocolVersion != null && protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_2)) {
            successPkt.setSessionId(UUID.randomUUID());
        }
        ctx.writeAndFlush(successPkt).addListener(f -> {
            if (!f.isSuccess()) {
                this.closeReason = "failed to send ServerLoginSuccess: " + f.cause();
                LOGGER.error("[EmbeddedAuth] Failed to send ServerLoginSuccess for {}", username, f.cause());
            } else {
                LOGGER.info("[EmbeddedAuth] Sent ServerLoginSuccess for {} (UUID={})", username, uuid);
            }
        });

        // Protocol < 1.20.2: No configuration phase exists. Advance directly to PLAY.
        if (protocolVersion != null && protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
            LOGGER.info("[EmbeddedAuth] Protocol < 1.20.2 (no CONFIG state) → PLAY for {}", username);
            this.state = State.PLAY;
            advanceState(ctx, StateRegistry.PLAY, protocolVersion);
            enterPlay(ctx);
        }
        // Decoder/encoder remain in LOGIN state until LoginAcknowledged for >= 1.20.2.
    }

    private void handleLoginPluginResponse(ChannelHandlerContext ctx, LoginPluginResponsePacket pkt) {
        ByteBuf content = pkt.content();
        if (content != null) {
            content.retain();
        }
        handleLoginPluginResponseDirect(ctx, pkt.getId(), pkt.isSuccess(), content);
    }

    public void handleLoginAcknowledged(ChannelHandlerContext ctx) {
        if (this.state != State.LOGIN) {
            return;
        }
        LOGGER.info("[EmbeddedAuth] State transition: LOGIN -> CONFIGURATION for {} (protocol={})",
                username, protocolVersion);
        this.state = State.CONFIGURATION;
        advanceState(ctx, StateRegistry.CONFIG, protocolVersion);

        // Select Known Packs was introduced in Minecraft 1.20.5 (protocol 766).
        // For versions >= 1.20.5, send KnownPacks.
        // For 1.20.2 - 1.20.4, proceed directly to registry and tag sync.
        if (protocolVersion != null && protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) {
            ByteBuf knownPacksBuf = EmbeddedAuthPacketCodec.createKnownPacks(protocolVersion, protocolVersion.getName());
            int packetId = EmbeddedAuthPacketCodec.getKnownPacksPacketId(protocolVersion);
            int byteLength = knownPacksBuf.readableBytes();
            LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=CONFIGURATION packet=KnownPacks packetId=0x{} byteLength={}",
                    Integer.toHexString(packetId).toUpperCase(), byteLength);
            ctx.writeAndFlush(knownPacksBuf);

            // Fail-safe: If client does not respond with KnownPacks acknowledgement within 300ms,
            // proceed directly with configuration data sync so the player never hangs.
            if (configFallbackTask != null) {
                configFallbackTask.cancel(false);
            }
            configFallbackTask = ctx.channel().eventLoop().schedule(() -> {
                if (this.state == State.CONFIGURATION && ctx.channel().isActive()) {
                    LOGGER.warn("[EmbeddedAuth] KnownPacks response timed out for {} after 300ms — advancing configuration data", username);
                    sendConfigurationData(ctx);
                }
            }, 300, TimeUnit.MILLISECONDS);
        } else {
            sendConfigurationData(ctx);
        }
    }

    // -------------------------------------------------------------------------
    // CONFIGURATION
    // -------------------------------------------------------------------------

    private void handleKnownPacks(ChannelHandlerContext ctx) {
        if (configFallbackTask != null) {
            configFallbackTask.cancel(false);
            configFallbackTask = null;
        }
        sendConfigurationData(ctx);
    }

    private void sendConfigurationData(ChannelHandlerContext ctx) {
        if (this.configDataSent) {
            return;
        }
        this.configDataSent = true;
        if (configFallbackTask != null) {
            configFallbackTask.cancel(false);
            configFallbackTask = null;
        }
        LOGGER.debug("[EmbeddedAuth] Sending configuration data (codec, tags, finish) to {} for protocol {}",
                username, protocolVersion);
        // 1. Registry-sync packets — raw ByteBuf (complex NBT encoding, bypass MinecraftEncoder)
        try {
            String codecFile = getCodecResource(protocolVersion);
            int registryPacketId = EmbeddedAuthPacketCodec.getRegistrySyncPacketId(protocolVersion);
            List<ByteBuf> registryPackets = EmbeddedAuthPacketCodec.createRegistrySyncPackets(protocolVersion, codecFile);
            LOGGER.debug("[EmbeddedAuth] Writing {} registry sync packets from {}", registryPackets.size(), codecFile);
            int totalBytes = 0;
            for (ByteBuf buf : registryPackets) {
                totalBytes += buf.readableBytes();
                ctx.write(buf);
            }
            LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=CONFIGURATION packet=RegistryData count={} packetId=0x{} totalByteLength={} (source={})",
                    registryPackets.size(), Integer.toHexString(registryPacketId).toUpperCase(), totalBytes, codecFile);
        } catch (Exception e) {
            LOGGER.error("[EmbeddedAuth] Error sending registry data for {}: {}", username, e.getMessage(), e);
        }

        // 2. Tags update — raw ByteBuf
        try {
            String tagsFile = getTagsResource(protocolVersion);
            int tagsPacketId = EmbeddedAuthPacketCodec.getTagsUpdatePacketId(protocolVersion);
            ByteBuf tagsBuf = EmbeddedAuthPacketCodec.createTagsUpdate(protocolVersion, tagsFile);
            int byteLength = tagsBuf.readableBytes();
            LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=CONFIGURATION packet=UpdateTags packetId=0x{} byteLength={} (source={})",
                    Integer.toHexString(tagsPacketId).toUpperCase(), byteLength, tagsFile);
            ctx.write(tagsBuf);
        } catch (Exception e) {
            LOGGER.error("[EmbeddedAuth] Error sending tags for {}: {}", username, e.getMessage(), e);
        }

        // 3. Finish Configuration — typed packet through MinecraftEncoder(CLIENTBOUND).
        //    StateRegistry.CONFIG clientbound registers FinishedUpdatePacket at 0x02/0x03 by version.
        int finishPacketId;
        try {
            finishPacketId = StateRegistry.CONFIG.getProtocolRegistry(
                    com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(FinishedUpdatePacket.INSTANCE);
        } catch (Exception e) {
            finishPacketId = protocolVersion != null && protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2) ? 0x03 : 0x02;
        }
        LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=CONFIGURATION packet=FinishConfiguration packetId=0x{} byteLength=0",
                Integer.toHexString(finishPacketId).toUpperCase());

        ctx.writeAndFlush(FinishedUpdatePacket.INSTANCE).addListener(f -> {
            if (!f.isSuccess()) {
                this.closeReason = "failed to send FinishedUpdatePacket: " + f.cause();
                LOGGER.error("[EmbeddedAuth] Failed to send FinishedUpdatePacket for {}", username, f.cause());
            }
        });
    }

    private String getCodecResource(ProtocolVersion version) {
        return EmbeddedAuthPacketCodec.getAdapter(version).getCodecResource();
    }

    private String getTagsResource(ProtocolVersion version) {
        return EmbeddedAuthPacketCodec.getAdapter(version).getTagsResource();
    }

    public void handleFinishedUpdate(ChannelHandlerContext ctx) {
        LOGGER.info("[EmbeddedAuth] State transition: CONFIGURATION -> PLAY for {} (protocol={})",
                username, protocolVersion);
        this.state = State.PLAY;
        advanceState(ctx, StateRegistry.PLAY, protocolVersion);
        enterPlay(ctx);
    }

    // -------------------------------------------------------------------------
    // PLAY
    // -------------------------------------------------------------------------

    private void enterPlay(ChannelHandlerContext ctx) {
        LOGGER.info("[EmbeddedAuth] Entering PLAY state for {} (protocol={})", username, protocolVersion);

        ProtocolAdapter adapter = EmbeddedAuthPacketCodec.getAdapter(protocolVersion);

        // ── 1. JoinGame ─────────────────────────────────────────────────────────
        ByteBuf joinGameBuf = EmbeddedAuthPacketCodec.createJoinGame(protocolVersion);
        int joinGameId = adapter.getJoinGamePacketId();
        LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=JoinGame packetId=0x{} byteLength={}",
                Integer.toHexString(joinGameId).toUpperCase(), joinGameBuf.readableBytes());
        ctx.write(joinGameBuf);

        // ── 1.1. ServerData (1.19 - 1.20.4) ───────────────────────────────────────
        // Informs modern clients whether secure chat is enforced.
        // Reading config auth-limbo.enforces-secure-chat (default: false).
        boolean enforcesSecureChat = false;
        try {
            if (server != null && server.getCoordinator() != null && server.getCoordinator().getPlugin() != null) {
                java.util.Map<String, Object> cfg = server.getCoordinator().getPlugin().getConfig();
                if (cfg != null) {
                    java.util.Map<String, Object> limboCfg = server.getCoordinator().getPlugin().getMap(cfg, "limbo");
                    if (limboCfg == null) {
                        limboCfg = server.getCoordinator().getPlugin().getMap(cfg, "auth-limbo");
                    }
                    if (limboCfg != null && limboCfg.containsKey("enforces-secure-chat")) {
                        enforcesSecureChat = Boolean.TRUE.equals(limboCfg.get("enforces-secure-chat"));
                    }
                }
            }
        } catch (Exception ignored) {}

        ByteBuf serverDataBuf = adapter.createServerData(enforcesSecureChat);
        if (serverDataBuf != null) {
            int serverDataId = adapter.getServerDataPacketId();
            LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=ServerData packetId=0x{} byteLength={} enforcesSecureChat={}",
                    Integer.toHexString(serverDataId).toUpperCase(), serverDataBuf.readableBytes(), enforcesSecureChat);
            ctx.write(serverDataBuf);
        }

        // ── 2. PlayerAbilities ───────────────────────────────────────────────────
        ByteBuf abilitiesBuf = EmbeddedAuthPacketCodec.createPlayerAbilities(protocolVersion);
        int abilitiesId = adapter.getPlayerAbilitiesPacketId();
        LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=PlayerAbilities packetId=0x{} byteLength={}",
                Integer.toHexString(abilitiesId).toUpperCase(), abilitiesBuf.readableBytes());
        ctx.write(abilitiesBuf);

        // ── 3. SetDefaultSpawnPosition ──────────────────────────────────────────
        // 1.21.9+ wire: [String dimension][Long packedPos][Float yaw][Float pitch]
        // 1.17–1.21.8:  [Long packedPos][Float angle]
        // 1.14–1.16.5:  [Long packedPos]  (26X|26Z|12Y packing)
        // 1.8–1.13.2:   [Long packedPos]  (26X|12Y|26Z packing)
        // 1.7:           [Int X][Int Y][Int Z]
        ByteBuf spawnPosBuf = EmbeddedAuthPacketCodec.createSpawnPosition(protocolVersion);
        int spawnPosId = adapter.getSpawnPositionPacketId();
        // Hex dump the raw payload bytes (skip the leading VarInt packetId)
        ByteBuf spawnForHex = spawnPosBuf.duplicate();
        com.velocitypowered.proxy.protocol.ProtocolUtils.readVarInt(spawnForHex); // skip packet ID varint
        StringBuilder hexDump = new StringBuilder();
        for (int i = spawnForHex.readerIndex(); i < spawnForHex.writerIndex(); i++) {
            hexDump.append(String.format("%02X ", spawnForHex.getByte(i)));
        }
        boolean is1219Plus = protocolVersion != null
                && protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9);
        LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=SetDefaultSpawnPosition"
                + " packetId=0x{} byteLength={} x=0 y=400 z=0 yaw=0.0 pitch={} dimension={} payload=[{}]",
                Integer.toHexString(spawnPosId).toUpperCase(),
                spawnPosBuf.readableBytes(),
                is1219Plus ? "0.0" : "n/a",
                is1219Plus ? "minecraft:overworld" : "n/a",
                hexDump.toString().trim());
        ctx.write(spawnPosBuf);

        // ── 4. SynchronizePlayerPosition ────────────────────────────────────────
        ByteBuf posAndLookBuf = EmbeddedAuthPacketCodec.createPlayerPositionAndLook(protocolVersion, 1);
        int posAndLookId = adapter.getPlayerPositionAndLookPacketId();
        LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=SynchronizePlayerPosition"
                + " packetId=0x{} byteLength={} x=0.5 y=64.0 z=0.5 yaw=0.0 pitch=0.0 teleportId=1",
                Integer.toHexString(posAndLookId).toUpperCase(), posAndLookBuf.readableBytes());
        ctx.write(posAndLookBuf);

        // ── 4.1. InitializeWorldBorder ──────────────────────────────────────────
        // Without this, the client renders a red vignette as if the player is outside
        // the world border (client defaults to a tiny border). Send a 60M diameter border.
        if (protocolVersion != null && protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_18)) {
            int borderPacketId = adapter.getInitializeWorldBorderPacketId();
            if (borderPacketId >= 0) {
                PacketWriter borderWriter = new PacketWriter(borderPacketId);
                borderWriter.writeDouble(0.0);          // center X
                borderWriter.writeDouble(0.0);          // center Z
                borderWriter.writeDouble(60_000_000.0); // old diameter
                borderWriter.writeDouble(60_000_000.0); // new diameter (same = no lerp)
                borderWriter.writeVarLong(0L);           // speed (0 = instant)
                borderWriter.writeVarInt(29999984);      // portal teleport boundary
                borderWriter.writeVarInt(5);             // warning blocks
                borderWriter.writeVarInt(15);            // warning time (seconds)
                ByteBuf borderBuf = borderWriter.build();
                LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=InitializeWorldBorder packetId=0x{} byteLength={}",
                        Integer.toHexString(borderPacketId).toUpperCase(), borderBuf.readableBytes());
                ctx.write(borderBuf);
            }
        }


        // ── 4.3. Game Event: Start Waiting for Level Chunks (1.20.3+) ──────────
        if (protocolVersion != null && protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3)) {
            ByteBuf waitChunksBuf = adapter.createStartWaitingForLevelChunks();
            if (waitChunksBuf != null) {
                int gameEventId = adapter.getChangeGameStatePacketId();
                LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=GameEvent(13:StartWaitingForChunks) packetId=0x{} byteLength={}",
                        Integer.toHexString(gameEventId).toUpperCase(), waitChunksBuf.readableBytes());
                ctx.write(waitChunksBuf);
            }
        }

        int chunksSent = 0;
        // ── 4.5. Chunk Packets (1.13+) ──────────────────────────────────────────
        // Without these, clients either get stuck on "Loading terrain..." or cull entity/item frame billboards
        if (protocolVersion != null && protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13)) {

            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
                ByteBuf centerChunkBuf = adapter.createSetCenterChunk();
                int centerChunkId = adapter.getCenterChunkPacketId();
                LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=SetCenterChunk"
                        + " packetId=0x{} byteLength={} chunkX=0 chunkZ=0",
                        Integer.toHexString(centerChunkId).toUpperCase(), centerChunkBuf.readableBytes());
                ctx.write(centerChunkBuf);
            }

            // ChunkBatchStart for 1.20.2+
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
                ByteBuf batchStartBuf = adapter.createChunkBatchStart();
                if (batchStartBuf != null) {
                    int batchStartId = adapter.getChunkBatchStartPacketId();
                    LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=ChunkBatchStart packetId=0x{}",
                            Integer.toHexString(batchStartId).toUpperCase());
                    ctx.write(batchStartBuf);
                }
            }

            int levelChunkId = adapter.getLevelChunkPacketId();
            // viewDistance=2 → client expects chunks from (-2,-2) to (2,2) = 25 chunks total.
            for (int cx = -2; cx <= 2; cx++) {
                for (int cz = -2; cz <= 2; cz++) { // Full 5×5 grid for view distance 2
                    ByteBuf levelChunkBuf = adapter.createEmptyChunk(cx, cz);
                    ctx.write(levelChunkBuf);
                    chunksSent++;
                }
            }
            LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=LevelChunk"
                    + " packetId=0x{} totalChunksSent={}",
                    Integer.toHexString(levelChunkId).toUpperCase(), chunksSent);

            // ChunkBatchFinished for 1.20.2+
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
                ByteBuf batchFinishedBuf = adapter.createChunkBatchFinished(chunksSent);
                if (batchFinishedBuf != null) {
                    int batchFinishedId = adapter.getChunkBatchFinishedPacketId();
                    LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=ChunkBatchFinished packetId=0x{} batchSize={}",
                            Integer.toHexString(batchFinishedId).toUpperCase(), chunksSent);
                    ctx.write(batchFinishedBuf);
                }
            }
        }


        // ── 4.75. Declare Commands (Fixes 1.19+ client command red-text) ──────
        if (protocolVersion != null && protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13)) {
            try {
                RootCommandNode<Object> rootNode = new RootCommandNode<>();
                rootNode.addChild(LiteralArgumentBuilder.literal("login").build());
                rootNode.addChild(LiteralArgumentBuilder.literal("register").build());
                rootNode.addChild(LiteralArgumentBuilder.literal("l").build());
                rootNode.addChild(LiteralArgumentBuilder.literal("reg").build());
                rootNode.addChild(LiteralArgumentBuilder.literal("support").build());

                AvailableCommandsPacket commandsPacket = new AvailableCommandsPacket();
                if (ROOT_NODE_FIELD != null) {
                    ROOT_NODE_FIELD.invoke(commandsPacket, rootNode);
                    LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=AvailableCommands (commands registered)");
                    ctx.write(commandsPacket);
                }
            } catch (Throwable t) {
                LOGGER.warn("[EmbeddedAuth] Failed to send AvailableCommandsPacket: {}", t.getMessage());
            }
        }


        // ── 5. SystemChat ────────────────────────────────────────────────────────
        // SystemChatPacket / LegacyChatPacket is a Velocity typed packet registered in PLAY clientbound;
        // MinecraftEncoder encodes it automatically with correct packet ID and formatting across all eras.
        com.velocitypowered.proxy.protocol.MinecraftPacket chatPacket =
                EmbeddedAuthPacketCodec.createSystemChatPacket(
                        protocolVersion,
                        net.kyori.adventure.text.Component.text("§aConnecting you to BharatMC Authentication..."));
        LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=Chat (typed, encoded by MinecraftEncoder)");
        ctx.writeAndFlush(chatPacket)
                .addListener(f -> {
                    if (!f.isSuccess()) {
                        this.closeReason = "failed to send initial play packets: " + f.cause();
                        LOGGER.error("[EmbeddedAuth] Failed to flush initial play packets for {}", username, f.cause());
                    } else {
                        // ── Silently place written_book in hand ───────────────────
                        // The book is loaded into the player's main hand but the GUI
                        // is NOT auto-opened. The player opens it by clicking the image
                        // presentation (see handlePlayRawPacket → sendTutorialBook).
                        placeBookInHand(ctx);
                    }
                });


        // Periodic KeepAlive — KeepAlivePacket IS registered in PLAY clientbound, so it
        // goes through MinecraftEncoder which assigns the correct packet ID per version.
        this.keepAliveTask = ctx.executor().scheduleAtFixedRate(() -> {
            if (ctx.channel().isActive()) {
                KeepAlivePacket ka = new KeepAlivePacket();
                ka.setRandomId(System.currentTimeMillis());
                ctx.writeAndFlush(ka);
            }
        }, 3, 5, TimeUnit.SECONDS);


        if (server != null && server.getCoordinator() != null) {
            server.getCoordinator().onPlayReady(this);
        }
    }

    // -------------------------------------------------------------------------
    // Lifecycle helpers
    // -------------------------------------------------------------------------

    private void cancelKeepAlive() {
        if (keepAliveTask != null) {
            keepAliveTask.cancel(false);
            keepAliveTask = null;
        }
    }

    private void cancelPositionLock() {
        if (positionLockTask != null) {
            positionLockTask.cancel(false);
            positionLockTask = null;
        }
    }

    private java.util.List<String> getTutorialPages(boolean isRegistered) {
        if (!isRegistered) {
            // ── New player: registration tutorial ─────────────────────────
            return java.util.Arrays.asList(
                // Page 1: Welcome + register command
                "{\"text\":\"\",\"extra\":["
                + "{\"text\":\"BharatMC\\n\",\"color\":\"gold\",\"bold\":true},"
                + "{\"text\":\"Welcome, \",\"color\":\"white\"},"
                + "{\"text\":\"" + username + "!\\n\\n\",\"color\":\"yellow\",\"bold\":true},"
                + "{\"text\":\"First time here?\\n\",\"color\":\"gray\"},"
                + "{\"text\":\"Type this to create\\nan account:\\n\\n\",\"color\":\"white\"},"
                + "{\"text\":\"/register \",\"color\":\"aqua\",\"bold\":true},"
                + "{\"text\":\"<password>\\n\\n\",\"color\":\"aqua\"},"
                + "{\"text\":\"Example:\\n\",\"color\":\"gray\"},"
                + "{\"text\":\"/register myPass123\",\"color\":\"green\"}"
                + "]}",
                // Page 2: Video tutorial link
                "{\"text\":\"\",\"extra\":["
                + "{\"text\":\"Need help?\\n\\n\",\"color\":\"gold\",\"bold\":true},"
                + "{\"text\":\"Watch our tutorial:\\n\\n\",\"color\":\"white\"},"
                + "{\"text\":\">> YouTube Guide <<\","
                +   "\"color\":\"red\",\"bold\":true,\"underlined\":true,"
                +   "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://youtu.be/bharatmc-register\"},"
                +   "\"hoverEvent\":{\"action\":\"show_text\",\"contents\":\"Click to open YouTube\"}},"
                + "{\"text\":\"\\n\\n\",\"color\":\"white\"},"
                + "{\"text\":\"discord.gg/bharatmc\",\"color\":\"aqua\",\"underlined\":true,"
                +   "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://discord.gg/bharatmc\"}}"
                + "]}",
                // Page 3: Quick rules
                "{\"text\":\"\",\"extra\":["
                + "{\"text\":\"Quick Rules\\n\",\"color\":\"red\",\"bold\":true},"
                + "{\"text\":\"\\u2022 No hacking\\n\",\"color\":\"white\"},"
                + "{\"text\":\"\\u2022 No abusing bugs\\n\",\"color\":\"white\"},"
                + "{\"text\":\"\\u2022 Respect others\\n\\n\",\"color\":\"white\"},"
                + "{\"text\":\"Enjoy BharatMC!\",\"color\":\"green\",\"bold\":true}"
                + "]}"
            );
        } else {
            // ── Returning player: login tutorial ──────────────────────────
            return java.util.Arrays.asList(
                // Page 1: Login
                "{\"text\":\"\",\"extra\":["
                + "{\"text\":\"BharatMC\\n\",\"color\":\"gold\",\"bold\":true},"
                + "{\"text\":\"Welcome back, \",\"color\":\"white\"},"
                + "{\"text\":\"" + username + "!\\n\\n\",\"color\":\"yellow\",\"bold\":true},"
                + "{\"text\":\"To continue, log in:\\n\\n\",\"color\":\"gray\"},"
                + "{\"text\":\"/login \",\"color\":\"green\",\"bold\":true},"
                + "{\"text\":\"<password>\\n\\n\",\"color\":\"green\"},"
                + "{\"text\":\"Forgot your password?\\n\",\"color\":\"gray\"},"
                + "{\"text\":\"/support\",\"color\":\"aqua\",\"underlined\":true}"
                + "]}",
                // Page 2: Help link
                "{\"text\":\"\",\"extra\":["
                + "{\"text\":\"Need help?\\n\\n\",\"color\":\"gold\",\"bold\":true},"
                + "{\"text\":\"Watch our tutorial:\\n\\n\",\"color\":\"white\"},"
                + "{\"text\":\">> YouTube Guide <<\","
                +   "\"color\":\"red\",\"bold\":true,\"underlined\":true,"
                +   "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://youtu.be/bharatmc-login\"},"
                +   "\"hoverEvent\":{\"action\":\"show_text\",\"contents\":\"Click to open YouTube\"}},"
                + "{\"text\":\"\\n\\n\",\"color\":\"white\"},"
                + "{\"text\":\"discord.gg/bharatmc\",\"color\":\"aqua\",\"underlined\":true,"
                +   "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://discord.gg/bharatmc\"}}"
                + "]}"
            );
        }
    }

    /**
     * Silently places a written_book in the player's main-hand slot (slot 36) without
     * opening the book GUI. Pre-populates real tutorial book content for instant opening.
     *
     * Sends:
     * 1. HeldItemSlot → select hotbar 0 (main hand)
     * 2. SetSlot      → place written_book in slot 36 (hotbar 0)
     */
    private void placeBookInHand(io.netty.channel.ChannelHandlerContext ctx) {
        if (protocolVersion != null && protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return;
        }
        try {
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(protocolVersion);
            java.util.List<String> pages = getTutorialPages(this.cachedRegistered);
            ByteBuf heldSlot = adapter.createHeldItemSlot();
            ByteBuf setSlot  = adapter.createSetSlotWrittenBook(pages, "BharatMC Tutorial", "BharatMC");
            if (heldSlot != null) {
                LOGGER.info("[EmbeddedAuth][TRACE-OUT] packet=HeldItemSlot(0) version={} (silent book placement)", protocolVersion);
                ctx.write(heldSlot);
            }
            if (setSlot != null) {
                LOGGER.info("[EmbeddedAuth][TRACE-OUT] packet=SetSlot(written_book, slot=36) version={} (silent book placement)", protocolVersion);
                ctx.write(setSlot);
            }
            ctx.flush();
        } catch (Throwable t) {
            LOGGER.warn("[EmbeddedAuth] Failed to place book in hand for {}: {}", username, t.getMessage());
        }
    }

    /**
     * Sends a context-aware tutorial book to the player and opens the book GUI.
     *
     * @param ctx          the Netty channel handler context
     * @param isRegistered whether the player already has an account
     */
    private void sendTutorialBook(io.netty.channel.ChannelHandlerContext ctx, boolean isRegistered) {
        if (!ctx.channel().isActive()) return;
        try {
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(protocolVersion);
            java.util.List<String> pages = getTutorialPages(isRegistered);

            // Update the book in hand with current registered state, then immediately open the GUI
            ByteBuf setSlot = adapter.createSetSlotWrittenBook(pages, "BharatMC Tutorial", "BharatMC");
            if (setSlot != null) {
                ctx.write(setSlot);
            }
            ByteBuf openBook = adapter.createOpenBook();
            if (openBook != null) {
                LOGGER.info("[EmbeddedAuth][TRACE-OUT] packet=OpenBook(MAIN_HAND) version={} (tutorial book)", protocolVersion);
                ctx.write(openBook);
            }
            ctx.flush();
        } catch (Throwable t) {
            LOGGER.warn("[EmbeddedAuth] Failed to send tutorial book for {}: {}", username, t.getMessage());
        }
    }

    /**
     * Opens the BharatMC Website book and displays an immediate clickable URL in chat (shortcut: Q).
     */
    private void sendWebsiteBook(io.netty.channel.ChannelHandlerContext ctx) {
        if (!ctx.channel().isActive()) return;
        try {
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(protocolVersion);

            // Send clickable chat message as instant feedback
            com.velocitypowered.proxy.protocol.MinecraftPacket chatPacket =
                    EmbeddedAuthPacketCodec.createSystemChatPacket(
                            protocolVersion,
                            net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection().deserialize(
                                    "§6§lBharatMC §8» §eVisit our official website: §b§nhttps://bharatmc.net§r §7(Click to open)"));
            ctx.writeAndFlush(chatPacket);

            java.util.List<String> pages = java.util.Arrays.asList(
                "{\"text\":\"\",\"extra\":["
                + "{\"text\":\"BharatMC Website\\n\\n\",\"color\":\"gold\",\"bold\":true},"
                + "{\"text\":\"Official Website:\\n\",\"color\":\"gray\"},"
                + "{\"text\":\">> Click to Open <<\\n\\n\","
                +   "\"color\":\"aqua\",\"bold\":true,\"underlined\":true,"
                +   "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://bharatmc.net\"},"
                +   "\"hoverEvent\":{\"action\":\"show_text\",\"contents\":\"Click to visit bharatmc.net\"}},"
                + "{\"text\":\"Store & Webstore:\\n\",\"color\":\"gray\"},"
                + "{\"text\":\">> Store Link <<\\n\\n\","
                +   "\"color\":\"green\",\"bold\":true,\"underlined\":true,"
                +   "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://store.bharatmc.net\"},"
                +   "\"hoverEvent\":{\"action\":\"show_text\",\"contents\":\"Click to visit store.bharatmc.net\"}},"
                + "{\"text\":\"Support & Appeals:\\n\",\"color\":\"gray\"},"
                + "{\"text\":\">> Support Portal <<\\n\","
                +   "\"color\":\"yellow\",\"bold\":true,\"underlined\":true,"
                +   "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://bharatmc.net/support\"},"
                +   "\"hoverEvent\":{\"action\":\"show_text\",\"contents\":\"Click to open support\"}}"
                + "]}"
            );

            ByteBuf setSlot = adapter.createSetSlotWrittenBook(pages, "BharatMC Website", "BharatMC");
            if (setSlot != null) {
                ctx.writeAndFlush(setSlot).addListener(f -> {
                    if (!ctx.channel().isActive()) return;
                    ctx.executor().schedule(() -> {
                        if (!ctx.channel().isActive()) return;
                        try {
                            ByteBuf openBook = adapter.createOpenBook();
                            if (openBook != null) {
                                ctx.writeAndFlush(openBook);
                            }
                        } catch (Throwable t) {
                            LOGGER.warn("[EmbeddedAuth] Failed to send OpenBook for website {}: {}", username, t.getMessage());
                        }
                    }, 50, TimeUnit.MILLISECONDS);
                });
            }
        } catch (Throwable t) {
            LOGGER.warn("[EmbeddedAuth] Failed to send website book for {}: {}", username, t.getMessage());
        }
    }

    /**
     * Opens the BharatMC Discord Community book and displays an immediate clickable URL in chat (shortcut: F / E).
     */
    private void sendDiscordBook(io.netty.channel.ChannelHandlerContext ctx) {
        if (!ctx.channel().isActive()) return;
        try {
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(protocolVersion);

            // Send clickable chat message as instant feedback
            com.velocitypowered.proxy.protocol.MinecraftPacket chatPacket =
                    EmbeddedAuthPacketCodec.createSystemChatPacket(
                            protocolVersion,
                            net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection().deserialize(
                                    "§6§lBharatMC §8» §9Join our Discord community: §b§ndiscord.gg/bharatmc§r §7(Click to open)"));
            ctx.writeAndFlush(chatPacket);

            java.util.List<String> pages = java.util.Arrays.asList(
                "{\"text\":\"\",\"extra\":["
                + "{\"text\":\"BharatMC Discord\\n\\n\",\"color\":\"blue\",\"bold\":true},"
                + "{\"text\":\"Join our 50,000+\\nmember community!\\n\\n\",\"color\":\"gray\"},"
                + "{\"text\":\">> JOIN DISCORD <<\\n\\n\","
                +   "\"color\":\"blue\",\"bold\":true,\"underlined\":true,"
                +   "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://discord.gg/bharatmc\"},"
                +   "\"hoverEvent\":{\"action\":\"show_text\",\"contents\":\"Click to join Discord\"}},"
                + "{\"text\":\"Features:\\n\",\"color\":\"dark_gray\"},"
                + "{\"text\":\"• Giveaways & Events\\n\",\"color\":\"white\"},"
                + "{\"text\":\"• 24/7 Staff Support\\n\",\"color\":\"white\"},"
                + "{\"text\":\"• Update Announcements\\n\\n\",\"color\":\"white\"},"
                + "{\"text\":\"discord.gg/bharatmc\",\"color\":\"aqua\",\"underlined\":true,"
                +   "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"https://discord.gg/bharatmc\"}}"
                + "]}"
            );

            ByteBuf setSlot = adapter.createSetSlotWrittenBook(pages, "BharatMC Discord", "BharatMC");
            if (setSlot != null) {
                ctx.writeAndFlush(setSlot).addListener(f -> {
                    if (!ctx.channel().isActive()) return;
                    ctx.executor().schedule(() -> {
                        if (!ctx.channel().isActive()) return;
                        try {
                            ByteBuf openBook = adapter.createOpenBook();
                            if (openBook != null) {
                                ctx.writeAndFlush(openBook);
                            }
                        } catch (Throwable t) {
                            LOGGER.warn("[EmbeddedAuth] Failed to send OpenBook for discord {}: {}", username, t.getMessage());
                        }
                    }, 50, TimeUnit.MILLISECONDS);
                });
            }
        } catch (Throwable t) {
            LOGGER.warn("[EmbeddedAuth] Failed to send discord book for {}: {}", username, t.getMessage());
        }
    }

    /**
     * Presentation has been completely removed.
     */
    public void updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState state) {
        // No-op (presentation completely removed)
    }

    // -------------------------------------------------------------------------
    // Minimal ByteBuf helpers for parsing Velocity forwarding data
    // -------------------------------------------------------------------------

    private static int readVarInt(ByteBuf buf) {
        int value = 0, shift = 0;
        byte b;
        do { b = buf.readByte(); value |= (b & 0x7F) << shift; shift += 7; } while ((b & 0x80) != 0);
        return value;
    }

    private static String readString(ByteBuf buf) {
        int len = readVarInt(buf);
        byte[] bytes = new byte[len];
        buf.readBytes(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }
}
