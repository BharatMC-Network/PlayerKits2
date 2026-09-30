package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;

/**
 * Protocol adapter for Minecraft 26.x (protocols 775 - 777).
 * JoinGame 0x31 / 0x32, OpenScreen 0x38, PlayerAbilities 0x40, Position 0x48, Spawn 0x61.
 */
public class Modern26xProtocolAdapter extends AbstractProtocolAdapter {

    public Modern26xProtocolAdapter(ProtocolVersion protocolVersion) {
        super(protocolVersion);
    }

    @Override
    public String getCodecResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_2)) {
            return "/dimension/codec_26_2.nbt";
        }
        return "/dimension/codec_26_1.nbt";
    }

    @Override
    public String getTagsResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_2)) {
            return "/dimension/tags_26_2.nbt";
        }
        return "/dimension/tags_26_1.nbt";
    }

    @Override
    protected int fallbackJoinGamePacketId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_2) ? 0x32 : 0x31;
    }

    @Override
    public int getOpenScreenPacketId() {
        return 0x38;
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        return 0x40;
    }

    @Override
    public int getSpawnPositionPacketId() {
        return 0x61;
    }

    @Override
    public int getCenterChunkPacketId() {
        return 0x5E;
    }

    @Override
    public int getLevelChunkPacketId() {
        return 0x2D;
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        return 0x48;
    }

    @Override
    public int getChangeGameStatePacketId() {
        return 0x29;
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
        writer.writeByte(1);                 // gamemode (1 = creative)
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
        writer.writeDouble(0.5);             // X
        writer.writeDouble(64.0);           // Y
        writer.writeDouble(0.5);             // Z
        writer.writeDouble(0.0);             // delta X
        writer.writeDouble(0.0);             // delta Y
        writer.writeDouble(0.0);             // delta Z
        writer.writeFloat(0.0f);             // Yaw
        writer.writeFloat(0.0f);             // Pitch
        writer.writeInt(0x00);               // flags: 32-bit int (0x00 = absolute)
        writer.writeVarInt(teleportId);
        return writer.build();
    }
}
