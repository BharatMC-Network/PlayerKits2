package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;

/**
 * Protocol adapter for Minecraft 1.21.2 - 1.21.8 (protocols 768 - 772).
 * seaLevel VarInt in JoinGame, delta velocity doubles in PlayerPositionAndLook.
 */
public class Modern1212ProtocolAdapter extends AbstractProtocolAdapter {

    public Modern1212ProtocolAdapter(ProtocolVersion protocolVersion) {
        super(protocolVersion);
    }

    @Override
    public String getCodecResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_7)) {
            return "/dimension/codec_1_21_7.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_6)) {
            return "/dimension/codec_1_21_6.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) {
            return "/dimension/codec_1_21_5.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) {
            return "/dimension/codec_1_21_4.nbt";
        }
        return "/dimension/codec_1_21_2.nbt";
    }

    @Override
    public String getTagsResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_7)) {
            return "/dimension/tags_1_21_7.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_6)) {
            return "/dimension/tags_1_21_6.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) {
            return "/dimension/tags_1_21_5.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) {
            return "/dimension/tags_1_21_4.nbt";
        }
        return "/dimension/tags_1_21_2.nbt";
    }

    @Override
    protected int fallbackJoinGamePacketId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x2B : 0x2C;
    }

    @Override
    public int getOpenScreenPacketId() {
        // 1.21.2 - 1.21.4 = 0x35; in 1.21.5 - 1.21.8 = 0x34
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x34 : 0x35;
    }

    @Override
    public int getOpenBookPacketId() {
        // 1.21.2 - 1.21.4 = 0x34; in 1.21.5 - 1.21.8 = 0x33
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x33 : 0x34;
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        // 1.21.2 - 1.21.4 = 0x3A; in 1.21.5 - 1.21.8 = 0x39
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x39 : 0x3A;
    }

    @Override
    public int getSpawnPositionPacketId() {
        // 1.21.2 - 1.21.4 = 0x5B; in 1.21.5 - 1.21.8 = 0x5A
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x5A : 0x5B;
    }

    @Override
    public int getCenterChunkPacketId() {
        // 1.21.2 - 1.21.4 = 0x58; in 1.21.5 - 1.21.8 = 0x57
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x57 : 0x58;
    }

    @Override
    public int getLevelChunkPacketId() {
        // 1.21.2 - 1.21.4 = 0x28; in 1.21.5 - 1.21.8 = 0x27
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x27 : 0x28;
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        // 1.21.2 - 1.21.4 = 0x42; in 1.21.5 - 1.21.8 = 0x41
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x41 : 0x42;
    }

    @Override
    public int getChangeGameStatePacketId() {
        // 1.21.2 - 1.21.4 = 0x23 (0x22 is unload_chunk!); 1.21.5 - 1.21.8 = 0x22
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x22 : 0x23;
    }

    @Override
    public ByteBuf createJoinGame() {
        PacketWriter writer = new PacketWriter(getJoinGamePacketId());
        writer.writeInt(1);                  // Entity ID
        writer.writeBoolean(false);          // isHardcore
        writer.writeVarInt(1);               // dimension-names array length
        writer.writeString("minecraft:overworld");
        writer.writeVarInt(20);              // maxPlayers
        writer.writeVarInt(2);               // viewDistance
        writer.writeVarInt(2);               // simulationDistance
        writer.writeBoolean(true);           // reducedDebugInfo
        writer.writeBoolean(true);           // showRespawnScreen
        writer.writeBoolean(false);          // doLimitedCrafting
        writer.writeVarInt(0);               // dimension registry index
        writer.writeString("minecraft:overworld"); // levelName
        writer.writeLong(0L);                // hashedSeed
        writer.writeByte(3);                 // gamemode (3 = spectator)
        writer.writeByte(-1);                // previousGamemode (-1 = none)
        writer.writeBoolean(false);          // isDebug
        writer.writeBoolean(true);           // isFlat
        writer.writeBoolean(false);          // has death location
        writer.writeVarInt(0);               // portal cooldown
        writer.writeVarInt(63);              // seaLevel
        writer.writeBoolean(false);          // enforcesSecureChat
        return writer.build();
    }

    @Override
    public ByteBuf createPlayerPositionAndLook(int teleportId) {
        PacketWriter writer = new PacketWriter(getPlayerPositionAndLookPacketId());
        writer.writeVarInt(teleportId);      // In 1.21.2+, teleportId comes FIRST!
        writer.writeDouble(0.5);             // X
        writer.writeDouble(64.0);            // Y
        writer.writeDouble(0.5);             // Z
        writer.writeDouble(0.0);             // delta X
        writer.writeDouble(0.0);             // delta Y
        writer.writeDouble(0.0);             // delta Z
        writer.writeFloat(0.0f);             // Yaw (0.0 = looking South towards Z=6.0 presentation)
        writer.writeFloat(0.0f);             // Pitch (0.0 = horizontal)
        writer.writeInt(0x00);               // flags: 32-bit int (0x00 = absolute coordinates and angles)
        return writer.build();
    }

    @Override
    public int getMapDataPacketId() {
        // 1.21.2 - 1.21.4 = 0x2D; in 1.21.5 - 1.21.8 = 0x2C
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x2C : 0x2D;
    }

    @Override
    public int getSpawnEntityPacketId() {
        return 0x01; // 1.21.2 - 1.21.8 Spawn Entity
    }

    @Override
    public int getEntityMetadataPacketId() {
        // 1.21.2 - 1.21.4 = 0x5D; in 1.21.5 - 1.21.8 = 0x5C
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x5C : 0x5D;
    }

    @Override
    public int getItemFrameEntityTypeId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_6)) return 71; // 1.21.6 - 1.21.8
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) return 70; // 1.21.4 - 1.21.5
        return 71; // 1.21.2 - 1.21.3
    }

    @Override
    public int getInitializeWorldBorderPacketId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x25 : 0x26;
    }

    @Override
    public int getUpdateTimePacketId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x6A : 0x6B;
    }

    @Override
    public int getHeldItemSlotPacketId() {
        // 1.21.2 - 1.21.4 = 0x63; in 1.21.5 - 1.21.8 = 0x62
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x62 : 0x63;
    }

    @Override
    public int getSetSlotPacketId() {
        // 1.21.2 - 1.21.4 = 0x15; in 1.21.5 - 1.21.8 = 0x14
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x14 : 0x15;
    }

    @Override
    public int getPlayerCommandPacketId() {
        // 1.21.2 - 1.21.3 = 0x27; in 1.21.4 - 1.21.8 = 0x28
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4) ? 0x28 : 0x27;
    }

    @Override
    public int getPlayerInputPacketId() {
        // 1.21.2 - 1.21.3 = 0x28; in 1.21.4 - 1.21.8 = 0x29
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4) ? 0x29 : 0x28;
    }

    @Override
    public int getPlayerDiggingPacketId() {
        // 1.21.2 - 1.21.3 = 0x26; in 1.21.4 - 1.21.8 = 0x27
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4) ? 0x27 : 0x26;
    }

    @Override
    public int getUseItemPacketId() {
        // 1.21.2 - 1.21.3 = 0x3B; 1.21.4 = 0x3D; in 1.21.5 - 1.21.8 = 0x3F
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) return 0x3F;
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) return 0x3D;
        return 0x3B;
    }

    @Override
    public int getChunkBatchStartPacketId() {
        // 1.21.2 - 1.21.4: 0x0D; in 1.21.5 - 1.21.8: 0x0C (boss_bar was removed or shifted)
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x0C : 0x0D;
    }

    @Override
    public int getChunkBatchFinishedPacketId() {
        // 1.21.2 - 1.21.4: 0x0C; in 1.21.5 - 1.21.8: 0x0B
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_5) ? 0x0B : 0x0C;
    }

    @Override
    public int getConfirmTeleportationPacketId() {
        return 0x00;
    }

    @Override
    public int getChunkBatchReceivedPacketId() {
        return 0x09; // 1.21.2 - 1.21.8 ChunkBatchReceived (0x09)
    }
}
