package com.sryel.bharatcore.bounty.command;

import com.sryel.bharatcore.bounty.BmcBountyPlugin;
import com.sryel.bharatcore.bounty.gui.GuiManager;
import com.sryel.bharatcore.bounty.model.Bounty;
import com.sryel.bharatcore.bounty.model.HunterStats;
import com.sryel.bharatcore.bounty.service.BountyService;
import com.sryel.bharatcore.bounty.util.Cooldowns;
import com.sryel.bharatcore.bounty.util.Scheduler;
import com.sryel.bharatcore.bounty.util.Text;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public class BountyCommand implements CommandExecutor, TabCompleter {
    private final BmcBountyPlugin plugin;
    private final BountyService bountyService;
    private final GuiManager guiManager;
    private final Cooldowns cooldowns = new Cooldowns();

    public BountyCommand(BmcBountyPlugin plugin, BountyService bountyService, GuiManager guiManager) {
        this.plugin = plugin;
        this.bountyService = bountyService;
        this.guiManager = guiManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("gui")) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(plugin.configs().message("player-only"));
                return true;
            }
            if (!use(player)) return true;
            guiManager.openMain(player);
            return true;
        }

        String sub = args[0].toLowerCase(Locale.ROOT);
        switch (sub) {
            case "add"     -> add(sender, args);
            case "self"    -> self(sender, args);
            case "remove"  -> remove(sender, args);
            case "top"     -> top(sender);
            case "stats"   -> stats(sender, args);
            case "help"    -> help(sender);
            case "reload"  -> reload(sender);
            case "track"   -> track(sender, args);
            case "search"  -> search(sender, args);
            case "admin"   -> admin(sender);
            case "inspect" -> inspect(sender, args);
            case "wipe"    -> wipe(sender, args);
            default        -> sender.sendMessage(plugin.configs().message("unknown-command"));
        }
        return true;
    }

    private void self(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) { sender.sendMessage(plugin.configs().message("player-only")); return; }
        if (!use(player) || !cooldown(player)) return;
        if (!player.hasPermission("bmcbounty.self")) { player.sendMessage(plugin.configs().message("no-permission")); return; }
        if (args.length < 2) { player.sendMessage(Text.color("&cUsage: /bounty self <amount>")); return; }
        double amount = parseAmount(args[1]);
        if (amount <= 0) { player.sendMessage(plugin.configs().message("invalid-number")); return; }
        cooldowns.mark(player.getUniqueId(), "command");
        bountyService.addSelfBounty(player, amount);
    }

    private void add(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) { sender.sendMessage(plugin.configs().message("player-only")); return; }
        if (!use(player) || !cooldown(player)) return;
        if (args.length < 3) { player.sendMessage(Text.color("&cUsage: /bounty add <player> <amount>")); return; }
        OfflinePlayer target = Bukkit.getOfflinePlayer(args[1]);
        if (!target.hasPlayedBefore() && !target.isOnline()) { player.sendMessage(plugin.configs().message("invalid-player")); return; }
        double amount = parseAmount(args[2]);
        if (amount <= 0) { player.sendMessage(plugin.configs().message("invalid-number")); return; }
        cooldowns.mark(player.getUniqueId(), "command");
        bountyService.addBounty(player, target, amount);
    }

    private void remove(CommandSender sender, String[] args) {
        if (!sender.hasPermission("bmcbounty.remove")) { sender.sendMessage(plugin.configs().message("no-permission")); return; }
        if (args.length < 2) { sender.sendMessage(Text.color("&cUsage: /bounty remove <player>")); return; }
        OfflinePlayer target = Bukkit.getOfflinePlayer(args[1]);
        bountyService.removeBounty(target).thenAccept(success -> {
            Runnable run = () -> {
                if (success) sender.sendMessage(plugin.configs().message("bounty-removed", Map.of("%target%", BountyService.safeName(target))));
            };
            if (sender instanceof Player p) Scheduler.runTaskForEntity(plugin, p, run);
            else Scheduler.runTask(plugin, run);
        });
    }

    private void top(CommandSender sender) {
        bountyService.topBounties(10).thenCombine(bountyService.topHunters("earned", 10), (bounties, hunters) -> {
            Runnable run = () -> {
                sender.sendMessage(Text.color("&6&lTop Bounties"));
                for (int i = 0; i < bounties.size(); i++) {
                    Bounty b = bounties.get(i);
                    sender.sendMessage(Text.color("&e#" + (i+1) + " &c" + b.getTargetName() + " &7- &6" + plugin.economy().format(b.getAmount())));
                }
                sender.sendMessage(Text.color("&6&lTop Hunters"));
                for (int i = 0; i < hunters.size(); i++) {
                    HunterStats h = hunters.get(i);
                    sender.sendMessage(Text.color("&e#" + (i+1) + " &a" + h.getPlayerName() + " &7- &6" + plugin.economy().format(h.getEarned())));
                }
            };
            if (sender instanceof Player p) Scheduler.runTaskForEntity(plugin, p, run);
            else Scheduler.runTask(plugin, run);
            return null;
        });
    }

    private void stats(CommandSender sender, String[] args) {
        OfflinePlayer target;
        if (args.length >= 2 && sender.hasPermission("bmcbounty.admin")) target = Bukkit.getOfflinePlayer(args[1]);
        else if (sender instanceof Player player) target = player;
        else { sender.sendMessage(Text.color("&cUsage: /bounty stats <player>")); return; }
        bountyService.stats(target).thenAccept(s -> {
            Runnable run = () -> {
                sender.sendMessage(Text.color("&6&lBounty Stats: &e" + BountyService.safeName(target)));
                sender.sendMessage(Text.color("&7Kills: &c" + s.getKills()));
                sender.sendMessage(Text.color("&7Streak: &a" + s.getStreak()));
                sender.sendMessage(Text.color("&7Best Streak: &b" + s.getBestStreak()));
                sender.sendMessage(Text.color("&7Earned: &6" + plugin.economy().format(s.getEarned())));
                sender.sendMessage(Text.color("&7Biggest Claim: &e" + plugin.economy().format(s.getBiggestClaim())));
            };
            if (sender instanceof Player p) Scheduler.runTaskForEntity(plugin, p, run);
            else Scheduler.runTask(plugin, run);
        });
    }

    private void help(CommandSender sender) { plugin.configs().help().forEach(sender::sendMessage); }

    private void reload(CommandSender sender) {
        if (!sender.hasPermission("bmcbounty.reload")) { sender.sendMessage(plugin.configs().message("no-permission")); return; }
        plugin.reloadAll();
        sender.sendMessage(plugin.configs().message("reloaded"));
    }

    private void track(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) { sender.sendMessage(plugin.configs().message("player-only")); return; }
        if (!use(player)) return;
        if (!plugin.configs().settings().trackingEnabled()) { player.sendMessage(plugin.configs().message("track-disabled")); return; }
        if (args.length < 2) { player.sendMessage(Text.color("&cUsage: /bounty track <player>")); return; }
        Player target = Bukkit.getPlayerExact(args[1]);
        if (target == null) { player.sendMessage(plugin.configs().message("target-offline")); return; }
        bountyService.bounty(target.getUniqueId()).thenAccept(optional -> Scheduler.runTaskForEntity(plugin, player, () -> {
            if (optional.isEmpty()) { player.sendMessage(plugin.configs().message("no-bounty")); return; }
            int wanted = bountyService.wantedLevel(optional.get().getAmount());
            if (wanted < plugin.configs().settings().compassUnlockWantedLevel()) {
                player.sendMessage(Text.color("&cCompass tracking unlocks at Wanted " + plugin.configs().settings().compassUnlockWantedLevel() + "."));
                return;
            }
            plugin.trackingService().track(player, target.getUniqueId());
            player.sendMessage(plugin.configs().message("tracked", Map.of("%target%", target.getName())));
        }));
    }

    private void search(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) { sender.sendMessage(plugin.configs().message("player-only")); return; }
        if (!use(player)) return;
        if (args.length < 2) { player.sendMessage(Text.color("&cUsage: /bounty search <player>")); return; }
        OfflinePlayer target = Bukkit.getOfflinePlayer(args[1]);
        if (!target.hasPlayedBefore() && !target.isOnline()) { player.sendMessage(plugin.configs().message("invalid-player")); return; }
        guiManager.openSearch(player, target);
    }

    private void admin(CommandSender sender) {
        if (!(sender instanceof Player player)) { sender.sendMessage(plugin.configs().message("player-only")); return; }
        if (!player.hasPermission("bmcbounty.admin")) { player.sendMessage(plugin.configs().message("no-permission")); return; }
        guiManager.openAdmin(player);
    }

    private void inspect(CommandSender sender, String[] args) {
        if (!sender.hasPermission("bmcbounty.admin")) { sender.sendMessage(plugin.configs().message("no-permission")); return; }
        if (args.length < 2) { sender.sendMessage(Text.color("&cUsage: /bounty inspect <player>")); return; }
        OfflinePlayer target = Bukkit.getOfflinePlayer(args[1]);
        bountyService.bounty(target.getUniqueId()).thenCombine(bountyService.stats(target), (bounty, s) -> {
            Runnable run = () -> {
                sender.sendMessage(Text.color("&4&lInspection: &e" + BountyService.safeName(target)));
                sender.sendMessage(Text.color("&7UUID: &f" + target.getUniqueId()));
                sender.sendMessage(Text.color("&7Active Bounty: &6" + plugin.economy().format(bounty.map(Bounty::getAmount).orElse(0.0))));
                sender.sendMessage(Text.color("&7Kills: &c" + s.getKills()));
                sender.sendMessage(Text.color("&7Earned: &6" + plugin.economy().format(s.getEarned())));
            };
            if (sender instanceof Player p) Scheduler.runTaskForEntity(plugin, p, run);
            else Scheduler.runTask(plugin, run);
            return null;
        });
    }

    private void wipe(CommandSender sender, String[] args) {
        if (!sender.hasPermission("bmcbounty.admin")) { sender.sendMessage(plugin.configs().message("no-permission")); return; }
        if (args.length < 2) { sender.sendMessage(Text.color("&cUsage: /bounty wipe <player>")); return; }
        OfflinePlayer target = Bukkit.getOfflinePlayer(args[1]);
        plugin.databaseExecutor().execute(() -> {
            try {
                plugin.database().resetPlayer(target.getUniqueId());
                Runnable run = () -> sender.sendMessage(Text.color("&aWiped bounty data for &e" + BountyService.safeName(target) + "&a."));
                if (sender instanceof Player p) Scheduler.runTaskForEntity(plugin, p, run);
                else Scheduler.runTask(plugin, run);
            } catch (Exception e) {
                plugin.getLogger().warning("Could not wipe " + target.getUniqueId() + ": " + e.getMessage());
            }
        });
    }

    private boolean use(Player player) {
        if (!player.hasPermission("bmcbounty.use")) { player.sendMessage(plugin.configs().message("no-permission")); return false; }
        return true;
    }

    private boolean cooldown(Player player) {
        if (player.hasPermission("bmcbounty.bypasscooldown")) return true;
        long millis = plugin.configs().settings().commandCooldownMillis();
        if (cooldowns.isCooling(player.getUniqueId(), "command", millis)) {
            long seconds = Math.max(1, cooldowns.remaining(player.getUniqueId(), "command", millis) / 1000L);
            player.sendMessage(Text.color("&cPlease wait &e" + seconds + "s &cbefore using that again."));
            return false;
        }
        return true;
    }

    private double parseAmount(String input) {
        // Support K/M/B shorthand
        try {
            String clean = input.replace(",", "").toUpperCase();
            if (clean.endsWith("K") && clean.length() > 1) return Double.parseDouble(clean.substring(0, clean.length() - 1)) * 1_000;
            if (clean.endsWith("M") && clean.length() > 1) return Double.parseDouble(clean.substring(0, clean.length() - 1)) * 1_000_000;
            if (clean.endsWith("B") && clean.length() > 1) return Double.parseDouble(clean.substring(0, clean.length() - 1)) * 1_000_000_000;
            return Double.parseDouble(clean);
        } catch (NumberFormatException e) {
            return -1.0;
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> values = new ArrayList<>();
        if (args.length == 1) {
            values.addAll(List.of("add", "self", "remove", "top", "gui", "stats", "help", "reload", "track", "search", "admin", "inspect", "wipe"));
        } else if (args.length == 2 && List.of("add", "remove", "track", "search", "inspect", "wipe", "stats").contains(args[0].toLowerCase(Locale.ROOT))) {
            Bukkit.getOnlinePlayers().forEach(p -> values.add(p.getName()));
        }
        String current = args.length == 0 ? "" : args[args.length - 1].toLowerCase(Locale.ROOT);
        return values.stream().filter(v -> v.toLowerCase(Locale.ROOT).startsWith(current)).toList();
    }
}
