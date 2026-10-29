package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;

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
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x30;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x2C;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x2D;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x2E;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x2D;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x2E;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x2F;
        } else {
            return 0x2E;
        }
    }

    @Override
    public int getOpenBookPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x2F;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x2B;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x2C;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x2D;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x2C;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x2D;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x2E;
        } else {
            return 0x2D;
        }
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x34;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x30;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x31;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x32;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x30;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x31;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x32;
        } else {
            return 0x31;
        }
    }

    @Override
    public int getSpawnPositionPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x50;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x4C;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x4D;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x4B;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x42;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x4E;
        } else {
            return 0x4D;
        }
    }

    @Override
    public int getCenterChunkPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x4E;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x4A;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x4B;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x49;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x40;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x41;
        } else {
            return 0x40;
        }
    }

    @Override
    public int getLevelChunkPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x24;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x20;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x21;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x22;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x20;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x21;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x22;
        } else {
            return 0x21;
        }
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x3C;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x38;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x39;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x38;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x34;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x35;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x36;
        } else {
            return 0x35;
        }
    }

    @Override
    public int getChangeGameStatePacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x1F;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x1C;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x1D;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x1E;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x1D;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x1E;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x1F;
        } else {
            return 0x1E;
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
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
                writer.writeLong(0L);       // Hashed seed (introduced in 1.15)
            }
            writer.writeByte(20);           // Max players
            writer.writeString("flat");     // Level type
            writer.writeVarInt(2);          // View distance
            writer.writeBoolean(true);      // Reduced debug info
            if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
                writer.writeBoolean(true);  // showRespawnScreen
            }
        } else {
            // 1.16 - 1.20.1: includes dimension codec in JoinGame packet!
            if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
                writer.writeByte(3);        // gamemode
            } else {
                writer.writeBoolean(false); // isHardcore
                writer.writeByte(3);        // gamemode
            }
            writer.writeByte(-1);           // previousGamemode (-1 = none)

            // Dimension names
            writer.writeVarInt(1);
            writer.writeString("minecraft:overworld");

            // Dimension codec
            writeCodecNbt(writer);

            if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
                writer.writeString("minecraft:overworld"); // dimension name
                writer.writeString("minecraft:overworld"); // level name
            } else if (protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
                // In 1.16.2 - 1.18.2, full dimension type NBT tag is written directly
                writeDimensionNbt(writer);
                writer.writeString("minecraft:overworld"); // dimension name
            } else {
                // 1.19 - 1.20.1: String dimension type identifier, String levelName
                writer.writeString("minecraft:overworld");
                writer.writeString("minecraft:overworld");
            }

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

    private void writeDimensionNbt(PacketWriter writer) {
        String codecFile = getCodecResource();
        if (codecFile != null) {
            try (java.io.InputStream in = getClass().getResourceAsStream(codecFile)) {
                if (in != null) {
                    CompoundBinaryTag tag = BinaryTagIO.unlimitedReader().read(in, BinaryTagIO.Compression.GZIP);
                    CompoundBinaryTag dimTypes = tag.getCompound("minecraft:dimension_type");
                    ListBinaryTag values = dimTypes.getList("value");
                    for (BinaryTag item : values) {
                        if (item instanceof CompoundBinaryTag entry) {
                            if ("minecraft:overworld".equals(entry.getString("name"))) {
                                BinaryTag el = entry.get("element");
                                if (el instanceof CompoundBinaryTag elTag) {
                                    com.velocitypowered.proxy.protocol.ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, elTag);
                                    return;
                                }
                            }
                        }
                    }
                    if (!values.isEmpty() && values.get(0) instanceof CompoundBinaryTag firstEntry) {
                        BinaryTag el = firstEntry.get("element");
                        if (el instanceof CompoundBinaryTag elTag) {
                            com.velocitypowered.proxy.protocol.ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, elTag);
                            return;
                        }
                    }
                }
            } catch (Exception ignored) {}
        }
        writeEmptyCodec(writer);
    }

    private void writeEmptyCodec(PacketWriter writer) {
        CompoundBinaryTag tag = CompoundBinaryTag.empty();
        com.velocitypowered.proxy.protocol.ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, tag);
    }

    private void writeCodecNbt(PacketWriter writer) {
        String codecFile = getCodecResource();
        if (codecFile != null) {
            try (java.io.InputStream in = getClass().getResourceAsStream(codecFile)) {
                if (in != null) {
                    CompoundBinaryTag tag = BinaryTagIO.unlimitedReader().read(in, BinaryTagIO.Compression.GZIP);
                    com.velocitypowered.proxy.protocol.ProtocolUtils.writeBinaryTag(writer.getBuf(), protocolVersion, tag);
                    return;
                }
            } catch (Exception ignored) {}
        }
        writeEmptyCodec(writer);
    }

    @Override
    public int getMapDataPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x29; // 1.19.4 - 1.20.1
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x25; // 1.19.3
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x26; // 1.19.0 - 1.19.2
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x27; // 1.17 - 1.18.2
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16_2)) {
            return 0x25; // 1.16.2 - 1.16.5
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 0x26; // 1.16 - 1.16.1
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x27; // 1.15 - 1.15.2
        } else {
            return 0x26; // 1.14 - 1.14.4
        }
    }

    @Override
    public int getSpawnEntityPacketId() {
        return protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4) ? 0x01 : 0x00;
    }

    @Override
    public int getEntityMetadataPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x52; // 1.19.4 - 1.20.1
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x4E; // 1.19.3
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x50; // 1.19 - 1.19.2
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x4D; // 1.17 - 1.18.2
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x44; // 1.15 - 1.16.5
        } else {
            return 0x43; // 1.14
        }
    }

    @Override
    public int getItemFrameEntityTypeId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 56; // 1.19.4 - 1.20.1
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 46; // 1.19.3
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 45; // 1.19 - 1.19.2
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 42; // 1.17 - 1.18.2
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_16)) {
            return 38; // 1.16 - 1.16.5
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 36; // 1.15 - 1.15.2
        } else {
            return 35; // 1.14 - 1.14.4
        }
    }

    @Override
    public int getInitializeWorldBorderPacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x22;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x1E;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x1F;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x20;
        }
        return -1;
    }

    @Override
    public int getUpdateTimePacketId() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_4)) {
            return 0x5E;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19_3)) {
            return 0x5A;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_19)) {
            return 0x5C;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_18)) {
            return 0x59;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_17)) {
            return 0x58;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_15)) {
            return 0x4E;
        } else if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_1_14_4)) {
            return 0x4F;
        } else {
            return 0x4E;
        }
    }
}
