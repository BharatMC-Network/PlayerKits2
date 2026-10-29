package com.bharatmc.login.embedded.protocol;

import com.velocitypowered.api.network.ProtocolVersion;

import java.util.EnumMap;
import java.util.Map;

/**
 * Universal Registry mapping every {@link ProtocolVersion} supported by Velocity to its
 * corresponding {@link ProtocolAdapter}.
 *
 * <p>Supports every protocol from Minecraft 1.7.2 (protocol 4) to 26.x (protocol 777),
 * all 48 protocol versions without exception.</p>
 */
public final class ProtocolAdapterRegistry {

    private static final Map<ProtocolVersion, ProtocolAdapter> ADAPTERS = new EnumMap<>(ProtocolVersion.class);
    private static final ProtocolAdapter DEFAULT_ADAPTER;

    static {
        for (ProtocolVersion version : ProtocolVersion.values()) {
            if (version == null || version == ProtocolVersion.UNKNOWN) {
                continue;
            }

            ProtocolAdapter adapter;
            if (version.lessThan(ProtocolVersion.MINECRAFT_1_8)) {
                // Legacy era (1.7.2 - 1.7.10)
                adapter = new LegacyProtocolAdapter(version);
            } else if (version.lessThan(ProtocolVersion.MINECRAFT_1_14)) {
                // Classic era (1.8 - 1.13.2)
                adapter = new ClassicProtocolAdapter(version);
            } else if (version.lessThan(ProtocolVersion.MINECRAFT_1_20_2)) {
                // Modern pre-config era (1.14 - 1.20.1)
                adapter = new PreConfigProtocolAdapter(version);
            } else if (version.lessThan(ProtocolVersion.MINECRAFT_1_20_5)) {
                // Early config era (1.20.2 - 1.20.4)
                adapter = new Config1202ProtocolAdapter(version);
            } else if (version.lessThan(ProtocolVersion.MINECRAFT_1_21_2)) {
                // Modern config era (1.20.5 - 1.21.1)
                adapter = new Config1205ProtocolAdapter(version);
            } else if (version.lessThan(ProtocolVersion.MINECRAFT_1_21_9)) {
                // Modern 1.21.2 era (1.21.2 - 1.21.8)
                adapter = new Modern1212ProtocolAdapter(version);
            } else if (version.lessThan(ProtocolVersion.MINECRAFT_26_1)) {
                // Modern 1.21.11 era (1.21.9 - 1.21.11)
                adapter = new Modern12111ProtocolAdapter(version);
            } else {
                // Modern 26.x era (26.1 - 26.3+)
                adapter = new Modern26xProtocolAdapter(version);
            }

            ADAPTERS.put(version, adapter);
        }

        DEFAULT_ADAPTER = ADAPTERS.getOrDefault(
                ProtocolVersion.MINECRAFT_1_21,
                new Config1205ProtocolAdapter(ProtocolVersion.MINECRAFT_1_21)
        );
    }

    private ProtocolAdapterRegistry() {}

    /**
     * Retrieves the {@link ProtocolAdapter} for the given protocol version.
     * Never returns null.
     */
    public static ProtocolAdapter get(ProtocolVersion version) {
        if (version == null) {
            return DEFAULT_ADAPTER;
        }
        ProtocolAdapter adapter = ADAPTERS.get(version);
        return adapter != null ? adapter : DEFAULT_ADAPTER;
    }

    /**
     * Retrieves the {@link ProtocolAdapter} for the given raw protocol integer.
     */
    public static ProtocolAdapter get(int protocol) {
        return get(ProtocolVersion.getProtocolVersion(protocol));
    }
}
