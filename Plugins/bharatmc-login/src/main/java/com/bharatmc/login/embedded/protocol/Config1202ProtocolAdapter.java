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
        return 0x2E;
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        return 0x36;
    }

    @Override
    public int getSpawnPositionPacketId() {
        return 0x54;
    }

    @Override
    public int getCenterChunkPacketId() {
        // 1.20.2 = 0x50, 1.20.3 = 0x52
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_3) ? 0x52 : 0x50;
    }

    @Override
    public int getLevelChunkPacketId() {
        return 0x25; // same for 1.20.2 and 1.20.3+
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        return 0x3E;
    }

    @Override
    public int getChangeGameStatePacketId() {
        return 0x21;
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
}
