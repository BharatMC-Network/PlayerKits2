package net.bharatmc.sync.util;

import net.bharatmc.sync.BharatSync;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.platform.bukkit.BukkitAudiences;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.entity.Player;

import java.util.Map;

/**
 * MiniMessage utility class for modern text formatting
 * Supports RGB colors, gradients, and advanced formatting
 */
public class MiniMessageUtil {
    
    private static final MiniMessage miniMessage = MiniMessage.miniMessage();
    private static BharatSync plugin;
    
    /**
     * Initialize MiniMessageUtil with plugin instance
     */
    public static void initialize(BharatSync pluginInstance) {
        plugin = pluginInstance;
    }
    
    /**
     * Parse MiniMessage string to Component
     */
    public static Component parse(String message) {
        return miniMessage.deserialize(message);
    }
    
    /**
     * Parse MiniMessage string with placeholders
     */
    public static Component parse(String message, Map<String, String> placeholders) {
        TagResolver.Builder resolver = TagResolver.builder();
        
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            resolver.resolver(Placeholder.parsed(entry.getKey(), entry.getValue()));
        }
        
        return miniMessage.deserialize(message, resolver.build());
    }
    
    /**
     * Convert legacy & color codes to Component using Adventure API's built-in legacy serializer
     * No custom conversion - uses Adventure API library directly
     */
    public static Component legacyToComponent(String message) {
        if (message == null || message.isEmpty()) {
            return Component.empty();
        }
        
        // Use Adventure API's built-in legacy serializer - no custom conversion
        return LegacyComponentSerializer.legacySection().deserialize(message);
    }
    
    /**
     * Convert legacy message to MiniMessage format string
     * Uses Adventure API's legacy serializer, then serializes to MiniMessage
     */
    
    /**
     * Broadcast a MiniMessage/legacy string to ALL online players + console.
     * Does NOT require any players to be online � uses Bukkit's broadcast API.
     * Works with MiniMessage tags (<gradient:...>, <#rrggbb>, etc.) and & legacy codes.
     */
    public static void broadcast(String message) {
        if (message == null || message.isEmpty()) return;

        try {
            // Build a Component from the message string
            String normalized = message.replace("�", "&");

            // Convert legacy hex &# codes to MiniMessage <#rrggbb>
            if (normalized.contains("&#") && normalized.matches(".*&#[0-9A-Fa-f]{6}.*")) {
                normalized = normalized.replaceAll("&#([0-9A-Fa-f]{6})", "<#$1>");
            }

            boolean hasMiniMessage = normalized.contains("<") && normalized.contains(">");
            boolean hasLegacy     = normalized.matches(".*&(?!#)[0-9a-fA-Fk-oK-OrR].*");

            Component component;
            if (hasMiniMessage) {
                component = miniMessage.deserialize(normalized);
            } else if (hasLegacy) {
                component = LegacyComponentSerializer.legacyAmpersand().deserialize(normalized);
            } else {
                component = Component.text(normalized);
            }

            // Broadcast to players with native interactive component support
            for (org.bukkit.entity.Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                sendComponentToPlayer(p, component);
            }
            // Send to console as well (using legacy format since console can't hover/click)
            String _legacyMsg = LegacyComponentSerializer.legacySection().serialize(component);
            org.bukkit.Bukkit.getConsoleSender().sendMessage(_legacyMsg);

        } catch (Exception e) {
            // Fallback: strip to legacy and use broadcastMessage
            String legacy = message.replace("�", "&").replace("&", "�")
                                   .replaceAll("<[^>]+>", "");
            org.bukkit.Bukkit.broadcastMessage(legacy);
        }
    }

    public static String legacyToMiniMessage(String message) {
        if (message == null || message.isEmpty()) {
            return "";
        }
        
        // Convert \u00A7 to & first
        String normalized = message.replace("\u00A7", "&");
        
        // Use Adventure API to convert legacy to Component
        Component component = LegacyComponentSerializer.legacySection().deserialize(normalized);
        
        // Serialize Component to MiniMessage format
        return MiniMessage.miniMessage().serialize(component);
    }
    
    
    /**
     * Send MiniMessage to player with full hex and gradient support
     * Uses Adventure API directly - preserves hex colors and gradients
     * Automatically detects if message is legacy (& codes) or MiniMessage format
     */
    public static void sendMessage(Player player, String message) {
        if (player == null || message == null) return;
        
        // DEBUG: Log the message we're trying to send (only if debug mode is enabled)
        if (plugin != null && plugin.getConfigManager().isDebugMode()) {
            plugin.getLogger().info("📣 DEBUG: Sending message to " + player.getName() + ": " + message);
        }
        
        // CRITICAL: Normalize \u00A7 to & codes FIRST (before any processing)
        String originalMessage = message;
        message = message.replace("\u00A7", "&");
        
        try {
            Component component = null;
            String processed = message;
            
            // Step 1: Convert legacy hex codes (&#rrggbb) to MiniMessage format (<#rrggbb>)
            // CRITICAL: Must do this FIRST before checking for legacy codes!
            // Pattern: &# followed by exactly 6 hex digits
            boolean hasLegacyHexCodes = processed.contains("&#") && processed.matches(".*&#[0-9A-Fa-f]{6}.*");
            if (hasLegacyHexCodes) {
                // Convert all &#rrggbb patterns to <#rrggbb>
                processed = processed.replaceAll("&#([0-9A-Fa-f]{6})", "<#$1>");
                if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().info("🔧 [DEBUG] Converted hex codes: " + processed.substring(0, Math.min(100, processed.length())));
                }
            }
            
            // Step 2: Check what format we have AFTER hex conversion
            // Pattern: & followed by color/format code, but NOT &# (which would be an unconverted hex code)
            // This regex ensures we don't match &F in &#FF9100 (though it should be converted by now)
            boolean hasLegacyCodes = processed.matches(".*&(?!#)[0-9a-fA-Fk-oK-OrR].*");
            // Check for MiniMessage tags - be more lenient with detection
            boolean hasMiniMessageHexTags = processed.contains("<#") && processed.contains(">");
            boolean hasMiniMessageTags = processed.contains("<") && processed.contains(">");
            
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                // Log removed
                plugin.getLogger().info("🔧 [DEBUG] Message preview: " + processed.substring(0, Math.min(150, processed.length())));
            }
            
            // STRATEGY: If we have MIXED formats (both MiniMessage tags AND legacy codes),
            // we need to convert legacy codes to MiniMessage format first, OR parse as legacy then convert
            // Priority: Pure MiniMessage > Mixed (convert legacy to MiniMessage) > Pure Legacy > Plain text
            
            if ((hasMiniMessageTags || hasMiniMessageHexTags) && hasLegacyCodes) {
                // MIXED FORMAT: Has both MiniMessage tags (like <#rrggbb>) AND legacy codes (like &l)
                // Strategy: Convert <#rrggbb> back to legacy \u00A7x format, parse with legacy serializer,
                // then serialize to MiniMessage and parse again to get proper Component
                if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                    // Log removed
                }
                try {
                    // Step 1: Convert <#rrggbb> MiniMessage hex tags to \u00A7x\u00A7r\u00A7r\u00A7g\u00A7g\u00A7b\u00A7b format
                    String mixedMsg = processed;
                    java.util.regex.Pattern hexPattern = java.util.regex.Pattern.compile("<#([0-9A-Fa-f]{6})>");
                    java.util.regex.Matcher matcher = hexPattern.matcher(mixedMsg);
                    StringBuffer sb = new StringBuffer();
                    boolean foundHex = false;
                    
                    while (matcher.find()) {
                        foundHex = true;
                        String hex = matcher.group(1);
                        // Convert to \u00A7x\u00A7r\u00A7r\u00A7g\u00A7g\u00A7b\u00A7b format (Minecraft native hex format)
                        StringBuilder hexCode = new StringBuilder("\u00A7x");
                        for (int i = 0; i < hex.length(); i++) {
                            hexCode.append("\u00A7").append(Character.toLowerCase(hex.charAt(i)));
                        }
                        matcher.appendReplacement(sb, java.util.regex.Matcher.quoteReplacement(hexCode.toString()));
                    }
                    
                    if (foundHex) {
                        matcher.appendTail(sb);
                        mixedMsg = sb.toString();
                        // Remove any remaining MiniMessage tags
                        mixedMsg = mixedMsg.replaceAll("<[^>]+>", "");
                    }
                    
                    // Step 2: Convert & to \u00A7 for legacy parser
                    mixedMsg = mixedMsg.replace("&", "\u00A7");
                    
                    // Step 3: Parse with legacy serializer (handles both \u00A7 codes and \u00A7x hex)
                    Component legacyComponent = LegacyComponentSerializer.legacySection().deserialize(mixedMsg);
                    
                    // Step 4: Serialize to MiniMessage format and parse again to ensure all formatting is preserved
                    String miniMsgString = miniMessage.serialize(legacyComponent);
                    component = miniMessage.deserialize(miniMsgString);
                    
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        plugin.getLogger().info("✅ [DEBUG] Successfully parsed mixed format (hex->\u00A7x, legacy->MiniMessage)");
                    }
                } catch (Exception e) {
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        plugin.getLogger().warning("⚠️ [DEBUG] Mixed format parse failed: " + e.getMessage());
                        e.printStackTrace();
                    }
                    component = null;
                }
            } else if (hasMiniMessageTags || hasMiniMessageHexTags) {
                // Pure MiniMessage format (no legacy codes) - parse directly
                try {
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        plugin.getLogger().info("🔧 [DEBUG] Attempting MiniMessage parse: " + processed.substring(0, Math.min(100, processed.length())));
                    }
                    // Use the static instance for consistency
                    component = miniMessage.deserialize(processed);
                    // Verify component is not null and has content
                    if (component != null) {
                        // Check if component is empty (might indicate parsing issue)
                        String serialized = miniMessage.serialize(component);
                        if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                            // Log removed
                            plugin.getLogger().info("🔧 [DEBUG] Component serialized back: " + serialized.substring(0, Math.min(80, serialized.length())));
                        }
                    } else {
                        // Component is null - parsing might have failed silently
                        component = null;
                        if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                            plugin.getLogger().warning("⚠️ [DEBUG] MiniMessage returned null Component!");
                        }
                    }
                } catch (Exception e) {
                    // Log the error so we can see what's failing
                    component = null; // Ensure component is null on error
                    if (plugin != null) {
                        plugin.getLogger().warning("⚠️ [DEBUG] MiniMessage parse failed: " + e.getMessage());
                        if (plugin.getConfigManager().isDebugMode()) {
                            e.printStackTrace();
                            // Log removed
                        }
                    }
                    // If we have MiniMessage tags, we MUST parse them or they'll show as raw
                    // Try to fix common issues
                    if (hasMiniMessageTags && component == null) {
                        // Try escaping any problematic characters that might break MiniMessage
                        try {
                            // Sometimes MiniMessage needs escaping - try with escaped quotes
                            String escaped = processed.replace("'", "''");
                            component = miniMessage.deserialize(escaped);
                            if (component != null && plugin != null && plugin.getConfigManager().isDebugMode()) {
                                // Log removed
                            }
                        } catch (Exception e2) {
                            component = null; // Ensure null on failure
                        }
                    }
                }
            }
            
            // If MiniMessage failed or we have legacy codes, try legacy parsing
            if (component == null && hasLegacyCodes) {
                try {
                    // Convert & to \u00A7 for legacySection() which expects \u00A7 codes
                    String legacyMsg = processed.replace("&", "\u00A7");
                    
                    // Try legacyAmpersand first (for & codes) - if it exists
                    try {
                        component = LegacyComponentSerializer.legacyAmpersand().deserialize(processed);
                        if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                            plugin.getLogger().info("✅ [DEBUG] Parsed with legacyAmpersand()");
                        }
                    } catch (NoSuchMethodError | Exception e) {
                        // legacyAmpersand() doesn't exist or failed, use legacySection() with \u00A7 codes
                        component = LegacyComponentSerializer.legacySection().deserialize(legacyMsg);
                        if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                            plugin.getLogger().info("✅ [DEBUG] Parsed with legacySection() (converted & to \u00A7)");
                        }
                    }
                } catch (Exception e) {
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        plugin.getLogger().warning("⚠️ [DEBUG] Legacy parse failed: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
            }
            
            // If we have a Component, send it
            if (component != null) {
                sendComponentToPlayer(player, component);
                return;
            }
            
            // CRITICAL FALLBACK: If we have MiniMessage tags but no Component, we MUST convert them
            // Otherwise they'll show as raw text like "<#FF9100>B"
            if ((hasMiniMessageTags || hasMiniMessageHexTags) && !hasLegacyCodes && component == null) {
                // Pure MiniMessage format but parsing failed - convert hex tags to \u00A7x format
                if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                    // Log removed
                }
                try {
                    String convertedMsg = processed;
                    // Convert <#rrggbb> tags to \u00A7x\u00A7r\u00A7r\u00A7g\u00A7g\u00A7b\u00A7b format
                    java.util.regex.Pattern hexPattern = java.util.regex.Pattern.compile("<#([0-9A-Fa-f]{6})>");
                    java.util.regex.Matcher matcher = hexPattern.matcher(convertedMsg);
                    StringBuffer sb = new StringBuffer();
                    boolean found = false;
                    
                    while (matcher.find()) {
                        found = true;
                        String hex = matcher.group(1);
                        // Convert to \u00A7x\u00A7r\u00A7r\u00A7g\u00A7g\u00A7b\u00A7b format (Minecraft native hex format)
                        StringBuilder hexCode = new StringBuilder("\u00A7x");
                        for (int i = 0; i < hex.length(); i++) {
                            hexCode.append("\u00A7").append(Character.toLowerCase(hex.charAt(i)));
                        }
                        matcher.appendReplacement(sb, java.util.regex.Matcher.quoteReplacement(hexCode.toString()));
                    }
                    
                    if (found) {
                        matcher.appendTail(sb);
                        convertedMsg = sb.toString();
                        
                        // Remove any other MiniMessage tags we can't convert (after hex conversion)
                        convertedMsg = convertedMsg.replaceAll("<[^>]+>", "");
                        
                        if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                            plugin.getLogger().info("🔧 [DEBUG] Converted message: " + convertedMsg.substring(0, Math.min(100, convertedMsg.length())));
                        }
                        
                        // Parse as legacy Component with \u00A7x hex codes
                        component = LegacyComponentSerializer.legacySection().deserialize(convertedMsg);
                        if (component != null) {
                            sendComponentToPlayer(player, component);
                            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                                // Log removed
                            }
                            return;
                        }
                    } else {
                        if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                            plugin.getLogger().warning("⚠️ [DEBUG] No hex tags found in MiniMessage-only message");
                        }
                    }
                } catch (Exception e2) {
                    if (plugin != null) {
                        plugin.getLogger().warning("⚠️ [DEBUG] Hex conversion fallback failed: " + e2.getMessage());
                        if (plugin.getConfigManager().isDebugMode()) {
                            e2.printStackTrace();
                        }
                    }
                }
            }
            
            // Fallback: No Component created, send as plain text
            if (hasLegacyCodes || hasMiniMessageTags) {
                // If we have color codes but couldn't parse, convert & to \u00A7 and try Bukkit native
                String fallbackMsg = processed.replace("&", "\u00A7");
                // Remove MiniMessage tags if present (they won't work with Bukkit native)
                fallbackMsg = fallbackMsg.replaceAll("<[^>]+>", "");
                player.sendMessage(fallbackMsg);
                if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().warning("⚠️ [DEBUG] Final fallback: Sent as \u00A7 codes, removed MiniMessage tags");
                }
            } else {
                // Plain text - send as-is
                player.sendMessage(processed);
            }
        } catch (Exception e) {
            // Final fallback: convert & to \u00A7 and send via Bukkit native
            if (plugin != null) {
                plugin.getLogger().warning("⚠️ Error parsing message: " + e.getMessage());
                if (plugin.getConfigManager().isDebugMode()) {
                    e.printStackTrace();
                }
            }
            String fallbackMessage = originalMessage.replace("\u00A7", "&").replace("&", "\u00A7");
            player.sendMessage(fallbackMessage);
        }
    }
    
    /**
     * Convert legacy color codes to MiniMessage format
     * Uses Adventure API's serializer for proper conversion (handles mixed formats correctly)
     * This is the SAFE way to convert - preserves hex codes and existing MiniMessage tags
     */
    public static String convertLegacyToMiniMessage(String text) {
        if (text == null || text.isEmpty()) return "";
        
        // Normalize \u00A7 to & first
        String normalized = text.replace("\u00A7", "&");
        
        // CRITICAL: Use Adventure API's built-in conversion instead of manual replacement
        // This handles edge cases like:
        // - Mixed hex codes and legacy codes: &#FF9100&lText -> <#FF9100><bold>Text
        // - Existing MiniMessage tags: <bold>Text&cRed -> <bold>Text<red>Red
        // - Complex combinations correctly
        
        try {
            // Step 1: Convert legacy hex codes (&#rrggbb) to MiniMessage format (<#rrggbb>)
            boolean hasLegacyHexCodes = normalized.matches(".*&#[0-9A-Fa-f]{6}.*");
            if (hasLegacyHexCodes) {
                normalized = normalized.replaceAll("&#([0-9A-Fa-f]{6})", "<#$1>");
            }
            
            // Step 2: Parse legacy codes to Component (handles all legacy codes correctly)
            // Try legacyAmpersand() first for & codes, fallback to legacySection() with \u00A7 conversion
            Component legacyComponent;
            try {
                legacyComponent = LegacyComponentSerializer.legacyAmpersand().deserialize(normalized);
            } catch (NoSuchMethodError | Exception e) {
                // legacyAmpersand() doesn't exist or failed, convert & to \u00A7 and use legacySection()
                String legacyMsg = normalized.replace("&", "\u00A7");
                legacyComponent = LegacyComponentSerializer.legacySection().deserialize(legacyMsg);
            }
            
            // Step 3: Serialize Component to MiniMessage format (this is the correct conversion)
            // This preserves hex colors, gradients, and properly converts legacy codes
            return MiniMessage.miniMessage().serialize(legacyComponent);
        } catch (Exception e) {
            // If conversion fails, return original (fallback will handle it)
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().warning("⚠️ [DEBUG] Failed to convert legacy to MiniMessage: " + e.getMessage());
                // Log removed
            }
            return normalized; // Return normalized text, let fallback handle it
        }
    }
    
    /**
     * Send Component directly to player using Adventure API
     * Preserves hex colors and gradients - DO NOT convert to legacy
     * Public for use by BroadcastManager
     */
    public static void sendComponentToPlayer(Player player, Component component) {
        if (player == null || component == null) return;
        
        try {
            // Method 1: Try using Adventure API Audience (Paper/Spigot 1.16+)
            // Check if Player implements Audience interface
            try {
                if (Audience.class.isAssignableFrom(player.getClass())) {
                    ((Audience) player).sendMessage(component);
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        // Log removed
                    }
                    return;
                }
            } catch (Exception e) {
                // Not an Audience, continue
            }
            
            // Method 2: Try using BukkitAudiences adapter if available
            try {
                BukkitAudiences audiences = BukkitAudiences.create(plugin);
                Audience audience = audiences.player(player);
                audience.sendMessage(component);
                audiences.close();
                if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                    // Log removed
                }
                return;
            } catch (NoClassDefFoundError | Exception e) {
                // BukkitAudiences not available in pom.xml, continue to reflection
                if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().info("⚠️ [DEBUG] BukkitAudiences failed: " + e.getMessage());
                }
            }
            
            // Method 3: Use reflection to call sendMessage(Component) if it exists (Spigot 1.16+)
            try {
                java.lang.reflect.Method sendMethod = player.getClass().getMethod("sendMessage", Component.class);
                sendMethod.invoke(player, component);
                if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().info("✅ [DEBUG] Sent via reflection sendMessage(Component)");
                }
                return;
            } catch (NoSuchMethodException e) {
                // Method doesn't exist, continue to NMS packet
            } catch (Exception e) {
                // Other reflection error, continue to NMS packet
                if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().info("⚠️ [DEBUG] Reflection sendMessage failed: " + e.getMessage());
                }
            }
            
            // Method 4: Send Component via NMS packet (preserves hex colors)
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                // Log removed
            }
            sendComponentPacket(player, component);
            
        } catch (Exception e) {
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().warning("⚠️ Error sending Component to player: " + e.getMessage());
                e.printStackTrace();
            }
            // Last resort: Convert to legacy with \u00A7 codes (Bukkit will parse them natively)
            try {
                String legacyMessage = LegacyComponentSerializer.legacySection().serialize(component);
                // Convert & to \u00A7 for Bukkit's native color parsing
                legacyMessage = legacyMessage.replace("&", "\u00A7");
                player.sendMessage(legacyMessage);
                
                if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().info("✅ [DEBUG] Sent via legacy fallback with \u00A7 codes: " + legacyMessage.substring(0, Math.min(50, legacyMessage.length())));
                }
            } catch (Exception e2) {
                // If even legacy fails, try to serialize component one more time with ampersand serializer
                try {
                    String finalMessage = LegacyComponentSerializer.legacyAmpersand().serialize(component);
                    finalMessage = finalMessage.replace("&", "\u00A7");
                    player.sendMessage(finalMessage);
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        // Log removed
                    }
                } catch (Exception e3) {
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        plugin.getLogger().warning("⚠️ All fallback methods failed: " + e3.getMessage());
                    }
                }
            }
        }
    }
    
    /**
     * Send Component via NMS packet (preserves hex colors and gradients)
     */
    private static void sendComponentPacket(Player player, Component component) {
        try {
            // Serialize Component to JSON using Adventure's Gson serializer (proper Minecraft JSON format)
            String json;
            try {
                // Use Adventure's Gson serializer to convert Component to proper Minecraft JSON
                // This preserves all colors including hex and gradients
                json = net.kyori.adventure.text.serializer.gson.GsonComponentSerializer.gson().serialize(component);
            } catch (NoClassDefFoundError | Exception e) {
                // If Gson serializer not available, convert Component to legacy text
                // LegacyComponentSerializer.serialize() converts Component back to string with & codes
                // NMS ChatSerializer expects \u00A7 codes, so convert & to \u00A7
                String legacyText = LegacyComponentSerializer.legacySection().serialize(component);
                // Convert & codes to \u00A7 codes for NMS (NMS expects \u00A7, not &)
                legacyText = legacyText.replace("&", "\u00A7");
                // Escape properly for JSON
                legacyText = legacyText.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
                json = "{\"text\":\"" + legacyText + "\"}";
            }
            
            // Get NMS classes
            Class<?> chatComponentClass = getNMSClass("IChatBaseComponent");
            Class<?> packetClass = getNMSClass("PacketPlayOutChat");
            
            // Create chat component from JSON using NMS ChatSerializer
            Class<?> chatSerializerClass = getNMSClass("IChatBaseComponent$ChatSerializer");
            Object chatComponent = chatSerializerClass.getMethod("a", String.class).invoke(null, json);
            
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                // Log removed
            }
            
            // Create CHAT packet (not ACTIONBAR - for regular messages)
            Object packet = packetClass.getConstructor(chatComponentClass, getNMSClass("ChatMessageType"))
                    .newInstance(chatComponent, getNMSClass("ChatMessageType").getEnumConstants()[0]);
            
            // Send packet
            Object playerConnection = player.getClass().getMethod("getHandle").invoke(player);
            Object connection = playerConnection.getClass().getField("playerConnection").get(playerConnection);
            connection.getClass().getMethod("sendPacket", getNMSClass("Packet")).invoke(connection, packet);
            
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                // Log removed
            }
            
        } catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException | 
                 java.lang.reflect.InvocationTargetException | InstantiationException | NoSuchFieldException e) {
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().warning("⚠️ NMS packet error: " + e.getMessage());
                e.printStackTrace();
            }
            // Don't throw - fall back to Bukkit native sendMessage
            throw new RuntimeException("Failed to send Component packet", e); // Re-throw to trigger fallback
        } catch (Exception e) {
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().warning("⚠️ NMS packet error: " + e.getMessage());
                e.printStackTrace();
            }
            // Don't throw - fall back to Bukkit native sendMessage
            throw new RuntimeException("Failed to send Component packet", e); // Re-throw to trigger fallback
        }
    }
    
    /**
     * Send MiniMessage to player with placeholders and full hex/gradient support
     * Uses Adventure API directly - preserves hex colors and gradients
     * Automatically detects if message is legacy (& codes) or MiniMessage format
     */
    public static void sendMessage(Player player, String message, Map<String, String> placeholders) {
        if (player == null || message == null) return;
        
        // Apply placeholders first
        if (placeholders != null) {
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                message = message.replace("{" + entry.getKey() + "}", entry.getValue());
                message = message.replace("%" + entry.getKey() + "%", entry.getValue());
            }
        }
        
        // Send using the main sendMessage method
        sendMessage(player, message);
    }
    
    /**
     * Send ActionBar to player using MiniMessage with full hex/gradient support
     * Uses Adventure API Component directly - preserves hex colors and gradients
     * Automatically detects if message is legacy (& codes) or MiniMessage format
     */
    public static void sendActionBar(Player player, String message) {
        if (player == null || message == null) return;
        
        // CRITICAL: Normalize \u00A7 to & codes FIRST (before any processing)
        String originalMessage = message;
        message = message.replace("\u00A7", "&");
        
        try {
            Component component = null;
            String processed = message;
            
            // Step 1: Convert legacy hex codes (&#rrggbb) to MiniMessage format (<#rrggbb>)
            // CRITICAL: Must do this FIRST before checking for legacy codes!
            boolean hasLegacyHexCodes = processed.contains("&#") && processed.matches(".*&#[0-9A-Fa-f]{6}.*");
            if (hasLegacyHexCodes) {
                // Convert all &#rrggbb patterns to <#rrggbb>
                processed = processed.replaceAll("&#([0-9A-Fa-f]{6})", "<#$1>");
            }
            
            // Step 2: Check what format we have AFTER hex conversion
            // Pattern: & followed by color/format code, but NOT &# (which would be an unconverted hex code)
            boolean hasLegacyCodes = processed.matches(".*&(?!#)[0-9a-fA-Fk-oK-OrR].*");
            boolean hasMiniMessageTags = processed.contains("<") && processed.contains(">");
            
            // STRATEGY: Try to parse the message - if it has ANY color codes, parse as Component
            // Priority: MiniMessage > Legacy > Plain text
            
            if (hasMiniMessageTags) {
                // Try MiniMessage first (handles hex colors <#rrggbb>)
                try {
                    component = MiniMessage.miniMessage().deserialize(processed);
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        // Log removed
                    }
                } catch (Exception e) {
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        plugin.getLogger().warning("⚠️ [DEBUG] ActionBar MiniMessage parse failed: " + e.getMessage());
                    }
                    // Fall through to legacy parsing
                }
            }
            
            // If MiniMessage failed or we have legacy codes, try legacy parsing
            if (component == null && hasLegacyCodes) {
                try {
                    // Convert & to \u00A7 for legacySection() which expects \u00A7 codes
                    String legacyMsg = processed.replace("&", "\u00A7");
                    
                    // Try legacyAmpersand first (for & codes) - if it exists
                    try {
                        component = LegacyComponentSerializer.legacyAmpersand().deserialize(processed);
                        if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                            plugin.getLogger().info("✅ [DEBUG] ActionBar parsed with legacyAmpersand()");
                        }
                    } catch (NoSuchMethodError | Exception e) {
                        // legacyAmpersand() doesn't exist or failed, use legacySection() with \u00A7 codes
                        component = LegacyComponentSerializer.legacySection().deserialize(legacyMsg);
                        if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                            plugin.getLogger().info("✅ [DEBUG] ActionBar parsed with legacySection() (converted & to \u00A7)");
                        }
                    }
                } catch (Exception e) {
                    if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                        plugin.getLogger().warning("⚠️ [DEBUG] ActionBar Legacy parse failed: " + e.getMessage());
                        e.printStackTrace();
                    }
                }
            }
            
            // If we have a Component, send it
            if (component != null) {
                sendActionBarComponent(player, component);
                return;
            }
            
            // Fallback: No Component created, send as plain text with \u00A7 codes
            if (hasLegacyCodes || hasMiniMessageTags) {
                String fallbackMsg = processed.replace("&", "\u00A7");
                fallbackMsg = fallbackMsg.replaceAll("<[^>]+>", ""); // Remove MiniMessage tags
                try {
                    java.lang.reflect.Method actionBarMethod = player.getClass().getMethod("sendActionBar", String.class);
                    actionBarMethod.invoke(player, fallbackMsg);
                } catch (Exception e) {
                    sendActionBarPacket(player, fallbackMsg);
                }
            } else {
                // Plain text - send as ActionBar
                try {
                    java.lang.reflect.Method actionBarMethod = player.getClass().getMethod("sendActionBar", String.class);
                    actionBarMethod.invoke(player, processed);
                } catch (Exception e) {
                    sendActionBarPacket(player, processed);
                }
            }
        } catch (Exception e) {
            // Final fallback: convert & to \u00A7 and send via ActionBar
            if (plugin != null) {
                plugin.getLogger().warning("⚠️ Error parsing ActionBar message: " + e.getMessage());
            }
            String fallbackMessage = originalMessage.replace("\u00A7", "&").replace("&", "\u00A7");
            try {
                java.lang.reflect.Method actionBarMethod = player.getClass().getMethod("sendActionBar", String.class);
                actionBarMethod.invoke(player, fallbackMessage);
            } catch (Exception e2) {
                sendActionBarPacket(player, fallbackMessage);
            }
        }
    }
    
    /**
     * Send ActionBar Component directly to player using Adventure API
     */
    private static void sendActionBarComponent(Player player, Component component) {
        try {
            // Try using Adventure API Audience (Paper/1.16+)
            if (player instanceof Audience) {
                ((Audience) player).sendActionBar(component);
                return;
            }
            
            // Fallback: Try to use BukkitAudiences if available
            try {
                BukkitAudiences audiences = BukkitAudiences.create(plugin);
                Audience audience = audiences.player(player);
                audience.sendActionBar(component);
                audiences.close();
                return;
            } catch (Exception e) {
                // BukkitAudiences not available, continue to reflection method
            }
            
            // Final fallback: Use reflection to call sendActionBar(Component) if it exists
            try {
                player.getClass().getMethod("sendActionBar", Component.class).invoke(player, component);
                return;
            } catch (Exception e) {
                // Method doesn't exist, use Component packet
            }
            
            // Send Component via NMS packet
            sendActionBarComponentPacket(player, component);
            
        } catch (Exception e) {
            if (plugin != null) {
                plugin.getLogger().warning("⚠️ Error sending ActionBar Component: " + e.getMessage());
            }
            // Last resort: Convert to legacy
        String legacyMessage = LegacyComponentSerializer.legacySection().serialize(component);
        sendActionBarPacket(player, legacyMessage);
        }
    }
    
    /**
     * Send ActionBar Component via NMS packet (preserves hex colors and gradients)
     */
    private static void sendActionBarComponentPacket(Player player, Component component) {
        try {
            // Serialize Component to JSON using Adventure's Gson serializer (proper Minecraft JSON format)
            String json;
            try {
                // Use Adventure's Gson serializer to convert Component to proper Minecraft JSON
                // This preserves all colors including hex and gradients
                json = net.kyori.adventure.text.serializer.gson.GsonComponentSerializer.gson().serialize(component);
            } catch (NoClassDefFoundError | Exception e) {
                // If Gson serializer not available, convert Component to legacy text
                // LegacyComponentSerializer.serialize() converts Component back to string with & codes
                // NMS ChatSerializer expects \u00A7 codes, so convert & to \u00A7
                String legacyText = LegacyComponentSerializer.legacySection().serialize(component);
                // Convert & codes to \u00A7 codes for NMS (NMS expects \u00A7, not &)
                legacyText = legacyText.replace("&", "\u00A7");
                // Escape properly for JSON
                legacyText = legacyText.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
                json = "{\"text\":\"" + legacyText + "\"}";
            }
            
            // Get NMS classes
            Class<?> chatComponentClass = getNMSClass("IChatBaseComponent");
            Class<?> packetClass = getNMSClass("PacketPlayOutChat");
            Class<?> chatMessageTypeClass = getNMSClass("ChatMessageType");
            
            // Create chat component from JSON
            Class<?> chatSerializerClass = getNMSClass("IChatBaseComponent$ChatSerializer");
            Object chatComponent = chatSerializerClass.getMethod("a", String.class).invoke(null, json);
            
            // Get GAME_INFO enum value (ActionBar)
            Object[] enumConstants = chatMessageTypeClass.getEnumConstants();
            Object gameInfo = null;
            for (Object constant : enumConstants) {
                if (constant.toString().equals("GAME_INFO") || constant.toString().contains("GAME_INFO")) {
                    gameInfo = constant;
                    break;
                }
            }
            if (gameInfo == null && enumConstants.length > 0) {
                gameInfo = enumConstants[0];
            }
            
            // Create packet with GAME_INFO type (ActionBar)
            Object packet;
            try {
                // Try constructor with UUID (1.16+)
                packet = packetClass.getConstructor(chatComponentClass, chatMessageTypeClass, java.util.UUID.class)
                        .newInstance(chatComponent, gameInfo, null);
            } catch (Exception e) {
                // Fallback: Try constructor without UUID (older versions)
                packet = packetClass.getConstructor(chatComponentClass, chatMessageTypeClass)
                        .newInstance(chatComponent, gameInfo);
            }
            
            // Send packet
            Object playerConnection = player.getClass().getMethod("getHandle").invoke(player);
            Object connection = playerConnection.getClass().getField("playerConnection").get(playerConnection);
            connection.getClass().getMethod("sendPacket", getNMSClass("Packet")).invoke(connection, packet);
            
        } catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException | 
                 java.lang.reflect.InvocationTargetException | InstantiationException | NoSuchFieldException e) {
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().warning("⚠️ Error sending ActionBar Component packet: " + e.getMessage());
                e.printStackTrace();
            }
            throw new RuntimeException("Failed to send ActionBar Component packet", e); // Re-throw to trigger fallback
        } catch (Exception e) {
            if (plugin != null && plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().warning("⚠️ Error sending ActionBar Component packet: " + e.getMessage());
                e.printStackTrace();
            }
            throw new RuntimeException("Failed to send ActionBar Component packet", e); // Re-throw to trigger fallback
        }
    }
    
    /**
     * Send ActionBar to player with placeholders and full hex/gradient support
     * Uses Adventure API Component directly - preserves hex colors and gradients
     * Automatically detects if message is legacy (& codes) or MiniMessage format
     */
    public static void sendActionBar(Player player, String message, Map<String, String> placeholders) {
        if (player == null || message == null) return;
        
        // Apply placeholders first
        if (placeholders != null) {
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                message = message.replace("{" + entry.getKey() + "}", entry.getValue());
                message = message.replace("%" + entry.getKey() + "%", entry.getValue());
            }
        }
        
        // Send using the main sendActionBar method
        sendActionBar(player, message);
    }
    
    /**
     * Send title to player using MiniMessage with full hex/gradient support
     * Uses Adventure API directly - preserves hex colors and gradients
     */
    public static void sendTitle(Player player, String title, String subtitle, int fadeIn, int stay, int fadeOut) {
        if (player == null) return;
        
        try {
            Component titleComponent = parseLegacyOrMiniMessage(title);
            Component subtitleComponent = parseLegacyOrMiniMessage(subtitle);
            
            // Send Components directly via reflection or Audience
            sendTitleComponents(player, titleComponent, subtitleComponent, fadeIn, stay, fadeOut);
        } catch (Exception e) {
            // Fallback to legacy strings
            if (plugin != null) {
                plugin.getLogger().warning("⚠️ Error sending title, using legacy: " + e.getMessage());
            }
            player.sendTitle(
                title != null ? title.replace('&', '\u00A7') : "",
                subtitle != null ? subtitle.replace('&', '\u00A7') : "",
                fadeIn, stay, fadeOut
            );
        }
    }
    
    /**
     * Parse message - automatically detects legacy or MiniMessage format
     */
    private static Component parseLegacyOrMiniMessage(String message) {
        if (message == null || message.isEmpty()) {
            return Component.empty();
        }
        
        if (message.contains("&") || message.contains("\u00A7")) {
            // Legacy format - use Adventure API's legacy serializer
            String normalized = message.replace("\u00A7", "&");
            return LegacyComponentSerializer.legacyAmpersand().deserialize(normalized);
        } else {
            // MiniMessage format
            return parse(message);
        }
    }
    
    /**
     * Send title Components using Adventure API
     */
    private static void sendTitleComponents(Player player, Component title, Component subtitle, int fadeIn, int stay, int fadeOut) {
        try {
            // Try using Adventure API Audience
            if (player instanceof Audience) {
                ((Audience) player).showTitle(
                    net.kyori.adventure.title.Title.title(title, subtitle,
                        net.kyori.adventure.title.Title.Times.times(
                            java.time.Duration.ofMillis(fadeIn * 50),
                            java.time.Duration.ofMillis(stay * 50),
                            java.time.Duration.ofMillis(fadeOut * 50)
                        )
                    )
                );
                return;
            }
            
            // Try BukkitAudiences
            try {
                BukkitAudiences audiences = BukkitAudiences.create(plugin);
                Audience audience = audiences.player(player);
                audience.showTitle(
                    net.kyori.adventure.title.Title.title(title, subtitle,
                        net.kyori.adventure.title.Title.Times.times(
                            java.time.Duration.ofMillis(fadeIn * 50),
                            java.time.Duration.ofMillis(stay * 50),
                            java.time.Duration.ofMillis(fadeOut * 50)
                        )
                    )
                );
                audiences.close();
                return;
            } catch (Exception e) {
                // Continue to fallback
            }
            
            // Fallback: Convert to legacy strings
            String titleLegacy = LegacyComponentSerializer.legacySection().serialize(title);
            String subtitleLegacy = LegacyComponentSerializer.legacySection().serialize(subtitle);
        player.sendTitle(titleLegacy, subtitleLegacy, fadeIn, stay, fadeOut);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send title", e);
        }
    }
    
    /**
     * Send title to player with placeholders and full hex/gradient support
     * Uses Adventure API directly - preserves hex colors and gradients
     */
    public static void sendTitle(Player player, String title, String subtitle, Map<String, String> placeholders, int fadeIn, int stay, int fadeOut) {
        if (player == null) return;
        
        // Apply placeholders first
        if (placeholders != null) {
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                title = title.replace("{" + entry.getKey() + "}", entry.getValue());
                subtitle = subtitle.replace("{" + entry.getKey() + "}", entry.getValue());
            }
        }
        
        // Send using the main sendTitle method
        sendTitle(player, title, subtitle, fadeIn, stay, fadeOut);
    }
    
    
    /**
     * Get MiniMessage examples for documentation
     */
    public static String[] getExamples() {
        return new String[]{
            "Basic colors: <red>Red <green>Green <blue>Blue",
            "RGB colors: <#ff0000>Red <#00ff00>Green <#0000ff>Blue",
            "Gradients: <gradient:red:blue>Gradient Text</gradient>",
            "Rainbow: <rainbow>Rainbow Text</rainbow>",
            "Bold/Italic: <bold>Bold</bold> <italic>Italic</italic>",
            "Clickable: <click:run_command:/help>Click me!</click>",
            "Hover: <hover:show_text:'Hover text'>Hover me!</hover>",
            "Combined: <bold><gradient:red:blue>Fancy Text</gradient></bold>"
        };
    }
    
    /**
     * Send ActionBar packet using NMS reflection
     */
    private static void sendActionBarPacket(Player player, String message) {
        try {
            // Get NMS classes
            Class<?> chatComponentClass = getNMSClass("IChatBaseComponent");
            Class<?> packetClass = getNMSClass("PacketPlayOutChat");
            Class<?> chatMessageTypeClass = getNMSClass("ChatMessageType");
            
            // Create chat component
            Object chatComponent = createChatComponent(message);
            
            // Create packet
            Object packet = createActionBarPacket(chatComponent);
            
            // Send packet
            Object playerConnection = player.getClass().getMethod("getHandle").invoke(player);
            Object connection = playerConnection.getClass().getField("playerConnection").get(playerConnection);
            connection.getClass().getMethod("sendPacket", getNMSClass("Packet")).invoke(connection, packet);
            
        } catch (Exception e) {
            // Try alternative method using modern Spigot API if available
            try {
                // Use reflection to call sendActionBar if available
                player.getClass().getMethod("sendActionBar", String.class).invoke(player, message);
            } catch (Exception e2) {
                // If all methods fail, just log the error
                // Don't send fallback message to avoid chat spam
            }
        }
    }
    
    /**
     * Get NMS class by name
     */
    private static Class<?> getNMSClass(String name) throws ClassNotFoundException {
        String version = org.bukkit.Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3];
        return Class.forName("net.minecraft.server." + version + "." + name);
    }
    
    /**
     * Create chat component from message
     */
    private static Object createChatComponent(String message) throws Exception {
        Class<?> chatSerializerClass = getNMSClass("IChatBaseComponent$ChatSerializer");
        return chatSerializerClass.getMethod("a", String.class).invoke(null, "{\"text\":\"" + message + "\"}");
    }
    
    /**
     * Create ActionBar packet
     */
    private static Object createActionBarPacket(Object chatComponent) throws Exception {
        Class<?> packetClass = getNMSClass("PacketPlayOutChat");
        Class<?> chatMessageTypeClass = getNMSClass("ChatMessageType");
        Class<?> chatComponentClass = getNMSClass("IChatBaseComponent");
        
        // Get GAME_INFO enum value (ActionBar)
        Object[] enumConstants = chatMessageTypeClass.getEnumConstants();
        Object gameInfo = null;
        for (Object constant : enumConstants) {
            if (constant.toString().equals("GAME_INFO")) {
                gameInfo = constant;
                break;
            }
        }
        
        if (gameInfo == null) {
            // Fallback to first available type
            gameInfo = enumConstants[0];
        }
        
        return packetClass.getConstructor(chatComponentClass, chatMessageTypeClass, java.util.UUID.class)
                .newInstance(chatComponent, gameInfo, null);
    }
}



