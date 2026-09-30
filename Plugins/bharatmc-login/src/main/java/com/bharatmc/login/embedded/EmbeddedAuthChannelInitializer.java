package com.bharatmc.login.embedded;

import com.velocitypowered.proxy.protocol.ProtocolUtils;
import com.velocitypowered.proxy.protocol.netty.MinecraftDecoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftEncoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder;
import com.velocitypowered.proxy.protocol.netty.MinecraftVarintLengthEncoder;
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
            // Inbound: decode the packet-id + payload into a typed MinecraftPacket
            .addLast("minecraft-decoder", new MinecraftDecoder(ProtocolUtils.Direction.SERVERBOUND))
            // Outbound: encode a typed MinecraftPacket into packet-id + payload bytes
            .addLast("minecraft-encoder", new MinecraftEncoder(ProtocolUtils.Direction.CLIENTBOUND))
            // Session logic: receives MinecraftPacket objects, writes MinecraftPacket objects
            .addLast("session-handler",  new EmbeddedAuthSession(ch, server));
    }
}
