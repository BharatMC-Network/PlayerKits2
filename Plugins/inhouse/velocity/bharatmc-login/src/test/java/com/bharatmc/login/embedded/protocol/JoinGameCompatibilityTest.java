package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.EmbeddedAuthPacketCodec;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import com.velocitypowered.proxy.protocol.packet.JoinGamePacket;
import io.netty.buffer.ByteBuf;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class JoinGameCompatibilityTest {

    static Stream<ProtocolVersion> supportedVersions() {
        return Arrays.stream(ProtocolVersion.values())
                .filter(v -> v != null && v != ProtocolVersion.UNKNOWN);
    }

    @ParameterizedTest(name = "JoinGame decode for {0}")
    @MethodSource("supportedVersions")
    public void testJoinGameDecodeAcrossAllVersions(ProtocolVersion version) {
        ByteBuf buf = EmbeddedAuthPacketCodec.createJoinGame(version);
        assertNotNull(buf, "JoinGame buffer must not be null for " + version);

        int packetId = ProtocolUtils.readVarInt(buf);
        ProtocolAdapter adapter = ProtocolAdapterRegistry.get(version);
        assertEquals(adapter.getJoinGamePacketId(), packetId,
                "Packet ID mismatch for " + version);

        JoinGamePacket packet = new JoinGamePacket();
        assertDoesNotThrow(() -> {
            packet.decode(buf, ProtocolUtils.Direction.CLIENTBOUND, version);
        }, "JoinGamePacket decoding failed for " + version.getName() + " (protocol=" + version.getProtocol() + ")");

        assertEquals(0, buf.readableBytes(),
                "Buffer should have 0 unread bytes after decoding JoinGame for " + version.getName());
        assertEquals(1, packet.getEntityId(), "Entity ID mismatch for " + version.getName());
    }
}
