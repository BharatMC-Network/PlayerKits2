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
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_18)) {
            PacketWriter writer = new PacketWriter(getLevelChunkPacketId());
            writer.writeInt(chunkX);
            writer.writeInt(chunkZ);

            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
                // ── 1.17 - 1.17.1 (ChunkType1_17) ──
                // NOTE: groundUp / fullChunk boolean was REMOVED in 1.17!
                // BitSet chunkMask (VarInt len of longs, long[])
                writeVarInt(writer.getBuf(), 1);
                writer.getBuf().writeLong(0L); // 0 sections

                // Heightmap NBT (named compound)
                long[] zeroLongs = new long[37];
                net.kyori.adventure.nbt.CompoundBinaryTag heightmaps = net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                        .putLongArray("MOTION_BLOCKING", zeroLongs)
                        .putLongArray("WORLD_SURFACE", zeroLongs)
                        .build();
                com.velocitypowered.proxy.protocol.ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, heightmaps);

                // Biomes: VarInt array (VarInt count, then VarInt biome IDs)
                writeVarInt(writer.getBuf(), 1024);
                for (int b = 0; b < 1024; b++) {
                    writeVarInt(writer.getBuf(), 1); // plains (biome 1)
                }

                // Section data size: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                // Block entities: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                return writer.build();
            } else {
                writer.writeBoolean(true); // full chunk = true for <= 1.16.5

                if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
                    // ── 1.16.2 - 1.16.5 (ChunkType1_16_2) ──
                    // VarInt primaryBitMask
                    writer.writeVarInt(0);

                // Heightmap NBT (named compound)
                long[] zeroLongs = new long[37];
                net.kyori.adventure.nbt.CompoundBinaryTag heightmaps = net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                        .putLongArray("MOTION_BLOCKING", zeroLongs)
                        .putLongArray("WORLD_SURFACE", zeroLongs)
                        .build();
                com.velocitypowered.proxy.protocol.ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, heightmaps);

                // Biomes: VarInt array (VarInt count, then VarInt biome IDs)
                writeVarInt(writer.getBuf(), 1024);
                for (int b = 0; b < 1024; b++) {
                    writeVarInt(writer.getBuf(), 1); // plains
                }

                // Section data size: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                // Block entities: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                return writer.build();
            } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
                // ── 1.16 - 1.16.1 (ChunkType1_16) ──
                // Boolean ignoreOldLightData = true
                writer.writeBoolean(true);

                // VarInt primaryBitMask
                writer.writeVarInt(0);

                // Heightmap NBT (named compound)
                long[] zeroLongs = new long[37];
                net.kyori.adventure.nbt.CompoundBinaryTag heightmaps = net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                        .putLongArray("MOTION_BLOCKING", zeroLongs)
                        .putLongArray("WORLD_SURFACE", zeroLongs)
                        .build();
                com.velocitypowered.proxy.protocol.ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, heightmaps);

                // Biomes: 1024 raw Ints (NO VarInt length prefix!)
                for (int b = 0; b < 1024; b++) {
                    writer.writeInt(1); // plains
                }

                // Section data size: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                // Block entities: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                return writer.build();
            } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
                // ── 1.15 - 1.15.2 (ChunkType1_15) ──
                // VarInt primaryBitMask
                writer.writeVarInt(0);

                // Heightmap NBT (named compound)
                long[] zeroLongs = new long[37];
                net.kyori.adventure.nbt.CompoundBinaryTag heightmaps = net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                        .putLongArray("MOTION_BLOCKING", zeroLongs)
                        .putLongArray("WORLD_SURFACE", zeroLongs)
                        .build();
                com.velocitypowered.proxy.protocol.ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, heightmaps);

                // Biomes: 1024 raw Ints (NO VarInt length prefix!)
                for (int b = 0; b < 1024; b++) {
                    writer.writeInt(1); // plains
                }

                // Section data size: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                // Block entities: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                return writer.build();
            } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14)) {
                // ── 1.14 - 1.14.4 (ChunkType1_14) ──
                // VarInt primaryBitMask
                writer.writeVarInt(0);

                // Heightmap NBT (named compound)
                long[] zeroLongs = new long[37];
                net.kyori.adventure.nbt.CompoundBinaryTag heightmaps = net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                        .putLongArray("MOTION_BLOCKING", zeroLongs)
                        .putLongArray("WORLD_SURFACE", zeroLongs)
                        .build();
                com.velocitypowered.proxy.protocol.ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, heightmaps);

                // Section data size: VarInt 1024 (contains the 256 biome ints!)
                writeVarInt(writer.getBuf(), 256 * 4);
                for (int b = 0; b < 256; b++) {
                    writer.writeInt(1); // plains (inside the data buffer)
                }

                // Block entities: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                return writer.build();
            } else {
                // ── 1.13 - 1.13.2 (ChunkType1_13) ──
                // VarInt primaryBitMask = 0
                writer.writeVarInt(0);

                // Section data size: VarInt 1024 (contains the 256 biome ints!)
                writeVarInt(writer.getBuf(), 256 * 4);
                for (int b = 0; b < 256; b++) {
                    writer.writeInt(1); // plains
                }

                // Block entities: VarInt 0
                writeVarInt(writer.getBuf(), 0);

                return writer.build();
            }
        }
        }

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
        // In 1.21.2+, the explicit dataArrayLength VarInt was removed for single-value (0-bit) palettes.
        // The boundary is 1.21.2, NOT 1.21.5. Sending it for 1.21.2-1.21.4 caused a payload misalignment
        // that made the next packet (chunk_batch_finished) fail to decode on those clients.
        boolean isPre1212 = protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_21_2);
        for (int i = 0; i < MAX_SECTIONS; i++) {
            data.writeShort(0);               // block count = 0
            if (is26Plus) data.writeShort(0); // fluid count (1.26+)
            // Block palette: 0-bit (single-value = air)
            data.writeByte(0);                // bitsPerEntry
            writeVarInt(data, 0);             // air block state ID
            if (isPre1212) writeVarInt(data, 0); // data array length = 0 (1.20.2-1.21.1 only)
            // Biome palette: 0-bit (single-value = plains, ID=1)
            data.writeByte(0);                // bitsPerEntry
            writeVarInt(data, 1);             // plains biome ID
            if (isPre1212) writeVarInt(data, 0); // data array length = 0 (1.20.2-1.21.1 only)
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
            // pre-1.21.5 format: Network NBT (nameless compound in 1.20.2+, named with 0-len string in <1.20.2)
            ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, heightmaps);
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
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x26;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x26;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 0x22;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x23;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 0x22;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x20;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x1f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) return 0x1c;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x1d;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 0x1e;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 0x1d;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15))   return 0x1f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x1e;
        return 0x2b; // 1.8 - 1.13.2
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
    public int getChunkBatchStartPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
            return -1;
        }
        return 0x0D; // 1.20.2+ ChunkBatchStart is 0x0D
    }

    @Override
    public int getChunkBatchFinishedPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
            return -1;
        }
        return 0x0C; // 1.20.2+ ChunkBatchFinished is 0x0C
    }

    @Override
    public ByteBuf createChunkBatchStart() {
        int id = getChunkBatchStartPacketId();
        if (id < 0) return null;
        return new PacketWriter(id).build();
    }

    @Override
    public ByteBuf createChunkBatchFinished(int batchSize) {
        int id = getChunkBatchFinishedPacketId();
        if (id < 0) return null;
        PacketWriter writer = new PacketWriter(id);
        writer.writeVarInt(batchSize);
        return writer.build();
    }

    @Override
    public int getChunkBatchReceivedPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
            return -1;
        }
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) {
            return 0x09; // 1.21.2+ serverbound chunk_batch_received is 0x09
        }
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) {
            return 0x08; // 1.20.5 - 1.21.1 serverbound chunk_batch_received is 0x08
        }
        return 0x07; // 1.20.2 - 1.20.4 serverbound chunk_batch_received is 0x07
    }

    @Override
    public int getMapDataPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x33;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x31;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 0x2C;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x2D;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 0x2C;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x2A;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x29;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) return 0x25;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x26;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 0x27;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) return 0x25;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 0x26;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15))   return 0x27;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x26;
        return 0x24; // 1.8 - 1.13.2
    }

    @Override
    public int getSpawnEntityPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x01;
        return 0x00; // 1.8 - 1.19.3
    }

    @Override
    public int getEntityMetadataPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x63;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x61;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 0x5C;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x5D;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 0x58;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3)) return 0x56;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x54;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x52;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) return 0x4E;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x50;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 0x4D;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15))   return 0x44;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x43;
        return 0x1C; // 1.8 - 1.13.2
    }

    @Override
    public int getItemFrameEntityTypeId() {
        // Dynamic protocol evaluation for item frame entity type IDs across all Minecraft eras
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))   return 73; // 26.x
        if (protocolVersion.getProtocol() >= 774)                         return 73; // 1.21.11
        if (protocolVersion.getProtocol() >= 773)                         return 72; // 1.21.9 - 1.21.10
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_6)) return 71; // 1.21.6 - 1.21.8
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) return 70; // 1.21.4 - 1.21.5
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 71; // 1.21.2 - 1.21.3
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 60; // 1.20.5 - 1.21.1
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3)) return 57; // 1.20.3 - 1.20.4
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 56; // 1.19.4 - 1.20.2
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) return 46; // 1.19.3
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 45; // 1.19 - 1.19.2
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 42; // 1.17 - 1.18.2
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 38; // 1.16 - 1.16.5
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15))   return 36; // 1.15 - 1.15.2
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 35; // 1.14 - 1.14.4
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13))   return 33; // 1.13 - 1.13.2
        return 71; // Legacy 1.8 - 1.12.2 object ID
    }

    // ── Written Book / OpenBook ──────────────────────────────────────────────

    /**
     * Returns the numeric item registry ID for minecraft:written_book for this protocol version.
     * Values sourced from PrismarineJS minecraft-data items.json per version.
     */
    protected int writtenBookItemId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 1222;
        if (protocolVersion.getProtocol() >= 774)                        return 1221;
        if (protocolVersion.getProtocol() >= 773)                        return 1217;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_6)) return 1171;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 1153;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) return 1142;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 1133;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 1092;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3)) return 1086;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20))   return 1047;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 1043;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) return 1019;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 986;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 943;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) return 826;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 825;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15))   return 759;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 758;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13_2)) return 693;
        return 688; // 1.13–1.13.1
    }

    @Override
    public int getSetSlotPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 0x14;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x15;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20))   return 0x14; // 1.20 - 1.20.1
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x14;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) return 0x12;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x13;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 0x16; // 1.17 - 1.18.2
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) return 0x15; // 1.16.2 - 1.16.5
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 0x16; // 1.16 - 1.16.1
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15))   return 0x17;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x16;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13))   return 0x17;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_9))    return 0x16;
        return 0x2F; // 1.8 - 1.8.9
    }

    @Override
    public int getOpenBookPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x3a;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x38;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 0x33;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x34;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 0x32;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x30;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x2f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) return 0x2b;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x2c;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 0x2d;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 0x2c;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15))   return 0x2e;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x2d;
        return -1; // 1.13: use custom_payload
    }

    @Override
    public int getHeldItemSlotPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x69;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x69;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 0x62;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x63;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 0x53;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3)) return 0x51;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x4f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x4d;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) return 0x49;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x4a;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 0x48;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 0x3f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15))   return 0x40;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x3f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13))   return 0x3d;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_12))   return 0x3a;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_9))    return 0x37;
        return 0x09; // 1.8.x
    }

    @Override
    public int getUseEntityPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x1a;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x19;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x18;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 0x16;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x13;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x12;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x10;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 0x0f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 0x10;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x0e;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13))   return 0x0d; // 1.13 - 1.13.2
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_12_1)) return 0x0a; // 1.12.1 - 1.12.2
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_12))   return 0x0b; // 1.12
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_9))    return 0x0a; // 1.9 - 1.11.2
        return 0x02; // 1.7 - 1.8
    }

    @Override
    public int getUseItemPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x43;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x40;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 0x3f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) return 0x3d;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x3b;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 0x39;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x36;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x35;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x32;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x2f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13))   return 0x2a; // 1.13 - 1.13.2
        return 0x20; // 1.9 - 1.12.2
    }

    @Override
    public int getPlayerCommandPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x2a;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x29;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) return 0x28;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x27;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 0x25;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x22;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x21;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x1f;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 0x1c;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 0x1d;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x1b;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13))   return 0x19; // 1.13 - 1.13.2 entity_action
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_12))   return 0x15; // 1.12 - 1.12.2
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_9))    return 0x14; // 1.9 - 1.11.2
        return 0x0b; // 1.7 - 1.8
    }

    @Override
    public int getPlayerInputPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x2b;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x2a;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) return 0x29;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x28;
        return -1; // Not present before 1.21.2
    }

    @Override
    public int getPlayerDiggingPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 0x29;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) return 0x28;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) return 0x27;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 0x26;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) return 0x24;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) return 0x21;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) return 0x20;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19))   return 0x1e;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17))   return 0x1b;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16))   return 0x1c;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14))   return 0x1a;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_13))   return 0x18; // 1.13 - 1.13.2 block_dig
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_12))   return 0x14; // 1.12 - 1.12.2
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_9))    return 0x13; // 1.9 - 1.11.2
        return 0x07; // 1.7 - 1.8
    }

    @Override
    public ByteBuf createHeldItemSlot() {
        int id = getHeldItemSlotPacketId();
        if (id < 0) return null;
        PacketWriter writer = new PacketWriter(id);
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) {
            writer.writeVarInt(0); // hotbar slot 0 (main hand) is VarInt in 1.21.4+
        } else {
            writer.writeByte(0); // hotbar slot 0 is Byte (i8) in <= 1.21.3
        }
        return writer.build();
    }

    @Override
    public ByteBuf createSetSlotWrittenBook(java.util.List<String> pages, String title, String author) {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) return null;

        PacketWriter writer = new PacketWriter(getSetSlotPacketId());
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) {
            writer.writeVarInt(0); // ContainerID is VarInt in 1.21.2+
        } else {
            writer.writeByte(0); // window ID = player inventory (Byte in <= 1.21.1)
        }
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17_1)) writer.writeVarInt(0); // stateId introduced in 1.17.1 (not 1.17.0)
        writer.writeShort(36); // hotbar slot 0 = main hand

        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21)) {
            // 1.21+ (VarInt itemCount, VarInt itemId, VarInt added, VarInt removed, components...)
            writer.writeVarInt(1);
            writer.writeVarInt(writtenBookItemId());
            writer.writeVarInt(1); // 1 added component
            writer.writeVarInt(0); // 0 removed components
            writer.writeVarInt(writtenBookContentComponentTypeId());
            writeWrittenBookContentComponent(writer, pages, title, author);
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) {
            // 1.20.5 - 1.20.6 (Byte itemCount, VarInt itemId, VarInt added, VarInt removed, components...)
            writer.writeByte(1); // itemCount is i8
            writer.writeVarInt(writtenBookItemId());
            writer.writeVarInt(1); // 1 added component
            writer.writeVarInt(0); // 0 removed components
            writer.writeVarInt(writtenBookContentComponentTypeId());
            writeWrittenBookContentComponent(writer, pages, title, author);
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13_2)) {
            // 1.13 - 1.13.1: Short itemId, Byte count, Named NBT (NO boolean present)
            writer.writeShort(writtenBookItemId());
            writer.writeByte(1);
            writeWrittenBookNbt(writer, pages, title, author);
        } else {
            // 1.13.2 - 1.20.4 (Boolean present, VarInt itemId, Byte count, NBT tag)
            writer.writeBoolean(true);
            writer.writeVarInt(writtenBookItemId());
            writer.writeByte(1);
            writeWrittenBookNbt(writer, pages, title, author);
        }
        return writer.build();
    }

    private int writtenBookContentComponentTypeId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_1))  return 55;
        if (protocolVersion.getProtocol() >= 774)                        return 53; // 1.21.11
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 46; // 1.21.5 - 1.21.10
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) return 44; // 1.21.2 - 1.21.4
        return 34; // 1.20.5 - 1.21.1
    }

    private void writeWrittenBookContentComponent(PacketWriter writer, java.util.List<String> pages,
                                                   String title, String author) {
        writer.writeString(title);
        writer.writeBoolean(false); // filteredTitle present: false
        writer.writeString(author);
        writer.writeVarInt(0); // generation: ORIGINAL
        writer.writeVarInt(pages.size());
        for (String page : pages) {
            // In 1.20.5+, each page is a RawFilteredPair<Component> where Component is an anonymous NBT tag.
            // The page strings are JSON text components - we must parse them as Adventure Components
            // and then convert to NBT compound so the client renders formatting correctly.
            // Storing the JSON string inside {text: <json>} causes the client to display raw JSON as text.
            net.kyori.adventure.nbt.CompoundBinaryTag pageTag;
            try {
                net.kyori.adventure.text.Component component =
                        net.kyori.adventure.text.serializer.gson.GsonComponentSerializer.gson().deserialize(page);
                pageTag = componentToNbt(component);
            } catch (Exception e) {
                // Fallback: plain text page
                pageTag = net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                        .putString("text", page)
                        .build();
            }
            try (io.netty.buffer.ByteBufOutputStream bbos = new io.netty.buffer.ByteBufOutputStream(writer.getBuf())) {
                net.kyori.adventure.nbt.BinaryTagIO.writer().writeNameless(pageTag, bbos, net.kyori.adventure.nbt.BinaryTagIO.Compression.NONE);
            } catch (Exception e) {
                writer.writeByte(0);
            }
            writer.writeBoolean(false); // filteredContent present: false
        }
        writer.writeBoolean(true); // resolved
    }

    /**
     * Converts an Adventure Component's JSON representation into a Minecraft-compatible
     * NBT CompoundBinaryTag for use as a book page in 1.20.5+ protocol.
     *
     * <p>Minecraft text components in NBT mirror their JSON structure exactly:
     * string fields like "text", "color", "insertion", formatting booleans as bytes (1b/0b),
     * and "extra" as a ListBinaryTag of nested component compounds. We manually convert
     * the Gson JSON tree into this NBT tree so the client renders formatting correctly.
     * We cannot use Adventure's NBTComponentSerializer as it is not published to Maven Central
     * (it is part of Velocity's internal Adventure fork).</p>
     */
    private net.kyori.adventure.nbt.CompoundBinaryTag componentToNbt(net.kyori.adventure.text.Component component) {
        // Serialize to JSON, then parse as a Gson JsonObject and convert to NBT
        String json = net.kyori.adventure.text.serializer.gson.GsonComponentSerializer.gson().serialize(component);
        com.google.gson.JsonObject obj = com.google.gson.JsonParser.parseString(json).getAsJsonObject();
        return jsonObjectToNbt(obj);
    }

    private net.kyori.adventure.nbt.CompoundBinaryTag jsonObjectToNbt(com.google.gson.JsonObject obj) {
        net.kyori.adventure.nbt.CompoundBinaryTag.Builder builder = net.kyori.adventure.nbt.CompoundBinaryTag.builder();
        for (java.util.Map.Entry<String, com.google.gson.JsonElement> entry : obj.entrySet()) {
            String key = entry.getKey();
            // Minecraft NBT component format allows clickEvent or click_event depending on version
            com.google.gson.JsonElement value = entry.getValue();
            if (value.isJsonPrimitive()) {
                com.google.gson.JsonPrimitive prim = value.getAsJsonPrimitive();
                if (prim.isBoolean()) {
                    // bold, italic, underlined, strikethrough, obfuscated → byte 1b / 0b
                    builder.putByte(key, prim.getAsBoolean() ? (byte) 1 : (byte) 0);
                } else if (prim.isNumber()) {
                    builder.putInt(key, prim.getAsInt());
                } else {
                    builder.putString(key, prim.getAsString());
                }
            } else if (value.isJsonArray()) {
                com.google.gson.JsonArray arr = value.getAsJsonArray();
                if ("extra".equals(key) || "with".equals(key)) {
                    net.kyori.adventure.nbt.ListBinaryTag.Builder<net.kyori.adventure.nbt.CompoundBinaryTag> listBuilder =
                            net.kyori.adventure.nbt.ListBinaryTag.builder(net.kyori.adventure.nbt.BinaryTagTypes.COMPOUND);
                    for (com.google.gson.JsonElement elem : arr) {
                        if (elem.isJsonObject()) {
                            listBuilder.add(jsonObjectToNbt(elem.getAsJsonObject()));
                        } else if (elem.isJsonPrimitive()) {
                            // plain string shorthand — wrap in {text: ...}
                            listBuilder.add(net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                                    .putString("text", elem.getAsString()).build());
                        }
                    }
                    builder.put(key, listBuilder.build());
                }
            } else if (value.isJsonObject()) {
                builder.put(key, jsonObjectToNbt(value.getAsJsonObject()));
            }
        }
        return builder.build();
    }

    private void writeWrittenBookNbt(PacketWriter writer, java.util.List<String> pages,
                                      String title, String author) {
        net.kyori.adventure.nbt.ListBinaryTag.Builder<net.kyori.adventure.nbt.StringBinaryTag> builder =
                net.kyori.adventure.nbt.ListBinaryTag.builder(net.kyori.adventure.nbt.BinaryTagTypes.STRING);
        for (String page : pages) {
            builder.add(net.kyori.adventure.nbt.StringBinaryTag.stringBinaryTag(page));
        }
        net.kyori.adventure.nbt.ListBinaryTag pagesTag = builder.build();
        net.kyori.adventure.nbt.CompoundBinaryTag bookTag =
                net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                        .putString("title", title).putString("author", author)
                        .put("pages", pagesTag).putByte("resolved", (byte) 1).build();
        try (io.netty.buffer.ByteBufOutputStream bbos = new io.netty.buffer.ByteBufOutputStream(writer.getBuf())) {
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
                net.kyori.adventure.nbt.BinaryTagIO.writer().writeNameless(bookTag, bbos,
                        net.kyori.adventure.nbt.BinaryTagIO.Compression.NONE);
            } else {
                // <= 1.20.1: root compound is named (empty name)
                net.kyori.adventure.nbt.BinaryTagIO.writer().write(bookTag, bbos,
                        net.kyori.adventure.nbt.BinaryTagIO.Compression.NONE);
            }
        } catch (java.io.IOException e) { throw new RuntimeException("Failed to write written_book NBT", e); }
    }

    @Override
    public ByteBuf createOpenBook() {
        int openBookId = getOpenBookPacketId();
        if (openBookId >= 0) {
            PacketWriter writer = new PacketWriter(openBookId);
            writer.writeVarInt(0); // hand = MAIN_HAND
            return writer.build();
        }
        // 1.13/1.13.2: custom_payload minecraft:book_open
        // In 1.13 vanilla client, the payload for minecraft:book_open is a single byte (or enum) representing hand (0 = MAIN_HAND).
        PacketWriter writer = new PacketWriter(0x19);
        writer.writeString("minecraft:book_open");
        writer.writeByte(0); // hand = MAIN_HAND (Byte)
        return writer.build();
    }

    @Override
    public int getServerDataPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) {
            // In 1.20.5+, enforcesSecureChat was moved directly into JoinGame (and ServerLinks in config).
            // ServerData is not used for chat security in 1.20.5+.
            return -1;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3)) {
            return 0x49; // 1.20.3 - 1.20.4
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
            return 0x47; // 1.20.2
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x45; // 1.19.4 - 1.20.1
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x41; // 1.19.3
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            return 0x42; // 1.19.1 - 1.19.2
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x3F; // 1.19
        }
        return -1; // Not present before 1.19
    }

    @Override
    public ByteBuf createServerData(boolean enforcesSecureChat) {
        int packetId = getServerDataPacketId();
        if (packetId < 0) return null;

        PacketWriter writer = new PacketWriter(packetId);
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3)) {
            // 1.20.3 - 1.20.4: Anonymous NBT compound for MOTD
            // Anonymous compound: type byte 0x0A, then tags, then 0x00 (TAG_End)
            // Empty compound: 0x00 (empty root compound) or empty text component
            CompoundBinaryTag emptyNbt = CompoundBinaryTag.empty();
            try (io.netty.buffer.ByteBufOutputStream bbos = new io.netty.buffer.ByteBufOutputStream(writer.getBuf())) {
                net.kyori.adventure.nbt.BinaryTagIO.writer().writeNameless(emptyNbt, bbos,
                        net.kyori.adventure.nbt.BinaryTagIO.Compression.NONE);
            } catch (java.io.IOException e) {
                writer.writeByte(0x00);
            }
            writer.writeBoolean(false); // has icon
            writer.writeBoolean(enforcesSecureChat);
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            // 1.19.4 - 1.20.2: String motd, Optional<ByteArray> iconBytes, Boolean enforcesSecureChat
            writer.writeString("{\"text\":\"\"}"); // empty text component
            writer.writeBoolean(false);            // has icon
            writer.writeBoolean(enforcesSecureChat);
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            // 1.19.3: Optional<String> motd, Optional<String> icon, Boolean enforcesSecureChat
            writer.writeBoolean(false); // has motd
            writer.writeBoolean(false); // has icon
            writer.writeBoolean(enforcesSecureChat);
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            // 1.19.1 - 1.19.2: Optional<String> motd, Optional<String> icon, Boolean previewsChat, Boolean enforcesSecureChat
            writer.writeBoolean(false); // has motd
            writer.writeBoolean(false); // has icon
            writer.writeBoolean(false); // previewsChat
            writer.writeBoolean(enforcesSecureChat);
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            // 1.19: Optional<String> motd, Optional<String> icon, Boolean previewsChat
            writer.writeBoolean(false); // has motd
            writer.writeBoolean(false); // has icon
            writer.writeBoolean(false); // previewsChat
        }
        return writer.build();
    }
}
