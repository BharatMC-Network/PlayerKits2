package com.sryel.bharatcore.coinshop;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

import java.util.List;
import java.util.UUID;

/**
 * Handles all coin-shop transactions for the BharatCore coinshop module.
 *
 * <h3>Transaction flow</h3>
 * <ol>
 *   <li>Client checks balance via PAPI {@code %bmc_coins%} for fast feedback.</li>
 *   <li>Sends {@code TakeCoins} plugin message to BharatSync on {@code bharatmc:store}.</li>
 *   <li>{@link CoinShopMessageListener} receives {@code TakeCoinsResult} and, on success,
 *       calls {@link #executeCommands(Player, List)} then fires the {@code onSuccess} hook.</li>
 * </ol>
 *
 * <h3>Command syntax (DeluxeMenus-compatible)</h3>
 * <ul>
 *   <li>{@code [player] <cmd>} — run as the buying player</li>
 *   <li>{@code [console] <cmd>} — run as console</li>
 *   <li>{@code [givepermission] <node>} — grant LP permission (Java API)</li>
 *   <li>{@code [message] <text>} — send a MiniMessage chat line to the player</li>
 * </ul>
 * If a CoinShopItem has an <em>empty</em> commands list, the purchase automatically
 * grants {@link CoinShopItem#permission()} via the LP Java API.
 */
public class CoinShopManager {

    private final BharatCore plugin;

    public CoinShopManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    // ── Balance reading ─────────────────────────────────────────────────────

