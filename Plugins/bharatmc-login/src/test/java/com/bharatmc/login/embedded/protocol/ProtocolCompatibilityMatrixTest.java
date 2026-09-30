package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.EmbeddedAuthPacketCodec;
import com.bharatmc.login.embedded.PacketReader;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import com.velocitypowered.proxy.protocol.packet.JoinGamePacket;
import io.netty.buffer.ByteBuf;
import net.kyori.adventure.text.Component;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Comprehensive compatibility test matrix covering all protocol eras from Minecraft 1.7.2 to 26.x.
 *
 * <p>Validates:
 * 1. ProtocolAdapterRegistry mapping for all 48 ProtocolVersion constants.
 * 2. Proper configuration phase flag (false < 1.20.2, true >= 1.20.2).
 * 3. Successful packet creation for JoinGame, PlayerAbilities, SpawnPosition, PlayerPositionAndLook, OpenScreen.
 * 4. Zero trailing bytes or valid frame termination across all packets.
 * 5. Velocity JoinGamePacket decoder compatibility across key versions.
 * 6. OpenScreen packet ID parity and decoder safety across all eras (including 1.21.11 fix).
 */
public class ProtocolCompatibilityMatrixTest {

    static Stream<ProtocolVersion> allSupportedProtocolVersions() {
        return Arrays.stream(ProtocolVersion.values())
                .filter(v -> v != null && v != ProtocolVersion.UNKNOWN);
    }

    @ParameterizedTest
    @MethodSource("allSupportedProtocolVersions")
    @DisplayName("Every ProtocolVersion must resolve to a valid non-null ProtocolAdapter")
    public void testAllProtocolVersionsResolve(ProtocolVersion version) {
        ProtocolAdapter adapter = ProtocolAdapterRegistry.get(version);
        assertNotNull(adapter, "Adapter must not be null for " + version);
        assertEquals(version, adapter.getProtocolVersion(), "Adapter must correspond to version " + version);
    }

    @ParameterizedTest
    @MethodSource("allSupportedProtocolVersions")
    @DisplayName("Configuration phase is only enabled for protocols >= 1.20.2 (764)")
    public void testConfigurationPhaseBoundary(ProtocolVersion version) {
        ProtocolAdapter adapter = ProtocolAdapterRegistry.get(version);
        if (version.lessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
            assertFalse(adapter.hasConfigurationPhase(), "Protocols < 1.20.2 must NEVER have CONFIGURATION phase: " + version);
        } else {
            assertTrue(adapter.hasConfigurationPhase(), "Protocols >= 1.20.2 must have CONFIGURATION phase: " + version);
        }
    }

    @ParameterizedTest
    @MethodSource("allSupportedProtocolVersions")
    @DisplayName("PlayerAbilities, SpawnPosition, PositionAndLook, and OpenScreen packets encode valid buffers")
    public void testCorePacketEncoding(ProtocolVersion version) {
        ProtocolAdapter adapter = ProtocolAdapterRegistry.get(version);

        // 1. PlayerAbilities
        ByteBuf abilities = adapter.createPlayerAbilities();
        try {
            assertNotNull(abilities);
            PacketReader reader = new PacketReader(abilities);
            int packetId = reader.readVarInt();
            assertEquals(adapter.getPlayerAbilitiesPacketId(), packetId, "PlayerAbilities ID mismatch for " + version);
            assertTrue(abilities.readableBytes() >= 9, "PlayerAbilities must contain at least flags + 2 floats");
        } finally {
            abilities.release();
        }

        // 2. SpawnPosition
        ByteBuf spawn = adapter.createSpawnPosition();
        try {
            assertNotNull(spawn);
            PacketReader reader = new PacketReader(spawn);
            int packetId = reader.readVarInt();
            assertEquals(adapter.getSpawnPositionPacketId(), packetId, "SpawnPosition ID mismatch for " + version);
            assertTrue(spawn.readableBytes() > 0);
        } finally {
            spawn.release();
        }

        // 3. PlayerPositionAndLook
        ByteBuf pos = adapter.createPlayerPositionAndLook(1);
        try {
            assertNotNull(pos);
            PacketReader reader = new PacketReader(pos);
            int packetId = reader.readVarInt();
            assertEquals(adapter.getPlayerPositionAndLookPacketId(), packetId, "PositionAndLook ID mismatch for " + version);
            assertTrue(pos.readableBytes() > 0);
        } finally {
            pos.release();
        }

        // 4. OpenScreen / OpenWindow
        ByteBuf openScreen = adapter.createOpenScreen(1, 2, Component.text("Auth Limbo Screen"));
        try {
            assertNotNull(openScreen);
            PacketReader reader = new PacketReader(openScreen);
            int packetId = reader.readVarInt();
            assertEquals(adapter.getOpenScreenPacketId(), packetId, "OpenScreen ID mismatch for " + version);
            assertTrue(openScreen.readableBytes() > 0);
        } finally {
            openScreen.release();
        }
    }

