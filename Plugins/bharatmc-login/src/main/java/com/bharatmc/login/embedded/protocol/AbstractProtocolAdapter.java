package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import com.velocitypowered.proxy.protocol.StateRegistry;
import com.velocitypowered.proxy.protocol.packet.JoinGamePacket;
import com.velocitypowered.proxy.protocol.packet.config.FinishedUpdatePacket;
import com.velocitypowered.proxy.protocol.packet.config.KnownPacksPacket;
import com.velocitypowered.proxy.protocol.packet.config.RegistrySyncPacket;
import com.velocitypowered.proxy.protocol.packet.config.TagsUpdatePacket;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

/**
 * Base abstract adapter containing shared encoding routines, Velocity StateRegistry fallbacks,
 * and standard implementations across Minecraft protocol eras.
 */
public abstract class AbstractProtocolAdapter implements ProtocolAdapter {

    protected final ProtocolVersion protocolVersion;

    protected AbstractProtocolAdapter(ProtocolVersion protocolVersion) {
        this.protocolVersion = protocolVersion;
    }

    @Override
    public ProtocolVersion getProtocolVersion() {
        return protocolVersion;
    }

    @Override
    public boolean hasConfigurationPhase() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2);
    }

    @Override
    public int getKnownPacksPacketId() {
        try {
            return StateRegistry.CONFIG.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(new KnownPacksPacket());
        } catch (Exception e) {
            return 0x0E;
        }
    }

    @Override
    public int getRegistrySyncPacketId() {
        try {
            return StateRegistry.CONFIG.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(new RegistrySyncPacket());
        } catch (Exception e) {
            return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5) ? 0x07 : 0x05;
        }
    }

    @Override
    public int getTagsUpdatePacketId() {
        try {
            return StateRegistry.CONFIG.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(new TagsUpdatePacket());
        } catch (Exception e) {
            return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5) ? 0x0D : 0x08;
        }
    }

    @Override
    public int getFinishConfigurationPacketId() {
        try {
            return StateRegistry.CONFIG.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(FinishedUpdatePacket.INSTANCE);
        } catch (Exception e) {
            return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2) ? 0x03 : 0x02;
        }
    }

    @Override
    public int getJoinGamePacketId() {
        try {
            return StateRegistry.PLAY.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(new JoinGamePacket());
        } catch (Exception e) {
            return fallbackJoinGamePacketId();
        }
    }

    protected abstract int fallbackJoinGamePacketId();

    @Override
    public ByteBuf createPlayerAbilities() {
        PacketWriter writer = new PacketWriter(getPlayerAbilitiesPacketId());
        writer.writeByte(0x02 | 0x04); // flags: FLYING | INVULNERABLE
        writer.writeFloat(0.05f);      // fly speed
        writer.writeFloat(0.1f);       // walk speed / fov modifier
        return writer.build();
    }

    @Override
    public ByteBuf createSpawnPosition() {
        PacketWriter writer = new PacketWriter(getSpawnPositionPacketId());
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
            // 1.7: Int X, Int Y, Int Z
            writer.writeInt(0);
            writer.writeInt(64);
            writer.writeInt(0);
        } else {
            // 1.8+: Packed Position Long (X=0, Y=64, Z=0)
            long val;
            if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_14)) {
                // 1.8 - 1.13.2: 26 bits X, 12 bits Y, 26 bits Z
                val = (((long) 0 & 0x3FFFFFF) << 38) | (((long) 64 & 0xFFF) << 26) | ((long) 0 & 0x3FFFFFF);
            } else {
                // 1.14+: 26 bits X, 26 bits Z, 12 bits Y
                val = (((long) 0 & 0x3FFFFFF) << 38) | (((long) 0 & 0x3FFFFFF) << 12) | ((long) 64 & 0xFFF);
            }
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) {
                // ── 1.21.9+ (protocol >= 773) ─────────────────────────────────────────
                // MC-1.21.9 changed ClientboundSetDefaultSpawnPositionPacket to carry a
                // LevelData.RespawnData record: GlobalPos(dimension+BlockPos) + yaw + pitch.
                //
                // Wire layout (verified against LimboAPI DefaultSpawnPositionPacket):
                //   [VarInt strLen][UTF-8 dimension]  ← GlobalPos.dimension (Identifier)
                //   [Long packedPos]                   ← GlobalPos.pos (BlockPos)
                //   [Float yaw]                        ← RespawnData.yaw
                //   [Float pitch]                      ← RespawnData.pitch  (NEW in 1.21.9)
                //
                // ROOT CAUSE OF LIVE BUG: The old code wrote [Long][Float] (no dimension).
                // The 1.21.11 client decoder tried to read the Long's high bits as a VarInt
                // string length for the dimension field → garbage value → DecoderException.
                writer.writeString("minecraft:overworld"); // dimension (Identifier via writeString)
                writer.writeLong(val);                     // packed BlockPos
                writer.writeFloat(0.0f);                   // yaw
                writer.writeFloat(0.0f);                   // pitch (absent in 1.17-1.21.8!)
            } else {
                writer.writeLong(val);
                if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
                    // 1.17 - 1.21.8: [Long packedPos][Float angle]
                    writer.writeFloat(0.0f); // angle/yaw only — no pitch, no dimension
                }
            }
        }
        return writer.build();
    }

    @Override
    public ByteBuf createPlayerPositionAndLook(int teleportId) {
        PacketWriter writer = new PacketWriter(getPlayerPositionAndLookPacketId());
        writer.writeDouble(0.5);   // X
        writer.writeDouble(64.0);  // Y
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
            // 1.7 stance double
            writer.writeDouble(64.0 + 1.62); // stance
        }
        writer.writeDouble(0.5);   // Z
        writer.writeFloat(0.0f);   // Yaw
        writer.writeFloat(0.0f);   // Pitch

        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
            // 1.7 boolean onGround
            writer.writeBoolean(false);
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            // 1.8 byte flags
            writer.writeByte(0x00); // absolute
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_17)) {
            // 1.9 - 1.16.5: byte flags, VarInt teleportId
            writer.writeByte(0x00);
            writer.writeVarInt(teleportId);
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            // 1.17 - 1.19.3: byte flags, VarInt teleportId, boolean dismountVehicle
            writer.writeByte(0x00);
            writer.writeVarInt(teleportId);
            writer.writeBoolean(false);
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_21_2)) {
            // 1.19.4 - 1.21.1: byte flags, VarInt teleportId
            writer.writeByte(0x00);
            writer.writeVarInt(teleportId);
        } else {
            // Handled in modern adapter
            writer.writeByte(0x08);
            writer.writeVarInt(teleportId);
        }
        return writer.build();
    }

    @Override
    public ByteBuf createSetCenterChunk() {
        PacketWriter writer = new PacketWriter(getCenterChunkPacketId());
        writer.writeVarInt(0); // chunkX
        writer.writeVarInt(0); // chunkZ
        return writer.build();
    }

    @Override
    public ByteBuf createEmptyChunk() {
        return createEmptyChunk(0, 0);
    }

    @Override
    public ByteBuf createEmptyChunk(int chunkX, int chunkZ) {
        // ── For 1.18+ (the only era we're targeting for the auth limbo) ─────────
        // Wire layout of Level Chunk with Light (a.k.a. Chunk Data and Update Light):
        //
        //   Int   chunkX
        //   Int   chunkZ
        //   NBT   heightmaps  (CompoundTag: MOTION_BLOCKING + WORLD_SURFACE long-arrays)
        //   VarInt dataLength
        //     for each of the maxSections vertical sections:
        //       Short  blockCount  = 0
        //       [1.26+]: Short fluidCount = 0
        //       Byte   bitsPerBlock = 0  → single-value palette
        //       VarInt paletteValue = 0  (air)
        //       [pre-1.21.5]: VarInt dataArrayLen = 0
        //       Byte   bitsPerBiome = 0  → single-value palette
        //       VarInt biomeValue   = 1  (plains)
        //       [pre-1.21.5]: VarInt biomeDataLen = 0
        //   VarInt blockEntityCount = 0
        //   Boolean trustEdges = true   (absent in 1.20+)
        //   VarInt skyLightMask len
        //   VarInt blockLightMask len
        //   VarInt emptySkyLightMask = 0
        //   VarInt emptyBlockLightMask = 0
        //   VarInt skyLightArrayCount + arrays (2048 bytes each, all 0xFF)
        //   VarInt blockLightArrayCount + arrays (2048 bytes each, all 0x00)
        //
        // maxSections = (worldHeight / 16).  Overworld 1.18+: -64..320 = 384 blocks = 24 sections.
        // For the auth limbo we use the same value LimboAPI uses for the overworld: 24.
        //
        // Heightmaps: two long arrays of 37 longs each, all zeros (no solid blocks).
        // Light mask: one long (bit 0 set for each section we have skyLight/blockLight for).
        // We provide 24 skylight arrays + 24 blocklight arrays, all-0xFF / all-0x00 respectively.

        final int MAX_SECTIONS = 24; // overworld 1.18+ (-64 to 320)
        final int LONG_ARRAY_LEN = 37; // ceil(256 / 7) for a 9-bit BitStorage over 256 columns

        // ── Heightmap NBT ──────────────────────────────────────────────────────
        // CompoundBinaryTag with MOTION_BLOCKING and WORLD_SURFACE long[37], all zeros
        long[] zeroLongs = new long[LONG_ARRAY_LEN];
        net.kyori.adventure.nbt.CompoundBinaryTag heightmaps = net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                .putLongArray("MOTION_BLOCKING", zeroLongs)
                .putLongArray("WORLD_SURFACE", zeroLongs)
                .build();

        // ── Section data payload ────────────────────────────────────────────────
        io.netty.buffer.ByteBuf data = io.netty.buffer.Unpooled.buffer();
        boolean is26Plus = protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1);
        boolean isPre1215 = protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_21_5);
        for (int i = 0; i < MAX_SECTIONS; i++) {
            data.writeShort(0);               // block count = 0
            if (is26Plus) data.writeShort(0); // fluid count (1.26+)
            // Block palette: 0-bit (single-value = air)
            data.writeByte(0);                // bitsPerEntry
            writeVarInt(data, 0);             // air block state ID
            if (isPre1215) writeVarInt(data, 0); // data array length = 0
            // Biome palette: 0-bit (single-value = plains, ID=1)
            data.writeByte(0);                // bitsPerEntry
            writeVarInt(data, 1);             // plains biome ID
            if (isPre1215) writeVarInt(data, 0); // data array length = 0
        }

        // ── Full packet ────────────────────────────────────────────────────────
        PacketWriter writer = new PacketWriter(getLevelChunkPacketId());
        writer.writeInt(chunkX); // chunkX
        writer.writeInt(chunkZ); // chunkZ

        // ── Heightmap NBT or Array ─────────────────────────────────────────────
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) {
            // 1.21.5+ format: Map size (VarInt), then entries [VarInt id, VarInt len, long[] data]
            // ID 1 = WORLD_SURFACE, ID 4 = MOTION_BLOCKING
            writeVarInt(writer.getBuf(), 2); // 2 heightmaps
            
            // MOTION_BLOCKING (id 4)
            writeVarInt(writer.getBuf(), 4);
            writeVarInt(writer.getBuf(), LONG_ARRAY_LEN);
            for (int i = 0; i < LONG_ARRAY_LEN; i++) writer.getBuf().writeLong(0L);
            
            // WORLD_SURFACE (id 1)
            writeVarInt(writer.getBuf(), 1);
            writeVarInt(writer.getBuf(), LONG_ARRAY_LEN);
            for (int i = 0; i < LONG_ARRAY_LEN; i++) writer.getBuf().writeLong(0L);
        } else {
            // pre-1.21.5 format: Nameful NBT Compound
            try (io.netty.buffer.ByteBufOutputStream bbos = new io.netty.buffer.ByteBufOutputStream(writer.getBuf())) {
                net.kyori.adventure.nbt.BinaryTagIO.writer().write(heightmaps, bbos, net.kyori.adventure.nbt.BinaryTagIO.Compression.NONE);
            } catch (java.io.IOException e) {
                throw new RuntimeException("Failed to write heightmap NBT for empty chunk", e);
            }
        }

        // Data length + sections
        writeVarInt(writer.getBuf(), data.readableBytes());
        writer.getBuf().writeBytes(data);
        data.release();

        // Block entities = 0
        writeVarInt(writer.getBuf(), 0);

        // ── Light section ──────────────────────────────────────────────────────
        // trust-edges boolean was present in 1.17-1.19, absent from 1.20+
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_20)) {
            writer.writeBoolean(true);
        }

        // Light masks as bit-sets encoded as long[]. We report all sections have sky+block light.
        // Mask = 1 bit per section → long array of length 1, value = (1L << MAX_SECTIONS) - 1
        long fullMask = (1L << MAX_SECTIONS) - 1;
        // skyLightMask
        writeVarInt(writer.getBuf(), 1); // 1 long in the array
        writer.getBuf().writeLong(fullMask);
        // blockLightMask
        writeVarInt(writer.getBuf(), 1);
        writer.getBuf().writeLong(fullMask);
        // emptySkyLightMask = 0 longs
        writeVarInt(writer.getBuf(), 0);
        // emptyBlockLightMask = 0 longs
        writeVarInt(writer.getBuf(), 0);

        // skyLight arrays: MAX_SECTIONS arrays of 2048 bytes, all 0xFF (fully lit)
        byte[] fullSkyLight = new byte[2048];
        java.util.Arrays.fill(fullSkyLight, (byte) 0xFF);
        writeVarInt(writer.getBuf(), MAX_SECTIONS);
        for (int i = 0; i < MAX_SECTIONS; i++) {
            writeVarInt(writer.getBuf(), 2048);
            writer.getBuf().writeBytes(fullSkyLight);
        }

        // blockLight arrays: MAX_SECTIONS arrays of 2048 bytes, all 0x00 (no block light)
        byte[] zeroBlockLight = new byte[2048];
        writeVarInt(writer.getBuf(), MAX_SECTIONS);
        for (int i = 0; i < MAX_SECTIONS; i++) {
            writeVarInt(writer.getBuf(), 2048);
            writer.getBuf().writeBytes(zeroBlockLight);
        }

        return writer.build();
    }

    /** Writes a VarInt into a raw ByteBuf (not via PacketWriter). */
    private static void writeVarInt(io.netty.buffer.ByteBuf buf, int value) {
        while (true) {
            if ((value & ~0x7F) == 0) { buf.writeByte(value); return; }
            buf.writeByte((value & 0x7F) | 0x80);
            value >>>= 7;
        }
    }

    @Override
    public ByteBuf createOpenScreen(int windowId, int windowType, Component title) {
        PacketWriter writer = new PacketWriter(getOpenScreenPacketId());

        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
            // 1.7.2 - 1.7.10: UnsignedByte windowId, UnsignedByte inventoryType (0 = chest), String title, UnsignedByte slots, Boolean useProvidedTitle
            writer.writeByte(windowId & 0xFF);
            writer.writeByte(0); // 0 = minecraft:chest / container
            String titleText = LegacyComponentSerializer.legacySection().serialize(title);
            if (titleText.length() > 32) titleText = titleText.substring(0, 32);
            writer.writeString(titleText);
            writer.writeByte(27); // 3 rows = 27 slots
            writer.writeBoolean(true); // useProvidedTitle
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_14)) {
            // 1.8 - 1.13.2: UnsignedByte windowId, String type ("minecraft:chest" or "minecraft:container"), Chat Component title (JSON), UnsignedByte slots
            writer.writeByte(windowId & 0xFF);
            writer.writeString("minecraft:chest");
            String json = GsonComponentSerializer.gson().serialize(title);
            writer.writeString(json);
            writer.writeByte(27);
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_20_5)) {
            // 1.14 - 1.20.4: VarInt windowId, VarInt windowType (e.g. 0 = GENERIC_9x1, 1 = GENERIC_9x2, 2 = GENERIC_9x3), Chat Component title (JSON string)
            writer.writeVarInt(windowId);
            writer.writeVarInt(windowType); // 2 = GENERIC_9x3 (chest)
            String json = GsonComponentSerializer.gson().serialize(title);
            writer.writeString(json);
        } else {
            // 1.20.5+ (protocols >= 766): VarInt windowId, VarInt windowType, NBT component title (nameless NBT)
            writer.writeVarInt(windowId);
            writer.writeVarInt(windowType);
            writeNbtComponent(writer, title);
        }

        return writer.build();
    }

    protected void writeNbtComponent(PacketWriter writer, Component title) {
        String json = GsonComponentSerializer.gson().serialize(title);
        CompoundBinaryTag tag = CompoundBinaryTag.builder()
                .putString("text", LegacyComponentSerializer.legacySection().serialize(title))
                .build();
        try (ByteBufOutputStream bbos = new ByteBufOutputStream(writer.getBuf())) {
            BinaryTagIO.writer().writeNameless(tag, bbos, BinaryTagIO.Compression.NONE);
        } catch (Exception e) {
            throw new RuntimeException("Failed to write NBT component title", e);
        }
    }

    @Override
    public int getChangeGameStatePacketId() {
        return 0; // Default override
    }

    @Override
    public ByteBuf createStartWaitingForLevelChunks() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_20_3)) {
            return null;
        }
        PacketWriter writer = new PacketWriter(getChangeGameStatePacketId());
        writer.writeByte(13); // Reason: 13 (Start Waiting for Level Chunks)
        writer.writeFloat(0.0f); // Value: 0
        return writer.build();
    }

    @Override
    public int getMapDataPacketId() { return -1; }

    @Override
    public int getSpawnEntityPacketId() { return -1; }

    @Override
    public int getEntityMetadataPacketId() { return -1; }
}
