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
}
