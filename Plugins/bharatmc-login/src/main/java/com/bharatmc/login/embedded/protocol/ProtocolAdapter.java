package com.bharatmc.login.embedded.protocol;

import com.velocitypowered.api.network.ProtocolVersion;
import io.netty.buffer.ByteBuf;
import net.kyori.adventure.text.Component;

/**
 * Encapsulates version-specific packet IDs, wire format encoding, and lifecycle rules
 * for a specific protocol era of the Minecraft Java protocol.
 */
public interface ProtocolAdapter {

    /**
     * @return the primary/representative protocol version for this adapter
     */
    ProtocolVersion getProtocolVersion();

    /**
     * Whether this protocol version features the CONFIGURATION network state.
     * Introduced in Minecraft 1.20.2 (protocol 764).
     */
    boolean hasConfigurationPhase();

    /**
     * Packet ID for Clientbound Select Known Packs in CONFIG state.
     */
    int getKnownPacksPacketId();

    /**
     * Packet ID for Clientbound Registry Data in CONFIG state.
     */
    int getRegistrySyncPacketId();

    /**
     * Packet ID for Clientbound Update Tags in CONFIG state.
     */
    int getTagsUpdatePacketId();

    /**
     * Packet ID for Clientbound Finish Configuration in CONFIG state.
     */
    int getFinishConfigurationPacketId();

    /**
     * Classpath resource path to the NBT registry codec.
     */
    String getCodecResource();

    /**
     * Classpath resource path to the NBT tags resource.
     */
    String getTagsResource();

    /**
     * Clientbound packet ID for Login (JoinGame) in PLAY state.
     */
    int getJoinGamePacketId();

    /**
     * Clientbound packet ID for Open Screen / Open Window in PLAY state.
     */
    int getOpenScreenPacketId();

    /**
     * Clientbound packet ID for Player Abilities in PLAY state.
     */
    int getPlayerAbilitiesPacketId();

    /**
     * Clientbound packet ID for Set Default Spawn Position in PLAY state.
     */
    int getSpawnPositionPacketId();

    /**
     * Clientbound packet ID for Synchronize Player Position (Player Position and Look) in PLAY state.
     */
    int getPlayerPositionAndLookPacketId();

    /**
     * Clientbound packet ID for Set Center Chunk (Update View Position) in PLAY state.
     * Introduced in 1.14. Required to exit "Loading terrain...".
     */
    int getCenterChunkPacketId();

    /**
     * Clientbound packet ID for Level Chunk with Light (Chunk Data) in PLAY state.
     */
    int getLevelChunkPacketId();

    /**
     * Encodes Clientbound Login (JoinGame) for this protocol version.
     */
    ByteBuf createJoinGame();

    /**
     * Encodes Clientbound Player Abilities for this protocol version.
     */
    ByteBuf createPlayerAbilities();

    /**
     * Encodes Clientbound Set Default Spawn Position for this protocol version.
     */
    ByteBuf createSpawnPosition();

    /**
     * Encodes Clientbound Synchronize Player Position for this protocol version.
     *
     * @param teleportId teleport confirmation ID
     */
    ByteBuf createPlayerPositionAndLook(int teleportId);

    /**
     * Encodes Clientbound Set Center Chunk (chunkX=0, chunkZ=0).
     */
    ByteBuf createSetCenterChunk();

    /**
     * Encodes a minimal all-air Level Chunk with Light at chunk position (0, 0).
     * Sufficient to let the client exit "Loading terrain..."
     */
    ByteBuf createEmptyChunk();

    /**
     * Encodes a minimal all-air Level Chunk with Light at a specific chunk position.
     */
    ByteBuf createEmptyChunk(int chunkX, int chunkZ);

    /**
     * Encodes Clientbound Open Screen / Open Window for inventory / GUI.
     *
     * @param windowId container window ID (typically 1)
     * @param windowType container type identifier or window type VarInt
     * @param title adventure text Component for the window title
     */
    ByteBuf createOpenScreen(int windowId, int windowType, Component title);

    /**
     * Get the Change Game State packet ID for the current protocol.
     */
    int getChangeGameStatePacketId();

    /**
     * Create the "Start Waiting for Level Chunks" Game Event (Reason 13).
     * Used in 1.20.3+ before chunks are sent.
     */
    ByteBuf createStartWaitingForLevelChunks();

    /**
     * MapData Packet ID
     */
    int getMapDataPacketId();

    /**
     * SpawnEntity Packet ID
     */
    int getSpawnEntityPacketId();

    /**
     * EntityMetadata Packet ID
     */
    int getEntityMetadataPacketId();
}
