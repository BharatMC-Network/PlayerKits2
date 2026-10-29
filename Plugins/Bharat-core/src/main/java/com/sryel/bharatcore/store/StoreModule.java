package com.sryel.bharatcore.store;

import com.google.gson.JsonObject;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.store.wallet.BMCCoinApiClient;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Isolated Store Module for BharatCore.
 * Submodules:
 * - wallet: /bmc bal, /bmc pay, /bmc give, /bmc take, /bmc set, /bmc check
 * - execution: Redis command listener for store rewards
 */
public class StoreModule implements CommandExecutor, TabCompleter {

    private final BharatCore plugin;
    private final BMCCoinApiClient coinApiClient;

    private boolean enabled;
    private boolean walletEnabled;
    private boolean executionEnabled;

    public StoreModule(BharatCore plugin) {
        this.plugin = plugin;
        this.coinApiClient = new BMCCoinApiClient(plugin, plugin.getHttpClient());
        reload();
    }

    public void reload() {
        this.enabled = plugin.getConfig().getBoolean("modules.store.enabled", true);
        this.walletEnabled = plugin.getConfig().getBoolean("modules.store.submodules.wallet", true);
        this.executionEnabled = plugin.getConfig().getBoolean("modules.store.submodules.execution", true);
    }

    public void enable() {
        if (!enabled) return;

        // Register /bmc command and aliases: /coins, /wallet, /store
        plugin.registerCommand("bmc", this, this, "coins", "wallet", "store");

        // Register BharatMCAPI in Bukkit Services Manager for external plugins
        try {
            plugin.getServer().getServicesManager().register(
                    net.bharatmc.sync.api.BharatMCAPI.class,
                    new BharatMCAPIImpl(plugin),
                    plugin,
                    org.bukkit.plugin.ServicePriority.High
            );
            plugin.getLogger().info("🔌 Registered BharatMCAPI service in BharatCore");
        } catch (Exception e) {
            plugin.getLogger().warning("Could not register BharatMCAPI: " + e.getMessage());
        }

        plugin.getLogger().info("[StoreModule] Successfully loaded (Wallet=" + walletEnabled + ", Execution=" + executionEnabled + ")");
    }

    public void disable() {
        // Cleanup if needed
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean isExecutionEnabled() {
        return executionEnabled;
    }

    public BMCCoinApiClient getCoinApiClient() {
        return coinApiClient;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!enabled) {
            CC.send(sender, "<error>The store module is disabled on this server.");
            return true;
        }

        // Handle /store alias
        if (label.equalsIgnoreCase("store") && args.length == 0) {
            String storeUrl = plugin.getConfig().getString("modules.store.url", "https://store.bharatmc.net");
            CC.send(sender, "");
            CC.send(sender, "<#00d2ff><bold>BHARATMC OFFICIAL STORE</bold>");
            CC.send(sender, "<white>Visit our store to buy Ranks, Keys, Coins & Upgrades:");
            CC.send(sender, "<#00e1ff>" + storeUrl);
            CC.send(sender, "");
            return true;
        }

        if (!sender.hasPermission("bharatcore.coins.use") && !sender.hasPermission("bmc.use")) {
            CC.send(sender, "<error>You don't have permission to use coin commands.");
            return true;
        }

        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }

