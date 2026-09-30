package com.bharatmc.login.embedded;

import io.netty.buffer.ByteBuf;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/**
 * Utility reader for decoding Minecraft protocol primitives from a Netty ByteBuf.
 */
public class PacketReader {
    private final ByteBuf buf;

    public PacketReader(ByteBuf buf) {
        this.buf = buf;
    }

    public ByteBuf getBuf() {
        return buf;
    }

    public int readVarInt() {
        int numRead = 0;
        int result = 0;
        byte read;
        do {
            read = buf.readByte();
            int value = (read & 0b01111111);
            result |= (value << (7 * numRead));
            numRead++;
            if (numRead > 5) {
                throw new IllegalArgumentException("VarInt is wider than 5 bytes");
            }
        } while ((read & 0b10000000) != 0);

        return result;
    }

    public String readString() {
        int len = readVarInt();
        if (len < 0 || len > 32767) {
            throw new IllegalArgumentException("String length out of bounds: " + len);
        }
        byte[] bytes = new byte[len];
        buf.readBytes(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }

    public int readUnsignedShort() {
        return buf.readUnsignedShort();
    }

    public int readInt() {
        return buf.readInt();
    }

    public long readLong() {
        return buf.readLong();
    }

    public float readFloat() {
        return buf.readFloat();
    }

    public boolean readBoolean() {
        return buf.readBoolean();
    }

    public UUID readUuid() {
        return new UUID(buf.readLong(), buf.readLong());
    }

    public byte[] readRemainingBytes() {
        byte[] bytes = new byte[buf.readableBytes()];
        buf.readBytes(bytes);
        return bytes;
    }
}
