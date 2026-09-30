package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;

import java.io.InputStream;

/**
 * Protocol adapter for Minecraft 1.14 - 1.20.1 (protocols 477 - 763).
 * Modern pre-configuration phase era.
 */
public class PreConfigProtocolAdapter extends AbstractProtocolAdapter {

    public PreConfigProtocolAdapter(ProtocolVersion protocolVersion) {
        super(protocolVersion);
    }

    @Override
    public String getCodecResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20)) {
            return "/dimension/codec_1_20.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return "/dimension/codec_1_19_4.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            return "/dimension/codec_1_19_1.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return "/dimension/codec_1_19.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_18_2)) {
            return "/dimension/codec_1_18_2.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return "/dimension/codec_1_17.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return "/dimension/codec_1_16_2.nbt";
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return "/dimension/codec_1_16.nbt";
        }
        return null;
    }

    @Override
    public String getTagsResource() {
        return null;
    }

    @Override
    protected int fallbackJoinGamePacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x25;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x26;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x25;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x24;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x26;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            return 0x23;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x25;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x24;
        } else {
            return 0x28;
        }
    }

    @Override
    public int getOpenScreenPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x15;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x16;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x15;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x14;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x16;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            return 0x13;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x15;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x14;
        } else {
            return 0x17;
        }
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x31;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x32;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x31;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x30;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x32;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            return 0x2F;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x31;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x30;
        } else {
            return 0x34;
        }
    }

    @Override
    public int getSpawnPositionPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x4D;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x4E;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x42;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x4B;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            return 0x4A;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x4D;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x4C;
        } else {
            return 0x50;
        }
    }

    @Override
    public int getCenterChunkPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x40;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x41;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x40;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x49;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            return 0x48;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x4B;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x4A;
        } else {
            return 0x4E;
        }
    }

    @Override
    public int getLevelChunkPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x21;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x22;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x21;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x20;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x22;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            return 0x1F;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x21;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x20;
        } else {
            return 0x24;
        }
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x35;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x36;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x35;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x34;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x38;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_1)) {
            return 0x36;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x39;
        } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x38;
        } else {
            return 0x3C;
        }
    }

    @Override
    public ByteBuf createJoinGame() {
        PacketWriter writer = new PacketWriter(getJoinGamePacketId());
        writer.writeInt(1);                 // Entity ID

        if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16)) {
            // 1.14 - 1.15.2: gamemode, dimension int, hashedSeed long, maxPlayers ubyte, levelType string, viewDist varint, reducedDebug boolean
            writer.writeByte(3);            // Gamemode (spectator = 3)
            writer.writeInt(0);             // Dimension (0 = overworld)
            writer.writeLong(0L);           // Hashed seed
            writer.writeByte(20);           // Max players
            writer.writeString("flat");     // Level type
            writer.writeVarInt(2);          // View distance
            writer.writeBoolean(true);      // Reduced debug info
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
                writer.writeBoolean(true);  // Show respawn screen
            }
        } else {
            // 1.16 - 1.20.1: includes dimension codec in JoinGame packet!
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
                writer.writeBoolean(false); // isHardcore
            }
            writer.writeByte(3);            // gamemode (3 = spectator)
            writer.writeByte(-1);           // previousGamemode (-1 = none)
            writer.writeVarInt(1);          // dimension count
            writer.writeString("minecraft:overworld");

            // Write dimension codec compound tag
            String codecRes = getCodecResource();
            try {
                if (codecRes != null) {
                    try (InputStream in = getClass().getResourceAsStream(codecRes)) {
                        if (in != null) {
                            CompoundBinaryTag tag = BinaryTagIO.unlimitedReader().read(in, BinaryTagIO.Compression.GZIP);
                            try (ByteBufOutputStream bbos = new ByteBufOutputStream(writer.getBuf())) {
                                BinaryTagIO.writer().write(tag, (java.io.OutputStream) bbos);
                            }
                        } else {
                            writeEmptyCodec(writer);
                        }
                    }
                } else {
                    writeEmptyCodec(writer);
                }
            } catch (Exception e) {
                writeEmptyCodec(writer);
            }

            if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
                writer.writeString("minecraft:overworld"); // dimension type string
            } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
                // In 1.16.2 - 1.18.2, dimension type is written as an NBT compound tag
                CompoundBinaryTag dimTag = CompoundBinaryTag.builder()
                        .putString("name", "minecraft:overworld")
                        .build();
                try (ByteBufOutputStream bbos = new ByteBufOutputStream(writer.getBuf())) {
                    BinaryTagIO.writer().write(dimTag, (java.io.OutputStream) bbos);
                } catch (Exception ignored) {}
            } else {
                // In 1.19 - 1.20.1, dimension type is string identifier
                writer.writeString("minecraft:overworld");
            }

            writer.writeString("minecraft:overworld"); // dimension name
            writer.writeLong(0L);                     // hashedSeed
            if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
                writer.writeByte(20);                 // maxPlayers
            } else {
                writer.writeVarInt(20);               // maxPlayers
            }
            writer.writeVarInt(2);                    // viewDistance
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_18)) {
                writer.writeVarInt(2);                // simulationDistance
            }
            writer.writeBoolean(true);                // reducedDebugInfo
            writer.writeBoolean(true);                // showRespawnScreen
            writer.writeBoolean(false);               // isDebug
            writer.writeBoolean(true);                // isFlat

            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
                writer.writeBoolean(false);           // has death location
            }
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_20)) {
                writer.writeVarInt(0);                // portal cooldown
            }
        }

        return writer.build();
    }

    private void writeEmptyCodec(PacketWriter writer) {
        CompoundBinaryTag tag = CompoundBinaryTag.empty();
        try (ByteBufOutputStream bbos = new ByteBufOutputStream(writer.getBuf())) {
            BinaryTagIO.writer().write(tag, (java.io.OutputStream) bbos);
        } catch (Exception ignored) {}
    }
}