        String sub = args[0].toLowerCase();
        switch (sub) {
            case "bal":
            case "balance":
                handleBalance(sender, args);
                break;
            case "pay":
                handlePay(sender, args);
                break;
            case "give":
            case "take":
            case "set":
                handleAdminModify(sender, sub, args);
                break;
            case "check":
                handleAdminCheck(sender, args);
                break;
            case "pinata":
                handlePinata(sender, args);
                break;
            default:
                sendHelp(sender);
                break;
        }
        return true;
    }

    private void handleBalance(CommandSender sender, String[] args) {
        if (!walletEnabled) {
            CC.send(sender, "<error>Coin wallet features are disabled on this server.");
            return;
        }

        if (!sender.hasPermission("bharatcore.coins.balance") && !sender.hasPermission("bmc.balance")) {
            CC.send(sender, "<error>You don't have permission to check coin balance.");
            return;
        }

        String targetName = (args.length > 1 && (sender.hasPermission("bharatcore.admin.coins") || sender.hasPermission("bmc.admin.check"))) ? args[1] : sender.getName();
        if (plugin.getStoreMessageManager() != null) {
            plugin.getStoreMessageManager().send(sender, "bmc.balance.checking");
        } else {
            CC.send(sender, "<neutral>Fetching BMC Coin balance for <highlight>" + targetName + "<neutral>...");
        }

        coinApiClient.getPlayerBalance(targetName).thenAccept(json -> {
            Double coins = null;
            if (json != null) {
                if (json.has("coins")) {
                    coins = json.get("coins").getAsDouble();
                } else if (json.has("balance")) {
                    coins = json.get("balance").getAsDouble();
                } else if (json.has("data") && json.get("data").isJsonObject()) {
                    com.google.gson.JsonObject data = json.getAsJsonObject("data");
                    if (data.has("balance")) {
                        coins = data.get("balance").getAsDouble();
                    } else if (data.has("coins")) {
                        coins = data.get("coins").getAsDouble();
                    }
                }
            }

            if (coins == null) {
                CC.send(sender, "<error>Could not retrieve balance. Player may not be registered on the web store.");
                return;
            }
            if (plugin.getStoreMessageManager() != null) {
                java.util.Map<String, String> ph = new java.util.HashMap<>();
                ph.put("%bmc_balance%", String.valueOf((int) Math.round(coins)));
                ph.put("%bmc_player%", targetName);
                plugin.getStoreMessageManager().send(sender, "bmc.balance.display", ph);
            } else {
                CC.send(sender, "<neutral>Balance for <highlight>" + targetName + "<neutral>: <#ffd700>" + coins + " BMC Coins");
            }
        }).exceptionally(ex -> {
            CC.send(sender, "<error>Error reaching coin server: " + ex.getMessage());
            return null;
        });
    }

    private void handlePay(CommandSender sender, String[] args) {
        if (!walletEnabled) {
            CC.send(sender, "<error>Coin wallet features are disabled on this server.");
            return;
        }

        if (!sender.hasPermission("bharatcore.coins.pay") && !sender.hasPermission("bmc.pay")) {
            CC.send(sender, "<error>You don't have permission to send coins.");
            return;
        }

        if (!(sender instanceof Player)) {
            if (plugin.getStoreMessageManager() != null) {
                plugin.getStoreMessageManager().send(sender, "bmc.player_only");
            } else {
                CC.send(sender, "<error>Only in-game players can transfer coins.");
            }
            return;
        }

        if (args.length < 3) {
            if (plugin.getStoreMessageManager() != null) {
                plugin.getStoreMessageManager().send(sender, "bmc.pay.usage");
            } else {
                CC.send(sender, "<error>Usage: <highlight>/bmc pay <player> <amount>");
            }
            return;
        }

        String target = args[1];
        if (target.equalsIgnoreCase(sender.getName())) {
            if (plugin.getStoreMessageManager() != null) {
                plugin.getStoreMessageManager().send(sender, "bmc.pay.cannot_pay_self");
            } else {
                CC.send(sender, "<error>You cannot pay yourself!");
            }
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(args[2]);
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            if (plugin.getStoreMessageManager() != null) {
                plugin.getStoreMessageManager().send(sender, "bmc.invalid_amount");
            } else {
                CC.send(sender, "<error>Amount must be a positive number.");
            }
            return;
        }

        java.util.Map<String, String> ph = new java.util.HashMap<>();
        ph.put("%bmc_amount%", String.valueOf((int) Math.round(amount)));
        ph.put("%bmc_player%", target);

        if (plugin.getStoreMessageManager() != null) {
            plugin.getStoreMessageManager().send(sender, "bmc.pay.processing", ph);
        } else {
            CC.send(sender, "<neutral>Processing payment of <#ffd700>" + amount + " BMC Coins <neutral>to <highlight>" + target + "<neutral>...");
        }

        coinApiClient.transferCoins(sender.getName(), target, amount).thenAccept(res -> {
            if (res == null || (res.has("success") && !res.get("success").getAsBoolean())) {
                String errMsg = res != null && res.has("message") ? res.get("message").getAsString() : "Transaction failed.";
                CC.send(sender, "<error>" + errMsg);
                return;
            }

            double senderNewBalance = res.has("fromBalance") ? res.get("fromBalance").getAsDouble() : 0.0;
            double targetNewBalance = res.has("toBalance") ? res.get("toBalance").getAsDouble() : 0.0;

            if (plugin.getStoreMessageManager() != null) {
                java.util.Map<String, String> senderPh = new java.util.HashMap<>(ph);
                senderPh.put("%bmc_balance%", String.valueOf((int) Math.round(senderNewBalance)));
                plugin.getStoreMessageManager().send(sender, "bmc.pay.success", senderPh);

                Player targetPlayer = plugin.getServer().getPlayerExact(target);
                if (targetPlayer != null && targetPlayer.isOnline()) {
                    java.util.Map<String, String> targetPh = new java.util.HashMap<>();
                    targetPh.put("%bmc_amount%", String.valueOf((int) Math.round(amount)));
                    targetPh.put("%bmc_player%", sender.getName());
                    targetPh.put("%bmc_balance%", String.valueOf((int) Math.round(targetNewBalance)));
                    plugin.getStoreMessageManager().send(targetPlayer, "bmc.pay.received", targetPh);
                }
            } else {
                CC.send(sender, "<success>Successfully sent <#ffd700>" + amount + " BMC Coins <success>to <highlight>" + target + "<success>!");
            }
        }).exceptionally(ex -> {
            CC.send(sender, "<error>Transfer failed: " + ex.getMessage());
            return null;
        });
    }

    private void handleAdminModify(CommandSender sender, String action, String[] args) {
        if (!sender.hasPermission("bharatcore.admin.coins")) {
            CC.send(sender, "<error>You don't have permission to modify coins!");
            return;
        }

        if (args.length < 3) {
            CC.send(sender, "<error>Usage: <highlight>/bmc " + action + " <player> <amount> [reason]");
            return;
        }

        String target = args[1];
        double amount;
        try {
            amount = Double.parseDouble(args[2]);
        } catch (NumberFormatException e) {
            CC.send(sender, "<error>Amount must be a valid number.");
            return;
        }

        String reason = args.length > 3 ? String.join(" ", Arrays.copyOfRange(args, 3, args.length)) : "Admin " + action + " by " + sender.getName();
        CC.send(sender, "<neutral>Executing coin " + action + " for <highlight>" + target + "<neutral>...");

        coinApiClient.modifyCoins(action, target, amount, reason).thenAccept(res -> {
            if (res == null || (res.has("success") && !res.get("success").getAsBoolean())) {
                String msg = res != null && res.has("message") ? res.get("message").getAsString() : "Operation failed.";
                CC.send(sender, "<error>" + msg);
                return;
            }
            CC.send(sender, "<success>Coins successfully modified for <highlight>" + target + "<success>!");
        }).exceptionally(ex -> {
            CC.send(sender, "<error>Modification failed: " + ex.getMessage());
            return null;
        });
    }

    private void handleAdminCheck(CommandSender sender, String[] args) {
        if (!sender.hasPermission("bharatcore.admin.coins")) {
            CC.send(sender, "<error>You don't have permission to check player coins!");
            return;
        }
        if (args.length < 2) {
            CC.send(sender, "<error>Usage: <highlight>/bmc check <player>");
            return;
        }
        handleBalance(sender, args);
    }

    private void handlePinata(CommandSender sender, String[] args) {
        if (!sender.hasPermission("bharatcore.admin.pinata") && !sender.hasPermission("bmc.admin.pinata")) {
            CC.send(sender, "<error>You don't have permission to manage the Party Piñata.");
            return;
        }

        com.sryel.bharatcore.pinata.PinataManager pinata = plugin.getPinataManager();
        if (pinata == null) {
            CC.send(sender, "<error>The Piñata module is currently disabled (modules.vote.submodules.pinata: false).");
            return;
        }

        if (args.length < 2) {
            CC.send(sender, "<#00d2ff><bold>PARTY PIÑATA MANAGEMENT</bold>");
            CC.send(sender, "<highlight>/bmc pinata spawn <neutral>- Spawn the Piñata immediately");
            CC.send(sender, "<highlight>/bmc pinata despawn <neutral>- Despawn active Piñata");
            CC.send(sender, "<highlight>/bmc pinata pos1 <neutral>- Set arena center/pos1 to your location");
            CC.send(sender, "<highlight>/bmc pinata pos2 <neutral>- Set arena pos2 to your location");
            CC.send(sender, "<highlight>/bmc pinata wand <neutral>- Get Piñata setup wand");
            CC.send(sender, "<highlight>/bmc pinata radius <number> <neutral>- Set boundary radius");
            CC.send(sender, "<highlight>/bmc pinata toggle <neutral>- Toggle auto-events on/off");
            CC.send(sender, "<highlight>/bmc pinata reload <neutral>- Reload pinata.yml");
            return;
        }

        String sub = args[1].toLowerCase();
        switch (sub) {
            case "spawn":
                pinata.spawnPinata();
                CC.send(sender, "<success>Party Piñata spawned successfully at the Arena!");
                break;

            case "despawn":
                pinata.despawnPinata();
                CC.send(sender, "<success>Party Piñata despawned.");
                break;

            case "pos1":
                if (!(sender instanceof Player p)) {
                    CC.send(sender, "<error>Only players can set arena positions.");
                    return;
                }
                pinata.getConfigManager().setPos1(p.getLocation());
                CC.send(sender, "<success>Piñata Arena Pos1 (Center) set to your location.");
                break;

            case "pos2":
                if (!(sender instanceof Player p)) {
                    CC.send(sender, "<error>Only players can set arena positions.");
                    return;
                }
                pinata.getConfigManager().setPos2(p.getLocation());
                CC.send(sender, "<success>Piñata Arena Pos2 set to your location.");
                break;

            case "wand":
                if (!(sender instanceof Player p)) {
                    CC.send(sender, "<error>Only players can receive the setup wand.");
                    return;
                }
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
                p.getInventory().addItem(wand);
                CC.send(sender, "<success>You have received the Piñata Setup Wand!");
                break;

            case "radius":
                if (args.length < 3) {
                    CC.send(sender, "<error>Usage: <highlight>/bmc pinata radius <number>");
                    return;
                }
                try {
                    int radius = Integer.parseInt(args[2]);
                    pinata.getConfigManager().setRadius(radius);
                    CC.send(sender, "<success>Piñata Arena Radius set to <highlight>" + radius + " <success>blocks.");
                } catch (NumberFormatException e) {
                    CC.send(sender, "<error>Radius must be a valid integer.");
                }
                break;

            case "toggle":
                pinata.getConfigManager().toggleEnabled();
                boolean enabled = pinata.getConfigManager().isEnabled();
                if (!enabled) {
                    pinata.despawnPinata();
                }
                CC.broadcast(enabled ? "§d§l[Piñata] §aParty Piñata events have been ENABLED!" : "§d§l[Piñata] §cParty Piñata events have been DISABLED.");
                CC.send(sender, enabled ? "<success>Piñata enabled." : "<error>Piñata disabled.");
                break;

            case "reload":
                pinata.getConfigManager().reloadConfig();
                pinata.precacheItems();
                CC.send(sender, "<success>Piñata configuration reloaded!");
                break;

            default:
                CC.send(sender, "<error>Unknown subcommand. Type <highlight>/bmc pinata <error>for help.");
                break;
        }
    }

    private void sendHelp(CommandSender sender) {
        CC.send(sender, "<#00d2ff><bold>BMC STORE & WALLET</bold>");
        CC.send(sender, "<highlight>/bmc balance <neutral>- View your BMC Coin balance");
        CC.send(sender, "<highlight>/bmc pay <player> <amount> <neutral>- Send coins to another player");
        if (sender.hasPermission("bharatcore.admin.coins")) {
            CC.send(sender, "<highlight>/bmc give <player> <amount> <neutral>- Add coins to player");
            CC.send(sender, "<highlight>/bmc take <player> <amount> <neutral>- Remove coins from player");
            CC.send(sender, "<highlight>/bmc set <player> <amount> <neutral>- Set player's coins");
            CC.send(sender, "<highlight>/bmc check <player> <neutral>- Check player's coins");
        }
        if (sender.hasPermission("bharatcore.admin.pinata") || sender.hasPermission("bmc.admin.pinata")) {
            CC.send(sender, "<highlight>/bmc pinata <neutral>- Manage Party Piñata boss");
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            List<String> list = new ArrayList<>(Arrays.asList("balance", "bal", "pay"));
            if (sender.hasPermission("bharatcore.admin.coins")) {
                list.addAll(Arrays.asList("give", "take", "set", "check"));
            }
            if (sender.hasPermission("bharatcore.admin.pinata") || sender.hasPermission("bmc.admin.pinata")) {
                list.add("pinata");
            }
            List<String> res = new ArrayList<>();
            for (String s : list) {
                if (s.startsWith(args[0].toLowerCase())) res.add(s);
            }
            return res;
        } else if (args.length == 2 && args[0].equalsIgnoreCase("pinata") && (sender.hasPermission("bharatcore.admin.pinata") || sender.hasPermission("bmc.admin.pinata"))) {
            List<String> pinataSubs = Arrays.asList("spawn", "despawn", "pos1", "pos2", "wand", "radius", "toggle", "reload");
            List<String> res = new ArrayList<>();
            for (String s : pinataSubs) {
                if (s.startsWith(args[1].toLowerCase())) res.add(s);
            }
            return res;
        }
        return Collections.emptyList();
    }
}
