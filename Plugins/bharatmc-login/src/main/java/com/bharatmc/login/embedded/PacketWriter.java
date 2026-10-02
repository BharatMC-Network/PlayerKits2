package com.bharatmc.login.embedded;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/**
 * Utility writer for encoding Minecraft protocol primitives into a Netty ByteBuf.
 */
public class PacketWriter {
    private final ByteBuf buf;

    public PacketWriter(int packetId) {
        this.buf = Unpooled.buffer();
        writeVarInt(packetId);
    }

    public PacketWriter(ByteBuf buf) {
        this.buf = buf;
    }

    public ByteBuf getBuf() {
        return buf;
    }

    public PacketWriter writeVarInt(int value) {
        while (true) {
            if ((value & ~0x7F) == 0) {
                buf.writeByte(value);
                return this;
            } else {
                buf.writeByte((value & 0x7F) | 0x80);
                value >>>= 7;
            }
        }
    }

    public PacketWriter writeVarLong(long value) {
        while (true) {
            if ((value & ~0x7FL) == 0) {
                buf.writeByte((int) value);
                return this;
            } else {
                buf.writeByte((int) ((value & 0x7FL) | 0x80L));
                value >>>= 7;
            }
        }
    }

    public PacketWriter writeString(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
        writeVarInt(bytes.length);
        buf.writeBytes(bytes);
        return this;
    }

    public PacketWriter writeBytes(byte[] bytes) {
        buf.writeBytes(bytes);
        return this;
    }

    public PacketWriter writeBytes(ByteBuf other) {
        buf.writeBytes(other);
        return this;
    }

    public PacketWriter writeByte(int b) {
        buf.writeByte(b);
        return this;
    }

    public PacketWriter writeBoolean(boolean b) {
        buf.writeBoolean(b);
        return this;
    }

    public PacketWriter writeShort(int s) {
        buf.writeShort(s);
        return this;
    }

    public PacketWriter writeInt(int i) {
        buf.writeInt(i);
        return this;
    }

    public PacketWriter writeLong(long l) {
        buf.writeLong(l);
        return this;
    }

    public PacketWriter writeFloat(float f) {
        buf.writeFloat(f);
        return this;
    }

    public PacketWriter writeDouble(double d) {
        buf.writeDouble(d);
        return this;
    }

    public PacketWriter writeUuid(UUID uuid) {
        buf.writeLong(uuid.getMostSignificantBits());
        buf.writeLong(uuid.getLeastSignificantBits());
        return this;
    }

    public ByteBuf build() {
        return buf;
    }
}
