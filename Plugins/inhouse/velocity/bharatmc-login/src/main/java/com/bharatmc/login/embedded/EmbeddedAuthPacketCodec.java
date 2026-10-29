package com.bharatmc.login.embedded;

import com.bharatmc.login.embedded.protocol.ProtocolAdapter;
import com.bharatmc.login.embedded.protocol.ProtocolAdapterRegistry;
import com.velocitypowered.api.network.ProtocolVersion;
import com.velocitypowered.proxy.protocol.StateRegistry;
import com.velocitypowered.proxy.protocol.packet.JoinGamePacket;
import com.velocitypowered.proxy.protocol.packet.chat.ChatType;
import com.velocitypowered.proxy.protocol.packet.chat.ComponentHolder;
import com.velocitypowered.proxy.protocol.packet.chat.SystemChatPacket;
import com.velocitypowered.proxy.protocol.MinecraftPacket;
import com.velocitypowered.proxy.protocol.packet.chat.legacy.LegacyChatPacket;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufOutputStream;
import net.kyori.adventure.nbt.BinaryTag;
import net.kyori.adventure.nbt.BinaryTagIO;
import net.kyori.adventure.nbt.CompoundBinaryTag;
import net.kyori.adventure.nbt.IntBinaryTag;
import net.kyori.adventure.nbt.ListBinaryTag;
import net.kyori.adventure.text.Component;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Universal packet encoder for the embedded auth limbo server.
 *
 * <p>All version-specific logic, packet IDs, and wire formats are managed via
 * the {@link ProtocolAdapterRegistry} and {@link ProtocolAdapter} architecture,
 * supporting every protocol from Minecraft 1.7.2 to 26.x (all 48 versions).</p>
 */
public class EmbeddedAuthPacketCodec {

    // --- PACKET ID RESOLUTION DELEGATION VIA PROTOCOL ADAPTER REGISTRY ---

    public static ProtocolAdapter getAdapter(ProtocolVersion protocolVersion) {
        return ProtocolAdapterRegistry.get(protocolVersion);
    }

