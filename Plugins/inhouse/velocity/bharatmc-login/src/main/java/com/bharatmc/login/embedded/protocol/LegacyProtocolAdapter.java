package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;

/**
 * Protocol adapter for Minecraft 1.7.2 - 1.7.10 (protocols 4 - 5).
 */
public class LegacyProtocolAdapter extends AbstractProtocolAdapter {

    public LegacyProtocolAdapter(ProtocolVersion protocolVersion) {
        super(protocolVersion);
    }

    @Override
    public String getCodecResource() {
        return null;
    }

    @Override
    public String getTagsResource() {
        return null;
    }

    @Override
    protected int fallbackJoinGamePacketId() {
        return 0x01;
    }

    @Override
    public int getOpenScreenPacketId() {
        return 0x2D;
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        return 0x39;
    }

    @Override
    public int getSpawnPositionPacketId() {
        return 0x05;
    }

    @Override
    public int getCenterChunkPacketId() {
        return 0; // Not used
    }

    @Override
    public int getLevelChunkPacketId() {
        return 0x21; // 1.7.2 chunk data
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        return 0x08;
    }

    @Override
    public ByteBuf createJoinGame() {
        PacketWriter writer = new PacketWriter(getJoinGamePacketId());
        writer.writeInt(1);       // Entity ID
        writer.writeByte(3);      // Gamemode (3 = spectator in MC, or 3 = adventure in 1.7)
        writer.writeByte(0);      // Dimension (0 = overworld)
        writer.writeByte(0);      // Difficulty (0 = peaceful)
        writer.writeByte(20);     // Max players
        writer.writeString("flat"); // Level type
        return writer.build();
    }

    @Override
    public int getChangeGameStatePacketId() {
        return 0x2B;
    }

    @Override
    public int getMapDataPacketId() {
        return 0x34;
    }

    @Override
    public int getSpawnEntityPacketId() {
        return 0x0E;
    }

    @Override
    public int getEntityMetadataPacketId() {
        return 0x1C;
    }

    @Override
    public int getUpdateTimePacketId() {
        return 0x03;
    }
}
