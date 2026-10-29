package com.sryel.bharatcore.manager;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class StoreCommandManager {

    private final BharatCore plugin;
    // Cache of commandId -> executedTimestamp to prevent duplicate executions from multi-channel broadcasts
    private final Map<Integer, Long> recentlyExecutedCommands = new ConcurrentHashMap<>();
    private static final long DEDUP_WINDOW_MS = 60_000L; // 60 seconds

    // Per-player cooldown for inventory full notification to avoid spamming the chat
    private final Map<java.util.UUID, Long> inventoryFullCooldown = new ConcurrentHashMap<>();
    private static final long INVENTORY_FULL_COOLDOWN_MS = 60_000L; // 60 seconds

    public StoreCommandManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    /**
     * Handles an incoming command payload from Redis
     * Channels: bharatsync:commands:<server>, bharatsync:commands:global, etc.
     */
    public void handleCommandPayload(String channel, String message) {
        try {
            JsonObject data = JsonParser.parseString(message).getAsJsonObject();

            int id = 0;
            if (data.has("id") && !data.get("id").isJsonNull()) {
                try {
                    id = data.get("id").getAsInt();
                } catch (Exception ignored) {
                    try {
                        id = Integer.parseInt(data.get("id").getAsString());
                    } catch (Exception ignored2) {}
                }
            }

            String command = null;
            if (data.has("command") && !data.get("command").isJsonNull()) {
                command = data.get("command").getAsString();
            } else if (data.has("execute_command") && !data.get("execute_command").isJsonNull()) {
                command = data.get("execute_command").getAsString();
            }

            String playerName = null;
            if (data.has("player") && !data.get("player").isJsonNull()) {
                playerName = data.get("player").getAsString();
            } else if (data.has("minecraft_username") && !data.get("minecraft_username").isJsonNull()) {
                playerName = data.get("minecraft_username").getAsString();
            }

            String targetServer = null;
            if (data.has("server") && !data.get("server").isJsonNull()) {
                targetServer = data.get("server").getAsString();
            }

            if (command == null || command.trim().isEmpty() || id <= 0) {
                return;
            }

            // Deduplication guard: ignore duplicate deliveries of the same command ID within 60s
            long now = System.currentTimeMillis();
            Long lastExec = recentlyExecutedCommands.get(id);
            if (lastExec != null && (now - lastExec) < DEDUP_WINDOW_MS) {
                // Acknowledge back to backend so it stops resending
                sendResult(id, playerName, true);
                return;
            }
            recentlyExecutedCommands.put(id, now);

            // Clean up old entries from dedup map periodically
            if (recentlyExecutedCommands.size() > 500) {
                recentlyExecutedCommands.entrySet().removeIf(entry -> (now - entry.getValue()) > DEDUP_WINDOW_MS);
            }

            final int commandId = id;
            final String finalCommand = command.startsWith("/") ? command.substring(1) : command;
            final String finalPlayerName = playerName;
            final String finalTargetServer = targetServer;

            plugin.getLogger().info("⚡ [StoreCommand] Received command ID " + commandId + " for " + finalPlayerName + " on " + finalTargetServer + ": " + finalCommand);

            // Execute on main server thread / Folia region
            SchedulerUtil.runSync(() -> {
                boolean success = false;
                try {
                    org.bukkit.entity.Player onlineTarget = null;
                    if (finalPlayerName != null) {
                        onlineTarget = Bukkit.getPlayerExact(finalPlayerName);
                        if (onlineTarget == null) {
                            if (finalPlayerName.startsWith(".") || finalPlayerName.startsWith("*")) {
                                onlineTarget = Bukkit.getPlayerExact(finalPlayerName.substring(1));
                            } else {
                                onlineTarget = Bukkit.getPlayerExact("." + finalPlayerName);
                                if (onlineTarget == null) {
                                    onlineTarget = Bukkit.getPlayerExact("*" + finalPlayerName);
                                }
                            }
                        }
                    }

                    // If player is online with a Bedrock prefix or different casing in Bukkit, ensure command targets their exact in-game name
                    String resolvedCommand = finalCommand;
                    if (onlineTarget != null && finalPlayerName != null && !onlineTarget.getName().equals(finalPlayerName)) {
                        resolvedCommand = resolvedCommand.replace(finalPlayerName, onlineTarget.getName());
                    }

                    String lower = resolvedCommand.toLowerCase();

                    // Kit inventory protection check
                    if (onlineTarget != null && (lower.startsWith("kit give ") || lower.startsWith("playerkits give ") || lower.startsWith("playerkits2 give "))) {
                        if (plugin.getKitIntegrationManager() != null) {
                            String[] parts = finalCommand.trim().split("\\s+");
                            String kitName = parts[parts.length - 1];
                            if (kitName.equalsIgnoreCase(onlineTarget.getName()) && parts.length >= 4) {
                                kitName = parts[parts.length - 2];
                            }
                            com.sryel.bharatcore.store.kits.KitIntegrationManager.KitResult kitRes =
                                    plugin.getKitIntegrationManager().giveKit(onlineTarget, kitName);

                            if (!kitRes.shouldFallback()) {
                                if (kitRes.isSuccess()) {
                                    plugin.getLogger().info("✅ [StoreCommand] Kit delivered via PlayerKits2 for " + finalPlayerName);
                                    sendResult(commandId, finalPlayerName, true);
                                    return;
                                } else {
                                    // Inventory full
                                    if (com.sryel.bharatcore.store.kits.KitIntegrationManager.INVENTORY_FULL_MSG.equals(kitRes.getMessage())) {
                                        plugin.getLogger().warning("⚠️ [StoreCommand] Inventory full for " + finalPlayerName + ", kit delivery delayed.");
                                        long nowMs = System.currentTimeMillis();
                                        long lastNotified = inventoryFullCooldown.getOrDefault(onlineTarget.getUniqueId(), 0L);
                                        if (nowMs - lastNotified > INVENTORY_FULL_COOLDOWN_MS) {
                                            inventoryFullCooldown.put(onlineTarget.getUniqueId(), nowMs);
                                            if (plugin.getStoreMessageManager() != null) {
                                                plugin.getStoreMessageManager().send(onlineTarget, "purchase.inventory_full");
                                            }
                                        }
                                        sendResult(commandId, finalPlayerName, false, true, "Inventory full - delivery delayed");
                                        return;
                                    }
                                }
                            }
                        }
                    }

                    // ExcellentCrates safe delivery check
                    if (onlineTarget != null && plugin.getExcellentCratesHook() != null && plugin.getExcellentCratesHook().isEnabled()) {
                        if (lower.startsWith("crate key give ") || lower.startsWith("crates key give ")) {
                            String[] parts = finalCommand.trim().split("\\s+");
                            if (parts.length >= 5) {
                                String keyId = parts[4];
                                int amount = 1;
                                if (parts.length >= 6) {
                                    try { amount = Integer.parseInt(parts[5]); } catch (Exception ignored) {}
                                }
                                int res = plugin.getExcellentCratesHook().giveKey(onlineTarget, keyId, amount);
                                if (res == com.sryel.bharatcore.hooks.ExcellentCratesHook.SUCCESS) {
                                    plugin.getLogger().info("✅ [StoreCommand] Key '" + keyId + "' delivered safely to " + finalPlayerName);
                                    sendResult(commandId, finalPlayerName, true);
                                    return;
                                }
                            }
                        } else if (lower.startsWith("crate give ") || lower.startsWith("crates give ")) {
                            String[] parts = finalCommand.trim().split("\\s+");
                            if (parts.length >= 4) {
                                String itemId = parts[3];
                                int amount = 1;
                                if (parts.length >= 5) {
                                    try { amount = Integer.parseInt(parts[4]); } catch (Exception ignored) {}
                                }

                                // INTELLIGENT ROUTING: Check if itemId is actually a Key ID (e.g. "vote_key" or "vote")
                                if (plugin.getExcellentCratesHook().isKey(itemId)) {
                                    int res = plugin.getExcellentCratesHook().giveKey(onlineTarget, itemId, amount);
                                    if (res == com.sryel.bharatcore.hooks.ExcellentCratesHook.SUCCESS) {
                                        plugin.getLogger().info("✅ [StoreCommand] Smart-routed Key '" + itemId + "' delivered safely to " + finalPlayerName);
                                        sendResult(commandId, finalPlayerName, true);
                                        return;
                                    }
                                }

                                int res = plugin.getExcellentCratesHook().giveCrate(onlineTarget, itemId, amount);
                                if (res == com.sryel.bharatcore.hooks.ExcellentCratesHook.INVENTORY_FULL) {
                                    plugin.getLogger().warning("⚠️ [StoreCommand] Inventory full for " + finalPlayerName + ", crate delivery delayed.");
                                    long nowMs = System.currentTimeMillis();
                                    long lastNotified = inventoryFullCooldown.getOrDefault(onlineTarget.getUniqueId(), 0L);
                                    if (nowMs - lastNotified > INVENTORY_FULL_COOLDOWN_MS) {
                                        inventoryFullCooldown.put(onlineTarget.getUniqueId(), nowMs);
                                        if (plugin.getStoreMessageManager() != null) {
                                            plugin.getStoreMessageManager().send(onlineTarget, "purchase.inventory_full");
                                        }
                                    }
                                    sendResult(commandId, finalPlayerName, false, true, "Inventory full - delivery delayed");
                                    return;
                                } else if (res == com.sryel.bharatcore.hooks.ExcellentCratesHook.SUCCESS) {
                                    plugin.getLogger().info("✅ [StoreCommand] Crate '" + itemId + "' delivered safely to " + finalPlayerName);
                                    sendResult(commandId, finalPlayerName, true, false, null);
                                    return;
                                }
                            }
                        }
                    }

                    success = Bukkit.dispatchCommand(Bukkit.getConsoleSender(), resolvedCommand);
                    plugin.getLogger().info("✅ [StoreCommand] Executed command ID " + commandId + " (success=" + success + "): " + resolvedCommand);
                } catch (Exception e) {
                    plugin.getLogger().severe("❌ [StoreCommand] Failed executing command ID " + commandId + ": " + e.getMessage());
                }

                // Send execution confirmation to Redis
                final boolean finalSuccess = success;
                sendResult(commandId, finalPlayerName, finalSuccess, false, finalSuccess ? null : "Execution failed on console dispatch");
            });

        } catch (Exception e) {
            plugin.getLogger().severe("❌ [StoreCommand] Error parsing command payload: " + e.getMessage());
        }
    }

    private void sendResult(int commandId, String playerName, boolean success) {
        sendResult(commandId, playerName, success, false, null);
    }

    private void sendResult(int commandId, String playerName, boolean success, boolean delayRetry, String errorMessage) {
        if (plugin.getRedisManager() == null) return;

        JsonObject response = new JsonObject();
        response.addProperty("id", commandId);
        response.addProperty("jobId", String.valueOf(commandId));
        response.addProperty("player", playerName != null ? playerName : "");
        response.addProperty("server", plugin.getConfig().getString("server-name", "unknown"));
        response.addProperty("timestamp", System.currentTimeMillis());
        response.addProperty("status", success ? "SUCCESS" : (delayRetry ? "DELAYED" : "FAILED"));
        response.addProperty("success", success);
        response.addProperty("delay_retry", delayRetry);
        if (errorMessage != null) {
            response.addProperty("error", errorMessage);
            response.addProperty("error_message", errorMessage);
        }

        String payload = response.toString();
        // 1. Dispatch to commandExecutionManager.ts (listening on bharatsync:command_results)
        plugin.getRedisManager().publishRaw("bharatsync:command_results", payload);
        // 2. Dispatch to RedisService.ts (listening on bharatsync:delivery_updates)
        plugin.getRedisManager().publishRaw("bharatsync:delivery_updates", payload);
    }
}
