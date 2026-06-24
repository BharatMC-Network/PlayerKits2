package net.bharatmc.sync.util;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.placeholders.PlaceholderManager;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import me.clip.placeholderapi.PlaceholderAPI;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * Message Manager for handling customizable messages from messages.yml
 */
public class MessageManager {
    
    private final BharatSync plugin;
    private final PlaceholderManager placeholderManager;
    private Map<String, Object> messages;
    
    public MessageManager(BharatSync plugin) {
        this.plugin = plugin;
        this.placeholderManager = new PlaceholderManager(plugin);
        this.messages = new HashMap<>();
        loadMessages();
    }
    
    /**
     * Load messages from messages.yml file
     */
    public void loadMessages() {
        try {
            File messagesFile = new File(plugin.getDataFolder(), "messages.yml");
            if (!messagesFile.exists()) {
                plugin.saveResource("messages.yml", false);
            }
            
            // Load YAML file
            org.bukkit.configuration.file.YamlConfiguration config = 
                org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(messagesFile);
            
            // Convert to Map for easier access
            messages = config.getValues(true);
            
            // Log removed
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error loading messages: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Get a message with PAPI placeholders replaced
     * Automatically adds universal prefix if message doesn't already start with it
     */
    public String getMessage(String path, Player player) {
        Object messageObj = getNestedValue(messages, path);
        
        if (messageObj == null) {
            return getPrefixedMessage("&cMessage not found: " + path);
        }
        
        String message = messageObj.toString();
        
        // Replace prefix placeholders first
        message = replacePrefixPlaceholders(message);
        
        // Get universal prefix and add it if message doesn't already start with it
        String prefix = getBMCPrefix();
        if (!prefix.isEmpty() && !message.trim().isEmpty()) {
            // Check if message already starts with prefix (to avoid duplication)
            // CRITICAL: Exclude &# from regex to preserve hex codes during comparison
            // Pattern: & followed by color code, but NOT &# (hex codes)
            String prefixPlain = prefix.replaceAll("&(?!#)[0-9a-fA-Fk-oK-OrR]", "").replaceAll("§(?!#)[0-9a-fA-Fk-oK-OrR]", "");
            String messagePlain = message.trim().replaceAll("&(?!#)[0-9a-fA-Fk-oK-OrR]", "").replaceAll("§(?!#)[0-9a-fA-Fk-oK-OrR]", "");
            if (!messagePlain.startsWith(prefixPlain)) {
                message = prefix + message;
            }
        }
        
        // Replace PAPI placeholders if player is provided and PAPI is available
        if (player != null && plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            message = PlaceholderAPI.setPlaceholders(player, message);
        }
        
        // NO COLOR CONVERSION HERE - Return raw message with & codes intact
        // Color parsing will be done by MiniMessageUtil when sending to players
        // For console, LegacyComponentSerializer will handle it
        
        return message;
    }
    
    /**
     * Get raw message from messages.yml WITHOUT color conversion (for placeholder replacement)
     * Automatically adds universal prefix if message doesn't already start with it
     */
    private String getRawMessage(String path, Player player) {
        Object messageObj = getNestedValue(messages, path);
        
        if (messageObj == null) {
            return null;
        }
        
        if (messageObj instanceof String) {
            String message = (String) messageObj;
            
            // CRITICAL: Normalize § to & codes FIRST (before any processing)
            message = message.replace("§", "&");
            
            // Replace prefix placeholders
            message = replacePrefixPlaceholders(message);
            
            // Get universal prefix and add it if message doesn't already start with it
            String prefix = getBMCPrefix();
            if (!prefix.isEmpty() && !message.trim().isEmpty()) {
                // Check if message already starts with prefix (to avoid duplication)
                // CRITICAL: Exclude &# from regex to preserve hex codes during comparison
                String prefixPlain = prefix.replaceAll("&(?!#)[0-9a-fA-Fk-oK-OrR]", "").replaceAll("§(?!#)[0-9a-fA-Fk-oK-OrR]", "");
                String messagePlain = message.trim().replaceAll("&(?!#)[0-9a-fA-Fk-oK-OrR]", "").replaceAll("§(?!#)[0-9a-fA-Fk-oK-OrR]", "");
                if (!messagePlain.startsWith(prefixPlain)) {
                    message = prefix + message;
                }
            }
            
            // NO color conversion here - return raw with & codes intact
            return message;
        }
        
        return null;
    }
    
    /**
     * Get raw message list from messages.yml WITHOUT color conversion (for placeholder replacement)
     * For grouped messages (lists), adds prefix only to the FIRST line to avoid prefix duplication
     * NORMALIZES § to & codes early to ensure consistent color handling
     */
    private List<String> getRawMessageList(String path, Player player) {
        Object messageObj = getNestedValue(messages, path);
        
        if (messageObj == null) {
            return java.util.Collections.emptyList();
        }
        
        if (messageObj instanceof List) {
            @SuppressWarnings("unchecked")
            List<String> messageList = (List<String>) messageObj;
            
            String prefix = getBMCPrefix();
            List<String> result = new java.util.ArrayList<>();
            boolean isFirstLine = true;
            
            for (String message : messageList) {
                if (message != null) {
                    // CRITICAL: Normalize § to & codes FIRST (before any processing)
                    message = message.replace("§", "&");
                    
                    // Replace prefix placeholders
                    message = replacePrefixPlaceholders(message);
                    
                        // For grouped messages (multi-line), add prefix ONLY to the first non-empty line
                        if (!prefix.isEmpty() && !message.trim().isEmpty()) {
                            if (isFirstLine) {
                                // Check if first line already starts with prefix (to avoid duplication)
                                // CRITICAL: Exclude &# from regex to preserve hex codes during comparison
                                String prefixPlain = prefix.replaceAll("&(?!#)[0-9a-fA-Fk-oK-OrR]", "").replaceAll("§(?!#)[0-9a-fA-Fk-oK-OrR]", "");
                                String messagePlain = message.trim().replaceAll("&(?!#)[0-9a-fA-Fk-oK-OrR]", "").replaceAll("§(?!#)[0-9a-fA-Fk-oK-OrR]", "");
                                if (!messagePlain.startsWith(prefixPlain)) {
                                    message = prefix + message;
                                }
                                isFirstLine = false; // Mark that we've added prefix to first line
                            }
                        // Subsequent lines get NO prefix (they're part of the grouped message)
                    } else if (message.trim().isEmpty()) {
                        // Empty line - don't mark as first line, allow next non-empty line to get prefix
                        // But only if we haven't found a first line yet
                    }
                    
                    // NO color conversion here - return raw with & codes intact
                    result.add(message);
                }
            }
            
            return result;
        }
        
        return java.util.Collections.emptyList();
    }
    
    /**
     * Get a message with PAPI placeholders replaced and Adventure API formatting
     */
    public String getMessage(String path) {
        Object messageObj = getNestedValue(messages, path);
        
        if (messageObj == null) {
            return getPrefixedMessage("&cMessage not found: " + path);
        }
        
        String message = messageObj.toString();
        
        // Replace prefix placeholders
        message = replacePrefixPlaceholders(message);
        
        // Use Adventure API's built-in legacy serializer - no custom conversion
        Component component = LegacyComponentSerializer.legacySection().deserialize(message.replace("§", "&"));
        // Serialize back to legacy for compatibility
        return LegacyComponentSerializer.legacySection().serialize(component);
    }
    
    /**
     * Get a list of messages with PAPI placeholders replaced
     * PRESERVES color codes - returns raw messages with & codes intact
     */
    public List<String> getMessageList(String path, Player player) {
        // Use getRawMessageList to preserve color codes - no premature conversion
        return getRawMessageList(path, player);
    }
    
    /**
     * Get a list of messages with PAPI placeholders replaced (for broadcast - no specific player)
     * PRESERVES color codes - normalizes § to & codes early
     */
    public List<String> getMessageList(String path) {
        Object messageObj = getNestedValue(messages, path);
        
        if (messageObj instanceof List) {
            @SuppressWarnings("unchecked")
            List<String> messageList = (List<String>) messageObj;
            
            List<String> result = new java.util.ArrayList<>();
            for (String message : messageList) {
                // CRITICAL: Normalize § to & codes FIRST (before any processing)
                message = message.replace("§", "&");
                
                // Replace prefix placeholders
                message = replacePrefixPlaceholders(message);
                
                // NO automatic prefix for messages.yml - let user customize
                
                // NO COLOR CONVERSION HERE - Return raw message with & codes intact
                // Color parsing will be done by MiniMessageUtil when sending to players
                
                result.add(message);
            }
            
            return result;
        }
        
        return java.util.Arrays.asList(getPrefixedMessage("&cMessage list not found: " + path));
    }
    
    /**
     * Send a message to a command sender using PAPI placeholders with full hex/gradient support
     */
    public void sendMessage(CommandSender sender, String path) {
        Player player = sender instanceof Player ? (Player) sender : null;
        // Use getRawMessage to preserve & codes before placeholder replacement
        String message = getRawMessage(path, player);
        
        if (message == null || message.isEmpty()) {
            return;
        }
        
        // CRITICAL: Normalize § to & codes early (before any processing)
        message = message.replace("§", "&");
        
        // Replace PAPI/store placeholders
        if (player != null) {
            message = placeholderManager.replacePlaceholders(message, player);
        }
        
        // Call PlaceholderAPI if available
        if (player != null && plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            try {
                String beforePAPI = message;
                message = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, message);
                
                // Verify colors weren't stripped
                if (plugin.getConfigManager().isDebugMode() && beforePAPI.contains("&") && !message.contains("&")) {
                    plugin.getLogger().warning("⚠️ [DEBUG] PlaceholderAPI stripped color codes in sendMessage!");
                }
            } catch (Exception e) {
                plugin.getLogger().warning("⚠️ Error calling PlaceholderAPI: " + e.getMessage());
            }
        }
        
        // Use MiniMessageUtil for full hex/gradient support
        if (player != null) {
            MiniMessageUtil.sendMessage(player, message);
        } else {
            // For console, convert & to § and use Bukkit native (console supports § codes)
            String consoleMessage = message.replace("&", "§");
            // Remove MiniMessage tags if present (console doesn't support them)
            consoleMessage = consoleMessage.replaceAll("<[^>]+>", "");
            sender.sendMessage(consoleMessage);
        }
    }

    public String getMessageNoPrefix(String path, Player player, Map<String, String> placeholders) {
        Object messageObj = getNestedValue(messages, path);
        if (messageObj == null) {
            return "";
        }

        String message = messageObj.toString();
        if (message == null || message.isEmpty()) {
            return "";
        }

        // Normalize § to & codes early
        message = message.replace("§", "&");

        // Replace prefix placeholders (%prefix%), but DO NOT auto-prepend the prefix
        message = replacePrefixPlaceholders(message);

        // Replace custom placeholders from Map
        if (placeholders != null) {
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue() != null ? entry.getValue() : "";
                message = message.replace("{" + key + "}", value);
                message = message.replace("%" + key + "%", value);
            }
        }

        // Replace store-specific placeholders (%bmc_*)
        if (player != null) {
            message = placeholderManager.replacePlaceholders(message, player);
        }

        // PlaceholderAPI last
        if (player != null && plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            try {
                message = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, message);
            } catch (Exception e) {
                plugin.getLogger().warning("⚠️ Error calling PlaceholderAPI: " + e.getMessage());
            }
        }

