package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;

/**
 * Protocol adapter for Minecraft 1.21.9 - 1.21.11 (protocols 773 - 774).
 * Shifted packet IDs: JoinGame 0x30, OpenScreen 0x36, PlayerAbilities 0x3E, Position 0x46, Spawn 0x5F.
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
        return 0x36;
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        return 0x3E;
    }

    @Override
    public int getSpawnPositionPacketId() {
        return 0x5F;
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        return 0x46;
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
        writer.writeDouble(0.5);             // X
        writer.writeDouble(400.0);           // Y
        writer.writeDouble(0.5);             // Z
        writer.writeDouble(0.0);             // delta X
        writer.writeDouble(0.0);             // delta Y
        writer.writeDouble(0.0);             // delta Z
        writer.writeFloat(0.0f);             // Yaw
        writer.writeFloat(0.0f);             // Pitch
        writer.writeInt(0x08);               // flags: 32-bit int (0x08 = relative Y)
        writer.writeVarInt(teleportId);
        return writer.build();
    }
}
