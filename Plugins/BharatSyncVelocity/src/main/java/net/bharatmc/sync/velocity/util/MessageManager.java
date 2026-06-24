package net.bharatmc.sync.velocity.util;

import net.bharatmc.sync.velocity.BharatSyncVelocity;
import com.velocitypowered.api.command.CommandSource;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Message Manager for Velocity Plugin
 * Handles loading and sending messages from messages.yml
 */
public class MessageManager {

    private final BharatSyncVelocity plugin;
    private final Map<String, Object> messages;
    private final LegacyComponentSerializer legacySerializer = LegacyComponentSerializer.legacyAmpersand();

    public MessageManager(BharatSyncVelocity plugin) {
        this.plugin = plugin;
        this.messages = new HashMap<>();
        loadMessages();
    }

    /**
     * Load messages from messages.yml file
     */
    private void loadMessages() {
        try {
            File messagesFile = new File(plugin.getDataDirectory().toFile(), "messages.yml");
            if (!messagesFile.exists()) {
                plugin.getLogger().info("Messages file not found, copying default messages...");
                copyDefaultMessages(messagesFile);
            }

            Yaml yaml = new Yaml();
            try (FileInputStream inputStream = new FileInputStream(messagesFile)) {
                Map<String, Object> data = yaml.load(inputStream);
                if (data != null) {
                    messages.putAll(data);
                }
            }

            plugin.getLogger().info("Messages loaded successfully");
        } catch (IOException e) {
            plugin.getLogger().error("Failed to load messages file: " + e.getMessage());
        }
    }

    /**
     * Copy default messages.yml from resources to data directory
     */
    private void copyDefaultMessages(File targetFile) {
        try {
            // Ensure data directory exists
            File dataDir = plugin.getDataDirectory().toFile();
            if (!dataDir.exists()) {
                dataDir.mkdirs();
            }

            // Copy from resources
            try (java.io.InputStream inputStream = plugin.getClass().getResourceAsStream("/messages.yml");
                    java.io.FileOutputStream outputStream = new java.io.FileOutputStream(targetFile)) {

                if (inputStream != null) {
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = inputStream.read(buffer)) > 0) {
                        outputStream.write(buffer, 0, length);
                    }
                    plugin.getLogger().info("Default messages.yml copied successfully");
                } else {
                    plugin.getLogger().warn("Default messages.yml not found in resources");
                }
            }
        } catch (IOException e) {
            plugin.getLogger().error("Failed to copy default messages file: " + e.getMessage());
        }
    }

    /**
     * Reload messages from file
     */
    public void reloadMessages() {
        messages.clear();
        loadMessages();
    }

    /**
     * Send a message to a command source
     */
    public void sendMessage(CommandSource source, String key) {
        sendMessage(source, key, new HashMap<>());
    }

    /**
     * Send a message with placeholders to a command source
     */
    public void sendMessage(CommandSource source, String key, Map<String, String> placeholders) {
        Object messageObj = getMessage(key);
        if (messageObj == null) {
            source.sendMessage(Component.text("Message not found: " + key));
            return;
        }

        if (messageObj instanceof String) {
            String message = (String) messageObj;
            message = replacePlaceholders(message, placeholders);
            // NO automatic prefix for messages.yml - let user customize
            source.sendMessage(legacySerializer.deserialize(message));
        } else if (messageObj instanceof List) {
            List<?> messageList = (List<?>) messageObj;
            for (Object msg : messageList) {
                if (msg instanceof String) {
                    String message = (String) msg;
                    message = replacePlaceholders(message, placeholders);
                    // NO automatic prefix for messages.yml - let user customize
                    source.sendMessage(legacySerializer.deserialize(message));
                }
            }
        }
    }

    /**
     * Send a message list to a command source
     */
    public void sendMessageList(CommandSource source, String key) {
        sendMessageList(source, key, new HashMap<>());
    }

    /**
     * Send a message list with placeholders to a command source
     */
    public void sendMessageList(CommandSource source, String key, Map<String, String> placeholders) {
        Object messageObj = getMessage(key);
        if (messageObj == null) {
            source.sendMessage(Component.text("Message not found: " + key));
            return;
        }

        if (messageObj instanceof List) {
            List<?> messageList = (List<?>) messageObj;
            for (Object msg : messageList) {
                if (msg instanceof String) {
                    String message = (String) msg;
                    message = replacePlaceholders(message, placeholders);
                    source.sendMessage(legacySerializer.deserialize(message));
                }
            }
        } else if (messageObj instanceof String) {
            String message = (String) messageObj;
            message = replacePlaceholders(message, placeholders);
            source.sendMessage(legacySerializer.deserialize(message));
        }
    }

    /**
     * Broadcast a message to all players
     */
    public void broadcastMessage(String key) {
        broadcastMessage(key, new HashMap<>());
    }

    /**
     * Broadcast a message with placeholders to all players
     */
    public void broadcastMessage(String key, Map<String, String> placeholders) {
        Object messageObj = getMessage(key);
        if (messageObj == null) {
            plugin.getLogger().warn("Broadcast message not found: " + key);
            return;
        }

        if (messageObj instanceof List) {
            List<?> messageList = (List<?>) messageObj;
            for (Object msg : messageList) {
                if (msg instanceof String) {
                    String message = (String) msg;
                    message = replacePlaceholders(message, placeholders);
                    Component component = legacySerializer.deserialize(message);
                    plugin.getServer().getAllPlayers().forEach(player -> player.sendMessage(component));
                }
            }
        } else if (messageObj instanceof String) {
            String message = (String) messageObj;
            message = replacePlaceholders(message, placeholders);
            Component component = legacySerializer.deserialize(message);
            plugin.getServer().getAllPlayers().forEach(player -> player.sendMessage(component));
        }
    }

    /**
     * Get a message object by key
     */
    public Object getMessage(String key) {
        String[] parts = key.split("\\.");
        Object current = messages;

        for (String part : parts) {
            if (current instanceof Map) {
                current = ((Map<?, ?>) current).get(part);
            } else {
                return null;
            }
        }

        return current;
    }

    /**
     * Get global prefix from messages
     */
    public String getGlobalPrefix() {
        Object prefixObj = messages.get("prefix");
        if (prefixObj instanceof String) {
            return (String) prefixObj;
        }
        return "&6&lBhARAT&b&lMC &8[&6Velocity&8] &r"; // Default fallback
    }

    /**
     * Replace placeholders in a message
     * Supports both %placeholder% and {placeholder} formats
     */
    public String replacePlaceholders(String message, Map<String, String> placeholders) {
        if (message == null || placeholders == null) {
            return message;
        }

        // Process standard placeholders
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            // Support both formats
            String key = entry.getKey();
            String value = entry.getValue() != null ? entry.getValue() : "";

            // Replace %placeholder% format (primary format)
            message = message.replace("%" + key + "%", value);

            // Also support {placeholder} format for backward compatibility
            message = message.replace("{" + key + "}", value);
        }

        // Add server-specific placeholders if not already in the map
        if (!placeholders.containsKey("bmc_server")) {
            message = message.replace("%bmc_server%", plugin.getConfigManager().getServerName());
        }

        // Add time placeholder if not already in the map
        if (!placeholders.containsKey("bmc_time")) {
            message = message.replace("%bmc_time%",
                    new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date()));
        }

        return message;
    }
}
