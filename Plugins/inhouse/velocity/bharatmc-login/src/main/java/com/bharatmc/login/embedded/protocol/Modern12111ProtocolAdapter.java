package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;

/**
 * Protocol adapter for Minecraft 1.21.9 - 1.21.11 (protocols 773 - 774).
 * Packet IDs: JoinGame 0x30, OpenScreen 0x39, PlayerAbilities 0x3E, Position 0x46,
 * SetCenterChunk 0x5E, SpawnPosition 0x61, EntityMetadata 0x63, HeldItemSlot 0x69, UpdateTime 0x71.
 */
public class Modern12111ProtocolAdapter extends AbstractProtocolAdapter {

    public Modern12111ProtocolAdapter(ProtocolVersion protocolVersion) {
        super(protocolVersion);
    }

    @Override
    public String getCodecResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_11)) {
            return "/dimension/codec_1_21_11.nbt";
        }
        return "/dimension/codec_1_21_9.nbt";
    }

    @Override
    public String getTagsResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_11)) {
            return "/dimension/tags_1_21_11.nbt";
        }
        return "/dimension/tags_1_21_9.nbt";
    }

    @Override
    protected int fallbackJoinGamePacketId() {
        return 0x30;
    }

    @Override
    public int getOpenScreenPacketId() {
        return 0x39; // open_window in 1.21.9 - 1.21.11 is 0x39
    }

    @Override
    public int getOpenBookPacketId() {
        return 0x38; // open_book for 1.21.9 - 1.21.11
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        return 0x3E; // abilities
    }

    @Override
    public int getSpawnPositionPacketId() {
        return 0x61;
    }

    @Override
    public int getCenterChunkPacketId() {
        return 0x5E; // Set Center Chunk (Update View Position) — 1.21.9–1.21.11
    }

    @Override
    public int getLevelChunkPacketId() {
        return 0x2C; // Level Chunk with Light — 1.21.9–1.21.11
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        return 0x46;
    }

    @Override
    public int getChangeGameStatePacketId() {
        return 0x26; // game_event (ChangeGameState) in 1.21.9 - 1.21.11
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
    public int getMapDataPacketId() { return 0x31; }

    @Override
    public int getSpawnEntityPacketId() { return 0x01; }

    @Override
    public int getEntityMetadataPacketId() { return 0x63; }

    @Override
    public int getItemFrameEntityTypeId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_11) ? 73 : 72;
    }

    @Override
    public int getInitializeWorldBorderPacketId() { return 0x2A; } // initialize_world_border

    @Override
    public int getUpdateTimePacketId() { return 0x71; } // update_time

    @Override
    public int getChunkBatchStartPacketId() {
        return 0x0C; // 1.21.9 - 1.21.11 ChunkBatchStart (0x0C; 0x0D is chunks_biomes)
    }

    @Override
    public int getChunkBatchFinishedPacketId() {
        return 0x0B; // 1.21.9 - 1.21.11 ChunkBatchFinished (0x0B)
    }

    @Override
    public int getConfirmTeleportationPacketId() {
        return 0x00;
    }

    @Override
    public int getChunkBatchReceivedPacketId() {
        return 0x09; // 1.21.9 - 1.21.11 ChunkBatchReceived (0x09)
    }
}
