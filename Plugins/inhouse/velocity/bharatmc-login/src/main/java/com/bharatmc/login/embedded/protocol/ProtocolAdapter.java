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
     * Chunk Batch Start Packet ID (0x0C for 1.20.2+). Returns -1 for < 1.20.2.
     */
    default int getChunkBatchStartPacketId() {
        return -1;
    }

    /**
     * Chunk Batch Finished Packet ID (0x0B for 1.20.2+). Returns -1 for < 1.20.2.
     */
    default int getChunkBatchFinishedPacketId() {
        return -1;
    }

    /**
     * Creates Chunk Batch Start packet (empty payload) for 1.20.2+. Returns null for < 1.20.2.
     */
    default ByteBuf createChunkBatchStart() {
        return null;
    }

    /**
     * Creates Chunk Batch Finished packet (batchSize VarInt) for 1.20.2+. Returns null for < 1.20.2.
     */
    default ByteBuf createChunkBatchFinished(int batchSize) {
        return null;
    }

    /**
     * Serverbound Confirm Teleportation / Accept Teleportation packet ID in PLAY state.
     */
    default int getConfirmTeleportationPacketId() {
        return 0x00;
    }

    /**
     * Serverbound Chunk Batch Received packet ID in PLAY state (1.20.2+).
     */
    default int getChunkBatchReceivedPacketId() {
        return -1;
    }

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

    /**
     * Entity Type ID for Item Frame in this protocol era.
     */
    int getItemFrameEntityTypeId();

    // ── Written Book / OpenBook feature ─────────────────────────────────────

    /**
     * Clientbound Set Container Slot (SetSlot) packet ID.
     * Used to place the written book into the player's main hand slot.
     * Returns -1 if the version does not support this packet.
     */
    default int getSetSlotPacketId() { return -1; }

    /**
     * Clientbound Open Book packet ID.
     * Sent after SetSlot to make the client open the book GUI.
     * Returns -1 if the version does not support this (e.g. 1.13 uses custom_payload).
     */
    default int getOpenBookPacketId() { return -1; }

    /**
     * Clientbound Set Held Item (Held Item Slot) packet ID.
     * Tells the client which hotbar slot is selected (slot 0).
     */
    default int getHeldItemSlotPacketId() { return -1; }

    /**
     * Serverbound Use Entity packet ID in PLAY state.
     * Sent when the player left-clicks, right-clicks, or interacts with an entity (such as an item frame).
     */
    default int getUseEntityPacketId() { return -1; }

    /**
     * Serverbound Use Item packet ID in PLAY state.
     * Sent when the player right-clicks while holding an item (e.g. holding the written book).
     */
    default int getUseItemPacketId() { return -1; }

    /**
     * Serverbound Player Command (Entity Action) packet ID in PLAY state.
     * Sent when the player sneaks (Shift), stops sneaking, starts/stops sprinting.
     */
    default int getPlayerCommandPacketId() { return -1; }

    /**
     * Serverbound Player Input packet ID in PLAY state (1.21.2+).
     * Sent when movement input changes (e.g. Shift / Sneak bitflag).
     */
    default int getPlayerInputPacketId() { return -1; }

    /**
     * Serverbound Player Digging (block_dig) packet ID in PLAY state.
     * Sent when player presses Q (status 4 = drop item, status 3 = drop item stack) or finishes digging.
     */
    default int getPlayerDiggingPacketId() { return -1; }

    /**
     * Encodes a complete written book in the player's main-hand slot (slot 36).
     * Handles NBT (1.13-1.20.4) and Data Components (1.20.5+) formats.
     *
     * @param pages  JSON text component strings for each page
     * @param title  book title string
     * @param author book author string
     * @return encoded SetSlot ByteBuf, or null if unsupported for this version
     */
    default ByteBuf createSetSlotWrittenBook(java.util.List<String> pages, String title, String author) { return null; }

    /**
     * Encodes the OpenBook packet (hand = 0, main hand).
     * For 1.13/1.13.2 returns a custom_payload via the minecraft:book_open channel.
     *
     * @return encoded ByteBuf, or null if unsupported
     */
    default ByteBuf createOpenBook() { return null; }

    /**
     * Encodes a HeldItemSlot packet selecting hotbar slot 0 (main hand).
     *
     * @return encoded ByteBuf, or null if unsupported
     */
    default ByteBuf createHeldItemSlot() { return null; }

    /**
     * Clientbound Initialize World Border packet ID.
     * Sending this with a huge border removes the red vignette effect.
     * Returns -1 if unsupported for this version.
     */
    default int getInitializeWorldBorderPacketId() { return -1; }

    /**
     * Clientbound Update Time packet ID.
     * Used to set the world time of day (e.g. midnight = 18000) in the auth limbo.
     * Returns -1 if unsupported for this version.
     */
    default int getUpdateTimePacketId() { return -1; }

    /**
     * Clientbound ServerData packet ID (introduced in 1.19).
     * Used to broadcast server metadata and secure chat enforcement settings.
     * Returns -1 if unsupported for this version.
     */
    default int getServerDataPacketId() { return -1; }

    /**
     * Encodes Clientbound ServerData packet to enforce or disable secure chat.
     *
     * @param enforcesSecureChat whether the server enforces cryptographic chat signing
     * @return encoded ByteBuf, or null if unsupported
     */
    default ByteBuf createServerData(boolean enforcesSecureChat) { return null; }
}
