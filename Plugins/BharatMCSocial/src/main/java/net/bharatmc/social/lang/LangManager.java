package net.bharatmc.social.lang;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.slf4j.Logger;
import org.yaml.snakeyaml.Yaml;

import java.io.*;
import java.nio.file.*;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * LangManager — loads and serves all player-facing messages from
 * plugins/BharatMCSocial/lang/<language>.yml
 *
 * Supported languages:
 *   - en_US    (English)
 *   - hinglish (Roman-script Hinglish — default for BharatMC)
 *
 * Usage:
 *   plugin.getLang().get("msg.self")                      → Component
 *   plugin.getLang().raw("friend.request-sent", "{player}", "Alex")  → Component with placeholder replaced
 *   plugin.getLang().str("general.no-player")             → raw String (for embedding)
 */
public class LangManager {

    private static final String DEFAULT_LANG = "hinglish";
    private static final String[] SUPPORTED   = {"en_US", "hinglish"};

    private final Path dataDirectory;
    private final Logger logger;
    private String language;

    /** Flattened key→value map (dot-notation keys, e.g. "friend.request-sent") */
    private final Map<String, String> messages = new LinkedHashMap<>();

    public LangManager(Path dataDirectory, Logger logger, String language) {
        this.dataDirectory = dataDirectory;
        this.logger = logger;
        this.language = resolveLang(language);
    }

    private String resolveLang(String requested) {
        for (String s : SUPPORTED) {
            if (s.equalsIgnoreCase(requested)) return s;
        }
        logger.warn("⚠️  Language '{}' is not supported. Falling back to '{}'.", requested, DEFAULT_LANG);
        return DEFAULT_LANG;
    }

    // ── Loading ───────────────────────────────────────────────

    public void load() throws IOException {
        Path langDir = dataDirectory.resolve("lang");
        Files.createDirectories(langDir);

        // Export bundled lang files if not present
        for (String lang : SUPPORTED) {
            Path target = langDir.resolve(lang + ".yml");
            if (!Files.exists(target)) {
                exportResource("/lang/" + lang + ".yml", target);
            }
        }

        Path file = langDir.resolve(language + ".yml");
        if (!Files.exists(file)) {
            logger.error("❌ Lang file not found: {}. Falling back to {}.", file, DEFAULT_LANG);
            language = DEFAULT_LANG;
            file = langDir.resolve(DEFAULT_LANG + ".yml");
        }

        messages.clear();
        Yaml yaml = new Yaml();
        try (InputStream is = Files.newInputStream(file)) {
            Map<String, Object> raw = yaml.load(is);
            if (raw != null) flatten("", raw);
        }
        logger.info("✅ Language loaded: {} ({} messages)", language, messages.size());
    }

    /** Reloads the current language file (hot-reload via /social reload). */
    public void reload() throws IOException {
        load();
    }

    /** Switch to a different language and reload. */
    public void setLanguage(String lang) throws IOException {
        this.language = resolveLang(lang);
        load();
    }

    public String getLanguage() { return language; }

    // ── Message Retrieval ─────────────────────────────────────

    /**
     * Get a message as a Component. Color codes using & are translated.
     * Returns a red error component if the key is missing.
     */
    public Component get(String key) {
        return leg(messages.getOrDefault(key, "&c[Missing: " + key + "]"));
    }

    /**
     * Get a message with placeholder replacement, returned as Component.
     * Placeholders provided as alternating key/value pairs:
     *   raw("msg.too-long", "{max}", "256")
     *   raw("friend.request-sent", "{player}", "Alex", "{server}", "PvP")
     */
    public Component raw(String key, String... replacements) {
        return leg(str(key, replacements));
    }

    /**
     * Get a message as a raw String (useful for string manipulation before converting).
     * Supports multiple placeholder replacements.
     */
    public String str(String key, String... replacements) {
        String value = messages.getOrDefault(key, "&c[Missing: " + key + "]");
        for (int i = 0; i + 1 < replacements.length; i += 2) {
            value = value.replace(replacements[i], replacements[i + 1]);
        }
        return value;
    }

    /**
     * Check if a key exists.
     */
    public boolean has(String key) {
        return messages.containsKey(key);
    }

    /**
     * Get an immutable view of all loaded messages (for debug/inspection).
     */
    public Map<String, String> getAllMessages() {
        return java.util.Collections.unmodifiableMap(messages);
    }

    // ── Helpers ───────────────────────────────────────────────

    private Component leg(String s) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(s);
    }

    /**
     * Recursively flattens a nested YAML map into dot-notation keys.
     * { general: { no-player: "..." } }  →  "general.no-player" = "..."
     */
    @SuppressWarnings("unchecked")
    private void flatten(String prefix, Map<String, Object> map) {
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = prefix.isEmpty() ? entry.getKey() : prefix + "." + entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                flatten(key, (Map<String, Object>) value);
            } else {
                messages.put(key, value != null ? value.toString() : "");
            }
        }
    }

    /**
     * Exports a bundled resource from the JAR to the data directory.
     */
    private void exportResource(String resourcePath, Path target) {
        try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
            if (is == null) {
                logger.warn("⚠️  Resource not found in JAR: {}", resourcePath);
                return;
            }
            Files.copy(is, target, StandardCopyOption.REPLACE_EXISTING);
            logger.info("📄 Exported language file: {}", target.getFileName());
        } catch (IOException e) {
            logger.error("❌ Failed to export resource {}: {}", resourcePath, e.getMessage());
        }
    }
}
