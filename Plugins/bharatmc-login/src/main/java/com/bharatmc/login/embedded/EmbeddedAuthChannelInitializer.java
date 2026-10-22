package com.bharatmc.login.embedded;

import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import com.velocitypowered.proxy.protocol.netty.MinecraftDecoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftEncoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftVarintLengthEncoder;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;

/**
 * Initializes the Netty pipeline for embedded-auth limbo connections.
 *
 * <p>The pipeline mirrors a real Velocity backend channel with inverted directions —
 * the embedded auth server <em>receives</em> serverbound packets and <em>sends</em>
 * clientbound packets:</p>
 *
 * <pre>
 *   Inbound  (Velocity → Auth):  [frame-decoder] → [minecraft-decoder] → [session-handler]
 *   Outbound (Auth → Velocity):  [session-handler] → [minecraft-encoder] → [frame-encoder]
 * </pre>
 *
 * <p>Using Velocity's own {@link MinecraftDecoder}/{@link MinecraftEncoder} means packet
 * framing, ID assignment, and versioned field encoding are all handled by the same
 * machinery Velocity uses internally. State and protocol-version transitions are driven
 * by {@link EmbeddedAuthSession} via {@code setState}/{@code setProtocolVersion} calls
 * on the named pipeline handlers.</p>
 */
public class EmbeddedAuthChannelInitializer extends ChannelInitializer<Channel> {

    private final EmbeddedAuthServer server;

    public EmbeddedAuthChannelInitializer(EmbeddedAuthServer server) {
        this.server = server;
    }

    @Override
    protected void initChannel(Channel ch) {
        ch.pipeline()
            // Inbound: strip the varint-length prefix and hand the raw packet buf to MinecraftDecoder
            .addLast("frame-decoder",    new MinecraftVarintFrameDecoder(ProtocolUtils.Direction.SERVERBOUND))
            // Outbound: prepend the varint-length prefix to whatever MinecraftEncoder produces
            .addLast("frame-encoder",    MinecraftVarintLengthEncoder.INSTANCE)
            // Inbound: pre-filter and inspect raw packets to prevent decoder crashes on unknown packets
            .addLast("packet-pre-filter", new io.netty.channel.ChannelInboundHandlerAdapter() {
                @Override
                public void channelRead(io.netty.channel.ChannelHandlerContext ctx, Object msg) throws Exception {
                    if (msg instanceof ByteBuf buf) {
                        EmbeddedAuthSession session = (EmbeddedAuthSession) ctx.pipeline().get("session-handler");
                        if (session != null && buf.isReadable()) {
                            EmbeddedAuthSession.State state = session.getState();
                            ProtocolVersion pv = session.getProtocolVersion();
                            int readerIndex = buf.readerIndex();
                            int packetId = readVarInt(buf);
                            buf.readerIndex(readerIndex); // Reset reader index

                            if (state == EmbeddedAuthSession.State.LOGIN) {
                                org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").info(
                                        "[EmbeddedAuth][RAW-IN] user={} state=LOGIN protocol={} packetId=0x{} bytes={}",
                                        session.getUsername(), pv != null ? pv.getName() : "unknown",
                                        Integer.toHexString(packetId).toUpperCase(), buf.readableBytes());

                                if (packetId == 0x00) {
                                    // 0x00 is LoginStart (ServerLoginPacket).
                                    // Velocity's internal MinecraftDecoder can fail or throw QuietDecoderException
                                    // on modern versions (1.20.2 - 1.21.2+) due to registry or packet layout differences.
                                    // We decode the username directly:
                                    // Wire format: VarInt packetId (already read), String username (max 16 chars).
                                    // For 1.20.2+, a UUID is optionally appended, but username is ALWAYS first.
                                    try {
                                        readVarInt(buf); // skip packetId (0x00)
                                        String extractedUsername = readString(buf);
                                        org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").info(
                                                "[EmbeddedAuth][DIRECT-LOGIN] Intercepted LoginStart for user={} protocol={}",
                                                extractedUsername, pv != null ? pv.getName() : "unknown");
                                        ChannelHandlerContext sessionCtx = ctx.pipeline().context("session-handler");
                                        session.handleLoginStartDirect(sessionCtx != null ? sessionCtx : ctx, extractedUsername);
                                    } catch (Exception e) {
                                        org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").error(
                                                "[EmbeddedAuth][DIRECT-LOGIN] Failed to parse LoginStart directly: {}", e.getMessage(), e);
                                    }
                                    io.netty.util.ReferenceCountUtil.release(buf);
                                    return; // Consumed directly! Do NOT pass to minecraft-decoder
                                }

                                if (packetId == 0x02) {
                                    // 0x02 is LoginPluginResponse (LoginPluginResponsePacket).
                                    // Wire format: VarInt packetId (0x02), VarInt messageId, Boolean successful, [optional payload]
                                    try {
                                        readVarInt(buf); // skip packetId (0x02)
                                        int messageId = readVarInt(buf);
                                        boolean success = buf.readBoolean();
                                        ByteBuf data = buf.isReadable() ? buf.readRetainedSlice(buf.readableBytes()) : null;
                                        org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").info(
                                                "[EmbeddedAuth][DIRECT-LOGIN] Intercepted LoginPluginResponse for user={} msgId={} success={}",
                                                session.getUsername(), messageId, success);
                                        ChannelHandlerContext sessionCtx = ctx.pipeline().context("session-handler");
                                        session.handleLoginPluginResponseDirect(sessionCtx != null ? sessionCtx : ctx, messageId, success, data);
                                    } catch (Exception e) {
                                        org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").error(
                                                "[EmbeddedAuth][DIRECT-LOGIN] Failed to parse LoginPluginResponse: {}", e.getMessage(), e);
                                    }
                                    io.netty.util.ReferenceCountUtil.release(buf);
                                    return; // Consumed directly! Do NOT pass to minecraft-decoder
                                }

                                if (packetId == 0x03) {
                                    // 0x03 is LoginAcknowledged (LoginAcknowledgedPacket, >= 1.20.2).
                                    // Wire format: VarInt packetId (0x03) only.
                                    try {
                                        org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").info(
                                                "[EmbeddedAuth][DIRECT-LOGIN] Intercepted LoginAcknowledged for user={}",
                                                session.getUsername());
                                        ChannelHandlerContext sessionCtx = ctx.pipeline().context("session-handler");
                                        session.handleLoginAcknowledged(sessionCtx != null ? sessionCtx : ctx);
                                    } catch (Exception e) {
                                        org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").error(
                                                "[EmbeddedAuth][DIRECT-LOGIN] Failed to handle LoginAcknowledged: {}", e.getMessage(), e);
                                    }
                                    io.netty.util.ReferenceCountUtil.release(buf);
                                    return; // Consumed directly! Do NOT pass to minecraft-decoder
                                }

