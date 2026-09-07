package net.bharatmc.sync.listeners;

import net.bharatmc.sync.BharatSync;
import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.bukkit.Bukkit;
import org.bukkit.plugin.messaging.PluginMessageListener;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Plugin Message Listener for receiving commands from Velocity
 */
public class StorePluginMessageListener implements PluginMessageListener {
    
    private final BharatSync plugin;
    private final Map<java.util.UUID, Long> commandCooldowns = new ConcurrentHashMap<>();
    private static final long COMMAND_COOLDOWN_MS = 3000; // 3 second cooldown per player
    
    public StorePluginMessageListener(BharatSync plugin) {
        this.plugin = plugin;
    }
    
    @Override
    public void onPluginMessageReceived(String channel, org.bukkit.entity.Player player, byte[] message) {
        // Handle BharatMC store channel
        if (channel.equals("bharatmc:store")) {
            handleBharatMCStoreMessage(player, message);
        }
        // Handle BungeeCord channel
        else if (channel.equals("BungeeCord")) {
            handleBungeeCordMessage(player, message);
        }
    }
    
    /**
     * Handle messages from the BharatMC store channel
     */
    private void handleBharatMCStoreMessage(org.bukkit.entity.Player player, byte[] message) {
        try {
            ByteArrayDataInput in = ByteStreams.newDataInput(message);
            String messageType = in.readUTF();
            
            if (messageType.equals("EXECUTE_COMMAND")) {
                // SECURITY: Prevent spamming from compromised Velocity plugins
                java.util.UUID playerUuid = player.getUniqueId();
                long now = System.currentTimeMillis();

                // FIX #8: Evict expired entries on every check to prevent map growing forever
                commandCooldowns.entrySet().removeIf(e -> now - e.getValue() > COMMAND_COOLDOWN_MS * 10);

                if (commandCooldowns.containsKey(playerUuid) && (now - commandCooldowns.get(playerUuid)) < COMMAND_COOLDOWN_MS) {
                    plugin.getDebugLogger().warning("⚠️ Rate-limiting EXECUTE_COMMAND from " + player.getName() + " (Spam protection)");
                    return;
                }
                commandCooldowns.put(playerUuid, now);

                int commandId = in.readInt();
                String rawCommand = in.readUTF();

                // SECURITY: sanitize before execution — strip newlines, shell separators, backticks
                String command = sanitizePluginMessageCommand(rawCommand);
                if (command.isEmpty()) {
                    plugin.getLogger().warning("⚠️ Received empty/invalid EXECUTE_COMMAND via plugin message — blocked.");
                    // Still send failure result to prevent getting stuck
                    sendExecuteCommandResult(player, commandId, false);
                    return;
                }

                // Execute the command on the main thread
                Bukkit.getScheduler().runTask(plugin, () -> {
                    boolean success = Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
                    if (!success) {
                        plugin.getLogger().warning("⚠️ Plugin-message command execution failed: " + command);
                    }
                    sendExecuteCommandResult(player, commandId, success);
                });
            } else if (messageType.equals("TakeCoins")) {
                String transactionIdStr = in.readUTF();
                String uuidStr = in.readUTF();
                String name = in.readUTF();
                int amount = in.readInt();
                String description = in.readUTF();

                // Take coins asynchronously via api
                plugin.getAPI().takeCoins(name, amount, description).thenAccept(result -> {
                    Bukkit.getScheduler().runTask(plugin, () -> {
                        com.google.common.io.ByteArrayDataOutput out = ByteStreams.newDataOutput();
                        out.writeUTF("TakeCoinsResult");
                        out.writeUTF(transactionIdStr);
                        out.writeUTF(uuidStr);
                        out.writeBoolean(result.isSuccess());
                        String msg = result.getMessage();
                        out.writeUTF(msg != null ? msg : "Unknown status message");

                        org.bukkit.entity.Player onlinePlayer = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(name);
                        if (onlinePlayer != null && onlinePlayer.isOnline()) {
                            onlinePlayer.sendPluginMessage(plugin, "bharatmc:store", out.toByteArray());
                        }
                    });
                });
            } else if (messageType.equals("BROADCAST_MESSAGE")) {
                String jsonData = in.readUTF();
                
                // Log removed
                
                // Process broadcast message on main thread
                Bukkit.getScheduler().runTask(plugin, () -> {
                    processBroadcastMessage(jsonData);
                });
            }
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing plugin message: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().severe("Stacktrace: " + e.toString());
            }
        }
    }
    
    /**
     * Process broadcast message from backend
     */
    private void processBroadcastMessage(String jsonData) {
        try {
            if (jsonData == null || jsonData.trim().isEmpty()) {
                plugin.getLogger().warning("⚠️ Received empty broadcast message");
                return;
            }
            
            Gson gson = new Gson();
            JsonObject data;
            try {
                data = gson.fromJson(jsonData, JsonObject.class);
            } catch (Exception e) {
                plugin.getLogger().severe("❌ Invalid JSON in broadcast message: " + jsonData);
                return;
            }
            
            if (data == null) {
                plugin.getLogger().warning("⚠️ Failed to parse broadcast message JSON");
                return;
            }
            
            String type = data.has("type") && !data.get("type").isJsonNull()
                ? data.get("type").getAsString() : "unknown";
            
            if (type == null || type.trim().isEmpty()) {
                plugin.getLogger().warning("⚠️ Broadcast message missing 'type' field");
                return;
            }
            
            // Route to appropriate handler
            switch (type) {
                case "donor_announcement":
                    processDonorAnnouncement(data);
                    break;
                case "announcement_notification":
                    processAnnouncementNotification(data);
                    break;
                case "changelog_notification":
                    processChangelogNotification(data);
                    break;
                case "purchase_completed":
                    processPurchaseBroadcast(data);
                    break;
                case "group_broadcast":
                    processGroupBroadcast(data);
                    break;
                case "milestone":
                    processMilestone(data);
                    break;
                case "server_event":
                    processServerEvent(data);
                    break;
                case "package_received":
                    processPackageReceived(data);
                    break;
                default:
                    // Broadcast system removed
                    break;
            }
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing broadcast message: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Process donor announcement
     */
    private void processDonorAnnouncement(JsonObject announcement) {
        try {
            if (announcement == null) {
                plugin.getLogger().warning("⚠️ Received null donor announcement data");
                return;
            }
            
            // Use the centralized DonationManager to process the donation
            plugin.getDonationManager().processDonationFromJsonObject(announcement);
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing donor announcement: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                e.printStackTrace();
            }
        }
    }
    
    /**
     * Process announcement notification
     */
    private void processAnnouncementNotification(JsonObject notification) {
        try {
            JsonObject data = notification.has("data") ? notification.get("data").getAsJsonObject() : notification;
            
            String title = data.has("title") ? data.get("title").getAsString() : "New Announcement";
            String message = data.has("message") ? data.get("message").getAsString() : "";
            String priority = data.has("priority") ? data.get("priority").getAsString() : "normal";
            String server = data.has("server") ? data.get("server").getAsString() : "all";
            String directLink = data.has("directLink") ? data.get("directLink").getAsString() : "";
            
            // Check if this announcement is for this server
            String currentServer = plugin.getConfigManager().getServerName();
            if (!server.equals("all") && !server.equals(currentServer)) {
                plugin.getDebugLogger().info("Skipping announcement for different server: " + server + " (current: " + currentServer + ")");
                return;
            }
            
            // Create announcement notification messages
            java.util.List<String> messages = new java.util.ArrayList<>();
            
            // Add priority-based prefix
            String priorityPrefix = "";
            String priorityColor = "&7";
            switch (priority.toLowerCase()) {
                case "urgent":
                    priorityPrefix = "&c&l🚨 URGENT: ";
                    priorityColor = "&c";
                    break;
                case "high":
                    priorityPrefix = "&6&l⚠️ IMPORTANT: ";
                    priorityColor = "&6";
                    break;
                case "normal":
                    priorityPrefix = "&e&l📢 ";
                    priorityColor = "&e";
                    break;
                case "low":
                    priorityPrefix = "&a&lℹ️ ";
                    priorityColor = "&a";
                    break;
            }
            
            messages.add(priorityPrefix + title);
            if (!message.isEmpty()) {
                // Check if we should show full message or just preview
                if (plugin.getConfigManager().isShowFullMessage()) {
                    messages.add(priorityColor + message);
                } else {
                    // Show only preview
                    String displayMessage = message.length() > plugin.getConfigManager().getPreviewLength() 
                        ? message.substring(0, plugin.getConfigManager().getPreviewLength()) + "..." 
                        : message;
                    messages.add(priorityColor + displayMessage);
                }
            }
            if (!directLink.isEmpty()) {
                messages.add("&7Click here to read more: &b" + directLink);
            }
            messages.add("&7Use &e/bmc announcements &7to see all announcements");
            // Broadcast system removed
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing announcement notification: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Process changelog notification
     */
    private void processChangelogNotification(JsonObject notification) {
        try {
            JsonObject data = notification.has("data") ? notification.get("data").getAsJsonObject() : notification;
            
            String version = data.has("version") ? data.get("version").getAsString() : "Unknown";
            String title = data.has("title") ? data.get("title").getAsString() : "New Update";
            String description = data.has("description") ? data.get("description").getAsString() : "";
            String type = data.has("type") ? data.get("type").getAsString() : "minor";
            String server = data.has("server") ? data.get("server").getAsString() : "all";
            String directLink = data.has("directLink") ? data.get("directLink").getAsString() : "";
            boolean isFeatured = data.has("isFeatured") ? data.get("isFeatured").getAsBoolean() : false;
            
            // Check if this changelog is for this server
            String currentServer = plugin.getConfigManager().getServerName();
            if (!server.equals("all") && !server.equals(currentServer)) {
                plugin.getDebugLogger().info("Skipping changelog for different server: " + server + " (current: " + currentServer + ")");
                return;
            }
            
            // Create changelog notification messages
            java.util.List<String> messages = new java.util.ArrayList<>();
            
            // Add type-based prefix
            String typePrefix = "";
            String typeColor = "&7";
            switch (type.toLowerCase()) {
                case "major":
                    typePrefix = "&c&l🚀 MAJOR UPDATE: ";
                    typeColor = "&c";
                    break;
                case "minor":
                    typePrefix = "&a&l✨ UPDATE: ";
                    typeColor = "&a";
                    break;
                case "patch":
                    typePrefix = "&b&l🔧 PATCH: ";
                    typeColor = "&b";
                    break;
                case "hotfix":
                    typePrefix = "&e&l🔥 HOTFIX: ";
                    typeColor = "&e";
                    break;
            }
            
            if (isFeatured) {
                messages.add("&6&l⭐ FEATURED UPDATE!");
            }
            
            messages.add(typePrefix + title + " &7v" + version);
            if (!description.isEmpty()) {
                // Check if we should show full description or just preview
                if (plugin.getConfigManager().isShowFullMessage()) {
                    messages.add(typeColor + description);
                } else {
                    // Show only preview
                    String displayDescription = description.length() > plugin.getConfigManager().getPreviewLength() 
                        ? description.substring(0, plugin.getConfigManager().getPreviewLength()) + "..." 
                        : description;
                    messages.add(typeColor + displayDescription);
                }
            }
            if (!directLink.isEmpty()) {
                messages.add("&7Click here to see full changelog: &b" + directLink);
            }
            messages.add("&7Use &e/bmc changelogs &7to see all updates");
            // Broadcast system removed
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing changelog notification: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Process purchase completion broadcast
     * CRITICAL: This is the main entry point for purchase broadcasts from the REST API/websocket
     */
    private void processPurchaseBroadcast(JsonObject data) {
        try {
            if (data == null) {
                plugin.getLogger().warning("⚠️ Received null purchase broadcast data");
                return;
            }
            
            String playerName = data.has("player") && !data.get("player").isJsonNull()
                ? data.get("player").getAsString() : "Unknown Player";
            String itemName = data.has("item") && !data.get("item").isJsonNull()
                ? data.get("item").getAsString() : "Unknown Item";
            String server = data.has("server") && !data.get("server").isJsonNull()
                ? data.get("server").getAsString() : plugin.getConfigManager().getServerName();
            
            // Validate required fields
            if (playerName == null || playerName.trim().isEmpty() || "Unknown Player".equals(playerName)) {
                plugin.getLogger().warning("⚠️ Purchase broadcast missing player name");
                return;
            }
            
            // CRITICAL: Log the purchase broadcast details
            plugin.getLogger().info("📢 PURCHASE BROADCAST RECEIVED: " + playerName + " purchased " + itemName + " on " + server);
                        // Public broadcast -- no players needed online
            String purchaseMsg = "<gold><bold>\u2B50 NEW PURCHASE!</bold></gold> <yellow>" + playerName + "</yellow> <gray>just bought</gray> <green>" + itemName + "</green><gray>!</gray> <dark_gray>[" + server + "]</dark_gray>";
            net.bharatmc.sync.util.MiniMessageUtil.broadcast(purchaseMsg);
        }
        catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing purchase broadcast: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().severe("Stacktrace: " + e.toString());
            }
        }
    }
    
    /**
     * Process group broadcast from backend
     */
    private void processGroupBroadcast(JsonObject data) {
        try {
            if (data == null) {
                plugin.getLogger().warning("⚠️ Received null group broadcast data");
                return;
            }
            
            String groupName = data.has("group") && !data.get("group").isJsonNull()
                ? data.get("group").getAsString() : null;
            
            if (groupName == null || groupName.trim().isEmpty()) {
                plugin.getLogger().warning("⚠️ Group broadcast missing group name");
                return;
            }
            
            // Extract placeholders if provided
            Map<String, String> placeholders = extractPlaceholders(data);

            String _grpMsg = data.has("message") && !data.get("message").isJsonNull()
                ? data.get("message").getAsString() : null;
            if (_grpMsg != null && !_grpMsg.trim().isEmpty()) {
                for (Map.Entry<String, String> _ph : placeholders.entrySet()) {
                    _grpMsg = _grpMsg.replace("{" + _ph.getKey() + "}", _ph.getValue());
                }
                net.bharatmc.sync.util.MiniMessageUtil.broadcast(_grpMsg);
            }
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing group broadcast: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().severe("Stacktrace: " + e.toString());
            }
        }
    }
    
    /**
     * Process milestone event from backend
     */
    private void processMilestone(JsonObject data) {
        try {
            if (data == null) {
                plugin.getLogger().warning("⚠️ Received null milestone data");
                return;
            }
            
            String playerName = data.has("player") && !data.get("player").isJsonNull()
                ? data.get("player").getAsString() : "Unknown Player";
            String milestone = data.has("milestone") && !data.get("milestone").isJsonNull()
                ? data.get("milestone").getAsString() : "Unknown Milestone";
            
            // Validate required fields
            if (playerName == null || playerName.trim().isEmpty() || "Unknown Player".equals(playerName)) {
                plugin.getLogger().warning("⚠️ Milestone event missing player name");
                return;
            }
            // Broadcast system removed
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing milestone: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().severe("Stacktrace: " + e.toString());
            }
        }
    }
    
    /**
     * Process server event from backend
     */
    private void processServerEvent(JsonObject data) {
        try {
            if (data == null) {
                plugin.getLogger().warning("⚠️ Received null server event data");
                return;
            }
            
            String eventName = data.has("event") && !data.get("event").isJsonNull()
                ? data.get("event").getAsString() : "Unknown Event";
            
            if (eventName == null || eventName.trim().isEmpty() || "Unknown Event".equals(eventName)) {
                plugin.getLogger().warning("⚠️ Server event missing event name");
                return;
            }

            String _evTitle = data.has("title") && !data.get("title").isJsonNull() ? data.get("title").getAsString() : eventName;
            String _evDesc  = data.has("description") && !data.get("description").isJsonNull() ? data.get("description").getAsString() : "";
            String _evLink  = data.has("link") && !data.get("link").isJsonNull() ? data.get("link").getAsString() : "https://bharatmc.net/events";
            String _evStat  = data.has("status") && !data.get("status").isJsonNull() ? data.get("status").getAsString() : "live";
            plugin.getLogger().info("🎉 EVENT BROADCAST: " + _evTitle + " (" + _evStat + ")");
            if (plugin.getBroadcastManager() != null) {
                plugin.getBroadcastManager().broadcastEvent(_evTitle, _evDesc, _evLink, _evStat);
            }
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing server event: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().severe("Stacktrace: " + e.toString());
            }
        }
    }
    
    /**
     * Process package received event from backend
     */
    private void processPackageReceived(JsonObject data) {
        try {
            if (data == null) {
                plugin.getLogger().warning("⚠️ Received null package received data");
                return;
            }
            
            String playerName = data.has("player") && !data.get("player").isJsonNull()
                ? data.get("player").getAsString() : null;
            String packageName = data.has("package") && !data.get("package").isJsonNull()
                ? data.get("package").getAsString() : "Unknown Package";
            String server = data.has("server") && !data.get("server").isJsonNull()
                ? data.get("server").getAsString() : plugin.getConfigManager().getServerName();
            
            // Validate required fields
            if (playerName == null || playerName.trim().isEmpty()) {
                plugin.getLogger().warning("⚠️ Package received event missing player name");
                return;
            }
            
            // Find player if online
            org.bukkit.entity.Player player = plugin.getServer().getPlayer(playerName);
            if (player == null || !player.isOnline()) {
                plugin.getLogger().warning("⚠️ Package received: Player '" + playerName + "' is not online, cannot send notification");
                return;
            }
            // Broadcast system removed
            
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing package received: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().severe("Stacktrace: " + e.toString());
            }
        }
    }
    
    /**
     * Extract placeholders from JSON data
     * Extracts all fields except 'type' as placeholders
     */
    private Map<String, String> extractPlaceholders(JsonObject data) {
        Map<String, String> placeholders = new HashMap<>();
        
        if (data == null) {
            return placeholders;
        }
        
        try {
            // Extract all fields except 'type' as placeholders
            for (String key : data.keySet()) {
                if (!"type".equals(key) && data.has(key) && !data.get(key).isJsonNull()) {
                    try {
                        String value = data.get(key).getAsString();
                        placeholders.put(key, value);
                    } catch (Exception e) {
                        // Try to get as other types
                        try {
                            if (data.get(key).isJsonPrimitive()) {
                                String value = String.valueOf(data.get(key).getAsNumber());
                                placeholders.put(key, value);
                            }
                        } catch (Exception e2) {
                            // Skip this field if we can't convert it
                            plugin.getLogger().warning("⚠️ Could not extract placeholder '" + key + "': " + e2.getMessage());
                        }
                    }
                }
            }
        } catch (Exception e) {
            plugin.getLogger().warning("⚠️ Error extracting placeholders: " + e.getMessage());
        }
        
        return placeholders;
    }

    /**
     * Sanitize a command received via plugin message to prevent command injection.
     * Strips chained commands, newlines, backticks, and enforces a hard length cap.
     */
    private String sanitizePluginMessageCommand(String command) {
        if (command == null || command.trim().isEmpty()) {
            return "";
        }
        // Remove newlines/carriage returns (multi-line injection)
        String sanitized = command.replaceAll("[\\r\\n]", "");
        // Remove chained command separators
        sanitized = sanitized.replaceAll("[;&|]+", "");
        // Remove backtick (command substitution)
        sanitized = sanitized.replace("`", "");
        // Hard cap — real MC commands never exceed 256 chars
        if (sanitized.length() > 512) {
            plugin.getLogger().warning("⚠️ Plugin-message command truncated (too long: " + sanitized.length() + " chars)");
            sanitized = sanitized.substring(0, 512);
        }
        return sanitized.trim();
    }

    /**
     * Send command execution result back to proxy
     */
    private void sendExecuteCommandResult(org.bukkit.entity.Player player, int commandId, boolean success) {
        if (player == null || !player.isOnline()) return;
        
        com.google.common.io.ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF("COMMAND_RESULT");
        out.writeInt(commandId);
        out.writeBoolean(success);
        
        player.sendPluginMessage(plugin, "bharatmc:store", out.toByteArray());
    }

    /**
     * Handle messages from the BungeeCord channel
     * This handles cross-server purchase broadcasts
     */
    private void handleBungeeCordMessage(org.bukkit.entity.Player player, byte[] message) {
        try {
            ByteArrayDataInput in = ByteStreams.newDataInput(message);
            String subChannel = in.readUTF();
            
            // Only process messages from our plugin
            if (subChannel.equals("BharatMCStore")) {
                short len = in.readShort();
                byte[] msgBytes = new byte[len];
                in.readFully(msgBytes);
                
                // Create a new data input stream from the message bytes
                ByteArrayDataInput msgIn = ByteStreams.newDataInput(msgBytes);
                String messageType = msgIn.readUTF();
                
                // Handle purchase broadcast message
                if (messageType.equals("PurchaseBroadcast")) {
                    String playerName = msgIn.readUTF();
                    String itemName = msgIn.readUTF();
                    String server = msgIn.readUTF();
                    
                    // Broadcast system removed
                }
            }
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Error processing BungeeCord message: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().severe("Stacktrace: " + e.toString());
            }
        }
    }
}