    /**
     * Returns the player's current BMC coin balance via PAPI, or {@code -1} if unavailable.
     */
    public double getBalance(Player player) {
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") == null) return -1.0;
        String raw = PlaceholderAPI.setPlaceholders(player, "%bmc_coins%")
            .replace(",", "").trim();
        try {
            return Double.parseDouble(raw);
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }

    // ── Purchase flow ───────────────────────────────────────────────────────

    /**
     * Initiates a coinshop purchase. On insufficient balance shows an error immediately.
     * Otherwise registers a pending purchase then sends a {@code TakeCoins} plugin message
     * to BharatSync; the result is handled by {@link CoinShopMessageListener}.
     *
     * @param player    the buying player
     * @param item      the item being purchased (carries price + commands)
     * @param onSuccess callback run on the main thread after a successful transaction
     */
    public void purchase(Player player, CoinShopItem item, Runnable onSuccess) {
        if (item.price() == 0) {
            // Free item bypass
            List<String> cmds = item.commands().isEmpty()
                ? List.of("[givepermission] " + item.permission())
                : item.commands();
            executeCommands(player, cmds);
            if (item.itemStack() != null) {
                java.util.HashMap<Integer, org.bukkit.inventory.ItemStack> leftovers = player.getInventory().addItem(item.itemStack().clone());
                for (org.bukkit.inventory.ItemStack leftover : leftovers.values()) {
                    player.getWorld().dropItem(player.getLocation(), leftover);
                }
            }
            CC.send(player, "<success>✔ <white>You have successfully unlocked <warning>" + item.name() + "<white>!");
            logTransaction(player.getUniqueId(), player.getName(), item.name(), 0, true, "Free Unlock");
            if (onSuccess != null) {
                onSuccess.run();
            }
            return;
        }

        double balance = getBalance(player);

        // Fast-fail if PAPI balance is available and too low
        if (balance >= 0 && balance < item.price()) {
            CC.send(player,
                "<error>✘ <white>Not enough Coins! You need <warning>" + item.price() +
                " <white>BMC Coins. <dark_gray>(Balance: <warning>" + (int) balance + "<dark_gray>)");
            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
            return;
        }

        UUID transactionId = java.util.UUID.randomUUID();

        List<String> cmds = item.commands().isEmpty()
            ? List.of("[givepermission] " + item.permission())
            : item.commands();

        CC.send(player, "<dark_gray>⌛ <gray>Processing <white>" + item.name() + "<gray>...");

        // Deduct coins directly via BMCCoinApiClient (BharatCore internal API)
        if (plugin.getStoreModule() != null) {
            plugin.getStoreModule().getCoinApiClient().modifyCoins("take", player.getName(), item.price(), "Coinshop: " + item.name())
                .thenAccept(res -> {
                    boolean success = res != null && res.has("success") && res.get("success").getAsBoolean();
                    String msg = res != null && res.has("message") ? res.get("message").getAsString() : (success ? "Success" : "Failed");

                    com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                        logTransaction(player.getUniqueId(), player.getName(), item.name(), item.price(), success, msg);

                        if (!player.isOnline()) return;

                        if (!success) {
                            CC.send(player, "<error>✘ <white>Transaction failed: <gray>" + msg);
                            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                            return;
                        }

                        // Give physical item if present
                        if (item.itemStack() != null) {
                            java.util.HashMap<Integer, org.bukkit.inventory.ItemStack> leftovers = player.getInventory().addItem(item.itemStack().clone());
                            for (org.bukkit.inventory.ItemStack leftover : leftovers.values()) {
                                player.getWorld().dropItem(player.getLocation(), leftover);
                            }
                        }

                        // Execute purchase commands
                        if (!cmds.isEmpty()) {
                            executeCommands(player, cmds);
                        }

                        CC.send(player, "<success>✔ <white>Unlocked <warning>" + item.name() + "<white>!");
                        player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);

                        if (onSuccess != null) {
                            onSuccess.run();
                        }
                    });
                }).exceptionally(ex -> {
                    com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                        CC.send(player, "<error>✘ <white>Transaction error: <gray>" + ex.getMessage());
                        player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                    });
                    return null;
                });
            return;
        }

        // Fallback if store module disabled
        CC.send(player, "<error>Coin system is currently unavailable.");
    }

    // ── Command execution ───────────────────────────────────────────────────

    /**
     * Executes a list of DeluxeMenus-style action strings for the given player.
     * Called by {@link CoinShopMessageListener} after a confirmed successful transaction.
     */
    public void executeCommands(Player player, List<String> commands) {
        for (String raw : commands) {
            String line = raw.trim();
            String lower = line.toLowerCase();

            if (lower.startsWith("[player] ")) {
                String cmd = replacePlaceholders(line.substring("[player] ".length()), player);
                com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () ->
                    player.performCommand(cmd));

            } else if (lower.startsWith("[console] ")) {
                String cmd = replacePlaceholders(line.substring("[console] ".length()), player);
                com.sryel.bharatcore.utils.SchedulerUtil.runGlobalTask(() ->
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd));

            } else if (lower.startsWith("[givepermission] ")) {
                String node = line.substring("[givepermission] ".length()).trim();
                grantPermission(player, node);

            } else if (lower.startsWith("[message] ")) {
                String msg = replacePlaceholders(line.substring("[message] ".length()), player);
                CC.send(player, msg);

            } else {
                // Bare string — treat as console command (safe default)
                String cmd = replacePlaceholders(line, player);
                com.sryel.bharatcore.utils.SchedulerUtil.runGlobalTask(() ->
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd));
            }
        }
    }

    private String replacePlaceholders(String input, Player player) {
        String result = input
            .replace("{player}", player.getName())
            .replace("%player%", player.getName())
            .replace("{uuid}", player.getUniqueId().toString());
        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            result = PlaceholderAPI.setPlaceholders(player, result);
        }
        return result;
    }

    /**
     * Grants a LuckPerms permission node via the Java API (async, UUID-safe).
     * Uses reflection to avoid compile-time dependency on LuckPerms classes,
     * so this class can load even when LuckPerms is absent.
     * Falls back to LP CLI command if the API is unavailable.
     */
    public void grantPermission(Player player, String permission) {
        try {
            Class<?> lpClass = Class.forName("net.luckperms.api.LuckPerms");
            org.bukkit.plugin.RegisteredServiceProvider<?> provider =
                Bukkit.getServicesManager().getRegistration(lpClass);

            if (provider != null) {
                Object lp = provider.getProvider();

                // Build the Node via reflection: Node.builder(permission).build()
                Class<?> nodeClass = Class.forName("net.luckperms.api.node.Node");
                Object node = nodeClass.getMethod("builder", String.class)
                    .invoke(null, permission);
                node = node.getClass().getMethod("build").invoke(node);
                final Object builtNode = node;

                Class<?> userManagerClass = Class.forName("net.luckperms.api.model.user.UserManager");
                Class<?> userClass = Class.forName("net.luckperms.api.model.user.User");
                Class<?> nodeMapClass = Class.forName("net.luckperms.api.model.data.NodeMap");

                Object userManager = lpClass.getMethod("getUserManager").invoke(lp);
                java.util.concurrent.CompletableFuture<?> future =
                    (java.util.concurrent.CompletableFuture<?>) userManagerClass
                        .getMethod("modifyUser", java.util.UUID.class, java.util.function.Consumer.class)
                        .invoke(userManager, player.getUniqueId(), (java.util.function.Consumer<Object>) user -> {
                            try {
                                Object data = userClass.getMethod("data").invoke(user);
                                nodeMapClass.getMethod("add", nodeClass).invoke(data, builtNode);
                            } catch (Exception ex) {
                                plugin.getLogger().warning("[CoinShop] LP modifyUser lambda failed: " + ex.getMessage());
                                dispatchLpCli(player.getName(), permission);
                            }
                        });

                future.exceptionally(ex -> {
                    plugin.getLogger().warning("[CoinShop] LP API grant failed for " + permission + ", using CLI: " + ex.getMessage());
                    dispatchLpCli(player.getName(), permission);
                    return null;
                });
                return;
            }
        } catch (ClassNotFoundException ignored) {
            // LuckPerms not installed — fall through to CLI
        } catch (Exception e) {
            plugin.getLogger().warning("[CoinShop] LuckPerms API unavailable: " + e.getMessage());
        }
        dispatchLpCli(player.getName(), permission);
    }

    private void dispatchLpCli(String playerName, String permission) {
        com.sryel.bharatcore.utils.SchedulerUtil.runGlobalTask(() ->
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(),
                "lp user " + playerName + " permission set " + permission + " true"));
    }

    /**
     * Logs a coinshop transaction to coinshop/transactions.log asynchronously.
     */
    public void logTransaction(java.util.UUID uuid, String playerName, String itemLabel, int price, boolean success, String message) {
        com.sryel.bharatcore.utils.SchedulerUtil.runAsync(() -> {
            try {
                java.io.File dir = new java.io.File(plugin.getDataFolder(), "coinshop");
                if (!dir.exists()) dir.mkdirs();
                java.io.File logFile = new java.io.File(dir, "transactions.log");
                if (!logFile.exists()) logFile.createNewFile();

                java.time.LocalDateTime now = java.time.LocalDateTime.now();
                java.time.format.DateTimeFormatter dtf = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String line = String.format("[%s] PLAYER: %s (%s) | ITEM: %s | PRICE: %d | STATUS: %s | INFO: %s%n",
                    dtf.format(now), playerName, uuid.toString(), itemLabel, price, success ? "SUCCESS" : "FAILED", message);

                java.nio.file.Files.writeString(logFile.toPath(), line,
                    java.nio.file.StandardOpenOption.CREATE, java.nio.file.StandardOpenOption.APPEND);
            } catch (Exception e) {
                plugin.getLogger().warning("[CoinShop] Failed to write transaction log: " + e.getMessage());
            }
        });
    }
}
