package net.bharatmc.sync.commands;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.exceptions.ApiException;
import net.bharatmc.sync.exceptions.InsufficientBalanceException;
import net.bharatmc.sync.http.BMCCoinApiClient;
import net.bharatmc.sync.placeholders.PlaceholderManager;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * BMC Command Handler - Simplified
 * Handles all BMC coin and store commands in one unified system
 */
public class BMCCommand implements CommandExecutor, TabCompleter {

    private final BharatSync plugin;
    private final BMCCoinApiClient apiClient;
    private final PlaceholderManager placeholderManager;

    public BMCCommand(BharatSync plugin) {
        this.plugin = plugin;
        this.apiClient = new BMCCoinApiClient(plugin.getConfigManager(), plugin.getHttpClient(), plugin.getLogger());
        this.placeholderManager = new PlaceholderManager(plugin);
    }

    private boolean hasAdminAccess(CommandSender sender, String permission) {
        if (!sender.hasPermission(permission)) {
            return false;
        }
        if (sender instanceof Player) {
            java.util.List<String> adminUsers = plugin.getConfigManager().getAdminUsers();
            if (!adminUsers.isEmpty()) {
                for (String admin : adminUsers) {
                    if (admin.equalsIgnoreCase(sender.getName())) {
                        return true;
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String alias, String[] args) {
        if (command.getName().equalsIgnoreCase("events")) {
            handleEventsCommand(sender);
            return true;
        }

        if (args.length == 0) {
            // If invoked as /store with no args, show store link instead of help
            if (alias.equalsIgnoreCase("store")) {
                handleStoreRoot(sender);
                return true;
            }
            sendMainHelp(sender);
            return true;
        }

        String category = args[0].toLowerCase();

        switch (category) {
            // Core player commands
            case "balance":
            case "bal":
                handleBalanceCommand(sender, args);
                break;

            case "pay":
                // Permission check for pay command
                if (!sender.hasPermission("bmc.pay")) {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                    return true;
                }
                handlePayCommand(sender, args);
                break;

            case "vote":
                handleVoteCommand(sender, args);
                break;
                
            case "addvote":
                if (hasAdminAccess(sender, "bmc.admin.give")) {
                    handleAddVoteCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "link": // Link account to webstore
                handleLinkCommand(sender, args);
                break;

            // Admin commands (only for ops)
            case "give":
                if (hasAdminAccess(sender, "bmc.admin.give")) {
                    handleGiveCoins(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "take":
            case "remove":
                if (hasAdminAccess(sender, "bmc.admin.take")) {
                    handleTakeCoins(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "set":
                if (hasAdminAccess(sender, "bmc.admin.set")) {
                    handleSetCoins(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "check":
                if (sender.hasPermission("bmc.admin.check")) {
                    handleCheckBalance(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "reload":
                if (sender.hasPermission("bmc.admin.reload")) {
                    handleReloadCommand(sender);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;


            case "events":
            case "event":
                handleEventsCommand(sender);
                break;

            case "broadcast":
                if (sender.hasPermission("bmc.admin.broadcast")) {
                    handleBroadcastCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "test-reminder":
                if (sender instanceof org.bukkit.entity.Player) {
                    if (sender.hasPermission("bmc.admin.broadcast")) {
                        org.bukkit.entity.Player p = (org.bukkit.entity.Player) sender;
                        p.sendMessage("Testing Vote Reminder manually...");
                        // Trigger join logic
                        new net.bharatmc.sync.listeners.VoteReminderManager(plugin).onPlayerJoin(
                            new org.bukkit.event.player.PlayerJoinEvent(p, null)
                        );
                    } else {
                        plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                    }
                }
                break;

            case "testbroadcast":
                if (sender.hasPermission("bmc.admin.broadcast")) {
                    handleTestBroadcastCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "testcolors":
                if (sender.hasPermission("bmc.admin.broadcast")) {
                    handleTestColorsCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            // Kit Preview Sync Commands
            case "link-kit":
                if (sender.hasPermission("bmc.admin.sync")) {
                    handleLinkKitCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "unlink-kit":
                if (sender.hasPermission("bmc.admin.sync")) {
                    handleUnlinkKitCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "list-kits":
                if (sender.hasPermission("bmc.admin.sync")) {
                    handleListKitsCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "override-kit":
                if (sender.hasPermission("bmc.admin.sync")) {
                    handleOverrideKitCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "sync-kit":
            case "sync-kits":
                if (sender.hasPermission("bmc.admin.sync")) {
                    handleSyncKitCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "sync-products":
                if (sender.hasPermission("bmc.admin.sync")) {
                    handleSyncProductsCommand(sender);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "syncstatus":
                if (sender.hasPermission("bmc.admin.reload")) {
                    handleSyncStatusCommand(sender);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            case "pinata":
                if (sender.hasPermission("bmc.admin.pinata")) {
                    handlePinataCommand(sender, args);
                } else {
                    plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
                }
                break;

            default:
                sendMainHelp(sender);
                break;
        }

        return true;
    }


    /**
     * Send main help message
     */
    private void sendMainHelp(CommandSender sender) {
        plugin.getMessageManager().sendMessage(sender, "bmc.help.header");
        plugin.getMessageManager().sendMessage(sender, "bmc.help.balance");
        plugin.getMessageManager().sendMessage(sender, "bmc.help.pay");
        plugin.getMessageManager().sendMessage(sender, "bmc.help.vote");
        plugin.getMessageManager().sendMessage(sender, "bmc.help.link");

        if (sender.hasPermission("bmc.admin.*") || sender.hasPermission("bmc.admin.give")
                || sender.hasPermission("bmc.admin.take") || sender.hasPermission("bmc.admin.set")
                || sender.hasPermission("bmc.admin.check") || sender.hasPermission("bmc.admin.reload")
                || sender.hasPermission("bmc.admin.broadcast")) {
            plugin.getMessageManager().sendMessage(sender, "bmc.help.admin");
            if (sender.hasPermission("bmc.admin.reload")) {
                sender.sendMessage("§e/bmc syncstatus §7- Show BharatSync queue & hook status");
            }
        }

        if (sender.hasPermission("bmc.admin.sync")) {
            sender.sendMessage("§e/bmc link-kit <product_id> <kit_name> §7- Link kit to webstore");
            sender.sendMessage("§e/bmc unlink-kit <kit_name> §7- Remove kit link");
            sender.sendMessage("§e/bmc override-kit <kit_name> <slot> <url> §7- Set custom image");
            sender.sendMessage("§e/bmc sync-kits §7- Sync all linked kit previews");
        }

        plugin.getMessageManager().sendMessage(sender, "bmc.help.footer");
    }

    /**
     * FIX #18: /bmc syncstatus — real-time BharatSync diagnostic for admins
     */
    private void handleSyncStatusCommand(CommandSender sender) {
        net.bharatmc.sync.jobs.CommandJobManager jm = plugin.getJobManager();
        boolean cratesHook = plugin.getExcellentCratesHook().isEnabled();
        boolean kitsHook   = plugin.getPlayerKitsHook().isEnabled();
        String stats = jm.getMemoryStats();
        int queuedTotal  = jm.getQueuedJobsCount();
        String server    = plugin.getConfigManager().getServerName();
        String apiUrl    = plugin.getConfigManager().getApiUrl();

        sender.sendMessage("§6§l━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        sender.sendMessage("§e§lBharatSync Status Dashboard");
        sender.sendMessage("§6§l━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        sender.sendMessage("§7Server:      §f" + server);
        sender.sendMessage("§7API URL:     §f" + apiUrl);
        sender.sendMessage("§7" + stats);
        sender.sendMessage("§7On-Hold Jobs:§f " + queuedTotal);
        sender.sendMessage("§7ExcellentCrates Hook: " + (cratesHook ? "§aENABLED" : "§cDISABLED"));
        sender.sendMessage("§7PlayerKits2 Hook:     " + (kitsHook   ? "§aENABLED" : "§cDISABLED"));
        sender.sendMessage("§6§l━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        // Async connectivity ping — use BMCCoinApiClient which exposes a generic get()
        sender.sendMessage("§7Backend ping: §eChecking...");
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                net.bharatmc.sync.http.BMCCoinApiClient pingClient =
                    new net.bharatmc.sync.http.BMCCoinApiClient(
                        plugin.getConfigManager(), plugin.getHttpClient(), plugin.getLogger());
                long start = System.currentTimeMillis();
                String resp = pingClient.get("/ping");
                long latency = System.currentTimeMillis() - start;
                boolean ok = resp != null;
                plugin.getServer().getScheduler().runTask(plugin, () ->
                    sender.sendMessage("§7Backend ping: " + (ok ? "§a" + latency + "ms" : "§cUNREACHABLE")));
            } catch (Exception e) {
                plugin.getServer().getScheduler().runTask(plugin, () ->
                    sender.sendMessage("§7Backend ping: §cERROR — " + e.getMessage()));
            }
        });
    }

    /**
     * Handle Piñata admin commands
     */
    private void handlePinataCommand(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage("§cUsage: /bmc pinata <spawn|pos1|pos2|wand|radius|toggle|reload>");
            return;
        }

        String subCommand = args[1].toLowerCase();

        if (subCommand.equals("pos1")) {
            if (!(sender instanceof org.bukkit.entity.Player)) {
                sender.sendMessage("§cOnly players can set pos1.");
                return;
            }
            org.bukkit.entity.Player player = (org.bukkit.entity.Player) sender;
            plugin.getPinataManager().getConfigManager().setPos1(player.getLocation());
            sender.sendMessage("§aPiñata Arena Pos1 (Center) has been set to your current position!");
            
        } else if (subCommand.equals("pos2")) {
            if (!(sender instanceof org.bukkit.entity.Player)) {
                sender.sendMessage("§cOnly players can set pos2.");
                return;
            }
            org.bukkit.entity.Player player = (org.bukkit.entity.Player) sender;
            plugin.getPinataManager().getConfigManager().setPos2(player.getLocation());
            sender.sendMessage("§aPiñata Arena Pos2 has been set to your current position!");
            
        } else if (subCommand.equals("wand")) {
            if (!(sender instanceof org.bukkit.entity.Player)) {
                sender.sendMessage("§cOnly players can receive the wand.");
                return;
            }
            org.bukkit.entity.Player player = (org.bukkit.entity.Player) sender;
            org.bukkit.inventory.ItemStack wand = new org.bukkit.inventory.ItemStack(org.bukkit.Material.BLAZE_ROD);
            org.bukkit.inventory.meta.ItemMeta meta = wand.getItemMeta();
            if (meta != null) {
                meta.setDisplayName("§d§lPiñata Setup Wand");
                meta.setLore(java.util.Arrays.asList(
                    "§7Left-Click to set §aPos1 (Center)",
                    "§7Right-Click to set §aPos2 (Boundary)",
                    "§7Pos1 is used as the center for Radius."
                ));
                wand.setItemMeta(meta);
            }
            player.getInventory().addItem(wand);
            sender.sendMessage("§aYou have received the Piñata Setup Wand!");
            
        } else if (subCommand.equals("radius")) {
            if (args.length < 3) {
                sender.sendMessage("§cUsage: /bmc pinata radius <number>");
                return;
            }
            try {
                int radius = Integer.parseInt(args[2]);
                plugin.getPinataManager().getConfigManager().setRadius(radius);
                sender.sendMessage("§aPiñata Arena Radius set to §e" + radius + "§a blocks.");
            } catch (NumberFormatException e) {
                sender.sendMessage("§cRadius must be a valid number.");
            }
            
        } else if (subCommand.equals("toggle")) {
            plugin.getPinataManager().getConfigManager().toggleEnabled();
            boolean enabled = plugin.getPinataManager().getConfigManager().isEnabled();
            if (!enabled) {
                plugin.getPinataManager().despawnPinata();
            }
            org.bukkit.Bukkit.broadcastMessage(enabled ? "§d§l[Piñata] §aParty Piñata events have been ENABLED!" : "§d§l[Piñata] §cParty Piñata events have been DISABLED.");
            sender.sendMessage(enabled ? "§aPiñata successfully enabled!" : "§cPiñata successfully disabled!");
            
        } else if (subCommand.equals("spawn")) {
            plugin.getPinataManager().spawnPinata();
            sender.sendMessage("§aPiñata spawned successfully at the Arena!");
            
        } else if (subCommand.equals("reload")) {
            plugin.getPinataManager().getConfigManager().reloadConfig();
            sender.sendMessage("§aPiñata configuration reloaded successfully!");
        } else {
            sender.sendMessage("§cUnknown subcommand. Usage: /bmc pinata <spawn|pos1|pos2|wand|radius|toggle|reload>");
        }
    }

    /**
     * Handle /store root invocation: send multi-line store info and link
     */
    private void handleStoreRoot(CommandSender sender) {
        try {
            String storeBase = plugin.getConfigManager().getWebStoreUrl().replace("/profile", "");
            String storeUrl = storeBase + "/store";
            String voteUrl = storeBase + "/vote";

            java.util.Map<String, String> placeholders = new java.util.HashMap<>();
            placeholders.put("store_url", storeUrl);
            placeholders.put("vote_url", voteUrl);
            placeholders.put("site_url", storeBase);

            plugin.getMessageManager().sendMessageList(sender, "bmc.store", placeholders);
        } catch (Exception e) {
            // Fallback to message from messages.yml if store command fails
            Map<String, String> fallbackPlaceholders = new HashMap<>();
            fallbackPlaceholders.put("store_url", "https://bharatmc.net/store");
            plugin.getMessageManager().sendMessage(sender, "bmc.store");
        }
    }

    /**
     * Handle balance command
     */
    private void handleBalanceCommand(CommandSender sender, String[] args) {
        if (!(sender instanceof Player)) {
            plugin.getMessageManager().sendMessage(sender, "bmc.player_only");
            return;
        }

        Player player = (Player) sender;
        String playerName = player.getName();

        plugin.getMessageManager().sendMessage(sender, "bmc.balance.checking");

        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                String detectedType = (playerName.startsWith(".") || playerName.startsWith("*")) ? "Bedrock" : "Java";
                String response = apiClient.get("/coins/balance/" + playerName + "?playerType=" + detectedType);

                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    if (response != null && response.contains("\"success\":true")) {
                        try {
                            JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                            if (json == null || !json.has("data")) {
                                plugin.getMessageManager().sendMessage(sender, "bmc.balance.failed");
                                return;
                            }

                            JsonObject data = json.getAsJsonObject("data");
                            if (data == null || !data.has("balance")) {
                                plugin.getMessageManager().sendMessage(sender, "bmc.balance.failed");
                                return;
                            }

                            double balance = data.get("balance").getAsDouble();

                            // Send custom message with balance
                            plugin.getMessageManager().sendMessage(sender, "bmc.balance_title");
                            Map<String, String> placeholders = new HashMap<>();
                            placeholders.put("bmc_balance", String.valueOf((int) Math.round(balance)));
                            plugin.getMessageManager().sendMessage(sender, "bmc.balance_display", placeholders);
                        } catch (Exception parseException) {
                            plugin.getLogger()
                                    .warning("Failed to parse balance response: " + parseException.getMessage());
                            plugin.getMessageManager().sendMessage(sender, "bmc.balance.failed");
                        }
                    } else {
                        plugin.getMessageManager().sendMessage(sender, "bmc.balance.failed");
                    }
                });
            } catch (Exception e) {
                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    plugin.getMessageManager().sendMessage(sender, "bmc.balance.error");
                });
            }
        });
    }

    /**
     * Handle pay command
     */
    private void handlePayCommand(CommandSender sender, String[] args) {
        if (!(sender instanceof Player)) {
            plugin.getMessageManager().sendMessage(sender, "bmc.pay.console_only");
            return;
        }

        if (!plugin.getConfigManager().isCoinPayEnabled()) {
            plugin.getMessageManager().sendMessage(sender, "bmc.no_permission");
            return;
        }

        if (args.length < 3) {
            plugin.getMessageManager().sendMessage(sender, "bmc.pay.usage");
            return;
        }

        String targetPlayer = args[1];
        try {
            double amount = Double.parseDouble(args[2]);
            if (amount <= 0) {
                plugin.getMessageManager().sendMessage(sender, "bmc.pay.positive_amount");
                return;
            }

            double minPayment = plugin.getConfigManager().getMinimumPayment();
            if (amount < minPayment) {
                plugin.getMessageManager().sendMessage(sender, "bmc.pay.minimum_amount");
                return;
            }

            double maxPayment = plugin.getConfigManager().getMaximumPayment();
            if (maxPayment > 0 && amount > maxPayment) {
                plugin.getMessageManager().sendMessage(sender, "bmc.pay.invalid_amount");
                return;
            }

            Player player = (Player) sender;
            String senderName = player.getName();

            // Check if trying to pay themselves
            if (senderName.equalsIgnoreCase(targetPlayer)) {
                plugin.getMessageManager().sendMessage(sender, "bmc.pay.cannot_pay_self");
                return;
            }

            Map<String, String> placeholders = new HashMap<>();
            placeholders.put("bmc_amount", String.valueOf(amount));
            placeholders.put("bmc_player", targetPlayer);
            plugin.getMessageManager().sendMessage(sender, "bmc.payment_processing", placeholders);

            // Process payment asynchronously
            plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
                try {
                    // Get sender's current balance
                    String senderDetectedType = (senderName.startsWith(".") || senderName.startsWith("*")) ? "Bedrock" : "Java";
                    String senderResponse = apiClient.get("/coins/balance/" + senderName + "?playerType=" + senderDetectedType);
                    if (senderResponse == null || !senderResponse.contains("\"success\":true")) {
                        plugin.getServer().getScheduler().runTask(plugin, () -> {
                            plugin.getMessageManager().sendMessage(sender, "bmc.payment_balance_check_failed");
                        });
                        return;
                    }

                    JsonObject senderJson = new JsonParser().parse(senderResponse).getAsJsonObject();
                    if (senderJson == null || !senderJson.has("data")) {
                        plugin.getServer().getScheduler().runTask(plugin, () -> {
                            plugin.getMessageManager().sendMessage(sender, "bmc.payment_balance_check_failed");
                        });
                        return;
                    }

                    JsonObject senderData = senderJson.getAsJsonObject("data");
                    if (senderData == null || !senderData.has("balance")) {
                        plugin.getServer().getScheduler().runTask(plugin, () -> {
                            plugin.getMessageManager().sendMessage(sender, "bmc.payment_balance_check_failed");
                        });
                        return;
                    }

                    double senderBalance = senderData.get("balance").getAsDouble();

                    // Check if sender has enough coins
                    if (senderBalance < amount) {
                        plugin.getServer().getScheduler().runTask(plugin, () -> {
                            Map<String, String> balancePlaceholders = new HashMap<>();
                            balancePlaceholders.put("bmc_balance", String.valueOf((int) Math.round(senderBalance)));
                            plugin.getMessageManager().sendMessage(sender, "bmc.payment_insufficient",
                                    balancePlaceholders);
                        });
                        return;
                    }

                    // Check if target player exists
                    String targetDetectedType = (targetPlayer.startsWith(".") || targetPlayer.startsWith("*")) ? "Bedrock" : "Java";
                    String targetResponse = apiClient.get("/coins/balance/" + targetPlayer + "?playerType=" + targetDetectedType);
                    if (targetResponse == null || !targetResponse.contains("\"success\":true")) {
                        plugin.getServer().getScheduler().runTask(plugin, () -> {
                            Map<String, String> targetPlaceholders = new HashMap<>();
                            targetPlaceholders.put("bmc_player", targetPlayer);
                            plugin.getMessageManager().sendMessage(sender, "bmc.payment_target_not_found",
                                    targetPlaceholders);
                        });
                        return;
                    }

                    // Process the payment
                    com.google.gson.JsonObject paymentPayload = new com.google.gson.JsonObject();
                    paymentPayload.addProperty("fromPlayer", senderName);
                    paymentPayload.addProperty("toPlayer", targetPlayer);
                    paymentPayload.addProperty("amount", amount);
                    paymentPayload.addProperty("reason", "Player Payment");
                    String paymentResponse = apiClient.post("/coins/pay",
                            new com.google.gson.Gson().toJson(paymentPayload));

                    if (paymentResponse != null && paymentResponse.contains("\"success\":true")) {
                        JsonObject paymentJson = new JsonParser().parse(paymentResponse).getAsJsonObject();
                        if (paymentJson == null || !paymentJson.has("data")) {
                            plugin.getServer().getScheduler().runTask(plugin, () -> {
                                plugin.getMessageManager().sendMessage(sender, "bmc.payment_failed");
                            });
                            return;
                        }

                        JsonObject paymentDataObj = paymentJson.getAsJsonObject("data");
                        if (paymentDataObj == null || !paymentDataObj.has("fromBalance")
                                || !paymentDataObj.has("toBalance")) {
                            plugin.getServer().getScheduler().runTask(plugin, () -> {
                                plugin.getMessageManager().sendMessage(sender, "bmc.payment_failed");
                            });
                            return;
                        }

                        double newSenderBalance = paymentDataObj.get("fromBalance").getAsDouble();
                        double newTargetBalance = paymentDataObj.get("toBalance").getAsDouble();

                        plugin.getServer().getScheduler().runTask(plugin, () -> {
                            Map<String, String> successPlaceholders = new HashMap<>();
                            successPlaceholders.put("bmc_amount", String.valueOf(amount));
                            successPlaceholders.put("bmc_player", targetPlayer);
                            successPlaceholders.put("bmc_balance", String.valueOf((int) Math.round(newSenderBalance)));
                            plugin.getMessageManager().sendMessageList(sender, "bmc.pay.success", successPlaceholders);

                            // Update PlaceholderAPI cache for both players after payment
                            updatePlayerDataAndTab(senderName);
                            updatePlayerDataAndTab(targetPlayer);

                            // Notify target player if online
                            Player targetPlayerObj = plugin.getServer().getPlayer(targetPlayer);
                            if (targetPlayerObj != null) {
                                Map<String, String> receivedPlaceholders = new HashMap<>();
                                receivedPlaceholders.put("bmc_amount", String.valueOf(amount));
                                receivedPlaceholders.put("bmc_player", senderName);
                                receivedPlaceholders.put("bmc_balance",
                                        String.valueOf((int) Math.round(newTargetBalance)));
                                plugin.getMessageManager().sendMessageList(targetPlayerObj, "bmc.pay.received",
                                        receivedPlaceholders);
                            }
                        });
                    } else {
                        plugin.getServer().getScheduler().runTask(plugin, () -> {
                            plugin.getMessageManager().sendMessage(sender, "bmc.payment_failed");
                        });
                    }

                } catch (InsufficientBalanceException e) {
                    // Handle insufficient balance error with detailed information
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        sender.sendMessage("§c§l❌ Payment failed. HTTP 400.");
                        sender.sendMessage("§c§lInsufficient balance");
                        sender.sendMessage("");
                        sender.sendMessage(
                                "§7Your Balance: §a" + String.format("%.0f", e.getCurrentBalance()) + " BMC");
                        sender.sendMessage(
                                "§7Payment Amount: §c" + String.format("%.0f", e.getRequestedAmount()) + " BMC");
                        sender.sendMessage("§7You need: §e" + String.format("%.0f", e.getShortfall()) + " more BMC");
                        sender.sendMessage("");
                        sender.sendMessage("§7You can purchase more BMC coins at §e/store");
                    });
                } catch (ApiException e) {
                    // Handle other API errors
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        sender.sendMessage("§c§l❌ Payment failed. HTTP " + e.getStatusCode() + ".");
                        sender.sendMessage("§c" + e.getUserFriendlyMessage());
                    });
                } catch (Exception e) {
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        Map<String, String> errorPlaceholders = new HashMap<>();
                        errorPlaceholders.put("bmc_error", e.getMessage());
                        plugin.getMessageManager().sendMessage(sender, "bmc.payment_error", errorPlaceholders);
                    });
                }
            });

        } catch (NumberFormatException e) {
            plugin.getMessageManager().sendMessage(sender, "bmc.pay.invalid_amount");
        }
    }

    /**
     * Handle vote command
     */
    private void handleVoteCommand(CommandSender sender, String[] args) {
        String storeBase = plugin.getConfigManager().getWebStoreUrl().replace("/profile", "");
        String voteUrl = storeBase + "/vote";
        
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("vote_url", voteUrl);
        
        plugin.getMessageManager().sendMessageList(sender, "bmc.vote.link", placeholders);
    }

    /**
     * Handle addvote command
     * Usage: /bmc addvote <player> <site>
     */
    private void handleAddVoteCommand(CommandSender sender, String[] args) {
        if (args.length < 3) {
            sender.sendMessage("§cUsage: /bmc addvote <player> <site>");
            return;
        }
        
        String targetPlayer = args[1];
        // Site name can be multiple words, so join them if needed, or assume single word.
        String siteName = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
        
        sender.sendMessage("§eAttempting to manually add vote for §a" + targetPlayer + " §eon site §a" + siteName + "§e...");
        
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                net.bharatmc.sync.http.ApiClient apiClient = new net.bharatmc.sync.http.ApiClient(plugin.getConfigManager(), plugin.getHttpClient(), plugin.getLogger());
                boolean success = apiClient.ingestManualVote(targetPlayer, siteName).join();
                
                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    if (success) {
                        sender.sendMessage("§a§lSUCCESS! §eSuccessfully added manual vote for §a" + targetPlayer + " §eon §a" + siteName + "§e!");
                    } else {
                        sender.sendMessage("§c§lFAILED! §cCould not manually add vote. Check console for details.");
                    }
                });
            } catch (Exception e) {
                plugin.getLogger().severe("Error adding manual vote: " + e.getMessage());
                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    sender.sendMessage("§c§lERROR! §cAn exception occurred: " + e.getMessage());
                });
            }
        });
    }

    /**
     * Handle link command
     * Usage: /bmc link
     * - Generates a new linking code
     * - Account linking must be completed on the website profile page
     */
    private void handleLinkCommand(CommandSender sender, String[] args) {
        if (!(sender instanceof Player)) {
            plugin.getMessageManager().sendMessage(sender, "bmc.player_only");
            return;
        }

        Player player = (Player) sender;
        String playerName = player.getName();

        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                // Check player account link status first
                com.google.gson.JsonObject statusPayload = new com.google.gson.JsonObject();
                statusPayload.addProperty("playerName", playerName);
                String statusResponse = apiClient.post("/players/check-status",
                        new com.google.gson.Gson().toJson(statusPayload));

                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    try {
                        JsonObject statusJson = new JsonParser().parse(statusResponse).getAsJsonObject();
                        boolean isSuccess = statusJson.has("success") && statusJson.get("success").getAsBoolean();

                        if (!isSuccess) {
                            plugin.getMessageManager().sendMessage(sender, "bmc.verify.failed");
                            return;
                        }

                        JsonObject data = statusJson.getAsJsonObject("data");
                        String verificationStatus = data.has("verificationStatus")
                                ? data.get("verificationStatus").getAsString()
                                : "unverified";
                        boolean isVerified = data.has("isVerified") && data.get("isVerified").getAsBoolean();

                        // If already linked, show success message
                        if (isVerified || "verified".equals(verificationStatus)) {
                            plugin.getMessageManager().sendMessageList(sender, "bmc.verify.already_verified");
                            return;
                        }

                        // Generate new linking code (linking done on website)
                        generateLinkingCode(sender, playerName);
                    } catch (Exception e) {
                        plugin.getLogger().warning("Error parsing account link status: " + e.getMessage());
                        // Fallback: try to generate code
                        generateLinkingCode(sender, playerName);
                    }
                });
            } catch (Exception e) {
                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    Map<String, String> errorPlaceholders = new HashMap<>();
                    errorPlaceholders.put("bmc_error", e.getMessage());
                    plugin.getMessageManager().sendMessage(sender, "bmc.verify.error", errorPlaceholders);
                });
            }
        });
    }

    /**
     * Generate linking code for player
     * In-game can only generate codes, account linking must be completed on website
     */
    private void generateLinkingCode(CommandSender sender, String playerName) {
        plugin.getMessageManager().sendMessage(sender, "bmc.verify.checking");

        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                com.google.gson.JsonObject verifyPayload = new com.google.gson.JsonObject();
                verifyPayload.addProperty("playerName", playerName);
                String requestData = new com.google.gson.Gson().toJson(verifyPayload);
                String response = apiClient.post("/players/generate-verification", requestData);

                if (response == null || response.isEmpty()) {
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        sender.sendMessage("§cError: No response from server. Please try again.");
                    });
                    return;
                }

                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    try {
                        JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                        boolean isSuccess = json.has("success") && json.get("success").getAsBoolean();

                        if (!isSuccess) {
                            String message = json.has("message") ? json.get("message").getAsString()
                                    : "Failed to generate linking code";
                            // Check for hint in data
                            if (json.has("data")) {
                                JsonObject data = json.getAsJsonObject("data");
                                if (data.has("hint")) {
                                    message += " " + data.get("hint").getAsString();
                                }
                            }
                            sender.sendMessage("§c" + message);
                            return;
                        }

                        JsonObject data = json.getAsJsonObject("data");

                        // Check if already verified
                        if (data.has("verificationStatus")
                                && "verified".equals(data.get("verificationStatus").getAsString())) {
                            plugin.getMessageManager().sendMessageList(sender, "bmc.verify.already_verified");
                            return;
                        }

                        // Show linking code using customizable message from messages.yml
                        String code = data.has("verificationCode") ? data.get("verificationCode").getAsString() : "";
                        if (code.isEmpty()) {
                            sender.sendMessage("§cFailed to generate linking code. Please try again.");
                            plugin.getLogger().warning("Linking code was empty in response for player: " + playerName);
                            return;
                        }

                        // Use customizable message from messages.yml with placeholders
                        Map<String, String> codePlaceholders = new HashMap<>();
                        codePlaceholders.put("bmc_verify_code", code);
                        codePlaceholders.put("bmc_webstore_url", "https://bharatmc.net/profile");

                        plugin.getMessageManager().sendMessageList(sender, "bmc.verify_code_generated",
                                codePlaceholders);

                    } catch (com.google.gson.JsonSyntaxException e) {
                        plugin.getLogger().severe(
                                "Error parsing generate linking code response (invalid JSON): " + e.getMessage());
                        plugin.getLogger().severe("Response was: " + response);
                        sender.sendMessage("§cError: Invalid response from server. Please contact support.");
                    } catch (Exception e) {
                        plugin.getLogger().warning("Error parsing generate linking code response: " + e.getMessage());
                        plugin.getLogger().warning("Stack trace: " + java.util.Arrays.toString(e.getStackTrace()));
                        sender.sendMessage("§cError generating linking code: " + e.getMessage());
                    }
                });
            } catch (Exception e) {
                plugin.getLogger().severe("Error calling generate linking code API: " + e.getMessage());
                plugin.getLogger().severe("Stack trace: " + java.util.Arrays.toString(e.getStackTrace()));
                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    sender.sendMessage("§cError connecting to server. Please check your connection and try again.");
                });
            }
        });
    }

    // Track pending coin operations: key = "opType:playerName:amount", value =
    // startTimeMs
    private final java.util.concurrent.ConcurrentHashMap<String, Long> pendingOperations = new java.util.concurrent.ConcurrentHashMap<>();

    /**
     * Register an operation to prevent duplicate execution within a 2-second
     * window.
     * Returns true if the operation is allowed to proceed, false if it is a
     * duplicate.
     * IMPORTANT: always call releasePendingOperation() in a finally block after
     * calling this.
     */
    private boolean checkAndRegisterOperation(String operationType, String playerName, double amount,
            CommandSender sender, String messageKey) {
        // Safe key: no splitting needed — we control separators and values
        String key = operationType + "\u0000" + playerName.toLowerCase() + "\u0000" + amount;
        long now = System.currentTimeMillis();

        Long existing = pendingOperations.get(key);
        if (existing != null && (now - existing) < 2000) {
            plugin.getLogger().warning("⚠️ Duplicate " + operationType + " blocked for "
                    + playerName + " (" + amount + " coins) — " + (now - existing) + "ms ago");
            Map<String, String> placeholders = new HashMap<>();
            placeholders.put("bmc_amount", String.valueOf(amount));
            placeholders.put("bmc_player", playerName);
            plugin.getMessageManager().sendMessage(sender, messageKey, placeholders);
            return false;
        }
        pendingOperations.put(key, now);
        return true;
    }

    /** Release a pending operation key after completion (success or failure). */
    private void releasePendingOperation(String operationType, String playerName, double amount) {
        String key = operationType + "\u0000" + playerName.toLowerCase() + "\u0000" + amount;
        pendingOperations.remove(key);
    }

    /**
     * Create processing placeholders map
     */
    private Map<String, String> createPlaceholders(String playerName, double amount) {
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("bmc_amount", String.valueOf(amount));
        placeholders.put("bmc_player", playerName);
        return placeholders;
    }

    /**
     * Get player balance from API response (optimized helper)
     */
    private double parseBalanceFromResponse(String balanceResponse) {
        if (balanceResponse == null || !balanceResponse.contains("\"success\":true")) {
            return 0;
        }
        try {
            JsonObject balanceJson = new JsonParser().parse(balanceResponse).getAsJsonObject();
            if (balanceJson != null && balanceJson.has("data")) {
                JsonObject data = balanceJson.getAsJsonObject("data");
                if (data != null && data.has("balance")) {
                    return data.get("balance").getAsDouble();
                }
            }
        } catch (Exception e) {
            // Ignore parsing error
        }
        return 0;
    }

    /**
     * Send error message to sender (optimized helper)
     */
    private void sendErrorMessage(CommandSender sender, String messageKey, String error) {
        Map<String, String> errorPlaceholders = new HashMap<>();
        errorPlaceholders.put("bmc_error", error != null ? error : "Unknown error");
        plugin.getMessageManager().sendMessage(sender, messageKey, errorPlaceholders);
    }

    /**
     * Notify player about coin change (optimized helper)
     */
    private void notifyPlayerCoinChange(String playerName, double amount, String messageKey) {
        Player targetPlayer = plugin.getServer().getPlayer(playerName);
        if (targetPlayer == null || !targetPlayer.isOnline()) {
            return;
        }

        // Fetch balance async — do NOT block the calling thread (main or async)
        String notifyDetectedType = (playerName.startsWith(".") || playerName.startsWith("*")) ? "Bedrock" : "Java";
        apiClient.getAsync("/coins/balance/" + playerName + "?playerType=" + notifyDetectedType)
                .thenAccept(balanceResponse -> {
                    double newBalance = parseBalanceFromResponse(balanceResponse);
                    Map<String, String> placeholders = createPlaceholders(playerName, amount);
                    placeholders.put("bmc_balance", String.valueOf((int) Math.round(newBalance)));
                    // Sending chat messages requires main thread
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        Player online = plugin.getServer().getPlayer(playerName);
                        if (online != null && online.isOnline()) {
                            plugin.getMessageManager().sendMessageList(online, messageKey, placeholders);
                        }
                    });
                })
                .exceptionally(e -> {
                    plugin.getLogger().warning(
                            "⚠️ Error fetching balance for coin notification to " + playerName + ": " + e.getMessage());
                    return null;
                });
    }

    /**
     * Handle give coins command (admin only)
     */
    private void handleGiveCoins(CommandSender sender, String[] args) {
        if (args.length < 3) {
            plugin.getMessageManager().sendMessage(sender, "bmc.give.usage");
            return;
        }

        String playerName = args[1];
        try {
            double amount = Double.parseDouble(args[2]);
            if (amount <= 0) {
                plugin.getMessageManager().sendMessage(sender, "bmc.give.positive_amount");
                return;
            }

            // Check and prevent duplicate operations
            if (!checkAndRegisterOperation("give", playerName, amount, sender, "bmc.give.processing")) {
                return;
            }

            Map<String, String> processingPlaceholders = createPlaceholders(playerName, amount);
            plugin.getMessageManager().sendMessage(sender, "bmc.give.processing", processingPlaceholders);

            plugin.getLogger().info("💰 [COIN-GIVE] Executing: " + playerName + " = +" + amount + " BMC (Sender: "
                    + sender.getName() + ")");

            // Process give asynchronously - only execute ONCE
            plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
                try {
                    com.google.gson.JsonObject givePayload = new com.google.gson.JsonObject();
                    givePayload.addProperty("playerName", playerName);
                    givePayload.addProperty("amount", amount);
                    givePayload.addProperty("reason", "Admin Give");
                    String response = apiClient.post("/coins/add", new com.google.gson.Gson().toJson(givePayload));

                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        try {
                            if (response == null || response.trim().isEmpty()) {
                                plugin.getMessageManager().sendMessage(sender, "bmc.give.failed");
                                return;
                            }

                            JsonObject jsonResponse = new JsonParser().parse(response).getAsJsonObject();
                            if (jsonResponse == null || !jsonResponse.has("success")) {
                                plugin.getMessageManager().sendMessage(sender, "bmc.give.failed");
                                return;
                            }

                            boolean success = jsonResponse.get("success").getAsBoolean();

                            // Release pending lock
                            releasePendingOperation("give", playerName, amount);

                            if (success) {
                                // Log removed
                                plugin.getMessageManager().sendMessage(sender, "bmc.give.success",
                                        processingPlaceholders);

                                // Notify the player who received coins if they are online
                                notifyPlayerCoinChange(playerName, amount, "bmc.coins.received");

                                // Update PlaceholderAPI cache and refresh tab list immediately
                                updatePlayerDataAndTab(playerName);
                            } else {
                                String errorMessage = jsonResponse.has("message")
                                        ? jsonResponse.get("message").getAsString()
                                        : "Unknown error";
                                sendErrorMessage(sender, "bmc.give.error", errorMessage);
                            }
                        } catch (Exception parseError) {
                            plugin.getMessageManager().sendMessage(sender, "bmc.give.failed");
                        }
                    });
                } catch (ApiException e) {
                    // Handle API errors (unlikely for give, but good to have)
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        releasePendingOperation("give", playerName, amount);

                        sender.sendMessage("§c§l❌ Error giving coins. HTTP " + e.getStatusCode() + ".");
                        sender.sendMessage("§c" + e.getUserFriendlyMessage());
                        plugin.getLogger().warning(
                                "❌ API Error giving coins to " + playerName + ": " + e.getUserFriendlyMessage());
                    });
                } catch (Exception e) {
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        sendErrorMessage(sender, "bmc.give.error", e.getMessage());
                    });
                }
            });

        } catch (NumberFormatException e) {
            plugin.getMessageManager().sendMessage(sender, "bmc.give.invalid_amount");
        }
    }

    /**
     * Handle take coins command (admin only)
     */
    private void handleTakeCoins(CommandSender sender, String[] args) {
        if (args.length < 3) {
            plugin.getMessageManager().sendMessage(sender, "bmc.take.usage");
            return;
        }

        String playerName = args[1];
        try {
            double amount = Double.parseDouble(args[2]);
            if (amount <= 0) {
                plugin.getMessageManager().sendMessage(sender, "bmc.take.positive_amount");
                return;
            }

            // Check and prevent duplicate operations
            if (!checkAndRegisterOperation("take", playerName, amount, sender, "bmc.take.processing")) {
                return;
            }

            Map<String, String> processingPlaceholders = createPlaceholders(playerName, amount);
            plugin.getMessageManager().sendMessage(sender, "bmc.take.processing", processingPlaceholders);

            plugin.getLogger().info("💰 [COIN-TAKE] Executing: " + playerName + " = -" + amount + " BMC (Sender: "
                    + sender.getName() + ")");

            // Process take asynchronously - only execute ONCE
            plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
                try {
                    com.google.gson.JsonObject takePayload = new com.google.gson.JsonObject();
                    takePayload.addProperty("playerName", playerName);
                    takePayload.addProperty("amount", amount);
                    takePayload.addProperty("reason", "Admin Take");
                    String response = apiClient.post("/coins/remove", new com.google.gson.Gson().toJson(takePayload));

                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        try {
                            if (response == null || response.trim().isEmpty()) {
                                plugin.getMessageManager().sendMessage(sender, "bmc.take.failed");
                                return;
                            }

                            JsonObject jsonResponse = new JsonParser().parse(response).getAsJsonObject();
                            if (jsonResponse == null || !jsonResponse.has("success")) {
                                plugin.getMessageManager().sendMessage(sender, "bmc.take.failed");
                                return;
                            }

                            boolean success = jsonResponse.get("success").getAsBoolean();

                            // Release pending lock
                            releasePendingOperation("take", playerName, amount);

                            if (success) {
                                // Log removed
                                plugin.getMessageManager().sendMessage(sender, "bmc.take.success",
                                        processingPlaceholders);

                                // Notify the player who lost coins if they are online
                                notifyPlayerCoinChange(playerName, amount, "bmc.coins.taken");

                                // Update PlaceholderAPI cache and refresh tab list
                                updatePlayerDataAndTab(playerName);
                            } else {
                                String errorMessage = jsonResponse.has("message")
                                        ? jsonResponse.get("message").getAsString()
                                        : "Unknown error";
                                sendErrorMessage(sender, "bmc.take.error", errorMessage);
                            }
                        } catch (Exception parseError) {
                            plugin.getMessageManager().sendMessage(sender, "bmc.take.failed");
                        }
                    });
                } catch (InsufficientBalanceException e) {
                    // Handle insufficient balance error with detailed information
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        releasePendingOperation("take", playerName, amount);

                        // Send detailed error message to command sender
                        sender.sendMessage("§c§l❌ Error taking coins. HTTP 400.");
                        sender.sendMessage("§c§lInsufficient balance");
                        sender.sendMessage("");
                        sender.sendMessage("§7Player: §e" + playerName);
                        sender.sendMessage(
                                "§7Current Balance: §a" + String.format("%.0f", e.getCurrentBalance()) + " BMC");
                        sender.sendMessage(
                                "§7Requested Amount: §c" + String.format("%.0f", e.getRequestedAmount()) + " BMC");
                        sender.sendMessage("§7Shortfall: §c" + String.format("%.0f", e.getShortfall()) + " BMC");
                        sender.sendMessage("");
                        sender.sendMessage("§7The player needs §e" + String.format("%.0f", e.getShortfall())
                                + " more BMC§7 to complete this transaction.");

                        // Log the error
                        plugin.getLogger().warning(
                                "❌ Failed to take coins from " + playerName + ": " + e.getUserFriendlyMessage());
                    });
                } catch (ApiException e) {
                    // Handle other API errors
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        releasePendingOperation("take", playerName, amount);

                        sender.sendMessage("§c§l❌ Error taking coins. HTTP " + e.getStatusCode() + ".");
                        sender.sendMessage("§c" + e.getUserFriendlyMessage());

                        // Log the error
                        plugin.getLogger().warning(
                                "❌ API Error taking coins from " + playerName + ": " + e.getUserFriendlyMessage());
                    });
                } catch (Exception e) {
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        sendErrorMessage(sender, "bmc.take.error", e.getMessage());
                    });
                }
            });

        } catch (NumberFormatException e) {
            plugin.getMessageManager().sendMessage(sender, "bmc.take.invalid_amount");
        }
    }

    /**
     * Handle set coins command (admin only)
     */
    private void handleSetCoins(CommandSender sender, String[] args) {
        if (args.length < 3) {
            plugin.getMessageManager().sendMessage(sender, "bmc.set.usage");
            return;
        }

        String playerName = args[1];
        try {
            double amount = Double.parseDouble(args[2]);
            if (amount < 0) {
                plugin.getMessageManager().sendMessage(sender, "bmc.set.negative_amount");
                return;
            }

            // Use messages from messages.yml
            Map<String, String> processingPlaceholders = new HashMap<>();
            processingPlaceholders.put("bmc_amount", String.valueOf(amount));
            processingPlaceholders.put("bmc_player", playerName);
            plugin.getMessageManager().sendMessage(sender, "bmc.set.processing", processingPlaceholders);

            // Process set asynchronously
            plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
                try {
                    com.google.gson.JsonObject setPayload = new com.google.gson.JsonObject();
                    setPayload.addProperty("playerName", playerName);
                    setPayload.addProperty("amount", amount);
                    setPayload.addProperty("reason", "Admin Set");
                    String response = apiClient.post("/coins/set", new com.google.gson.Gson().toJson(setPayload));

                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        try {
                            if (response == null || response.trim().isEmpty()) {
                                plugin.getMessageManager().sendMessage(sender, "bmc.set.failed");
                                return;
                            }

                            JsonObject jsonResponse = new JsonParser().parse(response).getAsJsonObject();
                            if (jsonResponse == null || !jsonResponse.has("success")) {
                                plugin.getMessageManager().sendMessage(sender, "bmc.set.failed");
                                return;
                            }

                            boolean success = jsonResponse.get("success").getAsBoolean();

                            if (success) {
                                plugin.getMessageManager().sendMessage(sender, "bmc.set.success",
                                        processingPlaceholders);
                            } else {
                                String errorMessage = jsonResponse.has("message")
                                        ? jsonResponse.get("message").getAsString()
                                        : "Unknown error";

                                // Use messages.yml for errors
                                Map<String, String> errorPlaceholders = new HashMap<>();
                                errorPlaceholders.put("bmc_error", errorMessage);
                                plugin.getMessageManager().sendMessage(sender, "bmc.set.error", errorPlaceholders);
                            }
                        } catch (Exception parseError) {
                            plugin.getMessageManager().sendMessage(sender, "bmc.set.failed");
                        }
                    });
                } catch (Exception e) {
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        Map<String, String> errorPlaceholders = new HashMap<>();
                        errorPlaceholders.put("bmc_error", e.getMessage());
                        plugin.getMessageManager().sendMessage(sender, "bmc.set.error", errorPlaceholders);
                    });
                }
            });

        } catch (NumberFormatException e) {
            plugin.getMessageManager().sendMessage(sender, "bmc.set.invalid_amount");
        }
    }

    /**
     * Handle check balance command (admin only)
     */
    private void handleCheckBalance(CommandSender sender, String[] args) {
        if (args.length < 2) {
            plugin.getMessageManager().sendMessage(sender, "bmc.check.usage");
            return;
        }

        String playerName = args[1];
        // Use messages from messages.yml
        Map<String, String> processingPlaceholders = new HashMap<>();
        processingPlaceholders.put("bmc_player", playerName);
        plugin.getMessageManager().sendMessage(sender, "bmc.check.processing", processingPlaceholders);

        // Process check asynchronously
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                String checkDetectedType = (playerName.startsWith(".") || playerName.startsWith("*")) ? "Bedrock" : "Java";
                String response = apiClient.get("/coins/balance/" + playerName + "?playerType=" + checkDetectedType);

                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    if (response != null && response.contains("\"success\":true")) {
                        try {
                            JsonObject json = new JsonParser().parse(response).getAsJsonObject();
                            if (json == null || !json.has("data")) {
                                Map<String, String> errorPlaceholders = new HashMap<>();
                                errorPlaceholders.put("bmc_player", playerName);
                                plugin.getMessageManager().sendMessage(sender, "bmc.check.player_not_found",
                                        errorPlaceholders);
                                return;
                            }

                            JsonObject data = json.getAsJsonObject("data");
                            if (data == null || !data.has("balance")) {
                                Map<String, String> errorPlaceholders = new HashMap<>();
                                errorPlaceholders.put("bmc_player", playerName);
                                plugin.getMessageManager().sendMessage(sender, "bmc.check.player_not_found",
                                        errorPlaceholders);
                                return;
                            }

                            double balance = data.get("balance").getAsDouble();

                            // Use messages from messages.yml
                            Map<String, String> checkPlaceholders = new HashMap<>();
                            checkPlaceholders.put("bmc_player", playerName);
                            checkPlaceholders.put("bmc_balance", String.valueOf((int) Math.round(balance)));
                            plugin.getMessageManager().sendMessageList(sender, "bmc.check.success", checkPlaceholders);
                        } catch (Exception parseException) {
                            plugin.getLogger()
                                    .warning("Failed to parse balance check response: " + parseException.getMessage());
                            Map<String, String> errorPlaceholders = new HashMap<>();
                            errorPlaceholders.put("bmc_player", playerName);
                            plugin.getMessageManager().sendMessage(sender, "bmc.check.player_not_found",
                                    errorPlaceholders);
                        }
                    } else {
                        Map<String, String> errorPlaceholders = new HashMap<>();
                        errorPlaceholders.put("bmc_player", playerName);
                        plugin.getMessageManager().sendMessage(sender, "bmc.check.player_not_found", errorPlaceholders);
                    }
                });
            } catch (Exception e) {
                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    Map<String, String> errorPlaceholders = new HashMap<>();
                    errorPlaceholders.put("bmc_error", e.getMessage());
                    plugin.getMessageManager().sendMessage(sender, "bmc.check.error", errorPlaceholders);
                });
            }
        });
    }


    private void handleEventsCommand(CommandSender sender) {
        if (plugin.getBroadcastManager() == null) {
            net.bharatmc.sync.util.MiniMessageUtil.sendMessage(
                sender instanceof Player ? (Player)sender : null,
                "<red>Event system is currently offline.</red>"
            );
            return;
        }

        java.util.Collection<net.bharatmc.sync.broadcast.BroadcastManager.CachedEvent> active = plugin.getBroadcastManager().getActiveEvents();
        if (active.isEmpty()) {
            String msg = "<gray>There are currently no active events.</gray><br><gray>Keep updated at </gray><aqua><click:open_url:'https://bharatmc.net/events'><u>bharatmc.net/events</u></click></aqua>";
            if (sender instanceof Player) {
                net.bharatmc.sync.util.MiniMessageUtil.sendMessage((Player)sender, msg);
            } else {
                sender.sendMessage("There are currently no active events. Keep updated at https://bharatmc.net/events");
            }
            return;
        }

        if (sender instanceof Player) {
            Player p = (Player)sender;
            for (net.bharatmc.sync.broadcast.BroadcastManager.CachedEvent ev : active) {
                plugin.getBroadcastManager().sendEventToPlayer(p, ev);
            }
        } else {
            sender.sendMessage("Active Events:");
            for (net.bharatmc.sync.broadcast.BroadcastManager.CachedEvent ev : active) {
                sender.sendMessage("- " + ev.title + " (" + ev.status + ")");
            }
        }
    }

    /**
     * Handle reload command (admin only)

     */
    private void handleReloadCommand(CommandSender sender) {
        try {
            plugin.getConfigManager().loadConfig();
            plugin.getConfigManager().reloadVerificationConfig();

            plugin.getConfigManager().reloadCoinsConfig();
            if (plugin.getBroadcastManager() != null) plugin.getBroadcastManager().reload();
            if (plugin.getRedisSyncManager() != null) plugin.getRedisSyncManager().requestEventSync();
            plugin.getMessageManager().reload(); // FIX: Added to reload messages.yml
            plugin.getMessageManager().sendMessage(sender, "bmc.reload_success");
        } catch (Exception e) {
            Map<String, String> errorPlaceholders = new HashMap<>();
            errorPlaceholders.put("bmc_error", e.getMessage());
            plugin.getMessageManager().sendMessage(sender, "bmc.reload_error", errorPlaceholders);

            plugin.getLogger().severe("❌ /bmc reload failed: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                e.printStackTrace();
            }
            plugin.getServer().getPluginManager().disablePlugin(plugin);
        }
    }

    /**
     * Handle broadcast command (admin only)
     */
    private void handleBroadcastCommand(CommandSender sender, String[] args) {
        sender.sendMessage("§cBroadcast system is disabled.");
    }

    // handleActionBarCommand method removed - functionality no longer supported

    /**
     * Handle test broadcast command (admin only)
     */
    private void handleTestBroadcastCommand(CommandSender sender, String[] args) {
        if (args.length < 2) {
            plugin.getMessageManager().sendMessage(sender, "bmc.testbroadcast_usage");
            return;
        }

        String message = String.join(" ", Arrays.copyOfRange(args, 1, args.length));

        sender.sendMessage("§cBroadcast system is disabled.");
    }

    /**
     * Handle test colors command (admin only)
     */
    private void handleTestColorsCommand(CommandSender sender, String[] args) {
        if (args.length < 2) {
            plugin.getMessageManager().sendMessage(sender, "bmc.testcolors_usage");
            return;
        }

        String type = args[1].toLowerCase();

        if (type.equals("chat")) {
            // Test chat with different color formats
            plugin.getMessageManager().sendMessage(sender, "bmc.testcolors_chat");

            plugin.getMessageManager().sendMessage(sender, "bmc.testcolors_basic");
            plugin.getMessageManager().sendMessage(sender, "bmc.testcolors_rgb");
            plugin.getMessageManager().sendMessage(sender, "&c&l&nERROR: &7Combined formatting test!");
            plugin.getMessageManager().sendMessage(sender, "&#00ff00&lSUCCESS: &7RGB + formatting test!");

        } else {
            plugin.getMessageManager().sendMessage(sender, "bmc.testcolors_invalid_type");
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        String prefix = args[args.length - 1].toLowerCase();

        if (args.length == 1) {
            List<String> subcommands = new ArrayList<>(Arrays.asList(
                    "balance", "bal", "pay", "vote", "link", "help"
            ));

            if (sender.hasPermission("bmc.admin") || sender.hasPermission("bmc.admin.sync") || sender.isOp()) {
                subcommands.addAll(Arrays.asList("give", "take", "set", "check", "reload", "link-kit", "unlink-kit", "override-kit", "sync-kit", "sync-kits", "sync-products", "broadcast", "testbroadcast", "testcolors", "addvote"));
            }

            for (String sub : subcommands) {
                if (sub.startsWith(prefix)) {
                    completions.add(sub);
                }
            }
        } else if (args.length == 2) {
            String subcommand = args[0].toLowerCase();

            if (subcommand.equals("pay") || subcommand.equals("give") ||
                    subcommand.equals("take") || subcommand.equals("set") ||
                    subcommand.equals("check") || subcommand.equals("balance") || subcommand.equals("bal") ||
                    subcommand.equals("addvote")) {
                // Suggest online player names
                for (Player p : plugin.getServer().getOnlinePlayers()) {
                    if (p.getName().toLowerCase().startsWith(prefix)) {
                        completions.add(p.getName());
                    }
                }
            } else if (subcommand.equals("sync-kit") && sender.hasPermission("bmc.admin.sync")) {
                // Suggest only LINKED kits for syncing
                File linksFile = new File(plugin.getDataFolder(), "kit_links.yml");
                if (linksFile.exists()) {
                    org.bukkit.configuration.file.FileConfiguration links = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(linksFile);
                    if (links.getConfigurationSection("links") != null) {
                        for (String kitName : links.getConfigurationSection("links").getKeys(false)) {
                            if (kitName.toLowerCase().startsWith(prefix)) {
                                completions.add(kitName);
                            }
                        }
                    }
                }
            } else if (subcommand.equals("link-kit") && sender.hasPermission("bmc.admin.sync")) {
                // Suggest Product IDs from cache
                completions.addAll(plugin.getKitSyncManager().getProductSuggestions(prefix));
            } else if (subcommand.equals("unlink-kit") && sender.hasPermission("bmc.admin.sync")) {
                // Suggest only LINKED kits for unlinking
                File linksFile = new File(plugin.getDataFolder(), "kit_links.yml");
                if (linksFile.exists()) {
                    org.bukkit.configuration.file.FileConfiguration links = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(linksFile);
                    if (links.getConfigurationSection("links") != null) {
                        for (String kitName : links.getConfigurationSection("links").getKeys(false)) {
                            if (kitName.toLowerCase().startsWith(prefix)) {
                                completions.add(kitName);
                            }
                        }
                    }
                }
            } else if (subcommand.equals("override-kit") && sender.hasPermission("bmc.admin.sync")) {
                // Suggest LINKED kits for overriding
                File linksFile = new File(plugin.getDataFolder(), "kit_links.yml");
                if (linksFile.exists()) {
                    org.bukkit.configuration.file.FileConfiguration links = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(linksFile);
                    if (links.getConfigurationSection("links") != null) {
                        for (String kitName : links.getConfigurationSection("links").getKeys(false)) {
                            if (kitName.toLowerCase().startsWith(prefix)) {
                                completions.add(kitName);
                            }
                        }
                    }
                }
            }
        } else if (args.length == 3) {
            String subcommand = args[0].toLowerCase();

            if (subcommand.equals("pay") || subcommand.equals("give") ||
                    subcommand.equals("take") || subcommand.equals("set")) {
                // Suggest common coin amounts
                List<String> amounts = Arrays.asList("10", "25", "50", "100", "250", "500", "1000");
                for (String amt : amounts) {
                    if (amt.startsWith(prefix)) {
                        completions.add(amt);
                    }
                }
            } else if (subcommand.equals("link-kit") && sender.hasPermission("bmc.admin.sync")) {
                // Suggest all available kits from PlayerKits2 for linking
                List<String> kits = plugin.getKitIntegrationManager().getAvailableKits();
                for (String kit : kits) {
                    if (kit.toLowerCase().startsWith(prefix)) {
                        completions.add(kit);
                    }
                }
            } else if (subcommand.equals("addvote") && hasAdminAccess(sender, "bmc.admin.give")) {
                // Suggest common voting sites
                List<String> sites = Arrays.asList("Minecraft.Buzz", "MinecraftServersList", "Minecraft-MP", "TopG", "PlanetMinecraft", "TopMinecraftServers", "MinecraftServers.org");
                for (String site : sites) {
                    if (site.toLowerCase().startsWith(prefix)) {
                        completions.add(site);
                    }
                }
            }
        }

        return completions;
    }

    /**
     * Update PlaceholderAPI cache and refresh tab list for a player after balance change.
     * FIX #11: Replaced non-existent reflection target with a direct cache-clear call.
     * FIX #9: Cache is now cleared on every coin operation (not just admin ops).
     */
    private void updatePlayerDataAndTab(String playerName) {
        plugin.getServer().getScheduler().runTask(plugin, () -> {
            Player player = plugin.getServer().getPlayer(playerName);
            if (player == null || !player.isOnline()) {
                // Player offline — just clear the cache so next login gets fresh data
                clearAllPlaceholderCaches(playerName);
                return;
            }

            // STEP 1: Clear all internal caches
            clearAllPlaceholderCaches(playerName);

            // STEP 2: Re-warm the cache immediately with a fresh PAPI evaluation
            // This triggers triggerBackgroundBalanceRefresh() inside the expansion,
            // which fetches the updated balance from the backend asynchronously.
            if (plugin.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
                plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                    try {
                        // Force PAPI to re-evaluate (triggers background refresh in expansion)
                        me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, "%bmc_coins%");
                        me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, "%bmc_balance%");
                    } catch (Exception e) {
                        if (plugin.getConfigManager().isDebugMode()) {
                            plugin.getLogger().warning("⚠️ [PAPI] Warm-up error: " + e.getMessage());
                        }
                    }
                }, 5L); // 5-tick delay — enough for background HTTP fetch to start
            }

            // STEP 3: Refresh tab list display
            try {
                String listName = player.getPlayerListName();
                final String currentListName = (listName != null) ? listName : player.getName();
                player.setPlayerListName(currentListName + " ");
                plugin.getServer().getScheduler().runTask(plugin, () ->
                    player.setPlayerListName(currentListName));
            } catch (Exception e) {
                // Tab update failed silently — not critical
            }
        });
    }

    /**
     * Clear all placeholder caches for a player (internal + PAPI expansion).
     * Called on coin changes and on player quit (FIX #9).
     */
    private void clearAllPlaceholderCaches(String playerName) {
        // Clear PlaceholderManager cache
        if (placeholderManager != null) {
            placeholderManager.clearCacheForPlayer(playerName);
        }

        // Clear ComprehensivePlaceholderExpansion cache (our own BMC coins cache)
        try {
            if (plugin.getComprehensivePlaceholderExpansion() != null) {
                plugin.getComprehensivePlaceholderExpansion().clearCacheForPlayer(playerName);
            }
        } catch (Exception e) {
            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().warning("⚠️ Error clearing PAPI expansion cache: " + e.getMessage());
            }
        }
    }


    /**
     * Handle /bmc link-kit <product_id> <kit_name>
     */
    private void handleLinkKitCommand(CommandSender sender, String[] args) {
        if (args.length < 3) {
            sender.sendMessage("§cUsage: /bmc link-kit <product_id> <kit_name>");
            return;
        }

        try {
            int productId = Integer.parseInt(args[1]);
            String kitName = args[2];

            plugin.getKitSyncManager().linkKit(productId, kitName);
            String productName = plugin.getKitSyncManager().getProductName(productId);
            sender.sendMessage("§a✅ Kit '§e" + kitName + "§a' linked to Product ID '§e" + productId + "§a' (§f" + productName + "§a).");
            sender.sendMessage("§7Type §e/bmc sync-kit " + kitName + " §7to push data to webstore.");
        } catch (NumberFormatException e) {
            sender.sendMessage("§cInvalid product ID. Must be a number.");
        }
    }

    /**
     * Handle /bmc unlink-kit <kit_name>
     */
    private void handleUnlinkKitCommand(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage("§cUsage: /bmc unlink-kit <kit_name>");
            return;
        }

        String kitName = args[1];
        plugin.getKitSyncManager().unlinkKit(kitName);
        sender.sendMessage("§a✅ Kit '§e" + kitName + "§a' unlinked successfully.");
    }

    /**
     * Handle /bmc list-kits
     */
    private void handleListKitsCommand(CommandSender sender, String[] args) {
        java.util.Set<String> kits = plugin.getKitSyncManager().getLinkedKits();
        if (kits.isEmpty()) {
            sender.sendMessage("§cNo kits are currently linked.");
            return;
        }

        sender.sendMessage("§b--- §eLinked Kits §b---");
        for (String kit : kits) {
            int id = plugin.getKitSyncManager().getLinksConfig().getInt("links." + kit + ".id", -1);
            if (id == -1) id = plugin.getKitSyncManager().getLinksConfig().getInt("links." + kit, -1);
            
            java.util.Map<Integer, String> overrides = plugin.getKitSyncManager().getOverrides(kit);
            String overrideCount = overrides.isEmpty() ? "" : " §7(" + overrides.size() + " overrides)";
            
            sender.sendMessage("§8- §f" + kit + " §b-> §eID: " + id + overrideCount);
        }
    }

    /**
     * Handle /bmc override-kit <kit_name> <slot> <url>
     */
    private void handleOverrideKitCommand(CommandSender sender, String[] args) {
        if (args.length < 4) {
            sender.sendMessage("§cUsage: /bmc override-kit <kit_name> <slot_index> <image_url>");
            sender.sendMessage("§7Note: slot_index is the 0-based index in the kit preview.");
            return;
        }

        try {
            String kitName = args[1];
            int index = Integer.parseInt(args[2]);
            String url = args[3];

            plugin.getKitSyncManager().setSlotOverride(kitName, index, url);
            sender.sendMessage("§a✅ Custom image set for '§e" + kitName + "§a' at index '§e" + index + "§a'.");
            sender.sendMessage("§7Type §e/bmc sync-kit " + kitName + " §7to apply changes.");
        } catch (NumberFormatException e) {
            sender.sendMessage("§cInvalid slot index. Must be a number.");
        }
    }

    /**
     * Handle /bmc sync-kit [kit_name] or /bmc sync-kits
     */
    private void handleSyncKitCommand(CommandSender sender, String[] args) {
        Player admin = (sender instanceof Player) ? (Player) sender : null;

        if (args.length >= 2 && (args[0].equalsIgnoreCase("sync-kit") || args[0].equalsIgnoreCase("sync-kits"))) {
            String kitName = args[1];
            sender.sendMessage("§eSyncing kit preview for: §f" + kitName + "§e...");
            plugin.getKitSyncManager().syncKit(kitName, admin);
        } else {
            // Bulk sync all linked kits
            sender.sendMessage("§eSyncing all linked kits...");
            java.util.Set<String> kits = plugin.getKitSyncManager().getLinkedKits();
            for (String kit : kits) {
                plugin.getKitSyncManager().syncKit(kit, null);
            }
            sender.sendMessage("§a✅ Sent sync request for §f" + kits.size() + "§a kits.");
        }
    }

    /**
     * Handle /bmc sync-products
     */
    private void handleSyncProductsCommand(CommandSender sender) {
        sender.sendMessage("§eRefreshing product cache from webstore...");
        plugin.getKitSyncManager().refreshProducts();
        sender.sendMessage("§a✅ Product cache refresh started. Check console for results.");
    }
}
