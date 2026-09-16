package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.bukkit.annotation.CommandPermission;

public class EconomyCommands {

    private final BharatCore plugin;

    public EconomyCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"balance", "bal", "money"})
    @Description("Check your balance or another player's balance")
    public void balance(CommandSender sender, @Optional @Suggest("@players") OfflinePlayer target) {
        if (!plugin.isModuleEnabled("economy")) {
            CC.send(sender, "<error>The economy module is disabled.");
            return;
        }

        OfflinePlayer player = (target == null && sender instanceof Player) ? (Player) sender : target;

        if (player == null) {
            CC.send(sender, "<error>Usage: /balance <player>");
            return;
        }

        plugin.getEconomyManager().getBalanceAsync(player.getUniqueId()).thenAccept(balance -> {
            String formatted = plugin.getEconomyManager().format(balance);

            if (player.equals(sender)) {
                String msg = plugin.getConfig().getString("economy-settings.messages.balance-self", "<#ffe474>Your Balance: <white>{balance}")
                        .replace("{balance}", formatted);
                CC.send(sender, msg);
                if (sender instanceof Player p) {
                    p.sendActionBar(CC.parseMixed(msg));
                }
            } else {
                String msg = plugin.getConfig().getString("economy-settings.messages.balance-others", "<#ffe474>{player}'s Balance: <white>{balance}")
                        .replace("{player}", player.getName())
                        .replace("{balance}", formatted);
                CC.send(sender, msg);
                if (sender instanceof Player p) {
                    p.sendActionBar(CC.parseMixed(msg));
                }
            }
        });
    }

    @Command({"balancetop", "baltop", "moneytop"})
    @Description("View the top wealthiest players")
    public void baltop(CommandSender sender, @Default("1") int page) {
        if (!plugin.isModuleEnabled("economy")) {
            CC.send(sender, "<error>The economy module is disabled.");
            return;
        }

        int limit = 10;
        int offset = (page - 1) * limit;

        CC.send(sender, "<#ffe474>Fetching top balances...");
        plugin.getEconomyManager().getTopBalances(100).thenAccept(top -> {
            if (top.isEmpty()) {
                CC.send(sender, "<error>No data found.");
                return;
            }

            int totalPages = (int) Math.ceil(top.size() / (double) limit);
            if (page > totalPages) {
                CC.send(sender, "<error>Page " + page + " does not exist. Total pages: " + totalPages);
                return;
            }

            CC.send(sender, "");
            CC.send(sender, "<#ffe474><bold>Top Wealthy Players (Page " + page + "/" + totalPages + ")</bold>");
            
            for (int i = offset; i < Math.min(offset + limit, top.size()); i++) {
                var entry = top.get(i);
                String name = Bukkit.getOfflinePlayer(entry.uuid()).getName();
                if (name == null) name = "Unknown";
                
                String rankColor = switch (i) {
                    case 0 -> "<#FFD700>"; // Gold
                    case 1 -> "<#C0C0C0>"; // Silver
                    case 2 -> "<#CD7F32>"; // Bronze
                    default -> "<gray>";
                };

                CC.send(sender, rankColor + (i + 1) + ". <white>" + name + " <gray>» <#ffe474>" + plugin.getEconomyManager().format(entry.balance()));
            }
            CC.send(sender, "");
        });
    }

    @Command("pay")
    @Description("Pay money to another player")
    public void pay(Player sender, @Suggest("@players") String targetName, @revxrsal.commands.annotation.Optional String amountStr) {
        if (!plugin.isModuleEnabled("economy")) {
            CC.send(sender, "<error>The economy module is disabled.");
            return;
        }

        if (sender.getName().equalsIgnoreCase(targetName)) {
            CC.send(sender, "<error>You cannot pay yourself!");
            return;
        }

        if (amountStr == null || amountStr.isEmpty()) {
            com.sryel.bharatcore.utils.DialogManager.showTextInput(sender, "PAY: " + targetName, "Amount to pay:", "", (input) -> {
                sender.performCommand("pay " + targetName + " " + input);
            }, null);
            return;
        }

        double amount = plugin.getEconomyManager().parse(amountStr);
        if (amount <= 0) {
            CC.send(sender, "<error>Invalid amount! (Use numbers or suffixes like 1k, 1M)");
            sender.playSound(sender.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
            return;
        }

        if (!plugin.getEconomyManager().has(sender.getUniqueId(), amount)) {
            CC.send(sender, "<error>Insufficient funds!");
            sender.playSound(sender.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
            return;
        }

        // Check if player is online locally
        Player target = Bukkit.getPlayerExact(targetName);
        if (target != null) {
            var targetProfile = plugin.getProfileManager().getProfile(target.getUniqueId());
            if (targetProfile != null && !targetProfile.isPaymentsEnabled()) {
                CC.send(sender, "<error>That player has their payments disabled.");
                sender.sendActionBar(CC.parseMixed("<error>That player has their payments disabled."));
                sender.playSound(sender.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                return;
            }

            plugin.getEconomyManager().withdraw(sender.getUniqueId(), amount, "PAY", target.getUniqueId());
            plugin.getEconomyManager().deposit(target.getUniqueId(), amount, "PAY", sender.getUniqueId());

            String formatted = plugin.getEconomyManager().format(amount);
            CC.send(sender, "<success>You paid <white>" + formatted + " <success>to <white>" + target.getName() + "<success>.");
            CC.send(target, "<success>You received <white>" + formatted + " <success>from <white>" + sender.getName() + "<success>.");
            
            target.playSound(target.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
        } else {
            // Check Database for cross-server
            plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
                java.util.UUID targetUuid = plugin.getDatabaseManager().getUUIDFromName(targetName);
                if (targetUuid == null) {
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        CC.send(sender, "<error>Player not found.");
                        sender.playSound(sender.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                    });
                    return;
                }

                // Check payments_enabled flag in DB
                java.util.concurrent.atomic.AtomicBoolean paymentsEnabled = new java.util.concurrent.atomic.AtomicBoolean(true);
                plugin.getDatabaseManager().runQuery("SELECT payments_enabled FROM bharat_stats WHERE uuid = ?", rs -> {
                    try {
                        if (rs.next()) {
                            paymentsEnabled.set(rs.getBoolean("payments_enabled"));
                        }
                    } catch (java.sql.SQLException ignored) {}
                }, targetUuid.toString());

                if (!paymentsEnabled.get()) {
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        CC.send(sender, "<error>That player has their payments disabled.");
                        sender.sendActionBar(CC.parseMixed("<error>That player has their payments disabled."));
                        sender.playSound(sender.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                    });
                    return;
                }

                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    // Double check funds again since it's now back on main thread
                    if (!plugin.getEconomyManager().has(sender.getUniqueId(), amount)) {
                        CC.send(sender, "<error>Insufficient funds!");
                        return;
                    }
                    plugin.getEconomyManager().withdraw(sender.getUniqueId(), amount, "PAY", targetUuid);
                    plugin.getEconomyManager().deposit(targetUuid, amount, "PAY", sender.getUniqueId());

                    String formatted = plugin.getEconomyManager().format(amount);
                    CC.send(sender, "<success>You paid <white>" + formatted + " <success>to <white>" + targetName + "<success>.");
                    
                    // Alert target across the network
                    plugin.getRedisManager().publishMessage("ECO_PAY", sender.getName() + ":" + targetUuid.toString() + ":" + amount);
                    plugin.getRedisManager().publishMessage("PROFILE_UPDATE", targetUuid.toString());
                });
            });
        }
    }

    @Command("paytoggle")
    @Description("Toggle incoming payments")
    public void payToggle(Player player) {
        var profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        boolean newState = !profile.isPaymentsEnabled();
        profile.setPaymentsEnabled(newState);
        
        if (newState) {
            CC.send(player, "<success>You have enabled receiving payments.");
        } else {
            CC.send(player, "<error>You have disabled receiving payments.");
        }
        player.playSound(player.getLocation(), org.bukkit.Sound.UI_BUTTON_CLICK, 1.0f, 1.0f);
    }

    @Command("eco")
    @CommandPermission("bharatcore.admin")
    public void ecoBase(CommandSender sender) {
        CC.send(sender, "<#0C7FEC><bold>Economy Admin Help</bold>");
        CC.send(sender, " <gray>• <white>/eco give <player> <amount> <gray>- Give money");
        CC.send(sender, " <gray>• <white>/eco take <player> <amount> <gray>- Take money");
        CC.send(sender, " <gray>• <white>/eco set <player> <amount> <gray>- Set balance");
        CC.send(sender, " <gray>• <white>/eco reset <player> <gray>- Reset balance");
        CC.send(sender, " <gray>• <white>/eco giveall <amount> <gray>- Give to all online");
        CC.send(sender, " <gray>• <white>/eco info <player> <gray>- Economy details");
        CC.send(sender, " <gray>• <white>/eco history <player> [limit] <gray>- Log history");
        CC.send(sender, " <gray>• <white>/eco rollback <player> [count] [type] <gray>- Undo");
    }

    @Command("eco give")
    @Description("Give money to a player")
    @CommandPermission("bharatcore.admin")
    public void ecoGive(CommandSender sender, @Suggest("@players") OfflinePlayer target, @Suggest("actions") String amountStr) {
        if (!plugin.isModuleEnabled("economy")) {
            CC.send(sender, "<error>The economy module is disabled.");
            return;
        }
        double amount = plugin.getEconomyManager().parse(amountStr);
        if (amount < 0) {
            CC.send(sender, "<error>Invalid amount!");
            return;
        }
        plugin.getEconomyManager().deposit(target.getUniqueId(), amount);
        plugin.getAuditManager().log(sender, "ECONOMY GIVE", "Gave " + amountStr + " to " + target.getName());
        CC.send(sender, "<#0C7FEC>ECONOMY <color:#666666>• <success>Gave <white>" + plugin.getEconomyManager().format(amount) + " <success>to <white>" + target.getName());
    }

    @Command("eco take")
    @Description("Take money from a player")
    @CommandPermission("bharatcore.admin")
    public void ecoTake(CommandSender sender, @Suggest("@players") OfflinePlayer target, @Suggest("actions") String amountStr) {
        if (!plugin.isModuleEnabled("economy")) {
            CC.send(sender, "<error>The economy module is disabled.");
            return;
        }
        double amount = plugin.getEconomyManager().parse(amountStr);
        if (amount < 0) {
            CC.send(sender, "<error>Invalid amount!");
            return;
        }
        plugin.getEconomyManager().withdraw(target.getUniqueId(), amount);
        plugin.getAuditManager().log(sender, "ECONOMY TAKE", "Took " + amountStr + " from " + target.getName());
        CC.send(sender, "<#0C7FEC>ECONOMY <color:#666666>• <error>Took <white>" + plugin.getEconomyManager().format(amount) + " <error>from <white>" + target.getName());
    }

    @Command("eco set")
    @Description("Set a player's balance")
    @CommandPermission("bharatcore.admin")
    public void ecoSet(CommandSender sender, @Suggest("@players") OfflinePlayer target, @Suggest("actions") String amountStr) {
        if (!plugin.isModuleEnabled("economy")) {
            CC.send(sender, "<error>The economy module is disabled.");
            return;
        }
        double amount = plugin.getEconomyManager().parse(amountStr);
        if (amount < 0) {
            CC.send(sender, "<error>Invalid amount!");
            return;
        }
        double prev = plugin.getEconomyManager().getBalance(target.getUniqueId());
        var profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile != null) profile.setBalance(amount);
        else updateBalanceDirectly(target.getUniqueId(), amount);
        
        plugin.getEconomyManager().logTransaction(null, target.getUniqueId(), amount, "SET", "prev_bal:" + prev);
        plugin.getAuditManager().log(sender, "ECONOMY SET", "Set " + target.getName() + " balance to " + amountStr);
        CC.send(sender, "<#0C7FEC>ECONOMY <color:#666666>• <success>Set <white>" + target.getName() + "'s <success>balance to <white>" + plugin.getEconomyManager().format(amount));
    }

    @Command("eco reset")
    @Description("Reset a player's balance")
    @CommandPermission("bharatcore.admin")
    public void ecoReset(CommandSender sender, @Suggest("@players") OfflinePlayer target) {
        if (!plugin.isModuleEnabled("economy")) {
            CC.send(sender, "<error>The economy module is disabled.");
            return;
        }
        double prev = plugin.getEconomyManager().getBalance(target.getUniqueId());
        double startingBalance = plugin.getConfig().getDouble("economy-settings.starting-balance", 0.0);
        var profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        if (profile != null) profile.setBalance(startingBalance);
        else updateBalanceDirectly(target.getUniqueId(), startingBalance);
        
        plugin.getEconomyManager().logTransaction(null, target.getUniqueId(), startingBalance, "RESET", "prev_bal:" + prev);
        plugin.getAuditManager().log(sender, "ECONOMY RESET", "Reset " + target.getName() + " balance");
        CC.send(sender, "<#0C7FEC>ECONOMY <color:#666666>• <success>Reset <white>" + target.getName() + "'s <success>balance to <white>" + plugin.getEconomyManager().format(startingBalance));
    }

    @Command("eco giveall")
    @Description("Give money to all online players")
    @CommandPermission("bharatcore.admin")
    public void ecoGiveAll(CommandSender sender, String amountStr) {
        double amount = plugin.getEconomyManager().parse(amountStr);
        if (amount <= 0) {
            CC.send(sender, "<error>Invalid amount!");
            return;
        }

        int count = 0;
        for (Player online : Bukkit.getOnlinePlayers()) {
            plugin.getEconomyManager().deposit(online.getUniqueId(), amount, "GIVEALL", (sender instanceof Player p) ? p.getUniqueId() : null);
            count++;
        }

        CC.send(sender, "<#0C7FEC>ECONOMY <color:#666666>• <success>Gave <white>" + plugin.getEconomyManager().format(amount) + " <success>to <white>" + count + " <success>players.");
        Bukkit.broadcast(CC.parseMixed("<#0C7FEC>ECONOMY <color:#666666>• <success>Everyone received <white>" + plugin.getEconomyManager().format(amount) + " <success>from <white>" + sender.getName() + "<success>!"));
    }

    @Command("eco info")
    @Description("View detailed economy info for a player")
    @CommandPermission("bharatcore.admin")
    public void ecoInfo(CommandSender sender, @Suggest("@players") OfflinePlayer target) {
        double balance = plugin.getEconomyManager().getBalance(target.getUniqueId());
        var profile = plugin.getProfileManager().getProfile(target.getUniqueId());
        
        CC.send(sender, "<#0C7FEC><bold>Economy Info: " + target.getName() + "</bold>");
        CC.send(sender, " <gray>• <white>Balance: <#ffe474>" + plugin.getEconomyManager().format(balance));
        CC.send(sender, " <gray>• <white>Status: " + (target.isOnline() ? "<success>Online" : "<error>Offline"));
        if (profile != null) {
            CC.send(sender, " <gray>• <white>Payments Enabled: " + (profile.isPaymentsEnabled() ? "<success>Yes" : "<error>No"));
        }
        CC.send(sender, " <gray>• <white>UUID: <gray>" + target.getUniqueId());
    }

    @Command("eco history")
    @Description("View transaction history of a player")
    @CommandPermission("bharatcore.admin")
    public void history(CommandSender sender, @Suggest("@players") OfflinePlayer target, @Default("10") int limit) {
        if (!plugin.isModuleEnabled("economy")) {
            CC.send(sender, "<error>The economy module is disabled.");
            return;
        }

        CC.send(sender, "<#ffe474>Fetching history for " + target.getName() + "...");
        plugin.getEconomyManager().getHistory(target.getUniqueId(), limit).thenAccept(history -> {
            if (history.isEmpty()) {
                CC.send(sender, "<error>No transaction history found for this player.");
                return;
            }
            CC.send(sender, "<#ffe474><bold>Transaction History (Last " + history.size() + "):</bold>");
            for (String entry : history) {
                CC.send(sender, " " + entry);
            }
        });
    }

    @Command("eco rollback")
    @Description("Rollback the last N transactions for a player with optional filter")
    @CommandPermission("bharatcore.admin")
    public void rollback(CommandSender sender, @Suggest("@players") OfflinePlayer target, @Default("1") int count, @Optional @Default("ALL") String type) {
        if (!plugin.isModuleEnabled("economy")) {
            CC.send(sender, "<error>The economy module is disabled.");
            return;
        }

        if (count <= 0) {
            CC.send(sender, "<error>Count must be positive.");
            return;
        }

        String filterMsg = type.equalsIgnoreCase("ALL") ? "" : " of type <white>" + type.toUpperCase() + "</white>";
        CC.send(sender, "<#ffe474>Attempting to rollback last " + count + " transactions for " + target.getName() + filterMsg + "...");
        
        plugin.getEconomyManager().reverseLastTransactions(target.getUniqueId(), count, type).thenAccept(reversed -> {
            if (reversed == 0) {
                CC.send(sender, "<error>No reversible transactions found for this player matching the filter.");
            } else {
                plugin.getAuditManager().log(sender, "ECONOMY ROLLBACK", "Rolled back " + reversed + " transactions for " + target.getName());
                CC.send(sender, "<success>Successfully rolled back <white>" + reversed + " <success>transactions!");
            }
        });
    }

    private void updateBalanceDirectly(java.util.UUID uuid, double amount) {
        com.sryel.bharatcore.utils.SchedulerUtil.runAsync(() -> {
            try (var con = plugin.getDatabaseManager().getConnection();
                 var ps = con.prepareStatement("UPDATE bharat_stats SET balance = ? WHERE uuid = ?")) {
                ps.setDouble(1, amount);
                ps.setString(2, uuid.toString());
                ps.executeUpdate();
            } catch (Exception e) {
                plugin.getLogger().severe("Error setting balance for " + uuid + ": " + e.getMessage());
            }
        });
    }
}