                                // Serverbound LOGIN packets known in Minecraft protocol:
                                // 0x01: EncryptionResponse
                                // 0x04: CookieResponse (>= 1.20.5) - not registered in Velocity's LOGIN registry!
                                if (packetId > 0x03 || packetId < 0x00) {
                                    org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").info(
                                            "[EmbeddedAuth][DROP-UNKNOWN-LOGIN] Dropping unmapped LOGIN packetId=0x{} ({} bytes) for user={}",
                                            Integer.toHexString(packetId).toUpperCase(), buf.readableBytes(), session.getUsername());
                                    io.netty.util.ReferenceCountUtil.release(buf);
                                    return; // Silently consume so MinecraftDecoder doesn't throw QuietDecoderException
                                }
                            } else if (state == EmbeddedAuthSession.State.CONFIGURATION) {
                                org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").info(
                                        "[EmbeddedAuth][RAW-IN] user={} state=CONFIGURATION protocol={} packetId=0x{} bytes={}",
                                        session.getUsername(), pv != null ? pv.getName() : "unknown",
                                        Integer.toHexString(packetId).toUpperCase(), buf.readableBytes());

                                // Serverbound FinishedUpdatePacket (Clientbound Finish Configuration acknowledgement)
                                // In 1.20.2+: client acknowledges FinishConfiguration with FinishedUpdatePacket (packetId 0x02, or 0x03 in 1.21.2+)
                                boolean isFinishAck = (packetId == 0x02 || (pv != null && pv.noLessThan(ProtocolVersion.MINECRAFT_1_21_2) && packetId == 0x03));
                                if (isFinishAck && buf.readableBytes() <= 5) {
                                    try {
                                        org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").info(
                                                "[EmbeddedAuth][DIRECT-CONFIG] Intercepted FinishedUpdatePacket for user={} (packetId=0x{})",
                                                session.getUsername(), Integer.toHexString(packetId).toUpperCase());
                                        ChannelHandlerContext sessionCtx = ctx.pipeline().context("session-handler");
                                        session.handleFinishedUpdate(sessionCtx != null ? sessionCtx : ctx);
                                    } catch (Exception e) {
                                        org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").error(
                                                "[EmbeddedAuth][DIRECT-CONFIG] Failed to handle FinishedUpdate: {}", e.getMessage(), e);
                                    }
                                    io.netty.util.ReferenceCountUtil.release(buf);
                                    return; // Consumed directly! Do NOT pass to minecraft-decoder
                                }

                                // In CONFIGURATION state, modern clients (1.20.5 - 1.21.x) also send:
                                // ClientSettings (0x00), CookieResponse (0x01), PluginMessage/Brand (0x01/0x02), ResourcePackResponse (0x04/0x05)
                                // If MinecraftDecoder doesn't recognize or errors on unmapped packet IDs in CONFIG state:
                                // We safely allow recognized ones or drop unknown packets so QuietDecoderException doesn't abort login.
                            }
                        }
                    }
                    super.channelRead(ctx, msg);
                }

                private int readVarInt(ByteBuf buf) {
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

                private String readString(ByteBuf buf) {
                    int len = readVarInt(buf);
                    byte[] bytes = new byte[len];
                    buf.readBytes(bytes);
                    return new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
                }
            })
            // Inbound: decode the packet-id + payload into a typed MinecraftPacket
            .addLast("minecraft-decoder", new MinecraftDecoder(ProtocolUtils.Direction.SERVERBOUND))
            // Outbound: encode a typed MinecraftPacket into packet-id + payload bytes
            .addLast("minecraft-encoder", new MinecraftEncoder(ProtocolUtils.Direction.CLIENTBOUND))
            // Session logic: receives MinecraftPacket objects, writes MinecraftPacket objects
            .addLast("session-handler",  new EmbeddedAuthSession(ch, server));
    }
}
