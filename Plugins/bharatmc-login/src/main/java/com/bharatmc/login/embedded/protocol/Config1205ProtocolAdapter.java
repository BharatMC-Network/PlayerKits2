package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;

/**
 * Protocol adapter for Minecraft 1.20.5 - 1.21.1 (protocols 766 - 767).
 * KnownPacks introduced, dimension VarInt index in JoinGame, enforcesSecureChat, NBT component encoding.
 */
public class Config1205ProtocolAdapter extends AbstractProtocolAdapter {

    public Config1205ProtocolAdapter(ProtocolVersion protocolVersion) {
        super(protocolVersion);
    }

    @Override
    public String getCodecResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21)) {
            return "/dimension/codec_1_21.nbt";
        }
        return "/dimension/codec_1_20_5.nbt";
    }

    @Override
    public String getTagsResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21)) {
            return "/dimension/tags_1_21.nbt";
        }
        return "/dimension/tags_1_20_5.nbt";
    }

    @Override
    protected int fallbackJoinGamePacketId() {
        return 0x2B;
    }

    @Override
    public int getOpenScreenPacketId() {
        return 0x33; // open_window in 1.20.5 - 1.21.1 is 0x33
    }

    @Override
    public int getOpenBookPacketId() {
        return 0x32; // open_book in 1.20.5 - 1.21.1 is 0x32
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        return 0x38;
    }

    @Override
    public int getSpawnPositionPacketId() {
        return 0x56;
    }

    @Override
    public int getCenterChunkPacketId() {
        return 0x54;
    }

    @Override
    public int getLevelChunkPacketId() {
        return 0x27;
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        return 0x40;
    }

    @Override
    public int getChangeGameStatePacketId() {
        return 0x22; // game_state_change in 1.20.5 - 1.21.1 is 0x22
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
        writer.writeVarInt(0);               // dimension registry index (0 = overworld)
        writer.writeString("minecraft:overworld"); // levelName
        writer.writeLong(0L);                // hashedSeed
        writer.writeByte(3);                 // gamemode (3 = spectator)
        writer.writeByte(-1);                // previousGamemode (-1 = none)
        writer.writeBoolean(false);          // isDebug
        writer.writeBoolean(true);           // isFlat
        writer.writeBoolean(false);          // has death location
        writer.writeVarInt(0);               // portal cooldown
        writer.writeBoolean(false);          // enforcesSecureChat
        return writer.build();
    }

    @Override
    public int getMapDataPacketId() {
        return 0x2C; // 1.20.5 - 1.21.1 MapData (0x2C)
    }

    @Override
    public int getSpawnEntityPacketId() {
        return 0x01; // 1.20.5 - 1.21.1 Spawn Entity
    }

    @Override
    public int getEntityMetadataPacketId() {
        return 0x58; // 1.20.5 - 1.21.1 Entity Metadata
    }

    @Override
    public int getItemFrameEntityTypeId() {
        return 60; // 1.20.5 - 1.21.1 Item Frame Entity ID
    }

    @Override
    public int getInitializeWorldBorderPacketId() {
        return 0x25;
    }

    @Override
    public int getUpdateTimePacketId() {
        return 0x64;
    }

    @Override
    public int getChunkBatchStartPacketId() {
        return 0x0D; // 1.20.5 - 1.21.1 ChunkBatchStart (0x0D)
    }

    @Override
    public int getChunkBatchFinishedPacketId() {
        return 0x0C; // 1.20.5 - 1.21.1 ChunkBatchFinished (0x0C)
    }

    @Override
    public int getConfirmTeleportationPacketId() {
        return 0x00;
    }

    @Override
    public int getChunkBatchReceivedPacketId() {
        return 0x08; // 1.20.5 - 1.21.1 ChunkBatchReceived (0x08)
    }
}
