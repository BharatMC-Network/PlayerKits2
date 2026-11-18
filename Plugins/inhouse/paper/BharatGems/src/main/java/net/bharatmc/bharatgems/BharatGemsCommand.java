package net.bharatmc.bharatgems;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.*;

/**
 * Command handler for /bharatgems administrative commands:
 * /bharatgems give <player> <gem_type> [amount]
 * /bharatgems reload
 */
public class BharatGemsCommand implements CommandExecutor, TabCompleter {

    private final BharatGems plugin;

    public BharatGemsCommand(BharatGems plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("bharatgems.admin")) {
            sender.sendMessage(plugin.getGemManager().getMessage("no-permission"));
            return true;
        }

        if (args.length == 0) {
            sender.sendMessage(plugin.getGemManager().getMessage("usage-admin"));
            return true;
        }

        String sub = args[0].toLowerCase();
        if (sub.equals("reload")) {
            handleReload(sender);
            return true;
        } else if (sub.equals("give")) {
            handleGive(sender, args);
            return true;
        } else {
            sender.sendMessage(plugin.getGemManager().getMessage("usage-admin"));
            return true;
        }
    }

    private void handleReload(CommandSender sender) {
        plugin.getGemManager().loadConfig();
        plugin.getGemEffectManager().reload();
        sender.sendMessage(plugin.getGemManager().getMessage("reload-success"));
    }

    private void handleGive(CommandSender sender, String[] args) {
        if (args.length < 3) {
            sender.sendMessage(plugin.getGemManager().getMessage("usage-admin"));
            return;
        }

        Player target = Bukkit.getPlayerExact(args[1]);
        if (target == null || !target.isOnline()) {
            sender.sendMessage(plugin.getGemManager().getMessage("player-not-found", "%player%", args[1]));
            return;
        }

        GemType gemType = GemType.fromId(args[2]);
        if (gemType == null) {
            sender.sendMessage(plugin.getGemManager().getMessage("invalid-gem",
                    "%gem%", args[2],
                    "%valid_gems%", "speed, strength, fire_res, regeneration"
            ));
            return;
        }

        int amount = 1;
        if (args.length >= 4) {
            try {
                amount = Integer.parseInt(args[3]);
                if (amount <= 0 || amount > 64) {
                    sender.sendMessage(plugin.getGemManager().getMessage("invalid-amount"));
                    return;
                }
            } catch (NumberFormatException e) {
                sender.sendMessage(plugin.getGemManager().getMessage("invalid-amount"));
                return;
            }
        }

        ItemStack gemItem = plugin.getGemItemFactory().createGem(gemType, amount);
        GemManager.GemConfig config = plugin.getGemManager().getGemConfig(gemType);
        String gemName = config != null ? config.getDisplayName() : gemType.getGemBaseName() + " Gem";

        // Safely add to target inventory; drop leftovers at feet if inventory is full
        Map<Integer, ItemStack> leftovers = target.getInventory().addItem(gemItem);
        if (!leftovers.isEmpty()) {
            for (ItemStack leftover : leftovers.values()) {
                target.getWorld().dropItemNaturally(target.getLocation(), leftover);
            }
            target.sendMessage(plugin.getGemManager().getMessage("inventory-full",
                    "%amount%", String.valueOf(amount),
                    "%gem_name%", gemName
            ));
        }

        // Send feedback
        sender.sendMessage(plugin.getGemManager().getMessage("give-success",
                "%amount%", String.valueOf(amount),
                "%gem_name%", gemName,
                "%player%", target.getName()
        ));

        target.sendMessage(plugin.getGemManager().getMessage("give-received",
                "%amount%", String.valueOf(amount),
                "%gem_name%", gemName
        ));

        // Instantly re-check target's off-hand in case they received it directly
        plugin.getGemEffectManager().updatePlayer(target);
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (!sender.hasPermission("bharatgems.admin")) {
            return Collections.emptyList();
        }

        if (args.length == 1) {
            return filterPrefix(Arrays.asList("give", "reload"), args[0]);
        }

        if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
            List<String> names = new ArrayList<>();
            for (Player player : Bukkit.getOnlinePlayers()) {
                names.add(player.getName());
            }
            return filterPrefix(names, args[1]);
        }

        if (args.length == 3 && args[0].equalsIgnoreCase("give")) {
            List<String> gems = Arrays.asList("speed", "strength", "fire_res", "regeneration");
            return filterPrefix(gems, args[2]);
        }

        if (args.length == 4 && args[0].equalsIgnoreCase("give")) {
            return filterPrefix(Arrays.asList("1", "16", "32", "64"), args[3]);
        }

        return Collections.emptyList();
    }

    private List<String> filterPrefix(List<String> source, String prefix) {
        if (prefix == null || prefix.isEmpty()) {
            return source;
        }
        String lower = prefix.toLowerCase();
        List<String> result = new ArrayList<>();
        for (String s : source) {
            if (s.toLowerCase().startsWith(lower)) {
                result.add(s);
            }
        }
        return result;
    }
}
