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
    private String closeReason                   = "normal / client disconnect";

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
            // Raw ByteBuf (unregistered packet IDs in PLAY or CONFIG state): silently ignored.
        } finally {
            ReferenceCountUtil.release(msg);
        }
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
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

    private void handleLoginStart(ChannelHandlerContext ctx, ServerLoginPacket pkt) {
        this.username = pkt.getUsername();
        LOGGER.debug("[EmbeddedAuth] LoginStart: user={}", username);

        // Ask Velocity for its modern-forwarding player-info payload.
        this.velocityMessageId = ThreadLocalRandom.current().nextInt(1, 999_999);
        ByteBuf versionByte = ctx.alloc().buffer(1).writeByte(1); // max forwarding version we support
        ctx.writeAndFlush(new LoginPluginMessagePacket(velocityMessageId, VELOCITY_INFO_CHANNEL, versionByte))
                .addListener(f -> {
                    if (!f.isSuccess()) {
                        this.closeReason = "failed to send LoginPluginMessage: " + f.cause();
                        LOGGER.error("[EmbeddedAuth] Failed to send LoginPluginMessage for {}", username, f.cause());
                    }
                });
        // MinecraftEncoder(CLIENTBOUND) in LOGIN state encodes this as packet 0x04.
    }

    private void handleLoginPluginResponse(ChannelHandlerContext ctx, LoginPluginResponsePacket pkt) {
        if (pkt.isSuccess() && pkt.getId() == this.velocityMessageId) {
            // Modern forwarding payload layout (after the 32-byte HMAC signature):
            //   VarInt  forwarding-version
            //   String  remote-address
            //   UUID    (2 longs)
            //   String  player-name
            //   VarInt  property-count  + properties
            ByteBuf content = pkt.content();
            content.skipBytes(32); // HMAC signature
            readVarInt(content);   // forwarding version (ignored)
            String remoteAddress  = readString(content);
            this.uuid             = new UUID(content.readLong(), content.readLong());
            this.username         = readString(content); // authoritative name from Velocity
            LOGGER.info("[EmbeddedAuth] Velocity forwarding OK: {} ({}) from {}", username, uuid, remoteAddress);
        } else {
            // Forwarding unavailable or wrong message ID — derive UUID from proxy or offline fallback.
            if (server != null && server.getProxyServer() != null) {
                this.uuid = server.getProxyServer().getPlayer(username)
                        .map(Player::getUniqueId).orElse(null);
            }
            if (this.uuid == null) {
                this.uuid = UUID.nameUUIDFromBytes(
                        ("OfflinePlayer:" + username).getBytes(StandardCharsets.UTF_8));
            }
            LOGGER.warn("[EmbeddedAuth] No Velocity forwarding for {}; using UUID={}", username, uuid);
        }

        if (server != null) server.registerSession(this);

        // ServerLoginSuccessPacket.encode() handles the strictErrorHandling boolean per-version
        // automatically — no manual version gating needed here.
        ServerLoginSuccessPacket success = new ServerLoginSuccessPacket();
        success.setUuid(uuid);
        success.setUsername(username);
        ctx.writeAndFlush(success).addListener(f -> {
            if (!f.isSuccess()) {
                this.closeReason = "failed to send ServerLoginSuccess: " + f.cause();
                LOGGER.error("[EmbeddedAuth] Failed to send ServerLoginSuccess for {}", username, f.cause());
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

    private void handleLoginAcknowledged(ChannelHandlerContext ctx) {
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
        } else {
            sendConfigurationData(ctx);
        }
    }

    // -------------------------------------------------------------------------
    // CONFIGURATION
    // -------------------------------------------------------------------------

    private void handleKnownPacks(ChannelHandlerContext ctx) {
        sendConfigurationData(ctx);
    }

    private void sendConfigurationData(ChannelHandlerContext ctx) {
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

    private void handleFinishedUpdate(ChannelHandlerContext ctx) {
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
                + " packetId=0x{} byteLength={} x=0.5 y=400.0 z=0.5 teleportId=1",
                Integer.toHexString(posAndLookId).toUpperCase(), posAndLookBuf.readableBytes());
        ctx.write(posAndLookBuf);

        int chunksSent = 0;
        // ── 4.5. Chunk Packets (1.18+) ──────────────────────────────────────────
        // Without these, modern clients get stuck on "Loading terrain..."
        if (protocolVersion != null && protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_18)) {
            ByteBuf gameStateBuf = adapter.createStartWaitingForLevelChunks();
            if (gameStateBuf != null) {
                int gameStateId = adapter.getChangeGameStatePacketId();
                LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=ChangeGameState(13,0)"
                        + " packetId=0x{} byteLength={}",
                        Integer.toHexString(gameStateId).toUpperCase(), gameStateBuf.readableBytes());
                ctx.write(gameStateBuf);
            }

            ByteBuf centerChunkBuf = adapter.createSetCenterChunk();
            int centerChunkId = adapter.getCenterChunkPacketId();
            LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=SetCenterChunk"
                    + " packetId=0x{} byteLength={} chunkX=0 chunkZ=0",
                    Integer.toHexString(centerChunkId).toUpperCase(), centerChunkBuf.readableBytes());
            ctx.write(centerChunkBuf);

            int levelChunkId = adapter.getLevelChunkPacketId();
            for (int cx = -1; cx <= 1; cx++) {
                for (int cz = -1; cz <= 2; cz++) { // Cover Z=16
                    ByteBuf levelChunkBuf = adapter.createEmptyChunk(cx, cz);
                    ctx.write(levelChunkBuf);
                    chunksSent++;
                }
            }
            LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=LevelChunk"
                    + " packetId=0x{} totalChunksSent={}",
                    Integer.toHexString(levelChunkId).toUpperCase(), chunksSent);
        }

        // ── 4.6. Visual Presentation ──────────────────────────────────────────
        com.bharatmc.login.embedded.presentation.AuthPresentationManager presentationManager = 
            this.server.getCoordinator().getPlugin().getAuthPresentationManager();
        if (presentationManager != null) {
            byte[][][] tiles = presentationManager.getMapTiles();
            if (tiles != null) {
                try {
                    int mapDataPacketId = adapter.getMapDataPacketId();
                    int spawnEntityPacketId = adapter.getSpawnEntityPacketId();
                    int entityMetadataPacketId = adapter.getEntityMetadataPacketId();
                    
                    if (mapDataPacketId != -1 && spawnEntityPacketId != -1 && entityMetadataPacketId != -1) {
                        int mapIdOffset = 1000;
                        int entityIdOffset = 5000;
                        
                        // Center is around x=0, y=64, z=0
                        // Since player spawns at x=0.5, y=64, z=0.5 (Yaw=0, Pitch=0 -> looking South (+Z))
                        // We place the maps at Z=16.0 (15.5 blocks away)
                        double baseX = 0.5 - ((tiles[0].length * 1.0) / 2.0) + 0.5;
                        double z = 16.0;
                        double baseY = 64.0 + (tiles.length * 1.0) / 2.0;
                        
                        LOGGER.info("[Presentation Tracing] Player Spawn: (0.5, 64.0, 0.5) Yaw=0 Pitch=0");
                        LOGGER.info("[Presentation Tracing] Billboard Center: (0.5, 64.0, {})", z);
                        LOGGER.info("[Presentation Tracing] Billboard Dimensions: {} x {} tiles", tiles[0].length, tiles.length);
                        LOGGER.info("[Presentation Tracing] Chunk coords sent: -1 to 1 X, -1 to 2 Z. Total: {}", chunksSent);
                        
                        // Sanity Check for 1.21.11 protocol collision (Hurt Animation is 0x29 in 1.21.11)
                        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) {
                            if (mapDataPacketId == 0x29) {
                                LOGGER.error("[EmbeddedAuth] Sanity check failed! MapData is 0x29 on 1.21.2+ which is HurtAnimation! Aborting presentation to prevent kick.");
                                return;
                            }
                        }

                        for (int row = 0; row < tiles.length; row++) {
                            for (int col = 0; col < tiles[row].length; col++) {
                                int mapId = mapIdOffset++;
                                int entityId = entityIdOffset++;
                                
                                ByteBuf mapBuf = com.bharatmc.login.embedded.protocol.PresentationPacketBuilder.createMapDataPacket(
                                    protocolVersion, mapDataPacketId, mapId, tiles[row][col]);
                                LOGGER.info("[EmbeddedAuth][TRACE-OUT] packet=MapData id=0x{} byteLength={} mapId={}", 
                                    Integer.toHexString(mapDataPacketId).toUpperCase(), mapBuf.readableBytes(), mapId);
                                ctx.write(mapBuf);
                                
                                // Facing North (so player looking South sees it)
                                // In Minecraft, North is 2.
                                int facing = 2; // North
                                // Z=4, if facing North, it's on Z=4.0 block
                                
                                ByteBuf spawnBuf = com.bharatmc.login.embedded.protocol.PresentationPacketBuilder.createItemFrameSpawnPacket(
                                    protocolVersion, spawnEntityPacketId, entityId, baseX + col, baseY - row, z, facing);
                                LOGGER.info("[EmbeddedAuth][TRACE-OUT] packet=SpawnEntity id=0x{} byteLength={} entityId={}", 
                                    Integer.toHexString(spawnEntityPacketId).toUpperCase(), spawnBuf.readableBytes(), entityId);
                                ctx.write(spawnBuf);
                                
                                ByteBuf metaBuf = com.bharatmc.login.embedded.protocol.PresentationPacketBuilder.createItemFrameMetadataPacket(
                                    protocolVersion, entityMetadataPacketId, entityId, mapId);
                                LOGGER.info("[EmbeddedAuth][TRACE-OUT] packet=EntityMetadata id=0x{} byteLength={} entityId={}", 
                                    Integer.toHexString(entityMetadataPacketId).toUpperCase(), metaBuf.readableBytes(), entityId);
                                ctx.write(metaBuf);
                            }
                        }
                        LOGGER.info("[Presentation Tracing] Number of map tiles/item frames spawned: {}", (tiles.length * tiles[0].length));
                        LOGGER.info("[EmbeddedAuth] Sent visual presentation to {}", username);
                    }
                } catch (Exception e) {
                    LOGGER.warn("[EmbeddedAuth] Failed to send visual presentation to " + username, e);
                }
            }
        }


        // ── 4.75. Declare Commands (Fixes 1.19+ client command red-text) ──────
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

        // ── 5. SystemChat ────────────────────────────────────────────────────────
        // SystemChatPacket is a Velocity typed packet registered in PLAY clientbound;
        // MinecraftEncoder encodes it automatically with correct packet ID and formatting.
        com.velocitypowered.proxy.protocol.packet.chat.SystemChatPacket chatPacket =
                EmbeddedAuthPacketCodec.createSystemChatPacket(
                        protocolVersion,
                        net.kyori.adventure.text.Component.text("§aConnecting you to BharatMC Authentication..."));
        LOGGER.info("[EmbeddedAuth][TRACE-OUT] state=PLAY packet=SystemChat (typed, encoded by MinecraftEncoder)");
        ctx.writeAndFlush(chatPacket)
                .addListener(f -> {
                    if (!f.isSuccess()) {
                        this.closeReason = "failed to send initial play packets: " + f.cause();
                        LOGGER.error("[EmbeddedAuth] Failed to flush initial play packets for {}", username, f.cause());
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
