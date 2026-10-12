package com.bharatmc.login.embedded;

import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import com.velocitypowered.proxy.protocol.netty.MinecraftDecoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftEncoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftVarintLengthEncoder;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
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
                        if (session != null) {
                            EmbeddedAuthSession.State state = session.getState();
                            ProtocolVersion pv = session.getProtocolVersion();
                            if ((state == EmbeddedAuthSession.State.LOGIN || state == EmbeddedAuthSession.State.CONFIGURATION) && buf.isReadable()) {
                                int readerIndex = buf.readerIndex();
                                int packetId = readVarInt(buf);
                                buf.readerIndex(readerIndex); // Reset reader index
                                
                                org.slf4j.LoggerFactory.getLogger("EmbeddedAuthPreFilter").debug(
                                        "[EmbeddedAuth][RAW-IN] user={} state={} protocol={} packetId=0x{} bytes={}",
                                        session.getUsername(), state, pv != null ? pv.getName() : "unknown",
                                        Integer.toHexString(packetId).toUpperCase(), buf.readableBytes());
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
            })
            // Inbound: decode the packet-id + payload into a typed MinecraftPacket
            .addLast("minecraft-decoder", new MinecraftDecoder(ProtocolUtils.Direction.SERVERBOUND))
            // Outbound: encode a typed MinecraftPacket into packet-id + payload bytes
            .addLast("minecraft-encoder", new MinecraftEncoder(ProtocolUtils.Direction.CLIENTBOUND))
            // Session logic: receives MinecraftPacket objects, writes MinecraftPacket objects
            .addLast("session-handler",  new EmbeddedAuthSession(ch, server));
    }
}
