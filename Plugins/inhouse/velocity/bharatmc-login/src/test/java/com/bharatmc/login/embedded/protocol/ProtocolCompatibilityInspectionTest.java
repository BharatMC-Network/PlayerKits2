package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.EmbeddedAuthPacketCodec;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import com.velocitypowered.proxy.protocol.StateRegistry;
import com.velocitypowered.proxy.protocol.MinecraftPacket;
import io.netty.buffer.ByteBuf;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Arrays;
import java.util.stream.Stream;

public class ProtocolCompatibilityInspectionTest {

    static Stream<ProtocolVersion> supportedVersions() {
        return Arrays.stream(ProtocolVersion.values())
                .filter(v -> v != null && v != ProtocolVersion.UNKNOWN && v != ProtocolVersion.LEGACY);
    }


    @ParameterizedTest(name = "Inspect PLAY packets for {0}")
    @MethodSource("supportedVersions")
    public void testPlayPacketsAgainstVelocityDecoder(ProtocolVersion version) {

        System.out.println("=== Testing ProtocolVersion: " + version.getName() + " (" + version.getProtocol() + ") ===");
        ProtocolAdapter adapter = ProtocolAdapterRegistry.get(version);

        // 1. JoinGame
        testPacket(version, "JoinGame", EmbeddedAuthPacketCodec.createJoinGame(version));

        // 2. PlayerAbilities
        testPacket(version, "PlayerAbilities", EmbeddedAuthPacketCodec.createPlayerAbilities(version));

        // 3. SpawnPosition
        testPacket(version, "SpawnPosition", EmbeddedAuthPacketCodec.createSpawnPosition(version));

        // 4. SynchronizePlayerPosition
        testPacket(version, "PlayerPositionAndLook", EmbeddedAuthPacketCodec.createPlayerPositionAndLook(version, 1));

        // 5. WorldBorder (>= 1.18)
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_18)) {
            int borderId = adapter.getInitializeWorldBorderPacketId();
            if (borderId >= 0) {
                com.bharatmc.login.embedded.PacketWriter bw = new com.bharatmc.login.embedded.PacketWriter(borderId);
                bw.writeDouble(0.0);
                bw.writeDouble(0.0);
                bw.writeDouble(60_000_000.0);
                bw.writeDouble(60_000_000.0);
                bw.writeVarLong(0L);
                bw.writeVarInt(29999984);
                bw.writeVarInt(5);
                bw.writeVarInt(15);
                testPacket(version, "InitializeWorldBorder", bw.build());
            }
        }


        // 7. ChangeGameState (reason=13, >= 1.20.3)
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_20_3)) {
            ByteBuf gsBuf = adapter.createStartWaitingForLevelChunks();
            if (gsBuf != null) {
                testPacket(version, "ChangeGameState(13)", gsBuf);
            }
        }

        // 8. SetCenterChunk (>= 1.18)
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_18)) {
            testPacket(version, "SetCenterChunk", adapter.createSetCenterChunk());
            testPacket(version, "LevelChunk", adapter.createEmptyChunk(0, 0));
        }

        // 9. SystemChat & ActionBar encoding test
        testTypedPacketEncoding(StateRegistry.PLAY, version, "SystemChat",
                EmbeddedAuthPacketCodec.createSystemChatPacket(version, net.kyori.adventure.text.Component.text("Test Message")));
        testTypedPacketEncoding(StateRegistry.PLAY, version, "ActionBar",
                EmbeddedAuthPacketCodec.createActionBarPacket(version, net.kyori.adventure.text.Component.text("Action Bar")));

        // 10. KeepAlive encoding test
        com.velocitypowered.proxy.protocol.packet.KeepAlivePacket ka = new com.velocitypowered.proxy.protocol.packet.KeepAlivePacket();
        ka.setRandomId(12345678L);
        testTypedPacketEncoding(StateRegistry.PLAY, version, "KeepAlive", ka);

        // 11. AvailableCommands (>= 1.13)
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_13)) {
            com.velocitypowered.proxy.protocol.packet.AvailableCommandsPacket cmdPacket = new com.velocitypowered.proxy.protocol.packet.AvailableCommandsPacket();
            com.mojang.brigadier.tree.RootCommandNode<Object> rootNode = new com.mojang.brigadier.tree.RootCommandNode<>();
            rootNode.addChild(com.mojang.brigadier.builder.LiteralArgumentBuilder.literal("login").build());
            try {
                java.lang.reflect.Field f = com.velocitypowered.proxy.protocol.packet.AvailableCommandsPacket.class.getDeclaredField("rootNode");
                f.setAccessible(true);
                f.set(cmdPacket, rootNode);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            testTypedPacketEncoding(StateRegistry.PLAY, version, "AvailableCommands", cmdPacket);
        }

        // 12. ServerLoginSuccess (LOGIN state)
        com.velocitypowered.proxy.protocol.packet.ServerLoginSuccessPacket loginSuccess = new com.velocitypowered.proxy.protocol.packet.ServerLoginSuccessPacket();
        loginSuccess.setUuid(java.util.UUID.randomUUID());
        loginSuccess.setUsername("TestPlayer");
        if (version.noLessThan(ProtocolVersion.MINECRAFT_26_2)) {
            loginSuccess.setSessionId(java.util.UUID.randomUUID());
        }
        testTypedPacketEncoding(StateRegistry.LOGIN, version, "ServerLoginSuccess", loginSuccess);

        // 13. Configuration phase (>= 1.20.2)
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
            // FinishedUpdatePacket (Clientbound)
            testTypedPacketEncoding(StateRegistry.CONFIG, version, "FinishedUpdatePacket",
                    com.velocitypowered.proxy.protocol.packet.config.FinishedUpdatePacket.INSTANCE);

            // TagsUpdate
            String tagsFile = adapter.getTagsResource();
            if (tagsFile != null) {
                try {
                    ByteBuf tagsBuf = EmbeddedAuthPacketCodec.createTagsUpdate(version, tagsFile);
                    int tagsPacketId = ProtocolUtils.readVarInt(tagsBuf);
                    org.junit.jupiter.api.Assertions.assertEquals(
                            EmbeddedAuthPacketCodec.getTagsUpdatePacketId(version), tagsPacketId);
                    tagsBuf.release();
                } catch (Exception e) {
                    throw new RuntimeException("Failed to create TagsUpdate for " + version.getName(), e);
                }
            }

            // RegistrySync
            String codecFile = adapter.getCodecResource();
            if (codecFile != null) {
                try {
                    var packets = EmbeddedAuthPacketCodec.createRegistrySyncPackets(version, codecFile);
                    org.junit.jupiter.api.Assertions.assertFalse(packets.isEmpty(), "Registry packets should not be empty for " + version.getName());
                    for (ByteBuf p : packets) {
                        p.release();
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Failed to create RegistrySync for " + version.getName(), e);
                }
            }
        }

        // 14. Book and Hotbar Packets (>= 1.13)
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_13)) {
            ByteBuf heldSlot = adapter.createHeldItemSlot();
            if (heldSlot != null) {
                testPacket(version, "HeldItemSlot", heldSlot);
            }
            ByteBuf setSlot = adapter.createSetSlotWrittenBook(
                    java.util.Collections.singletonList("{\"text\":\"Hello\"}"), "Title", "Author");
            if (setSlot != null) {
                testPacket(version, "SetSlotWrittenBook", setSlot);
            }
            ByteBuf openBook = adapter.createOpenBook();
            if (openBook != null) {
                testPacket(version, "OpenBook", openBook);
            }
        }

        // 15. Presentation Map and Item Frame packets (>= 1.13)
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_13)) {
            byte[] dummyMapData = new byte[128 * 128];
            ByteBuf mapPacket = PresentationPacketBuilder.createMapDataPacket(version, adapter.getMapDataPacketId(), 1000, dummyMapData);
            testPacket(version, "MapData", mapPacket);

            ByteBuf spawnFrame = PresentationPacketBuilder.createItemFrameSpawnPacket(version, adapter.getSpawnEntityPacketId(), 5000, adapter.getItemFrameEntityTypeId(), 0.0, 64.0, 0.0, 2);
            testPacket(version, "SpawnEntity(ItemFrame)", spawnFrame);

            ByteBuf frameMeta = PresentationPacketBuilder.createItemFrameMetadataPacket(version, adapter.getEntityMetadataPacketId(), 5000, 1000, 2);
            testPacket(version, "EntityMetadata(ItemFrame)", frameMeta);
        }

        // 16. ServerData packet (>= 1.19)
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            ByteBuf serverData = adapter.createServerData(false);
            if (serverData != null) {
                testPacket(version, "ServerData", serverData);
            }
        }
    }

    private void testTypedPacketEncoding(StateRegistry state, ProtocolVersion version, String name, MinecraftPacket packet) {
        var registry = state.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, version);
        int packetId = registry.getPacketId(packet);
        if (packetId < 0) {
            throw new IllegalStateException("Packet " + name + " (" + packet.getClass().getSimpleName() + ") is NOT registered in " + state + " for " + version.getName());
        }
        ByteBuf out = io.netty.buffer.Unpooled.buffer();
        try {
            ProtocolUtils.writeVarInt(out, packetId);
            packet.encode(out, ProtocolUtils.Direction.CLIENTBOUND, version);
            System.out.println("  [Typed Encoded OK] " + name + " (packetId=0x" + Integer.toHexString(packetId).toUpperCase() + ", bytes=" + out.readableBytes() + ") for " + version.getName());
        } catch (Exception e) {
            throw new RuntimeException("Failed to encode typed packet " + name + " for " + version.getName(), e);
        } finally {
            out.release();
        }
    }

    private void testPacket(ProtocolVersion version, String name, ByteBuf buf) {
        if (buf == null) return;
        try {
            int packetId = ProtocolUtils.readVarInt(buf);
            var registry = StateRegistry.PLAY.getProtocolRegistry(
                    ProtocolUtils.Direction.CLIENTBOUND, version);
            MinecraftPacket packet = registry.createPacket(packetId);
            if (packet != null) {
                System.out.println("  [Velocity Decodes] " + name + " (packetId=0x" + Integer.toHexString(packetId).toUpperCase() + ") -> class: " + packet.getClass().getSimpleName());
                try {
                    packet.decode(buf, ProtocolUtils.Direction.CLIENTBOUND, version);
                    if (buf.readableBytes() > 0) {
                        System.err.println("  WARNING: " + name + " left " + buf.readableBytes() + " unread bytes in " + version.getName());
                    }
                } catch (Exception e) {
                    System.err.println("  ERROR decoding " + name + " in " + version.getName() + ": " + e.getMessage());
                    throw new RuntimeException("Decoder failure for " + name + " in " + version.getName(), e);
                }
            } else {
                System.out.println("  [Velocity Bypasses / Pass-through] " + name + " (packetId=0x" + Integer.toHexString(packetId).toUpperCase() + ")");
            }
        } finally {
            buf.release();
        }
    }

    @Test
    public void testModern1212PacketIdIntegrity() {
        ProtocolVersion[] below1215 = {
                ProtocolVersion.MINECRAFT_1_21_2,
                ProtocolVersion.MINECRAFT_1_21_4
        };

        for (ProtocolVersion v : below1215) {
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(v);
            org.junit.jupiter.api.Assertions.assertEquals(0x63, adapter.getHeldItemSlotPacketId(), "HeldItemSlot for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x15, adapter.getSetSlotPacketId(), "SetSlot for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x34, adapter.getOpenBookPacketId(), "OpenBook for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x35, adapter.getOpenScreenPacketId(), "OpenScreen for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x3A, adapter.getPlayerAbilitiesPacketId(), "Abilities for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x5B, adapter.getSpawnPositionPacketId(), "SpawnPosition for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x58, adapter.getCenterChunkPacketId(), "CenterChunk for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x28, adapter.getLevelChunkPacketId(), "LevelChunk for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x42, adapter.getPlayerPositionAndLookPacketId(), "PositionAndLook for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x23, adapter.getChangeGameStatePacketId(), "ChangeGameState for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x2D, adapter.getMapDataPacketId(), "MapData for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x5D, adapter.getEntityMetadataPacketId(), "EntityMetadata for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x26, adapter.getInitializeWorldBorderPacketId(), "WorldBorder for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x6B, adapter.getUpdateTimePacketId(), "UpdateTime for " + v.getName());

            if (v.equals(ProtocolVersion.MINECRAFT_1_21_4)) {
                org.junit.jupiter.api.Assertions.assertEquals(0x28, adapter.getPlayerCommandPacketId(), "PlayerCommand for 1.21.4");
                org.junit.jupiter.api.Assertions.assertEquals(0x29, adapter.getPlayerInputPacketId(), "PlayerInput for 1.21.4");
                org.junit.jupiter.api.Assertions.assertEquals(0x27, adapter.getPlayerDiggingPacketId(), "PlayerDigging for 1.21.4");
                org.junit.jupiter.api.Assertions.assertEquals(0x3D, adapter.getUseItemPacketId(), "UseItem for 1.21.4");
            } else {
                org.junit.jupiter.api.Assertions.assertEquals(0x27, adapter.getPlayerCommandPacketId(), "PlayerCommand for " + v.getName());
                org.junit.jupiter.api.Assertions.assertEquals(0x28, adapter.getPlayerInputPacketId(), "PlayerInput for " + v.getName());
                org.junit.jupiter.api.Assertions.assertEquals(0x26, adapter.getPlayerDiggingPacketId(), "PlayerDigging for " + v.getName());
                org.junit.jupiter.api.Assertions.assertEquals(0x3B, adapter.getUseItemPacketId(), "UseItem for " + v.getName());
            }
        }

        ProtocolVersion[] atOrAbove1215 = {
                ProtocolVersion.MINECRAFT_1_21_5,
                ProtocolVersion.MINECRAFT_1_21_6,
                ProtocolVersion.MINECRAFT_1_21_7
        };

        for (ProtocolVersion v : atOrAbove1215) {
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(v);
            org.junit.jupiter.api.Assertions.assertEquals(0x62, adapter.getHeldItemSlotPacketId(), "HeldItemSlot for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x14, adapter.getSetSlotPacketId(), "SetSlot for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x33, adapter.getOpenBookPacketId(), "OpenBook for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x34, adapter.getOpenScreenPacketId(), "OpenScreen for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x39, adapter.getPlayerAbilitiesPacketId(), "Abilities for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x5A, adapter.getSpawnPositionPacketId(), "SpawnPosition for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x57, adapter.getCenterChunkPacketId(), "CenterChunk for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x27, adapter.getLevelChunkPacketId(), "LevelChunk for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x41, adapter.getPlayerPositionAndLookPacketId(), "PositionAndLook for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x22, adapter.getChangeGameStatePacketId(), "ChangeGameState for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x2C, adapter.getMapDataPacketId(), "MapData for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x5C, adapter.getEntityMetadataPacketId(), "EntityMetadata for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x25, adapter.getInitializeWorldBorderPacketId(), "WorldBorder for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x6A, adapter.getUpdateTimePacketId(), "UpdateTime for " + v.getName());
        }

        ProtocolVersion[] modern12111Versions = {
                ProtocolVersion.MINECRAFT_1_21_9,
                ProtocolVersion.MINECRAFT_1_21_11
        };

        for (ProtocolVersion v : modern12111Versions) {
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(v);
            org.junit.jupiter.api.Assertions.assertEquals(0x69, adapter.getHeldItemSlotPacketId(), "HeldItemSlot for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x14, adapter.getSetSlotPacketId(), "SetSlot for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x38, adapter.getOpenBookPacketId(), "OpenBook for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x39, adapter.getOpenScreenPacketId(), "OpenScreen for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x3E, adapter.getPlayerAbilitiesPacketId(), "Abilities for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x61, adapter.getSpawnPositionPacketId(), "SpawnPosition for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x5E, adapter.getCenterChunkPacketId(), "CenterChunk for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x2C, adapter.getLevelChunkPacketId(), "LevelChunk for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x46, adapter.getPlayerPositionAndLookPacketId(), "PositionAndLook for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x26, adapter.getChangeGameStatePacketId(), "ChangeGameState for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x31, adapter.getMapDataPacketId(), "MapData for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x63, adapter.getEntityMetadataPacketId(), "EntityMetadata for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x2A, adapter.getInitializeWorldBorderPacketId(), "WorldBorder for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x71, adapter.getUpdateTimePacketId(), "UpdateTime for " + v.getName());
        }

        ProtocolVersion[] modern26xVersions = {
                ProtocolVersion.MINECRAFT_26_1,
                ProtocolVersion.MINECRAFT_26_2
        };

        for (ProtocolVersion v : modern26xVersions) {
            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(v);
            org.junit.jupiter.api.Assertions.assertEquals(0x69, adapter.getHeldItemSlotPacketId(), "HeldItemSlot for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x14, adapter.getSetSlotPacketId(), "SetSlot for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x3A, adapter.getOpenBookPacketId(), "OpenBook for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x3B, adapter.getOpenScreenPacketId(), "OpenScreen for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x40, adapter.getPlayerAbilitiesPacketId(), "Abilities for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x61, adapter.getSpawnPositionPacketId(), "SpawnPosition for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x5E, adapter.getCenterChunkPacketId(), "CenterChunk for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x2D, adapter.getLevelChunkPacketId(), "LevelChunk for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x48, adapter.getPlayerPositionAndLookPacketId(), "PositionAndLook for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x26, adapter.getChangeGameStatePacketId(), "ChangeGameState for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x33, adapter.getMapDataPacketId(), "MapData for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x63, adapter.getEntityMetadataPacketId(), "EntityMetadata for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x2B, adapter.getInitializeWorldBorderPacketId(), "WorldBorder for " + v.getName());
            org.junit.jupiter.api.Assertions.assertEquals(0x71, adapter.getUpdateTimePacketId(), "UpdateTime for " + v.getName());
        }
    }

    @Test
    public void inspect113PacketMappings() {
        for (ProtocolVersion v : new ProtocolVersion[]{ProtocolVersion.MINECRAFT_1_13, ProtocolVersion.MINECRAFT_1_13_1, ProtocolVersion.MINECRAFT_1_13_2}) {
            System.out.println("=== 1.13 INSPECT " + v.getName() + " ===");
            var serverbound = StateRegistry.PLAY.getProtocolRegistry(ProtocolUtils.Direction.SERVERBOUND, v);
            var clientbound = StateRegistry.PLAY.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, v);

            ProtocolAdapter adapter = ProtocolAdapterRegistry.get(v);
            System.out.println("  PlayerCommand packet ID: 0x" + Integer.toHexString(adapter.getPlayerCommandPacketId()));
            System.out.println("  PlayerDigging packet ID: 0x" + Integer.toHexString(adapter.getPlayerDiggingPacketId()));
            System.out.println("  UseEntity packet ID: 0x" + Integer.toHexString(adapter.getUseEntityPacketId()));
            System.out.println("  SpawnEntity packet ID: 0x" + Integer.toHexString(adapter.getSpawnEntityPacketId()));
            System.out.println("  EntityMetadata packet ID: 0x" + Integer.toHexString(adapter.getEntityMetadataPacketId()));
            System.out.println("  MapData packet ID: 0x" + Integer.toHexString(adapter.getMapDataPacketId()));
            System.out.println("  LevelChunk packet ID: 0x" + Integer.toHexString(adapter.getLevelChunkPacketId()));
            System.out.println("  SetSlot packet ID: 0x" + Integer.toHexString(adapter.getSetSlotPacketId()));
            System.out.println("  OpenBook packet ID: 0x" + Integer.toHexString(adapter.getOpenBookPacketId()));
            System.out.println("  HeldItemSlot packet ID: 0x" + Integer.toHexString(adapter.getHeldItemSlotPacketId()));

            for (int id : new int[]{2, 4, 5, 10, 14, 29}) {
                MinecraftPacket p = serverbound.createPacket(id);
                System.out.println("  Serverbound ID " + id + " (0x" + Integer.toHexString(id) + ") -> " + (p != null ? p.getClass().getName() : "null"));
            }
        }
    }
}
