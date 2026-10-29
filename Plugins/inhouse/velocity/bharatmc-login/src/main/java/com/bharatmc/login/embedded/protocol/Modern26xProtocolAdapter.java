package com.bharatmc.login.embedded.protocol;

import com.bharatmc.login.embedded.PacketWriter;
import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;

/**
 * Protocol adapter for Minecraft 26.x (protocols 775 - 777: 26.1, 26.2, 26.3).
 * JoinGame 0x31 / 0x32, OpenScreen 0x3B / 0x3C, PlayerAbilities 0x40 / 0x41, Position 0x48 / 0x49, Spawn 0x61 / 0x62.
 */
public class Modern26xProtocolAdapter extends AbstractProtocolAdapter {

    public Modern26xProtocolAdapter(ProtocolVersion protocolVersion) {
        super(protocolVersion);
    }

    /**
     * In 26.3 a new packet was inserted, shifting all packet IDs >= 0x2D by +1 in Velocity StateRegistry.
     * Packets below 0x2D (e.g. SpawnEntity 0x01, ChangeGameState 0x26) are NOT affected.
     */
    private int shift() {
        return (protocolVersion.getProtocol() >= 777) ? 1 : 0;
    }

    @Override
    public String getCodecResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_2)) {
            return "/dimension/codec_26_2.nbt";
        }
        return "/dimension/codec_26_1.nbt";
    }

    @Override
    public String getTagsResource() {
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_2)) {
            return "/dimension/tags_26_2.nbt";
        }
        return "/dimension/tags_26_1.nbt";
    }

    @Override
    protected int fallbackJoinGamePacketId() {
        return (protocolVersion.getProtocol() >= 777) ? 0x32 : 0x31;
    }

    @Override
    public int getOpenScreenPacketId() {
        return 0x3B + shift();
    }

    @Override
    public int getOpenBookPacketId() {
        return 0x3A + shift(); // open_book for 26.x
    }

    @Override
    public int getPlayerAbilitiesPacketId() {
        return 0x40 + shift();
    }

    @Override
    public int getSpawnPositionPacketId() {
        return 0x61 + shift();
    }

    @Override
    public int getCenterChunkPacketId() {
        return 0x5E + shift();
    }

    @Override
    public int getLevelChunkPacketId() {
        return 0x2D + shift();
    }

    @Override
    public int getPlayerPositionAndLookPacketId() {
        return 0x48 + shift();
    }

    @Override
    public int getChangeGameStatePacketId() {
        return 0x26; // Below 0x2D, not shifted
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
        if (protocolVersion.noLessThan(ProtocolVersion.MINECRAFT_26_2)) {
            writer.writeBoolean(false);      // onlineMode (introduced in 26.2)
        }
        writer.writeBoolean(false);          // enforcesSecureChat
        return writer.build();
    }

    @Override
    public ByteBuf createPlayerPositionAndLook(int teleportId) {
        PacketWriter writer = new PacketWriter(getPlayerPositionAndLookPacketId());
        writer.writeVarInt(teleportId);      // In 1.21.2+ / 26.x, teleportId comes FIRST!
        writer.writeDouble(0.5);             // X
        writer.writeDouble(64.0);            // Y
        writer.writeDouble(0.5);             // Z
        writer.writeDouble(0.0);             // delta X
        writer.writeDouble(0.0);             // delta Y
        writer.writeDouble(0.0);             // delta Z
        writer.writeFloat(0.0f);             // Yaw (0.0 = looking South towards Z=6.0 presentation)
        writer.writeFloat(0.0f);             // Pitch (0.0 = horizontal)
        writer.writeInt(0x00);               // flags: 32-bit int (0x00 = absolute coordinates and angles)
        return writer.build();
    }

    @Override
    public int getMapDataPacketId() {
        return 0x33 + shift(); // 26.1-26.2=0x33, 26.3+=0x34
    }

    @Override
    public int getSpawnEntityPacketId() {
        return 0x01;
    }

    @Override
    public int getEntityMetadataPacketId() {
        return 0x63 + shift(); // 26.1-26.2=0x63, 26.3+=0x64
    }

    @Override
    public int getItemFrameEntityTypeId() {
        return 73; // 26.x Item Frame Entity ID
    }

    @Override
    public int getInitializeWorldBorderPacketId() {
        return 0x2B + shift();
    }

    @Override
    public int getUpdateTimePacketId() {
        return 0x71 + shift();
    }

    @Override
    public int getHeldItemSlotPacketId() {
        return 0x69 + shift();
    }

    @Override
    public int getChunkBatchStartPacketId() {
        return 0x0C; // 26.x ChunkBatchStart (0x0C; 0x0D is chunks_biomes)
    }

    @Override
    public int getChunkBatchFinishedPacketId() {
        return 0x0B; // 26.x ChunkBatchFinished (0x0B)
    }

    @Override
    public int getConfirmTeleportationPacketId() {
        return 0x00;
    }

    @Override
    public int getChunkBatchReceivedPacketId() {
        return 0x09; // 26.x ChunkBatchReceived (0x09)
    }
}
