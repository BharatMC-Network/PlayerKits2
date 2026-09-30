package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.ProtocolUtils;
import com.velocitypowered.proxy.protocol.StateRegistry;
import com.velocitypowered.proxy.protocol.packet.JoinGamePacket;
import com.velocitypowered.proxy.protocol.packet.config.FinishedUpdatePacket;
import com.velocitypowered.proxy.protocol.packet.config.KnownPacksPacket;
import com.velocitypowered.proxy.protocol.packet.config.RegistrySyncPacket;
import com.velocitypowered.proxy.protocol.packet.config.TagsUpdatePacket;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

/**
 * Base abstract adapter containing shared encoding routines, Velocity StateRegistry fallbacks,
 * and standard implementations across Minecraft protocol eras.
 */
public abstract class AbstractProtocolAdapter implements ProtocolAdapter {

    protected final ProtocolVersion protocolVersion;

    protected AbstractProtocolAdapter(ProtocolVersion protocolVersion) {
        this.protocolVersion = protocolVersion;
    }

    @Override
    public ProtocolVersion getProtocolVersion() {
        return protocolVersion;
    }

    @Override
    public boolean hasConfigurationPhase() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_2);
    }

    @Override
    public int getKnownPacksPacketId() {
        try {
            return StateRegistry.CONFIG.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(new KnownPacksPacket());
        } catch (Exception e) {
            return 0x0E;
        }
    }

    @Override
    public int getRegistrySyncPacketId() {
        try {
            return StateRegistry.CONFIG.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(new RegistrySyncPacket());
        } catch (Exception e) {
            return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5) ? 0x07 : 0x05;
        }
    }

    @Override
    public int getTagsUpdatePacketId() {
        try {
            return StateRegistry.CONFIG.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(new TagsUpdatePacket());
        } catch (Exception e) {
            return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20_5) ? 0x0D : 0x08;
        }
    }

    @Override
    public int getFinishConfigurationPacketId() {
        try {
            return StateRegistry.CONFIG.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(FinishedUpdatePacket.INSTANCE);
        } catch (Exception e) {
            return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_21_2) ? 0x03 : 0x02;
        }
    }

    @Override
    public int getJoinGamePacketId() {
        try {
            return StateRegistry.PLAY.getProtocolRegistry(ProtocolUtils.Direction.CLIENTBOUND, protocolVersion)
                    .getPacketId(new JoinGamePacket());
        } catch (Exception e) {
            return fallbackJoinGamePacketId();
        }
    }

    protected abstract int fallbackJoinGamePacketId();

    @Override
    public ByteBuf createPlayerAbilities() {
        PacketWriter writer = new PacketWriter(getPlayerAbilitiesPacketId());
        writer.writeByte(0x02 | 0x04); // flags: FLYING | INVULNERABLE
        writer.writeFloat(0.05f);      // fly speed
        writer.writeFloat(0.1f);       // walk speed / fov modifier
        return writer.build();
    }

    @Override
    public ByteBuf createSpawnPosition() {
        PacketWriter writer = new PacketWriter(getSpawnPositionPacketId());
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
            // 1.7: Int X, Int Y, Int Z
            writer.writeInt(0);
            writer.writeInt(400);
            writer.writeInt(0);
        } else {
            // 1.8+: Packed Position Long (X=0, Y=400, Z=0)
            long val;
            if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_14)) {
                // 1.8 - 1.13.2: 26 bits X, 12 bits Y, 26 bits Z
                val = (((long) 0 & 0x3FFFFFF) << 38) | (((long) 400 & 0xFFF) << 26) | ((long) 0 & 0x3FFFFFF);
            } else {
                // 1.14+: 26 bits X, 26 bits Z, 12 bits Y
                val = (((long) 0 & 0x3FFFFFF) << 38) | (((long) 0 & 0x3FFFFFF) << 12) | ((long) 400 & 0xFFF);
            }
            writer.writeLong(val);
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
                writer.writeFloat(0.0f); // angle
            }
        }
        return writer.build();
    }

    @Override
    public ByteBuf createPlayerPositionAndLook(int teleportId) {
        PacketWriter writer = new PacketWriter(getPlayerPositionAndLookPacketId());
        writer.writeDouble(0.5);   // X
        writer.writeDouble(400.0); // Y
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
            // 1.7 stance double
            writer.writeDouble(400.0 + 1.62); // stance
        }
        writer.writeDouble(0.5);   // Z
        writer.writeFloat(0.0f);   // Yaw
        writer.writeFloat(0.0f);   // Pitch

        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
            // 1.7 boolean onGround
            writer.writeBoolean(false);
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_9)) {
            // 1.8 byte flags
            writer.writeByte(0x08); // relative Y
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_17)) {
            // 1.9 - 1.16.5: byte flags, VarInt teleportId
            writer.writeByte(0x08);
            writer.writeVarInt(teleportId);
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            // 1.17 - 1.19.3: byte flags, VarInt teleportId, boolean dismountVehicle
            writer.writeByte(0x08);
            writer.writeVarInt(teleportId);
            writer.writeBoolean(false);
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_21_2)) {
            // 1.19.4 - 1.21.1: byte flags, VarInt teleportId
            writer.writeByte(0x08);
            writer.writeVarInt(teleportId);
        } else {
            // Handled in modern adapter
            writer.writeByte(0x08);
            writer.writeVarInt(teleportId);
        }
        return writer.build();
    }

    @Override
    public ByteBuf createOpenScreen(int windowId, int windowType, Component title) {
        PacketWriter writer = new PacketWriter(getOpenScreenPacketId());

        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
            // 1.7.2 - 1.7.10: UnsignedByte windowId, UnsignedByte inventoryType (0 = chest), String title, UnsignedByte slots, Boolean useProvidedTitle
            writer.writeByte(windowId & 0xFF);
            writer.writeByte(0); // 0 = minecraft:chest / container
            String titleText = LegacyComponentSerializer.legacySection().serialize(title);
            if (titleText.length() > 32) titleText = titleText.substring(0, 32);
            writer.writeString(titleText);
            writer.writeByte(27); // 3 rows = 27 slots
            writer.writeBoolean(true); // useProvidedTitle
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_14)) {
            // 1.8 - 1.13.2: UnsignedByte windowId, String type ("minecraft:chest" or "minecraft:container"), Chat Component title (JSON), UnsignedByte slots
            writer.writeByte(windowId & 0xFF);
            writer.writeString("minecraft:chest");
            String json = GsonComponentSerializer.gson().serialize(title);
            writer.writeString(json);
            writer.writeByte(27);
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_20_5)) {
            // 1.14 - 1.20.4: VarInt windowId, VarInt windowType (e.g. 0 = GENERIC_9x1, 1 = GENERIC_9x2, 2 = GENERIC_9x3), Chat Component title (JSON string)
            writer.writeVarInt(windowId);
            writer.writeVarInt(windowType); // 2 = GENERIC_9x3 (chest)
            String json = GsonComponentSerializer.gson().serialize(title);
            writer.writeString(json);
        } else {
            // 1.20.5+ (protocols >= 766): VarInt windowId, VarInt windowType, NBT component title (nameless NBT)
            writer.writeVarInt(windowId);
            writer.writeVarInt(windowType);
            writeNbtComponent(writer, title);
        }

        return writer.build();
    }

    protected void writeNbtComponent(PacketWriter writer, Component title) {
        String json = GsonComponentSerializer.gson().serialize(title);
        CompoundBinaryTag tag = CompoundBinaryTag.builder()
                .putString("text", LegacyComponentSerializer.legacySection().serialize(title))
                .build();
        try (ByteBufOutputStream bbos = new ByteBufOutputStream(writer.getBuf())) {
            BinaryTagIO.writer().writeNameless(tag, bbos, BinaryTagIO.Compression.NONE);
        } catch (Exception e) {
            throw new RuntimeException("Failed to write NBT component title", e);
        }
    }
}
