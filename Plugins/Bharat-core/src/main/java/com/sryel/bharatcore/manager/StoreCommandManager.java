package com.sryel.bharatcore.manager;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;

public class StoreCommandManager {

    private final BharatCore plugin;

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

            final int commandId = id;
            final String finalCommand = command.startsWith("/") ? command.substring(1) : command;
            final String finalPlayerName = playerName;
            final String finalTargetServer = targetServer;

            plugin.getLogger().info("⚡ [StoreCommand] Received command ID " + commandId + " for " + finalPlayerName + " on " + finalTargetServer + ": " + finalCommand);

            // Execute on main server thread / Folia region
            SchedulerUtil.runSync(() -> {
                boolean success = false;
                try {
                    org.bukkit.entity.Player onlineTarget = finalPlayerName != null ? Bukkit.getPlayerExact(finalPlayerName) : null;
                    String lower = finalCommand.toLowerCase();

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
                                        if (plugin.getStoreMessageManager() != null) {
                                            plugin.getStoreMessageManager().send(onlineTarget, "purchase.inventory_full");
                                        }
                                        sendResult(commandId, finalPlayerName, false);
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
                                String crateId = parts[3];
                                int amount = 1;
                                if (parts.length >= 5) {
                                    try { amount = Integer.parseInt(parts[4]); } catch (Exception ignored) {}
                                }
                                int res = plugin.getExcellentCratesHook().giveCrate(onlineTarget, crateId, amount);
                                if (res == com.sryel.bharatcore.hooks.ExcellentCratesHook.INVENTORY_FULL) {
                                    plugin.getLogger().warning("⚠️ [StoreCommand] Inventory full for " + finalPlayerName + ", crate delivery delayed.");
                                    if (plugin.getStoreMessageManager() != null) {
                                        plugin.getStoreMessageManager().send(onlineTarget, "purchase.inventory_full");
                                    }
                                    sendResult(commandId, finalPlayerName, false);
                                    return;
                                } else if (res == com.sryel.bharatcore.hooks.ExcellentCratesHook.SUCCESS) {
                                    plugin.getLogger().info("✅ [StoreCommand] Crate '" + crateId + "' delivered safely to " + finalPlayerName);
                                    sendResult(commandId, finalPlayerName, true);
                                    return;
                                }
                            }
                        }
                    }

                    success = Bukkit.dispatchCommand(Bukkit.getConsoleSender(), finalCommand);
                    plugin.getLogger().info("✅ [StoreCommand] Executed command ID " + commandId + " (success=" + success + ")");
                } catch (Exception e) {
                    plugin.getLogger().severe("❌ [StoreCommand] Failed executing command ID " + commandId + ": " + e.getMessage());
                }

                // Send execution confirmation to Redis
                final boolean finalSuccess = success;
                sendResult(commandId, finalPlayerName, finalSuccess);
            });

        } catch (Exception e) {
            plugin.getLogger().severe("❌ [StoreCommand] Error parsing command payload: " + e.getMessage());
        }
    }

    private void sendResult(int commandId, String playerName, boolean success) {
        if (plugin.getRedisManager() == null) return;

        JsonObject response = new JsonObject();
        response.addProperty("id", commandId);
        response.addProperty("jobId", String.valueOf(commandId));
        response.addProperty("player", playerName != null ? playerName : "");
        response.addProperty("server", plugin.getConfig().getString("server-name", "unknown"));
        response.addProperty("timestamp", System.currentTimeMillis());
        response.addProperty("status", success ? "SUCCESS" : "FAILED");
        response.addProperty("success", success);

        String payload = response.toString();
        // 1. Dispatch to commandExecutionManager.ts (listening on bharatsync:command_results)
        plugin.getRedisManager().publishRaw("bharatsync:command_results", payload);
        // 2. Dispatch to RedisService.ts (listening on bharatsync:delivery_updates)
        plugin.getRedisManager().publishRaw("bharatsync:delivery_updates", payload);
    }
}