    /**
     * Resolves the clientbound packet ID for {@link KnownPacksPacket} in CONFIG state.
     */
    public static int getKnownPacksPacketId(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).getKnownPacksPacketId();
    }

    /**
     * Resolves the clientbound packet ID for {@link RegistrySyncPacket} in CONFIG state.
     */
    public static int getRegistrySyncPacketId(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).getRegistrySyncPacketId();
    }

    /**
     * Resolves the clientbound packet ID for {@link TagsUpdatePacket} in CONFIG state.
     */
    public static int getTagsUpdatePacketId(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).getTagsUpdatePacketId();
    }

    /**
     * Resolves the clientbound packet ID for Finish Configuration in CONFIG state.
     */
    public static int getFinishConfigurationPacketId(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).getFinishConfigurationPacketId();
    }

    /**
     * Resolves the clientbound packet ID for {@link JoinGamePacket} in PLAY state.
     */
    public static int getJoinGamePacketId(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).getJoinGamePacketId();
    }

    /**
     * Resolves the clientbound packet ID for {@code OpenScreen} / {@code OpenWindow} in PLAY state.
     */
    public static int getOpenScreenPacketId(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).getOpenScreenPacketId();
    }

    /**
     * Resolves the clientbound packet ID for {@code PlayerAbilities} in PLAY state.
     */
    public static int getPlayerAbilitiesPacketId(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).getPlayerAbilitiesPacketId();
    }

    /**
     * Resolves the clientbound packet ID for {@code SetDefaultSpawnPosition} in PLAY state.
     */
    public static int getSpawnPositionPacketId(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).getSpawnPositionPacketId();
    }

    /**
     * Resolves the clientbound packet ID for {@code SynchronizePlayerPosition} in PLAY state.
     */
    public static int getPlayerPositionAndLookPacketId(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).getPlayerPositionAndLookPacketId();
    }

    // --- CONFIGURATION STATE ---

    /**
     * Clientbound Select Known Packs (CONFIG).
     * <p>Sending an empty list (count = 0) tells the client that the server is not caching
     * pre-known core data packs, instructing the client to dynamically synchronize the full
     * registry codec and tags. This avoids client disconnects caused by game version string
     * mismatches (e.g. 1.21 vs 1.21.1).</p>
     */
    public static ByteBuf createKnownPacks(ProtocolVersion protocolVersion, String gameVersion) {
        int packetId = getKnownPacksPacketId(protocolVersion);
        PacketWriter writer = new PacketWriter(packetId);
        writer.writeVarInt(0); // 0 pack entries: forces dynamic full registry sync across all versions
        return writer.build();
    }

    public static ByteBuf createKnownPacks(String gameVersion) {
        return createKnownPacks(ProtocolVersion.MINECRAFT_1_21, gameVersion);
    }

    /**
     * One Clientbound Registry Data packet per top-level registry key in the supplied NBT codec file.
     */
    public static List<ByteBuf> createRegistrySyncPackets(ProtocolVersion protocolVersion, String resourcePath) throws Exception {
        int packetId = getRegistrySyncPacketId(protocolVersion);
        List<ByteBuf> packets = new ArrayList<>();
        try (InputStream in = EmbeddedAuthPacketCodec.class.getResourceAsStream(resourcePath)) {
            if (in == null) throw new IllegalStateException("Missing registry codec: " + resourcePath);

            CompoundBinaryTag codec = BinaryTagIO.unlimitedReader().read(in, BinaryTagIO.Compression.GZIP);

            if (protocolVersion != null && protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_20_5)) {
                // In 1.20.2 - 1.20.4 (Protocols 764 - 765):
                // Clientbound Registry Data (Packet ID 0x05) is a SINGLE packet containing the entire codec as an anonymous NBT compound!
                PacketWriter writer = new PacketWriter(packetId);
                try (ByteBufOutputStream bbos = new ByteBufOutputStream(writer.getBuf())) {
                    BinaryTagIO.writer().writeNameless(codec, bbos, BinaryTagIO.Compression.NONE);
                }
                packets.add(writer.build());
                return packets;
            }

            for (Map.Entry<String, ? extends BinaryTag> entry : codec) {
                String registryType           = entry.getKey();
                CompoundBinaryTag registryTag = (CompoundBinaryTag) entry.getValue();
                ListBinaryTag values          = registryTag.getList("value");

                PacketWriter writer = new PacketWriter(packetId);
                writer.writeString(registryType);
                writer.writeVarInt(values.size());
                for (BinaryTag item : values) {
                    CompoundBinaryTag entryTag = (CompoundBinaryTag) item;
                    String name                = entryTag.getString("name");
                    BinaryTag element          = entryTag.get("element");

                    writer.writeString(name);
                    if (element instanceof CompoundBinaryTag elementTag) {
                        writer.writeBoolean(true);
                        try (ByteBufOutputStream bbos = new ByteBufOutputStream(writer.getBuf())) {
                            BinaryTagIO.writer().writeNameless(elementTag, bbos, BinaryTagIO.Compression.NONE);
                        }
                    } else {
                        writer.writeBoolean(false);
                    }
                }
                packets.add(writer.build());
            }
        }
        return packets;
    }

    public static List<ByteBuf> createRegistrySyncPackets(String resourcePath) throws Exception {
        return createRegistrySyncPackets(ProtocolVersion.MINECRAFT_1_21, resourcePath);
    }

    /**
     * Clientbound Update Tags (CONFIG).
     */
    public static ByteBuf createTagsUpdate(ProtocolVersion protocolVersion, String resourcePath) throws Exception {
        int packetId = getTagsUpdatePacketId(protocolVersion);
        PacketWriter writer = new PacketWriter(packetId);
        try (InputStream in = EmbeddedAuthPacketCodec.class.getResourceAsStream(resourcePath)) {
            if (in == null) throw new IllegalStateException("Missing tags resource: " + resourcePath);

            CompoundBinaryTag tags = BinaryTagIO.unlimitedReader().read(in, BinaryTagIO.Compression.GZIP);
            writer.writeVarInt(tags.size());
            for (Map.Entry<String, ? extends BinaryTag> namedTag : tags) {
                writer.writeString(namedTag.getKey());
                CompoundBinaryTag subTag = (CompoundBinaryTag) namedTag.getValue();
                writer.writeVarInt(subTag.size());
                for (Map.Entry<String, ? extends BinaryTag> subNamedTag : subTag) {
                    writer.writeString(subNamedTag.getKey());
                    ListBinaryTag ids = (ListBinaryTag) subNamedTag.getValue();
                    writer.writeVarInt(ids.size());
                    for (BinaryTag id : ids) {
                        writer.writeVarInt(((IntBinaryTag) id).value());
                    }
                }
            }
        }
        return writer.build();
    }

    public static ByteBuf createTagsUpdate(String resourcePath) throws Exception {
        return createTagsUpdate(ProtocolVersion.MINECRAFT_1_21, resourcePath);
    }

    // --- PLAY STATE ENCODERS DELEGATED TO ADAPTER ---

    public static ByteBuf createJoinGame(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).createJoinGame();
    }

    public static ByteBuf createJoinGame(int protocol) {
        return getAdapter(ProtocolVersion.getProtocolVersion(protocol)).createJoinGame();
    }

    public static ByteBuf createPlayerAbilities(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).createPlayerAbilities();
    }

    public static ByteBuf createPlayerAbilities() {
        return createPlayerAbilities(ProtocolVersion.MINECRAFT_1_21);
    }

    public static ByteBuf createSpawnPosition(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).createSpawnPosition();
    }

    public static ByteBuf createSpawnPosition() {
        return createSpawnPosition(ProtocolVersion.MINECRAFT_1_21);
    }

    public static ByteBuf createPlayerPositionAndLook(ProtocolVersion protocolVersion, int teleportId) {
        return getAdapter(protocolVersion).createPlayerPositionAndLook(teleportId);
    }

    public static ByteBuf createPlayerPositionAndLook(int teleportId) {
        return createPlayerPositionAndLook(ProtocolVersion.MINECRAFT_1_21, teleportId);
    }

    public static ByteBuf createStartWaitingForLevelChunks(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).createStartWaitingForLevelChunks();
    }

    public static ByteBuf createChunkBatchStart(ProtocolVersion protocolVersion) {
        return getAdapter(protocolVersion).createChunkBatchStart();
    }

    public static ByteBuf createChunkBatchFinished(ProtocolVersion protocolVersion, int batchSize) {
        return getAdapter(protocolVersion).createChunkBatchFinished(batchSize);
    }

    /**
     * Clientbound Open Screen / Open Window for Auth GUI across all eras.
     *
     * @param protocolVersion negotiated player protocol version
     * @param windowId inventory window ID (e.g. 1)
     * @param windowType container type VarInt / inventory type (e.g. 2 for 3 rows chest in 1.14+)
     * @param title window title component
     */
    public static ByteBuf createOpenScreen(ProtocolVersion protocolVersion, int windowId, int windowType, Component title) {
        return getAdapter(protocolVersion).createOpenScreen(windowId, windowType, title);
    }

    /**
     * Constructs a Velocity typed {@link MinecraftPacket} for chat messages across all protocol versions.
     * Uses {@link LegacyChatPacket} for < 1.19 and {@link SystemChatPacket} for 1.19+.
     */
    public static MinecraftPacket createSystemChatPacket(ProtocolVersion protocolVersion, Component component) {
        if (protocolVersion != null && protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
            String json = net.kyori.adventure.text.serializer.gson.GsonComponentSerializer.gson().serialize(component);
            return new LegacyChatPacket(json, LegacyChatPacket.SYSTEM_TYPE, LegacyChatPacket.EMPTY_SENDER);
        }
        return new SystemChatPacket(new ComponentHolder(protocolVersion, component), ChatType.SYSTEM);
    }

    /**
     * Constructs an action bar {@link MinecraftPacket} for the on-screen actionbar timer across all versions.
     * Uses {@link LegacyChatPacket} for < 1.19 and {@link SystemChatPacket} for 1.19+.
     */
    public static MinecraftPacket createActionBarPacket(ProtocolVersion protocolVersion, Component component) {
        if (protocolVersion != null && protocolVersion.lessThan(ProtocolVersion.MINECRAFT_1_19)) {
            String json = net.kyori.adventure.text.serializer.gson.GsonComponentSerializer.gson().serialize(component);
            return new LegacyChatPacket(json, LegacyChatPacket.GAME_INFO_TYPE, LegacyChatPacket.EMPTY_SENDER);
        }
        return new SystemChatPacket(new ComponentHolder(protocolVersion, component), ChatType.GAME_INFO);
    }
}
