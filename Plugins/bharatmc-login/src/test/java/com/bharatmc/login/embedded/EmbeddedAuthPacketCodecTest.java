package com.bharatmc.login.embedded;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class EmbeddedAuthPacketCodecTest {

    @Test
    @DisplayName("VarInt write and read parity")
    public void testVarIntCodec() {
        int[] testValues = {0, 1, 127, 128, 255, 256, 2097151, 2097152, Integer.MAX_VALUE, -1, -128};

        for (int expected : testValues) {
            PacketWriter writer = new PacketWriter(Unpooled.buffer());
            writer.writeVarInt(expected);
            ByteBuf buf = writer.build();

            PacketReader reader = new PacketReader(buf);
            int actual = reader.readVarInt();
            assertEquals(expected, actual, "VarInt mismatch for value: " + expected);
            assertEquals(0, buf.readableBytes(), "Buffer should be fully read");
            buf.release();
        }
    }

    @Test
    @DisplayName("Inspect Velocity StateRegistry for OpenScreen and Protocol Versions")
    public void testInspectVelocityPackets() {
        var reg = com.velocitypowered.proxy.protocol.StateRegistry.PLAY.getProtocolRegistry(
                com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.CLIENTBOUND,
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21);
        assertNotNull(reg, "Velocity PLAY clientbound registry must exist for 1.21");
    }

    @Test
    @DisplayName("UUID write and read parity")
    public void testUuidCodec() {
        UUID expected = UUID.randomUUID();
        PacketWriter writer = new PacketWriter(Unpooled.buffer());
        writer.writeUuid(expected);
        ByteBuf buf = writer.build();

        PacketReader reader = new PacketReader(buf);
        UUID actual = reader.readUuid();
        assertEquals(expected, actual);
        buf.release();
    }

    /**
     * Verifies that the KnownPacks codec produces a correctly-structured raw ByteBuf
     * with the right packet ID and a single "minecraft:core" pack entry.
     *
     * <p>LoginSuccess is no longer tested here as a raw packet — it is now encoded by
     * Velocity's own {@code ServerLoginSuccessPacket.encode()} which handles the
     * version-specific {@code strictErrorHandling} boolean automatically.</p>
     */
    @Test
    @DisplayName("KnownPacks packet has correct structure (packetId=0x0E, 1 entry)")
    public void testKnownPacksPacket() {
        ByteBuf packet = EmbeddedAuthPacketCodec.createKnownPacks("1.21.1");

        PacketReader reader = new PacketReader(packet);
        int packetId = reader.readVarInt();
        assertEquals(0x0E, packetId, "KnownPacks packet ID must be 0x0E");

        int packCount = reader.readVarInt();
        assertEquals(1, packCount, "Should advertise exactly 1 known pack");

        String namespace = reader.readString();
        assertEquals("minecraft", namespace);

        String id = reader.readString();
        assertEquals("core", id);

        String version = reader.readString();
        assertEquals("1.21.1", version);

        assertEquals(0, packet.readableBytes(), "No trailing bytes remaining");
        packet.release();
    }

    @Test
    @DisplayName("Dynamic packet ID resolution across protocols 764 (1.20.2), 767 (1.21.1), 768 (1.21.2), 774 (1.21.11)")
    public void testDynamicPacketIdResolution() {
        // 1.20.2 (Protocol 764)
        com.velocitypowered.api.network.ProtocolVersion v1_20_2 = com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_20_2;
        assertEquals(0x05, EmbeddedAuthPacketCodec.getRegistrySyncPacketId(v1_20_2), "RegistrySync packet ID for 1.20.2 must be 0x05");
        assertEquals(0x08, EmbeddedAuthPacketCodec.getTagsUpdatePacketId(v1_20_2), "TagsUpdate packet ID for 1.20.2 must be 0x08");
        assertEquals(0x29, EmbeddedAuthPacketCodec.getJoinGamePacketId(v1_20_2), "JoinGame packet ID for 1.20.2 must be 0x29");
        assertEquals(0x2E, EmbeddedAuthPacketCodec.getOpenScreenPacketId(v1_20_2), "OpenScreen packet ID for 1.20.2 must be 0x2E");
        assertEquals(0x36, EmbeddedAuthPacketCodec.getPlayerAbilitiesPacketId(v1_20_2), "PlayerAbilities packet ID for 1.20.2 must be 0x36");
        assertEquals(0x54, EmbeddedAuthPacketCodec.getSpawnPositionPacketId(v1_20_2), "SpawnPosition packet ID for 1.20.2 must be 0x54");
        assertEquals(0x3E, EmbeddedAuthPacketCodec.getPlayerPositionAndLookPacketId(v1_20_2), "PlayerPositionAndLook packet ID for 1.20.2 must be 0x3E");

        // 1.21.1 (Protocol 767)
        com.velocitypowered.api.network.ProtocolVersion v1_21 = com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21;
        assertEquals(0x0E, EmbeddedAuthPacketCodec.getKnownPacksPacketId(v1_21), "KnownPacks packet ID for 1.21 must be 0x0E");
        assertEquals(0x07, EmbeddedAuthPacketCodec.getRegistrySyncPacketId(v1_21), "RegistrySync packet ID for 1.21 must be 0x07");
        assertEquals(0x0D, EmbeddedAuthPacketCodec.getTagsUpdatePacketId(v1_21), "TagsUpdate packet ID for 1.21 must be 0x0D");
        assertEquals(0x2B, EmbeddedAuthPacketCodec.getJoinGamePacketId(v1_21), "JoinGame packet ID for 1.21 must be 0x2B");
        assertEquals(0x31, EmbeddedAuthPacketCodec.getOpenScreenPacketId(v1_21), "OpenScreen packet ID for 1.21 must be 0x31");
        assertEquals(0x38, EmbeddedAuthPacketCodec.getPlayerAbilitiesPacketId(v1_21), "PlayerAbilities packet ID for 1.21 must be 0x38");
        assertEquals(0x56, EmbeddedAuthPacketCodec.getSpawnPositionPacketId(v1_21), "SpawnPosition packet ID for 1.21 must be 0x56");
        assertEquals(0x40, EmbeddedAuthPacketCodec.getPlayerPositionAndLookPacketId(v1_21), "PlayerPositionAndLook packet ID for 1.21 must be 0x40");

        // 1.21.2 (Protocol 768)
        com.velocitypowered.api.network.ProtocolVersion v1_21_2 = com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21_2;
        assertEquals(0x0E, EmbeddedAuthPacketCodec.getKnownPacksPacketId(v1_21_2), "KnownPacks packet ID for 1.21.2 must be 0x0E");
        assertEquals(0x07, EmbeddedAuthPacketCodec.getRegistrySyncPacketId(v1_21_2), "RegistrySync packet ID for 1.21.2 must be 0x07");
        assertEquals(0x0D, EmbeddedAuthPacketCodec.getTagsUpdatePacketId(v1_21_2), "TagsUpdate packet ID for 1.21.2 must be 0x0D");
        assertEquals(0x2C, EmbeddedAuthPacketCodec.getJoinGamePacketId(v1_21_2), "JoinGame packet ID for 1.21.2 must be 0x2C");
        assertEquals(0x32, EmbeddedAuthPacketCodec.getOpenScreenPacketId(v1_21_2), "OpenScreen packet ID for 1.21.2 must be 0x32");
        assertEquals(0x3A, EmbeddedAuthPacketCodec.getPlayerAbilitiesPacketId(v1_21_2), "PlayerAbilities packet ID for 1.21.2 must be 0x3A");
        assertEquals(0x5B, EmbeddedAuthPacketCodec.getSpawnPositionPacketId(v1_21_2), "SpawnPosition packet ID for 1.21.2 must be 0x5B");
        assertEquals(0x42, EmbeddedAuthPacketCodec.getPlayerPositionAndLookPacketId(v1_21_2), "PlayerPositionAndLook packet ID for 1.21.2 must be 0x42");

        // 1.21.11 (Protocol 774)
        com.velocitypowered.api.network.ProtocolVersion v1_21_11 = com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21_11;
        assertEquals(0x0E, EmbeddedAuthPacketCodec.getKnownPacksPacketId(v1_21_11), "KnownPacks packet ID for 1.21.11 must be 0x0E");
        assertEquals(0x07, EmbeddedAuthPacketCodec.getRegistrySyncPacketId(v1_21_11), "RegistrySync packet ID for 1.21.11 must be 0x07");
        assertEquals(0x0D, EmbeddedAuthPacketCodec.getTagsUpdatePacketId(v1_21_11), "TagsUpdate packet ID for 1.21.11 must be 0x0D");
        assertEquals(0x30, EmbeddedAuthPacketCodec.getJoinGamePacketId(v1_21_11), "JoinGame packet ID for 1.21.11 must be 0x30");
        assertEquals(0x36, EmbeddedAuthPacketCodec.getOpenScreenPacketId(v1_21_11), "OpenScreen packet ID for 1.21.11 must be 0x36");
        assertEquals(0x3E, EmbeddedAuthPacketCodec.getPlayerAbilitiesPacketId(v1_21_11), "PlayerAbilities packet ID for 1.21.11 must be 0x3E");
        assertEquals(0x5F, EmbeddedAuthPacketCodec.getSpawnPositionPacketId(v1_21_11), "SpawnPosition packet ID for 1.21.11 must be 0x5F");
        assertEquals(0x46, EmbeddedAuthPacketCodec.getPlayerPositionAndLookPacketId(v1_21_11), "PlayerPositionAndLook packet ID for 1.21.11 must be 0x46");
    }

    @Test
    @DisplayName("JoinGame packet byte layout generates correct packet ID per version")
    public void testJoinGameVersionedPacketId() {
        ByteBuf buf764 = EmbeddedAuthPacketCodec.createJoinGame(com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_20_2);
        PacketReader reader764 = new PacketReader(buf764);
        assertEquals(0x29, reader764.readVarInt(), "JoinGame ID for 1.20.2 must match Velocity StateRegistry");
        buf764.release();

        ByteBuf buf767 = EmbeddedAuthPacketCodec.createJoinGame(com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21);
        PacketReader reader767 = new PacketReader(buf767);
        assertEquals(0x2B, reader767.readVarInt(), "JoinGame ID for 1.21 must match Velocity StateRegistry");
        buf767.release();

        ByteBuf buf768 = EmbeddedAuthPacketCodec.createJoinGame(com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21_2);
        PacketReader reader768 = new PacketReader(buf768);
        assertEquals(0x2C, reader768.readVarInt(), "JoinGame ID for 1.21.2 must match Velocity StateRegistry");
        buf768.release();
    }

    @Test
    @DisplayName("JoinGame packet is fully decodable by Velocity JoinGamePacket across 1.20.2, 1.20.5, 1.21, 1.21.2")
    public void testJoinGameVelocityDecoderCompatibility() {
        com.velocitypowered.api.network.ProtocolVersion[] versions = {
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_20_2,
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_20_5,
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21,
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21_2,
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21_11
        };

        for (com.velocitypowered.api.network.ProtocolVersion version : versions) {
            ByteBuf buf = EmbeddedAuthPacketCodec.createJoinGame(version);
            try {
                // Skip the packet ID VarInt that Velocity's MinecraftDecoder strips
                com.velocitypowered.proxy.protocol.ProtocolUtils.readVarInt(buf);

                com.velocitypowered.proxy.protocol.packet.JoinGamePacket packet =
                        new com.velocitypowered.proxy.protocol.packet.JoinGamePacket();
                packet.decode(buf, com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.CLIENTBOUND, version);

                assertEquals(1, packet.getEntityId(), "Entity ID should be 1 for version " + version);
                assertEquals(3, packet.getGamemode(), "Gamemode should be spectator (3) for version " + version);
                assertEquals(0, buf.readableBytes(), "JoinGame packet buffer must have 0 trailing bytes for version " + version);
            } finally {
                buf.release();
            }
        }
    }

    @Test
    @DisplayName("SystemChatPacket can be constructed and verified against Velocity StateRegistry")
    public void testSystemChatPacket() {
        com.velocitypowered.api.network.ProtocolVersion v1_21 = com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21;
        net.kyori.adventure.text.Component message = net.kyori.adventure.text.Component.text("Test Auth Message");
        com.velocitypowered.proxy.protocol.packet.chat.SystemChatPacket packet =
                EmbeddedAuthPacketCodec.createSystemChatPacket(v1_21, message);
        assertNotNull(packet);
        assertEquals(com.velocitypowered.proxy.protocol.packet.chat.ChatType.SYSTEM, packet.getType());

        int id = com.velocitypowered.proxy.protocol.StateRegistry.PLAY.getProtocolRegistry(
                com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.CLIENTBOUND, v1_21).getPacketId(packet);
        assertEquals(0x6C, id, "SystemChatPacket in 1.21 must match registered ID 0x6C");
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // REQ-8 & REQ-9: Protocol & State Machine Tests
    // ─────────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("REQ-8: embedded protocol accepts initial Velocity login packet without Unknown packet")
    public void testReq8_InitialVelocityLoginPacketDecodedWithoutUnknownPacket() throws Exception {
        io.netty.channel.embedded.EmbeddedChannel channel = new io.netty.channel.embedded.EmbeddedChannel();
        EmbeddedAuthSession session = new EmbeddedAuthSession(channel, null);

        channel.pipeline()
                .addLast("frame-decoder", new com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.SERVERBOUND))
                .addLast("minecraft-decoder", new com.velocitypowered.proxy.protocol.netty.MinecraftDecoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.SERVERBOUND))
                .addLast("minecraft-encoder", new com.velocitypowered.proxy.protocol.netty.MinecraftEncoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.CLIENTBOUND))
                .addLast("session-handler", session);

        // 1. Initial State: frame-decoder field 'state' must be HANDSHAKE
        com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder frameDecoder =
                (com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder) channel.pipeline().get("frame-decoder");
        Field frameStateField = com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder.class.getDeclaredField("state");
        frameStateField.setAccessible(true);
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.HANDSHAKE, frameStateField.get(frameDecoder));

        // 2. Simulate Handshake processing: advanceState transitions to LOGIN
        java.lang.reflect.Method advanceStateMethod = EmbeddedAuthSession.class.getDeclaredMethod(
                "advanceState", io.netty.channel.ChannelHandlerContext.class,
                com.velocitypowered.proxy.protocol.StateRegistry.class,
                com.velocitypowered.api.network.ProtocolVersion.class
        );
        advanceStateMethod.setAccessible(true);

        io.netty.channel.ChannelHandlerContext sessionCtx = channel.pipeline().context("session-handler");
        advanceStateMethod.invoke(session, sessionCtx, com.velocitypowered.proxy.protocol.StateRegistry.LOGIN,
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21);

        // CRITICAL CHECK: frame-decoder state MUST now be LOGIN!
        // In the unpatched version, advanceState never updated frame-decoder, leaving it in HANDSHAKE
        // which caused validateServerboundHandshakePacket() to throw UNKNOWN_PACKET on LoginPluginResponse.
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.LOGIN, frameStateField.get(frameDecoder),
                "CRITICAL: MinecraftVarintFrameDecoder must be in LOGIN state to prevent UNKNOWN_PACKET!");

        // 3. Verify that LoginPluginResponsePacket (ID 0x02 in LOGIN) does NOT cause Unknown packet in frameDecoder
        // Frame: [length=2][packetId=0x02][messageId=0x00]
        ByteBuf packetBuf = Unpooled.buffer();
        packetBuf.writeByte(0x02); // packet id = 2 (LoginPluginResponse)
        packetBuf.writeByte(0x00); // payload / messageId varint

        ByteBuf framedBuf = Unpooled.buffer();
        int len = packetBuf.readableBytes();
        while ((len & 0xFFFFFF80) != 0) {
            framedBuf.writeByte((len & 0x7F) | 0x80);
            len >>>= 7;
        }
        framedBuf.writeByte(len);
        framedBuf.writeBytes(packetBuf);
        packetBuf.release();

        // This would throw DecoderException / UNKNOWN_PACKET if frameDecoder is in HANDSHAKE state
        assertDoesNotThrow(() -> channel.writeInbound(framedBuf),
                "Writing LoginPluginResponse to frame-decoder in LOGIN state must not throw Unknown packet");

        channel.close();
    }

    @Test
    @DisplayName("REQ-9: protocol state transitions HANDSHAKE -> LOGIN -> CONFIGURATION -> PLAY are correct")
    public void testReq9_ProtocolStateTransitionsAreCorrect() throws Exception {
        io.netty.channel.embedded.EmbeddedChannel channel = new io.netty.channel.embedded.EmbeddedChannel();
        EmbeddedAuthSession session = new EmbeddedAuthSession(channel, null);

        channel.pipeline()
                .addLast("frame-decoder", new com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.SERVERBOUND))
                .addLast("minecraft-decoder", new com.velocitypowered.proxy.protocol.netty.MinecraftDecoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.SERVERBOUND))
                .addLast("minecraft-encoder", new com.velocitypowered.proxy.protocol.netty.MinecraftEncoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.CLIENTBOUND))
                .addLast("session-handler", session);

        com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder frameDecoder =
                (com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder) channel.pipeline().get("frame-decoder");
        Field frameStateField = com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder.class.getDeclaredField("state");
        frameStateField.setAccessible(true);

        com.velocitypowered.proxy.protocol.netty.MinecraftDecoder decoder =
                (com.velocitypowered.proxy.protocol.netty.MinecraftDecoder) channel.pipeline().get("minecraft-decoder");
        Field decoderStateField = com.velocitypowered.proxy.protocol.netty.MinecraftDecoder.class.getDeclaredField("state");
        decoderStateField.setAccessible(true);

        com.velocitypowered.proxy.protocol.netty.MinecraftEncoder encoder =
                (com.velocitypowered.proxy.protocol.netty.MinecraftEncoder) channel.pipeline().get("minecraft-encoder");
        Field encoderStateField = com.velocitypowered.proxy.protocol.netty.MinecraftEncoder.class.getDeclaredField("state");
        encoderStateField.setAccessible(true);

        // Initial state is HANDSHAKE
        assertEquals(EmbeddedAuthSession.State.HANDSHAKE, session.getState());
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.HANDSHAKE, frameStateField.get(frameDecoder));
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.HANDSHAKE, decoderStateField.get(decoder));
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.HANDSHAKE, encoderStateField.get(encoder));

        java.lang.reflect.Method advanceStateMethod = EmbeddedAuthSession.class.getDeclaredMethod(
                "advanceState", io.netty.channel.ChannelHandlerContext.class,
                com.velocitypowered.proxy.protocol.StateRegistry.class,
                com.velocitypowered.api.network.ProtocolVersion.class
        );
        advanceStateMethod.setAccessible(true);
        io.netty.channel.ChannelHandlerContext sessionCtx = channel.pipeline().context("session-handler");

        // 1. Transition to LOGIN
        advanceStateMethod.invoke(session, sessionCtx, com.velocitypowered.proxy.protocol.StateRegistry.LOGIN,
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21);
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.LOGIN, frameStateField.get(frameDecoder));
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.LOGIN, decoderStateField.get(decoder));
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.LOGIN, encoderStateField.get(encoder));

        // 2. Transition to CONFIGURATION
        advanceStateMethod.invoke(session, sessionCtx, com.velocitypowered.proxy.protocol.StateRegistry.CONFIG,
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21);
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.CONFIG, frameStateField.get(frameDecoder));
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.CONFIG, decoderStateField.get(decoder));
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.CONFIG, encoderStateField.get(encoder));

        // 3. Transition to PLAY
        advanceStateMethod.invoke(session, sessionCtx, com.velocitypowered.proxy.protocol.StateRegistry.PLAY,
                com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21);
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.PLAY, frameStateField.get(frameDecoder));
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.PLAY, decoderStateField.get(decoder));
        assertEquals(com.velocitypowered.proxy.protocol.StateRegistry.PLAY, encoderStateField.get(encoder));

        channel.close();
    }

    @Test
    @DisplayName("REQ-10: Full post-forwarding sequence completes LOGIN -> CONFIGURATION -> PLAY without protocol error")
    public void testReq10_FullPostForwardingTransitionToPlay() throws Exception {
        io.netty.channel.embedded.EmbeddedChannel channel = new io.netty.channel.embedded.EmbeddedChannel();
        EmbeddedAuthSession session = new EmbeddedAuthSession(channel, null);

        channel.pipeline()
                .addLast("frame-decoder", new com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.SERVERBOUND))
                .addLast("minecraft-decoder", new com.velocitypowered.proxy.protocol.netty.MinecraftDecoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.SERVERBOUND))
                .addLast("minecraft-encoder", new com.velocitypowered.proxy.protocol.netty.MinecraftEncoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.CLIENTBOUND))
                .addLast("session-handler", session);

        // 1. Send Handshake (LOGIN intent, 1.21.1 / protocol 767)
        com.velocitypowered.proxy.protocol.packet.HandshakePacket handshake =
                new com.velocitypowered.proxy.protocol.packet.HandshakePacket();
        handshake.setProtocolVersion(com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21);
        handshake.setServerAddress("auth-limbo");
        handshake.setPort(25565);
        handshake.setIntent(com.velocitypowered.api.network.HandshakeIntent.LOGIN);
        channel.writeInbound(handshake);
        assertEquals(EmbeddedAuthSession.State.LOGIN, session.getState());

        // 2. Send ServerLoginPacket (username)
        com.velocitypowered.proxy.protocol.packet.ServerLoginPacket loginStart =
                new com.velocitypowered.proxy.protocol.packet.ServerLoginPacket("brdShado", (UUID) null);
        channel.writeInbound(loginStart);

        // Session should have queued LoginPluginMessagePacket (id, "velocity:player_info")
        Object outboundMsg = channel.readOutbound();
        assertNotNull(outboundMsg, "Should send LoginPluginMessagePacket");
        assertTrue(outboundMsg instanceof ByteBuf, "Outbound message should be encoded ByteBuf by MinecraftEncoder");
        ((ByteBuf) outboundMsg).release();

        // 3. Simulate Velocity forwarding response
        Field msgIdField = EmbeddedAuthSession.class.getDeclaredField("velocityMessageId");
        msgIdField.setAccessible(true);
        int messageId = (int) msgIdField.get(session);

        ByteBuf forwardingContent = Unpooled.buffer();
        // 32-byte HMAC
        forwardingContent.writeBytes(new byte[32]);
        // forwarding version VarInt
        forwardingContent.writeByte(1);
        // remote address String
        byte[] addrBytes = "127.0.0.1".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        forwardingContent.writeByte(addrBytes.length);
        forwardingContent.writeBytes(addrBytes);
        // UUID (2 longs)
        UUID playerUuid = UUID.randomUUID();
        forwardingContent.writeLong(playerUuid.getMostSignificantBits());
        forwardingContent.writeLong(playerUuid.getLeastSignificantBits());
        // player name String
        byte[] nameBytes = "brdShado".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        forwardingContent.writeByte(nameBytes.length);
        forwardingContent.writeBytes(nameBytes);
        // properties count VarInt
        forwardingContent.writeByte(0);

        com.velocitypowered.proxy.protocol.packet.LoginPluginResponsePacket forwardingResp =
                new com.velocitypowered.proxy.protocol.packet.LoginPluginResponsePacket(messageId, true, forwardingContent);
        channel.writeInbound(forwardingResp);

        assertEquals("brdShado", session.getUsername());
        assertEquals(playerUuid, session.getUuid());

        // Session should have sent ServerLoginSuccessPacket
        Object loginSuccessMsg = channel.readOutbound();
        assertNotNull(loginSuccessMsg, "Should send ServerLoginSuccessPacket");
        ((ByteBuf) loginSuccessMsg).release();

        // 4. Send LoginAcknowledgedPacket
        com.velocitypowered.proxy.protocol.packet.LoginAcknowledgedPacket ack =
                new com.velocitypowered.proxy.protocol.packet.LoginAcknowledgedPacket();
        channel.writeInbound(ack);
        assertEquals(EmbeddedAuthSession.State.CONFIGURATION, session.getState());

        // Outbound should contain KnownPacksPacket for 1.21
        Object knownPacksMsg = channel.readOutbound();
        assertNotNull(knownPacksMsg, "Should send KnownPacksPacket");
        ((ByteBuf) knownPacksMsg).release();

        // 5. Send KnownPacks response from client
        com.velocitypowered.proxy.protocol.packet.config.KnownPacksPacket clientPacks =
                new com.velocitypowered.proxy.protocol.packet.config.KnownPacksPacket();
        channel.writeInbound(clientPacks);

        // Draining configuration packets (registry sync, tags, FinishedUpdate)
        int configPacketCount = 0;
        Object cfgPacket;
        while ((cfgPacket = channel.readOutbound()) != null) {
            configPacketCount++;
            ((ByteBuf) cfgPacket).release();
        }
        assertTrue(configPacketCount >= 3, "Expected at least registry data, tags, and FinishedUpdate");

        // 6. Send FinishedUpdatePacket from client
        com.velocitypowered.proxy.protocol.packet.config.FinishedUpdatePacket finishedUpdate =
                com.velocitypowered.proxy.protocol.packet.config.FinishedUpdatePacket.INSTANCE;
        channel.writeInbound(finishedUpdate);

        // Session MUST now be in PLAY state!
        assertEquals(EmbeddedAuthSession.State.PLAY, session.getState());
        assertTrue(channel.isOpen(), "Channel must remain open through PLAY state transition");

        // Verify PLAY packets sent: JoinGame, PlayerAbilities, SpawnPosition, SynchronizePlayerPosition, SystemChat
        int playPacketCount = 0;
        Object playPacket;
        while ((playPacket = channel.readOutbound()) != null) {
            playPacketCount++;
            ((ByteBuf) playPacket).release();
        }
        assertTrue(playPacketCount >= 4, "Expected at least JoinGame, PlayerAbilities, SpawnPosition, SynchronizePlayerPosition");

        channel.close();
    }

    @Test
    @DisplayName("REQ-11: Minecraft 1.21.11 (protocol 774) complete CONFIGURATION and PLAY transition")
    public void testReq11_Minecraft_1_21_11_ConfigurationAndPlayTransition() throws Exception {
        io.netty.channel.embedded.EmbeddedChannel channel = new io.netty.channel.embedded.EmbeddedChannel();
        EmbeddedAuthSession session = new EmbeddedAuthSession(channel, null);

        channel.pipeline()
                .addLast("frame-decoder", new com.velocitypowered.proxy.protocol.netty.MinecraftVarintFrameDecoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.SERVERBOUND))
                .addLast("minecraft-decoder", new com.velocitypowered.proxy.protocol.netty.MinecraftDecoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.SERVERBOUND))
                .addLast("minecraft-encoder", new com.velocitypowered.proxy.protocol.netty.MinecraftEncoder(
                        com.velocitypowered.proxy.protocol.ProtocolUtils.Direction.CLIENTBOUND))
                .addLast("session-handler", session);

        // 1. Handshake with 1.21.11 protocol version
        com.velocitypowered.proxy.protocol.packet.HandshakePacket handshake =
                new com.velocitypowered.proxy.protocol.packet.HandshakePacket();
        handshake.setProtocolVersion(com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21_11);
        handshake.setServerAddress("auth-limbo");
        handshake.setPort(25565);
        handshake.setIntent(com.velocitypowered.api.network.HandshakeIntent.LOGIN);
        channel.writeInbound(handshake);
        assertEquals(EmbeddedAuthSession.State.LOGIN, session.getState());
        assertEquals(com.velocitypowered.api.network.ProtocolVersion.MINECRAFT_1_21_11, session.getProtocolVersion());

        // 2. ServerLoginPacket
        com.velocitypowered.proxy.protocol.packet.ServerLoginPacket loginStart =
                new com.velocitypowered.proxy.protocol.packet.ServerLoginPacket("brdShado", (UUID) null);
        channel.writeInbound(loginStart);

        // Consume LoginPluginMessagePacket
        Object outboundMsg = channel.readOutbound();
        assertNotNull(outboundMsg, "Should send LoginPluginMessagePacket");
        ((ByteBuf) outboundMsg).release();

        // 3. Velocity forwarding response
        Field msgIdField = EmbeddedAuthSession.class.getDeclaredField("velocityMessageId");
        msgIdField.setAccessible(true);
        int messageId = (int) msgIdField.get(session);

        ByteBuf forwardingContent = Unpooled.buffer();
        forwardingContent.writeBytes(new byte[32]); // HMAC signature
        forwardingContent.writeByte(1); // forwarding version
        byte[] addrBytes = "223.181.26.44".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        forwardingContent.writeByte(addrBytes.length);
        forwardingContent.writeBytes(addrBytes);
        UUID playerUuid = UUID.randomUUID();
        forwardingContent.writeLong(playerUuid.getMostSignificantBits());
        forwardingContent.writeLong(playerUuid.getLeastSignificantBits());
        byte[] nameBytes = "brdShado".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        forwardingContent.writeByte(nameBytes.length);
        forwardingContent.writeBytes(nameBytes);
        forwardingContent.writeByte(0); // properties count

        com.velocitypowered.proxy.protocol.packet.LoginPluginResponsePacket forwardingResp =
                new com.velocitypowered.proxy.protocol.packet.LoginPluginResponsePacket(messageId, true, forwardingContent);
        channel.writeInbound(forwardingResp);

        assertEquals("brdShado", session.getUsername());
        assertEquals(playerUuid, session.getUuid());

        // Consume ServerLoginSuccessPacket
        Object loginSuccessMsg = channel.readOutbound();
        assertNotNull(loginSuccessMsg, "Should send ServerLoginSuccessPacket");
        ((ByteBuf) loginSuccessMsg).release();

        // 4. Send LoginAcknowledgedPacket
        com.velocitypowered.proxy.protocol.packet.LoginAcknowledgedPacket ack =
                new com.velocitypowered.proxy.protocol.packet.LoginAcknowledgedPacket();
        channel.writeInbound(ack);
        assertEquals(EmbeddedAuthSession.State.CONFIGURATION, session.getState());

        // Outbound must contain KnownPacksPacket for 1.21.11
        Object knownPacksMsg = channel.readOutbound();
        assertNotNull(knownPacksMsg, "Should send KnownPacksPacket for 1.21.11");
        ByteBuf kpBuf = (ByteBuf) knownPacksMsg;
        PacketReader kpReader = new PacketReader(kpBuf);
        int kpId = kpReader.readVarInt();
        assertEquals(0x0E, kpId, "KnownPacks ID for 1.21.11 must be 0x0E");
        kpBuf.release();

        // 5. Send KnownPacks response from 1.21.11 client
        com.velocitypowered.proxy.protocol.packet.config.KnownPacksPacket clientPacks =
                new com.velocitypowered.proxy.protocol.packet.config.KnownPacksPacket();
        channel.writeInbound(clientPacks);

        // Verify configuration packets sent (1.21.11 registry codec + tags + FinishedUpdate)
        int configPacketCount = 0;
        Object cfgPacket;
        while ((cfgPacket = channel.readOutbound()) != null) {
            configPacketCount++;
            ((ByteBuf) cfgPacket).release();
        }
        assertTrue(configPacketCount >= 3, "Expected at least 1.21.11 registry data, tags, and FinishedUpdate");

        // 6. Send FinishedUpdatePacket from client
        com.velocitypowered.proxy.protocol.packet.config.FinishedUpdatePacket finishedUpdate =
                com.velocitypowered.proxy.protocol.packet.config.FinishedUpdatePacket.INSTANCE;
        channel.writeInbound(finishedUpdate);

        // Session MUST now be in PLAY state!
        assertEquals(EmbeddedAuthSession.State.PLAY, session.getState());
        assertTrue(channel.isOpen(), "Channel must remain open through PLAY state transition for 1.21.11");

        // Verify PLAY packets sent: JoinGame, PlayerAbilities, SpawnPosition, SynchronizePlayerPosition
        int playPacketCount = 0;
        Object playPacket;
        ByteBuf firstPlayPacket = null;
        while ((playPacket = channel.readOutbound()) != null) {
            playPacketCount++;
            if (playPacketCount == 1) {
                firstPlayPacket = (ByteBuf) playPacket;
            } else {
                ((ByteBuf) playPacket).release();
            }
        }
        assertTrue(playPacketCount >= 4, "Expected at least JoinGame, PlayerAbilities, SpawnPosition, SynchronizePlayerPosition");

        // Verify JoinGame packet ID for 1.21.11 is 0x30
        assertNotNull(firstPlayPacket);
        PacketReader jgReader = new PacketReader(firstPlayPacket);
        assertEquals(0x30, jgReader.readVarInt(), "JoinGame ID for 1.21.11 must be 0x30");
        firstPlayPacket.release();

        channel.close();
    }
}
