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

    public static ByteBuf createItemFrameSpawnPacket(ProtocolVersion version, int packetId, int entityId, int entityTypeId, double x, double y, double z, int facing) {
        PacketWriter writer = new PacketWriter(packetId);
        writer.writeVarInt(entityId);

        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_9)) {
            // 1.21.9+ format (Protocol 773+):
            // entityId VarInt, uuid UUID, type VarInt, x Double, y Double, z Double,
            // velocity lpVec3, pitch Angle, yaw Angle, headPitch Angle, objectData VarInt
            // NOTE: velocity comes BEFORE pitch/yaw — changed in 1.21.9
            writer.writeUuid(new UUID(0, entityId));
            writer.writeVarInt(entityTypeId > 0 ? entityTypeId : 73);
            writer.writeDouble(x);
            writer.writeDouble(y);
            writer.writeDouble(z);
            writer.writeByte(0); // lpVec3 zero velocity: VarInt 0 = (0,0,0)
            byte yawAngle = getYawAngleForFacing(facing);
            writer.writeByte(0); // pitch
            writer.writeByte(yawAngle); // yaw
            writer.writeByte(yawAngle); // headPitch
            writer.writeVarInt(facing); // objectData (facing direction)
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            // 1.19 - 1.21.8:
            // entityId VarInt, uuid UUID, type VarInt, x Double, y Double, z Double, pitch Angle, yaw Angle, headYaw Angle, data VarInt, velocity 3x short
            byte yawAngle = getYawAngleForFacing(facing);
            writer.writeUuid(new UUID(0, entityId));
            writer.writeVarInt(entityTypeId > 0 ? entityTypeId : (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_2) ? 73 : 71));
            writer.writeDouble(x);
            writer.writeDouble(y);
            writer.writeDouble(z);
            writer.writeByte(0); // pitch
            writer.writeByte(yawAngle); // yaw
            writer.writeByte(yawAngle); // head yaw
            writer.writeVarInt(facing); // data (facing direction)
            writer.writeShort(0);
            writer.writeShort(0);
            writer.writeShort(0);
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            // 1.15 - 1.18.2:
            // entityId VarInt, uuid UUID, type VarInt, x Double, y Double, z Double, pitch Angle, yaw Angle, data Int, velocity 3x short
            byte yawAngle = getYawAngleForFacing(facing);
            writer.writeUuid(new UUID(0, entityId));
            writer.writeVarInt(entityTypeId > 0 ? entityTypeId : 44);
            writer.writeDouble(x);
            writer.writeDouble(y);
            writer.writeDouble(z);
            writer.writeByte(0); // pitch
            writer.writeByte(yawAngle); // yaw
            writer.writeInt(facing); // data (facing)
            writer.writeShort(0);
            writer.writeShort(0);
            writer.writeShort(0);
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_14)) {
            // 1.14 - 1.14.4:
            // entityId VarInt, uuid UUID, type VarInt, x Double, y Double, z Double, pitch Angle, yaw Angle, data Int, velocity 3x short
            byte yawAngle = getYawAngleForFacing(facing);
            writer.writeUuid(new UUID(0, entityId));
            writer.writeVarInt(entityTypeId > 0 ? entityTypeId : 39);
            writer.writeDouble(x);
            writer.writeDouble(y);
            writer.writeDouble(z);
            writer.writeByte(0); // pitch
            writer.writeByte(yawAngle); // yaw
            writer.writeInt(facing); // data (facing)
            writer.writeShort(0);
            writer.writeShort(0);
            writer.writeShort(0);
        } else {
            // 1.13 - 1.13.2 (Spawn Object / Non-living):
            // entityId VarInt, uuid UUID, type Byte, x Double, y Double, z Double, pitch Angle, yaw Angle, data Int, velocity 3x short
            byte yawAngle = getYawAngleForFacing(facing);
            writer.writeUuid(new UUID(0, entityId));
            writer.writeByte(entityTypeId > 0 ? entityTypeId : 71); // type 71 = item frame
            writer.writeDouble(x);
            writer.writeDouble(y);
            writer.writeDouble(z);
            writer.writeByte(0); // pitch
            writer.writeByte(yawAngle); // yaw
            writer.writeInt(facing); // data
            writer.writeShort(0);
            writer.writeShort(0);
            writer.writeShort(0);
        }
        return writer.build();
    }

    private static byte getYawAngleForFacing(int facing) {
        // Minecraft angle byte: angleDegrees * 256 / 360
        // Facing 2 = North (180 deg) -> 128 (or -128)
        // Facing 3 = South (0 deg) -> 0
        // Facing 4 = West (90 deg) -> 64
        // Facing 5 = East (270 deg) -> -64
        switch (facing) {
            case 2: return (byte) 128; // North
            case 3: return (byte) 0;   // South
            case 4: return (byte) 64;  // West
            case 5: return (byte) -64; // East
            default: return (byte) 0;
        }
    }

    public static ByteBuf createItemFrameMetadataPacket(ProtocolVersion version, int packetId, int entityId, int mapId) {
        return createItemFrameMetadataPacket(version, packetId, entityId, mapId, 2);
    }

    public static ByteBuf createItemFrameMetadataPacket(ProtocolVersion version, int packetId, int entityId, int mapId, int facing) {
        PacketWriter writer = new PacketWriter(packetId);
        writer.writeVarInt(entityId);

        // Entry 0: shared_flags (Byte)
        // bit 5 (0x20) = invisible (hides the wooden item frame border so map tiles tile seamlessly without border lines)
        // NOTE: bit 6 (0x40 = glowing) is omitted because glowing creates bright outline bounding boxes that tear adjacent maps
        writer.writeByte(0); // index 0: shared_flags
        writer.writeVarInt(0); // type 0 = byte
        writer.writeByte(0x20); // 0x20 = invisible entity

        // Determine metadata index and serializer type
        int itemIndex;
        int slotTypeId;

        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) {
            // 1.21.4+ (Protocol >= 769):
            // Field 8: Direction (type 12 = direction enum: 0=Down, 1=Up, 2=North, 3=South, 4=West, 5=East)
            // Field 9: ItemStack (type 7 = item_stack)
            writer.writeByte(8);        // index 8
            writer.writeVarInt(12);     // type 12 (direction)
            writer.writeVarInt(facing); // value (facing direction)

            itemIndex = 9;
            slotTypeId = 7;
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            // 1.17 - 1.21.3: field 8 is ItemStack
            itemIndex = 8;
            slotTypeId = (version.noLessThan(ProtocolVersion.MINECRAFT_1_19)) ? 7 : 6;
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_14)) {
            // 1.14 - 1.16.5: field 7 is ItemStack
            itemIndex = 7;
            slotTypeId = 6;
        } else {
            // 1.13 - 1.13.2: field 6 is ItemStack (type 6 = OptItemStack)
            itemIndex = 6;
            slotTypeId = 6;
        }

        // Map Item ID lookup across eras (minecraft:filled_map)
        int mapItemId;
        if (version.noLessThan(ProtocolVersion.MINECRAFT_26_1))        mapItemId = 1105;
        else if (version.getProtocol() >= 773)                         mapItemId = 1104; // 1.21.9 - 1.21.11
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_6)) mapItemId = 1059; // 1.21.6 - 1.21.8
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) mapItemId = 1042; // 1.21.5
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) mapItemId = 1031; // 1.21.4
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) mapItemId = 1022; // 1.21.2 - 1.21.3
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) mapItemId = 982;  // 1.20.5 - 1.21.1
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_20_3)) mapItemId = 979;  // 1.20.3 - 1.20.4
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_20))   mapItemId = 941;  // 1.20 - 1.20.2
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) mapItemId = 937;  // 1.19.4
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) mapItemId = 914;  // 1.19.3
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_19))   mapItemId = 886;  // 1.19 - 1.19.2
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_17))   mapItemId = 847;  // 1.17 - 1.18.2
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_16))   mapItemId = 733;  // 1.16 - 1.16.5
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_14))   mapItemId = 671;  // 1.14 - 1.15.2
        else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_13_2)) mapItemId = 613;  // 1.13.2
        else mapItemId = 608; // 1.13 - 1.13.1 filled_map

        // Write entry header: index (Unsigned Byte), type (VarInt)
        writer.writeByte(itemIndex);
        writer.writeVarInt(slotTypeId);

        // Encode ItemStack according to network era
        if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_4)) {
            // 1.21.4+ (item count VarInt, item id VarInt, added components VarInt, removed components VarInt, components...)
            int mapIdComponentType;
            if (version.noLessThan(ProtocolVersion.MINECRAFT_26_1)) {
                mapIdComponentType = 46;
            } else if (version.getProtocol() >= 774) {
                mapIdComponentType = 44; // 1.21.11 (Protocol 774)
            } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_5)) {
                mapIdComponentType = 37; // 1.21.5 - 1.21.10 (Protocols 770 - 773)
            } else {
                mapIdComponentType = 36; // 1.21.4 (Protocol 769)
            }

            writer.writeVarInt(1); // count
            writer.writeVarInt(mapItemId); // item id
            writer.writeVarInt(1); // added components
            writer.writeVarInt(0); // removed components
            writer.writeVarInt(mapIdComponentType); // component type: map_id
            writer.writeVarInt(mapId); // component value: map_id (VarInt)
        } else if (version.noLessThan(ProtocolVersion.MINECRAFT_1_20_5)) {
            // 1.20.5 - 1.21.3 (boolean present, item id VarInt, count VarInt, added components VarInt, removed components VarInt, components...)
            int mapIdComponentType = (version.noLessThan(ProtocolVersion.MINECRAFT_1_21_2)) ? 36 : 26; // 26 in 1.20.5-1.21.1, 36 in 1.21.2-1.21.3
            writer.writeBoolean(true); // present
            writer.writeVarInt(mapItemId); // item id
            writer.writeVarInt(1); // count
            writer.writeVarInt(1); // added components
            writer.writeVarInt(0); // removed components
            writer.writeVarInt(mapIdComponentType); // component type: map_id
            writer.writeVarInt(mapId); // component value: map_id (VarInt)
        } else {
            // 1.13 - 1.20.4 (boolean present, item id VarInt, byte count, nameless NBT compound)
            writer.writeBoolean(true); // present
            writer.writeVarInt(mapItemId); // item id
            writer.writeByte(1); // count

            // Write NBT compound tag: {map: (int) mapId}
            net.kyori.adventure.nbt.CompoundBinaryTag mapTag = net.kyori.adventure.nbt.CompoundBinaryTag.builder()
                    .putInt("map", mapId)
                    .build();
            try (io.netty.buffer.ByteBufOutputStream bbos = new io.netty.buffer.ByteBufOutputStream(writer.getBuf())) {
                net.kyori.adventure.nbt.BinaryTagIO.writer().writeNameless(mapTag, bbos, net.kyori.adventure.nbt.BinaryTagIO.Compression.NONE);
            } catch (Exception e) {
                writer.writeByte(0); // TAG_End fallback
            }
        }

        writer.writeByte(255); // 0xFF end of metadata
        return writer.build();
    }
}