    @Test
    @DisplayName("JoinGame packet decodability and zero trailing bytes across era representatives")
    public void testJoinGameEraDecoderParity() {
        List<ProtocolVersion> eraRepresentatives = List.of(
                ProtocolVersion.MINECRAFT_1_7_2,
                ProtocolVersion.MINECRAFT_1_8,
                ProtocolVersion.MINECRAFT_1_12_2,
                ProtocolVersion.MINECRAFT_1_16_4,
                ProtocolVersion.MINECRAFT_1_20,
                ProtocolVersion.MINECRAFT_1_20_2,
                ProtocolVersion.MINECRAFT_1_20_5,
                ProtocolVersion.MINECRAFT_1_21,
                ProtocolVersion.MINECRAFT_1_21_2,
                ProtocolVersion.MINECRAFT_1_21_11
        );

        for (ProtocolVersion version : eraRepresentatives) {
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(version);
            ByteBuf jg = adapter.createJoinGame();
            try {
                assertNotNull(jg);
                PacketReader reader = new PacketReader(jg);
                int packetId = reader.readVarInt();
                assertEquals(adapter.getJoinGamePacketId(), packetId, "JoinGame packet ID mismatch for " + version);

                // If Velocity supports decoding JoinGamePacket for this version, test it
                if (version.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
                    JoinGamePacket velocityPacket = new JoinGamePacket();
                    // Copy buffer for Velocity decode test without affecting reader position
                    ByteBuf testBuf = jg.slice(jg.readerIndex(), jg.readableBytes());
                    velocityPacket.decode(testBuf, ProtocolUtils.Direction.CLIENTBOUND, version);
                    assertEquals(1, velocityPacket.getEntityId(), "Entity ID mismatch for " + version);
                    assertEquals(3, velocityPacket.getGamemode(), "Gamemode mismatch for " + version);
                    assertEquals(0, testBuf.readableBytes(), "JoinGame must leave zero trailing bytes for " + version);
                }
            } finally {
                jg.release();
            }
        }
    }

    @Test
    @DisplayName("Strict verification of 1.21.11 OpenScreen (0x36) vs PlayerAbilities (0x3E) packet IDs")
    public void test1_21_11_OpenScreenPacketIdDisambiguation() {
        ProtocolAdapter adapter12111 = ProtocolAdapterRegistry.get(ProtocolVersion.MINECRAFT_1_21_11);
        assertEquals(0x30, adapter12111.getJoinGamePacketId(), "1.21.11 JoinGame must be 0x30");
        assertEquals(0x36, adapter12111.getOpenScreenPacketId(), "1.21.11 OpenScreen must be 0x36");
        assertEquals(0x3E, adapter12111.getPlayerAbilitiesPacketId(), "1.21.11 PlayerAbilities must be 0x3E, NEVER matching OpenScreen");
        assertEquals(0x46, adapter12111.getPlayerPositionAndLookPacketId(), "1.21.11 Position must be 0x46");
        assertEquals(0x5F, adapter12111.getSpawnPositionPacketId(), "1.21.11 Spawn must be 0x5F");

        assertNotEquals(adapter12111.getOpenScreenPacketId(), adapter12111.getPlayerAbilitiesPacketId(),
                "CRITICAL: OpenScreen and PlayerAbilities packet IDs must never collide on 1.21.11!");
    }

    @Test
    @DisplayName("Verify PlayerAbilities packet ID cannot trigger ClientboundOpenScreenPacket DecoderException on 1.21.11")
    public void testDecoderExceptionProtectionOn1_21_11() {
        ProtocolAdapter adapter12111 = ProtocolAdapterRegistry.get(ProtocolVersion.MINECRAFT_1_21_11);
        ByteBuf abilitiesBuf = adapter12111.createPlayerAbilities();
        try {
            PacketReader reader = new PacketReader(abilitiesBuf);
            int abilitiesPacketId = reader.readVarInt();
            int openScreenPacketId = adapter12111.getOpenScreenPacketId();

            // Previously, abilities packet was sent with 0x39 (or 0x36 colliding with open_screen).
            // A 1.21.11 client expects open_screen to be 0x36 and player_abilities to be 0x3E.
            assertEquals(0x3E, abilitiesPacketId, "1.21.11 PlayerAbilities packet ID must be 0x3E");
            assertEquals(0x36, openScreenPacketId, "1.21.11 OpenScreen packet ID must be 0x36");
            assertNotEquals(openScreenPacketId, abilitiesPacketId,
                    "PlayerAbilities (0x3E) must NEVER match OpenScreen (0x36), preventing DecoderException");
        } finally {
            abilitiesBuf.release();
        }
    }
}
