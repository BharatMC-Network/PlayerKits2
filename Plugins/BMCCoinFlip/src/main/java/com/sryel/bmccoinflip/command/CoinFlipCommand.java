package com.sryel.bmccoinflip.command;

import com.sryel.bmccoinflip.BMCCoinFlip;
import com.sryel.bmccoinflip.config.PluginConfig;
import com.sryel.bmccoinflip.gui.GuiManager;
import com.sryel.bmccoinflip.service.CoinFlipManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static com.sryel.bmccoinflip.config.PluginConfig.placeholder;

public final class CoinFlipCommand implements CommandExecutor, TabCompleter {
    private final BMCCoinFlip plugin;
    private final PluginConfig config;
    private final CoinFlipManager coinFlipManager;
    private final GuiManager guiManager;

    public CoinFlipCommand(BMCCoinFlip plugin, PluginConfig config, CoinFlipManager coinFlipManager, GuiManager guiManager) {
        this.plugin = plugin;
        this.config = config;
        this.coinFlipManager = coinFlipManager;
        this.guiManager = guiManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player player)) {
                sender.sendMessage(config.message("players-only"));
                return true;
            }
            if (!player.hasPermission("coinflip.use")) {
                player.sendMessage(config.message("no-permission"));
                return true;
            }
            guiManager.openMain(player, 0);
            return true;
        }

        if (args[0].equalsIgnoreCase("create")) {
            handleCreate(sender, args, null);
            return true;
        }
        
        if (args[0].equalsIgnoreCase("challenge")) {
            handleChallenge(sender, args);
            return true;
        }

        if (args[0].equalsIgnoreCase("stats")) {
            handleStats(sender, args);
            return true;
        }

        if (args[0].equalsIgnoreCase("top")) {
            handleTop(sender);
            return true;
        }

        if (args[0].equalsIgnoreCase("history")) {
            handleHistory(sender, args);
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("coinflip.admin")) {
                sender.sendMessage(config.message("no-permission"));
                return true;
            }
            plugin.reloadCoinFlip();
            sender.sendMessage(config.message("reload"));
            return true;
        }

        if (args[0].equalsIgnoreCase("cancel")) {
            handleCancel(sender, args);
            return true;
        }

        Double quickAmount = parseAmount(args[0]);
        if (quickAmount != null && quickAmount > 0) {
            String[] createArgs = new String[]{"create", args[0]};
            handleCreate(sender, createArgs, null);
            return true;
        }

        sender.sendMessage(config.message("usage"));
        return true;
    }

    private void handleCancel(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(config.message("players-only"));
            return;
        }
        if (!player.hasPermission("coinflip.use")) {
            player.sendMessage(config.message("no-permission"));
            return;
        }
        int cancelled = coinFlipManager.cancelAllFor(player);
        if (cancelled > 0) {
            player.sendMessage(config.message("coinflips-cancelled"));
            coinFlipManager.play(player, "sounds.open");
        } else {
            player.sendMessage(config.message("no-active-flips"));
            coinFlipManager.play(player, "sounds.error");
        }
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> suggestions = new ArrayList<>();
        if (args.length == 1) {
            if (sender.hasPermission("coinflip.create")) {
                suggestions.add("create");
                suggestions.add("challenge");
            }
            if (sender.hasPermission("coinflip.use")) {
                suggestions.add("cancel");
                suggestions.add("stats");
                suggestions.add("top");
                suggestions.add("history");
            }
            if (sender.hasPermission("coinflip.admin")) {
                suggestions.add("reload");
            }
        } else if (args.length == 2 && args[0].equalsIgnoreCase("create")) {
            suggestions.add("1000");
            suggestions.add("10000");
            suggestions.add("100k");
        }
        String current = args[args.length - 1].toLowerCase(Locale.ROOT);
        suggestions.removeIf(suggestion -> !suggestion.toLowerCase(Locale.ROOT).startsWith(current));
        return suggestions;
    }

    private void handleChallenge(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(config.message("players-only"));
            return;
        }
        if (!player.hasPermission("coinflip.create")) {
            player.sendMessage(config.message("no-permission"));
            return;
        }
        if (args.length < 3) {
            player.sendMessage(config.message("usage")); // Needs a specific challenge usage message ideally
            return;
        }
        Player target = Bukkit.getPlayer(args[1]);
        if (target == null || !target.isOnline()) {
            player.sendMessage(config.applyPlaceholders("&cPlayer not found.")); // Make sure to add this to config later, or hardcode
            return;
        }
        if (target.getUniqueId().equals(player.getUniqueId())) {
            player.sendMessage(config.applyPlaceholders("&cYou cannot challenge yourself."));
            return;
        }
        String[] createArgs = new String[]{"create", args[2]};
        handleCreate(sender, createArgs, target.getUniqueId());
    }

    private void handleStats(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(config.message("players-only"));
            return;
        }
        player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', "&eFetching your stats..."));
        plugin.getDatabaseRepository().getStats(player.getUniqueId()).thenAccept(stats -> {
            player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', config.applyPlaceholders(stats)));
        });
    }

    private void handleTop(CommandSender sender) {
        sender.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', "&eFetching top players..."));
        plugin.getDatabaseRepository().getTop().thenAccept(top -> {
            sender.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', "&6&lTop CoinFlip Players:"));
            for (String line : top) {
                sender.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', config.applyPlaceholders(line)));
            }
        });
    }

    private void handleHistory(CommandSender sender, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(config.message("players-only"));
            return;
        }
        player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', "&eFetching your history..."));
        plugin.getDatabaseRepository().getHistory(player.getUniqueId()).thenAccept(history -> {
            player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', "&6&lYour Recent Flips:"));
            for (String line : history) {
                player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', config.applyPlaceholders(line)));
            }
        });
    }

    private void handleCreate(CommandSender sender, String[] args, java.util.UUID targetUuid) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(config.message("players-only"));
            return;
        }
        if (!player.hasPermission("coinflip.create")) {
            player.sendMessage(config.message("no-permission"));
            return;
        }
        if (args.length < 2) {
            player.sendMessage(config.message("usage"));
            return;
        }

        Double amount = parseAmount(args[1]);
        if (amount == null || amount <= 0 || amount.isNaN() || amount.isInfinite()) {
            player.sendMessage(config.message("invalid-amount"));
            coinFlipManager.play(player, "sounds.error");
            return;
        }

        amount = Math.round(amount * 100.0) / 100.0;

        CoinFlipManager.CreateResult result = coinFlipManager.create(player, amount, targetUuid);
        switch (result) {
            case CREATED -> player.sendMessage(config.applyPlaceholders(config.message("created"), placeholder("amount", config.money(amount))));
            case TOO_LOW -> {
                double min = config.getDouble("settings.min-amount", 100);
                player.sendMessage(config.applyPlaceholders(config.message("amount-too-low"), placeholder("min", config.money(min))));
                coinFlipManager.play(player, "sounds.error");
            }
            case TOO_HIGH -> {
                double max = config.getDouble("settings.max-amount", 1_000_000_000);
                player.sendMessage(config.applyPlaceholders(config.message("amount-too-high"), placeholder("max", config.money(max))));
                coinFlipManager.play(player, "sounds.error");
            }
            case INSUFFICIENT_FUNDS -> {
                player.sendMessage(config.message("insufficient-funds"));
                coinFlipManager.play(player, "sounds.error");
            }
            case FAILED -> {
                player.sendMessage(config.message("create-failed"));
                coinFlipManager.play(player, "sounds.error");
            }
            case TOO_MANY -> {
                player.sendMessage(config.message("too-many-flips"));
                coinFlipManager.play(player, "sounds.error");
            }
        }
    }

    private Double parseAmount(String input) {
        String normalized = input.toLowerCase(Locale.ROOT).replace(",", "").trim();
        double multiplier = 1;
        if (normalized.endsWith("k")) {
            multiplier = 1_000;
            normalized = normalized.substring(0, normalized.length() - 1);
        } else if (normalized.endsWith("m")) {
            multiplier = 1_000_000;
            normalized = normalized.substring(0, normalized.length() - 1);
        } else if (normalized.endsWith("b")) {
            multiplier = 1_000_000_000;
            normalized = normalized.substring(0, normalized.length() - 1);
        }
        try {
            return Double.parseDouble(normalized) * multiplier;
        } catch (NumberFormatException exception) {
            return null;
        }
    }
}
