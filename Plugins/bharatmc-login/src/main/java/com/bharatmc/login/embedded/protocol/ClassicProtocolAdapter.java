package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;

/**
 * Protocol adapter for Minecraft 1.8.x - 1.13.2 (protocols 47 - 404).
 */
public class ClassicProtocolAdapter extends AbstractProtocolAdapter {

    public ClassicProtocolAdapter(ProtocolVersion protocolVersion) {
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
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x01;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x23;
        } else {
            return 0x25;
        }
    }

    @Override
    public int getOpenScreenPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x2D;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x13;
        } else {
            return 0x14;
        }
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x39;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_12_1)) {
            return 0x2B;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x2C;
        } else {
            return 0x2E;
        }
    }

    @Override
    public int getSpawnPositionPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x05;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_12)) {
            return 0x43;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_12_1)) {
            return 0x45;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x46;
        } else {
            return 0x49;
        }
    }

    @Override
    public int getCenterChunkPacketId() {
        return 0; // Not used before 1.14
    }

    @Override
    public int getLevelChunkPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x21; // 1.8
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x20; // 1.9 - 1.12.2
        } else {
            return 0x22; // 1.13
        }
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x08;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_12_1)) {
            return 0x2E;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x2F;
        } else {
            return 0x32;
        }
    }

    @Override
    public ByteBuf createJoinGame() {
        PacketWriter writer = new PacketWriter(getJoinGamePacketId());
        writer.writeInt(1);                 // Entity ID
        writer.writeByte(3);                // Gamemode (spectator = 3)
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9_1)) {
            writer.writeByte(0);            // Dimension byte (0 = overworld)
        } else {
            writer.writeInt(0);             // Dimension int (0 = overworld)
        }
        writer.writeByte(0);                // Difficulty (0 = peaceful)
        writer.writeByte(20);               // Max players
        writer.writeString("flat");         // Level type
        writer.writeBoolean(true);          // Reduced debug info
        return writer.build();
    }

    @Override
    public int getChangeGameStatePacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x2B; // 1.8
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x1E; // 1.9 - 1.12.2
        } else {
            return 0x20; // 1.13 - 1.13.2
        }
    }

    @Override
    public int getMapDataPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x34; // 1.8
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x24; // 1.9 - 1.12.2
        } else {
            return 0x26; // 1.13 - 1.13.2
        }
    }

    @Override
    public int getSpawnEntityPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x0E; // 1.8 Spawn Object
        } else {
            return 0x00; // 1.9 - 1.13.2
        }
    }

    @Override
    public int getEntityMetadataPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x1C; // 1.8
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x3C; // 1.9 - 1.12.2
        } else {
            return 0x3F; // 1.13 - 1.13.2
        }
    }

    @Override
    public int getUpdateTimePacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            return 0x03; // 1.8
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_13)) {
            return 0x44; // 1.9 - 1.12.2
        } else {
            return 0x46; // 1.13 - 1.13.2
        }
    }

    @Override
    public int getItemFrameEntityTypeId() {
        return 71; // 1.8 - 1.13.2 Object type 71
    }
}
