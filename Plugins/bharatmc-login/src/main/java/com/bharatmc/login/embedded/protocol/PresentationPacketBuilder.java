package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import java.util.UUID;

public class PresentationPacketBuilder {

    public static ByteBuf createMapDataPacket(ProtocolVersion version, int packetId, int mapId, byte[] mapData) {
        PacketWriter writer = new PacketWriter(packetId);
        writer.writeVarInt(mapId);
        writer.writeByte(0); // scale

        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            writer.writeBoolean(true); // locked
            writer.writeBoolean(false); // has icons
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_14)) {
            writer.writeBoolean(true); // locked
            writer.writeBoolean(false); // tracking position
            writer.writeVarInt(0); // icons count
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_9)) {
            writer.writeBoolean(false); // tracking position
            writer.writeVarInt(0); // icons count
        } else {
            writer.writeVarInt(0); // icons count
        }

        writer.writeByte(128); // columns
        if (version.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
            // older versions?
            writer.writeByte(128); // rows
            writer.writeByte(0); // x offset
            writer.writeByte(0); // z offset
            writer.writeVarInt(mapData.length);
            writer.writeBytes(mapData);
        } else {
            writer.writeByte(128); // rows
            writer.writeByte(0); // x offset
            writer.writeByte(0); // z offset
            writer.writeVarInt(mapData.length);
            writer.writeBytes(mapData);
        }
        return writer.build();
    }

    public static ByteBuf createItemFrameSpawnPacket(ProtocolVersion version, int packetId, int entityId, double x, double y, double z, int facing) {
        PacketWriter writer = new PacketWriter(packetId);
        writer.writeVarInt(entityId);

        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) { // 1.21.2+ format (Protocol 768+)
            writer.writeUuid(new UUID(0, entityId));
            writer.writeVarInt(73); // Item Frame ID for 1.21.11 is 73
            writer.writeDouble(x);
            writer.writeDouble(y);
            writer.writeDouble(z);
            writer.writeByte(0); // lpVec3 zero velocity encoding (1 byte 0x00)
            writer.writeByte(0); // pitch
            writer.writeByte(0); // yaw
            writer.writeByte(0); // head yaw
            writer.writeVarInt(facing); // data
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            writer.writeUuid(new UUID(0, entityId));
            writer.writeVarInt(71); // Actually Item Frame entity ID varies heavily here! We should just give them the map in hand.
            writer.writeDouble(x);
            writer.writeDouble(y);
            writer.writeDouble(z);
            writer.writeByte(0);
            writer.writeByte(0);
            writer.writeInt(facing);
            writer.writeShort(0);
            writer.writeShort(0);
            writer.writeShort(0);
        } else {
            // 1.8 - 1.13 uses Spawn Object (packet 0x0E)
            writer.writeByte(71); // type
            writer.writeInt((int)(x * 32.0D));
            writer.writeInt((int)(y * 32.0D));
            writer.writeInt((int)(z * 32.0D));
            writer.writeByte(0); // pitch
            writer.writeByte(0); // yaw
            writer.writeInt(facing); // data
            if (facing > 0) {
                writer.writeShort(0);
                writer.writeShort(0);
                writer.writeShort(0);
            }
        }
        return writer.build();
    }

    public static ByteBuf createItemFrameMetadataPacket(ProtocolVersion version, int packetId, int entityId, int mapId) {
        PacketWriter writer = new PacketWriter(packetId);
        writer.writeVarInt(entityId);
        
        int itemIndex = 8;
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            itemIndex = 8;
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_13)) {
            itemIndex = 7;
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_9)) {
            itemIndex = 6;
        } else {
            itemIndex = 8;
        }

        if (version.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            // 1.8 metadata format
            writer.writeByte(itemIndex | (5 << 5)); // type 5 (ItemStack)
            writer.writeShort(358); // Map item ID (358)
            writer.writeByte(1);
            writer.writeShort(mapId);
            writer.writeByte(0); // NBT end
            writer.writeByte(127); // end metadata
        } else {
            writer.writeByte(itemIndex);
            
            // Type index for SLOT
            int slotType = 6;
            if (version.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) slotType = 8;
            else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_13)) slotType = 6;
            else slotType = 5;
            
            // In 1.21.2+, ItemStack is type 7
            if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) {
                slotType = 7;
            }
            
            writer.writeVarInt(slotType);
            
            // ItemStack Payload
            if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) {
                writer.writeVarInt(1); // count
                writer.writeVarInt(1104); // filled_map item ID for 1.21.11
                writer.writeVarInt(1); // 1 added component
                writer.writeVarInt(0); // 0 removed components
                writer.writeVarInt(44); // map_id component type
                writer.writeVarInt(mapId); // map_id value
            } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_13)) {
                writer.writeBoolean(true); // present
                writer.writeVarInt(version.noLessThan(ProtocolVersion.MINECRAFT_1_21) ? 822 : 733); // Filled map ID
                writer.writeByte(1); // count
                // We're omitting NBT for older versions as per prior logic (todo for older versions)
            }
            writer.writeByte(255); // end metadata
        }
        return writer.build();
    }
}
