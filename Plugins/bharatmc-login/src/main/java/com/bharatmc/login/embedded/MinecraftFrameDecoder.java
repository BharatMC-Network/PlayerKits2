package com.bharatmc.login.embedded;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

/**
 * Standard Minecraft length-prepended VarInt frame decoder.
 */
public class MinecraftFrameDecoder extends ByteToMessageDecoder {
    @Override
    protected void decode(io.netty.channel.ChannelHandlerContext ctx, ByteBuf in, List<Object> out) {
        if (!ctx.channel().isActive()) {
            in.clear();
            return;
        }

        in.markReaderIndex();
        int length = readVarInt(in);
        if (length == -1) {
            in.resetReaderIndex();
            return;
        }

        if (in.readableBytes() < length) {
            in.resetReaderIndex();
            return;
        }

        out.add(in.readRetainedSlice(length));
    }

    private static int readVarInt(ByteBuf in) {
        int numRead = 0;
        int result = 0;
        byte read;
        do {
            if (!in.isReadable()) {
                return -1;
            }
            read = in.readByte();
            int value = (read & 0b01111111);
            result |= (value << (7 * numRead));
            numRead++;
            if (numRead > 5) {
                throw new IllegalArgumentException("VarInt is wider than 5 bytes in framing");
            }
        } while ((read & 0b10000000) != 0);

        return result;
    }
}
