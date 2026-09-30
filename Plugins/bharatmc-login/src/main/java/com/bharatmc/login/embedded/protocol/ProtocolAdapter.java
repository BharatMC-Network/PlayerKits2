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
     * Encodes Clientbound Open Screen / Open Window for inventory / GUI.
     *
     * @param windowId container window ID (typically 1)
     * @param windowType container type identifier or window type VarInt
     * @param title adventure text Component for the window title
     */
    ByteBuf createOpenScreen(int windowId, int windowType, Component title);
}