        return message;
    }
    
    /**
     * Send a message to a command sender with placeholders using PAPI placeholders with full hex/gradient support
     */
    public void sendMessage(CommandSender sender, String path, Map<String, String> placeholders) {
        Player player = sender instanceof Player ? (Player) sender : null;
        // Get raw message WITHOUT color conversion first
        String message = getRawMessage(path, player);
        
        if (message == null || message.isEmpty()) {
            return;
        }
        
        // CRITICAL: Normalize § to & codes early (before any processing)
        message = message.replace("§", "&");
        
        // Set context placeholders first
        if (placeholders != null) {
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                placeholderManager.setContextPlaceholder(entry.getKey(), entry.getValue());
            }
        }
        
        // IMPORTANT: Replace placeholders in correct order to preserve color codes
        // 1. Custom placeholders from Map (highest priority)
        // 2. Store-specific placeholders (%bmc_*)
        // 3. PlaceholderAPI LAST (preserves & codes)
        
        // Step 1: Replace custom placeholders from Map
        if (placeholders != null) {
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue() != null ? entry.getValue() : "";
                message = message.replace("{" + key + "}", value);
                message = message.replace("%" + key + "%", value);
            }
        }
        
        // Step 2: Replace store-specific placeholders (%bmc_*)
        if (player != null) {
            message = placeholderManager.replacePlaceholders(message, player);
        }
        
        // Step 3: Call PlaceholderAPI LAST (for external placeholders like %vault_balance%)
        if (player != null && plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            try {
                String beforePAPI = message;
                message = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, message);
                
                // Verify colors weren't stripped
                if (plugin.getConfigManager().isDebugMode() && beforePAPI.contains("&") && !message.contains("&")) {
                    plugin.getLogger().warning("⚠️ [DEBUG] PlaceholderAPI stripped color codes in sendMessage with placeholders!");
                }
            } catch (Exception e) {
                plugin.getLogger().warning("⚠️ Error calling PlaceholderAPI: " + e.getMessage());
            }
        }
        
        // Use MiniMessageUtil for full hex/gradient support (preserves colors)
        if (player != null) {
            MiniMessageUtil.sendMessage(player, message);
        } else {
            // For console, convert & to § and use Bukkit native (console supports § codes)
            String consoleMessage = message.replace("&", "§");
            // Remove MiniMessage tags if present (console doesn't support them)
            consoleMessage = consoleMessage.replaceAll("<[^>]+>", "");
            sender.sendMessage(consoleMessage);
        }
        
        // Clear context placeholders after use
        if (placeholders != null) {
            for (String key : placeholders.keySet()) {
                placeholderManager.clearContextPlaceholder(key);
            }
        }
    }
    
    /**
     * Send a list of messages to a command sender using PAPI placeholders with full hex/gradient support
     */
    public void sendMessageList(CommandSender sender, String path) {
        Player player = sender instanceof Player ? (Player) sender : null;
        // Use getRawMessageList to preserve & codes - no premature color conversion
        List<String> messages = getRawMessageList(path, player);
        
        for (String message : messages) {
            if (message == null || message.trim().isEmpty()) {
                continue;
            }
            
            // CRITICAL: Normalize § to & codes early (before any processing)
            message = message.replace("§", "&");
            
            // IMPORTANT: Replace placeholders in correct order to preserve color codes
            // 1. Store-specific placeholders (%bmc_*)
            // 2. PlaceholderAPI LAST (for external placeholders)
            
            // Step 1: Replace store-specific placeholders
            if (player != null) {
                message = placeholderManager.replacePlaceholders(message, player);
            }
            
            // Step 2: Call PlaceholderAPI LAST (for external placeholders)
            if (player != null && plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
                try {
                    String beforePAPI = message;
                    message = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, message);
                    
                    // Verify colors weren't stripped
                    if (plugin.getConfigManager().isDebugMode() && beforePAPI.contains("&") && !message.contains("&")) {
                        plugin.getLogger().warning("⚠️ [DEBUG] PlaceholderAPI stripped color codes in getMessageList!");
                        // Log removed
                        // Log removed
                    }
                } catch (Exception e) {
                    plugin.getLogger().warning("⚠️ Error calling PlaceholderAPI: " + e.getMessage());
                }
            }
            
            // Use MiniMessageUtil for full hex/gradient support (preserves colors)
            if (player != null) {
                MiniMessageUtil.sendMessage(player, message);
            } else {
                // For console, use Adventure API's built-in legacy serializer
                Component component = LegacyComponentSerializer.legacySection().deserialize(message);
                String legacyMessage = LegacyComponentSerializer.legacySection().serialize(component);
                sender.sendMessage(legacyMessage);
            }
        }
    }

    /**
     * Send a list of messages with custom placeholders.
     */
    public void sendMessageList(CommandSender sender, String path, Map<String, String> placeholders) {
        Player player = sender instanceof Player ? (Player) sender : null;
        // Get raw messages WITHOUT color conversion first
        List<String> messages = getRawMessageList(path, player);
        
        if (messages == null || messages.isEmpty()) {
            return;
        }
        
        // Set context placeholders first
        if (placeholders != null) {
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                placeholderManager.setContextPlaceholder(entry.getKey(), entry.getValue());
            }
        }
        
        for (String message : messages) {
            if (message == null || message.trim().isEmpty()) {
                continue;
            }
            
            // CRITICAL: Normalize § to & codes early (before any processing)
            message = message.replace("§", "&");
            
            // IMPORTANT: Process placeholders in correct order to preserve color codes
            // 1. Replace custom placeholders from Map first (they take precedence)
            // 2. Replace store-specific placeholders (%bmc_*)
            // 3. Call PlaceholderAPI LAST (it should preserve & codes, but we check)
            
            // Step 1: Replace custom placeholders from the placeholders Map
            if (placeholders != null) {
                for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue() != null ? entry.getValue() : "";
                    
                    // Replace both {key} and %key% formats using literal replacement
                    // String.replace() uses literal matching, not regex, so it's safe
                    message = message.replace("{" + key + "}", value);
                    message = message.replace("%" + key + "%", value);
                }
            }
            
            // Step 2: Replace store-specific placeholders (%bmc_*)
            if (player != null) {
                message = placeholderManager.replacePlaceholders(message, player);
            }
            
            // Step 3: Call PlaceholderAPI LAST for any remaining external placeholders
            // PlaceholderAPI should preserve & codes, but we verify this
            if (player != null) {
                if (plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
                    try {
                        String beforePAPI = message;
                        message = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, message);
                        
                        // Debug: Check if PlaceholderAPI corrupted color codes
                        if (plugin.getConfigManager().isDebugMode()) {
                            if (beforePAPI.contains("&") && !message.contains("&")) {
                                plugin.getLogger().warning("⚠️ [DEBUG] PlaceholderAPI may have stripped color codes!");
                                // Log removed
                                // Log removed
                            }
                            if (message.contains("&?!") || message.contains("&?")) {
                                plugin.getLogger().warning("⚠️ [DEBUG] PlaceholderAPI created invalid color codes!");
                                // Log removed
                                // Log removed
                            }
                        }
                    } catch (Exception e) {
                        plugin.getLogger().warning("⚠️ Error calling PlaceholderAPI: " + e.getMessage());
                    }
                }
            }
            
            // Use MiniMessageUtil for full hex/gradient support (preserves colors)
            if (player != null) {
                MiniMessageUtil.sendMessage(player, message);
            } else {
                // For console, convert & to § and use Bukkit native (console supports § codes)
                String consoleMessage = message.replace("&", "§");
                // Remove MiniMessage tags if present (console doesn't support them)
                consoleMessage = consoleMessage.replaceAll("<[^>]+>", "");
                sender.sendMessage(consoleMessage);
            }
        }

        // Clear context placeholders after use
        if (placeholders != null) {
            for (String key : placeholders.keySet()) {
                placeholderManager.clearContextPlaceholder(key);
            }
        }
    }
    
    
    /**
     * Send a custom message with automatic prefix
     */
    public void sendCustomMessage(CommandSender sender, String message) {
        String prefixedMessage = getPrefixedMessage(message);
        
        if (sender instanceof Player) {
            // Use Adventure API via MiniMessageUtil for players
            MiniMessageUtil.sendMessage((Player) sender, prefixedMessage);
        } else {
            // For console, convert & to § and use Bukkit native (console supports § codes)
            String consoleMessage = prefixedMessage.replace("&", "§");
            // Remove MiniMessage tags if present (console doesn't support them)
            consoleMessage = consoleMessage.replaceAll("<[^>]+>", "");
            sender.sendMessage(consoleMessage);
        }
    }
    
    /**
     * Send a custom message with automatic prefix and PAPI placeholders
     */
    public void sendCustomMessage(CommandSender sender, String message, Player player) {
        String processedMessage = message;
        
        // Replace PAPI placeholders if player is provided and PAPI is available
        if (player != null && plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
            processedMessage = PlaceholderAPI.setPlaceholders(player, processedMessage);
        }
        
        String prefixedMessage = getPrefixedMessage(processedMessage);
        
        if (sender instanceof Player) {
            // Use Adventure API via MiniMessageUtil for players
            MiniMessageUtil.sendMessage((Player) sender, prefixedMessage);
        } else {
            // For console, convert & to § and use Bukkit native (console supports § codes)
            String consoleMessage = prefixedMessage.replace("&", "§");
            // Remove MiniMessage tags if present (console doesn't support them)
            consoleMessage = consoleMessage.replaceAll("<[^>]+>", "");
            sender.sendMessage(consoleMessage);
        }
    }
    
    /**
     * Get a message with automatic prefix applied
     * Returns raw string with & codes intact for MiniMessageUtil processing
     */
    public String getPrefixedMessage(String message) {
        if (message == null) return message;
        
        // Get prefix and append to message
        String prefix = getBMCPrefix();
        String fullMessage = prefix + message;
        
        // Return raw message with & codes intact - MiniMessageUtil will handle color parsing
        // Normalize § to & if present
        return fullMessage.replace("§", "&");
    }
    
    /**
     * Get unified prefix (direct from messages.yml root level)
     * This single prefix is used throughout the entire plugin
     * Returns empty string if prefix is not configured
     */
    public String getBMCPrefix() {
        Object prefixObj = getNestedValue(messages, "prefix");
        if (prefixObj instanceof String) {
            return (String) prefixObj;
        }
        // No hardcoded fallback - prefix must be configured in messages.yml
        return "";
    }
    
    /**
     * Replace prefix placeholders in a message
     * All prefixes now use the single unified prefix from messages.yml
     */
    public String replacePrefixPlaceholders(String message) {
        if (message == null) return message;
        
        String unifiedPrefix = getBMCPrefix();
        
        // Replace all prefix placeholders with unified prefix
        message = message.replace("%prefix%", unifiedPrefix);
        message = message.replace("%prefix_bmc%", unifiedPrefix);
        message = message.replace("%prefix_store%", unifiedPrefix);
        
        return message;
    }
    
    /**
     * Get nested value from map using dot notation
     * Handles both flat maps (from getValues(true)) and nested maps
     */
    private Object getNestedValue(Map<String, Object> map, String path) {
        // First try direct key lookup (for flat maps from getValues(true))
        if (map.containsKey(path)) {
            return map.get(path);
        }
        
        // If not found, try nested traversal (for actual nested maps)
        String[] keys = path.split("\\.");
        Object current = map;
        
        for (String key : keys) {
            if (current instanceof Map) {
                @SuppressWarnings("unchecked")
                Map<String, Object> currentMap = (Map<String, Object>) current;
                current = currentMap.get(key);
            } else {
                return null;
            }
        }
        
        return current;
    }
    
    /**
     * Get global prefix from messages
     * Returns empty string if prefix is not configured
     */
    public String getGlobalPrefix() {
        Object prefixObj = messages.get("prefix");
        if (prefixObj instanceof String) {
            return (String) prefixObj;
        }
        // No hardcoded fallback - prefix must be configured in messages.yml
        return "";
    }
    
    /**
     * Reload messages from file
     */
    public void reload() {
        loadMessages();
    }
}

