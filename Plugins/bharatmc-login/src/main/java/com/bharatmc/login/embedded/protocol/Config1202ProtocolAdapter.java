package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;

/**
 * Protocol adapter for Minecraft 1.20.2 - 1.20.4 (protocols 764 - 765).
 * Introduces CONFIGURATION state, string dimension identifier in JoinGame.
 */
public class Config1202ProtocolAdapter extends AbstractProtocolAdapter {

    public Config1202ProtocolAdapter(ProtocolVersion protocolVersion) {
        super(protocolVersion);
    }

    @Override
    public String getCodecResource() {
        return "/dimension/codec_1_20.nbt";
    }

    @Override
    public String getTagsResource() {
        return "/dimension/tags_1_20_5.nbt";
    }

    @Override
    protected int fallbackJoinGamePacketId() {
        return 0x29;
    }

    @Override
    public int getOpenScreenPacketId() {
        return 0x31; // open_window in 1.20.2 - 1.20.4 is 0x31
    }

    @Override
    public int getOpenBookPacketId() {
        return 0x30; // open_book in 1.20.2 - 1.20.4 is 0x30
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        return 0x36;
    }

    @Override
    public int getSpawnPositionPacketId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3) ? 0x54 : 0x52;
    }

    @Override
    public int getCenterChunkPacketId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3) ? 0x52 : 0x50;
    }

    @Override
    public int getLevelChunkPacketId() {
        return 0x25;
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        return 0x3E;
    }

    @Override
    public int getChangeGameStatePacketId() {
        return 0x20; // game_state_change in 1.20.2 - 1.20.4 is 0x20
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
        writer.writeString("minecraft:overworld"); // dimension type identifier in 1.20.2 - 1.20.4
        writer.writeString("minecraft:overworld"); // levelName
        writer.writeLong(0L);                // hashedSeed
        writer.writeByte(3);                 // gamemode (3 = spectator)
        writer.writeByte(-1);                // previousGamemode (-1 = none)
        writer.writeBoolean(false);          // isDebug
        writer.writeBoolean(true);           // isFlat
        writer.writeBoolean(false);          // has death location
        writer.writeVarInt(0);               // portal cooldown
        return writer.build();
    }

    @Override
    public int getMapDataPacketId() {
        return 0x2A; // 1.20.2 - 1.20.4 MapData is 0x2A
    }

    @Override
    public int getSpawnEntityPacketId() {
        return 0x01; // 1.20.2 - 1.20.4 Spawn Entity
    }

    @Override
    public int getEntityMetadataPacketId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3) ? 0x56 : 0x54;
    }

    @Override
    public int getItemFrameEntityTypeId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3) ? 57 : 56;
    }

    @Override
    public int getInitializeWorldBorderPacketId() {
        return 0x23;
    }

    @Override
    public int getUpdateTimePacketId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3) ? 0x62 : 0x60;
    }

    @Override
    public int getChunkBatchStartPacketId() {
        return 0x0D; // 1.20.2 - 1.20.4 ChunkBatchStart (0x0D)
    }

    @Override
    public int getChunkBatchFinishedPacketId() {
        return 0x0C; // 1.20.2 - 1.20.4 ChunkBatchFinished (0x0C)
    }

    @Override
    public int getConfirmTeleportationPacketId() {
        return 0x00;
    }

    @Override
    public int getChunkBatchReceivedPacketId() {
        return 0x07; // 1.20.2 - 1.20.4 ChunkBatchReceived (0x07)
    }
}
