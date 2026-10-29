package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.WeatherType;
import org.bukkit.block.Block;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import com.sryel.bharatcore.gui.PerksMenu;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Default;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class PerkCommands implements Listener {

    private final BharatCore plugin;

    /** Players currently in god mode — cleared on quit. */
    public PerkCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Internal helpers
    // ──────────────────────────────────────────────────────────────────────────

    private boolean onCooldown(Player player, String perkName) {
        if (plugin.getLandsManager() != null && plugin.getLandsManager().isLandsActive()) {
            if (!plugin.getLandsManager().canUseStorePerk(player, player.getLocation(), true)) {
                return true;
            }
        }
        return plugin.getPerkCooldownManager().isOnCooldown(player, perkName);
    }

    /** Called from JoinLeaveListener on player quit to free memory. */
    public void handleQuit(UUID uuid) {
        plugin.getGodManager().handleQuit(uuid);
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Events
    // ──────────────────────────────────────────────────────────────────────────

    /** Cancel all damage for players in god mode. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player p && plugin.getGodManager().isGod(p.getUniqueId())) {
            event.setCancelled(true);
            p.setFireTicks(0);
        }
    }

    /** Cancel hunger loss for players in god mode. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onFoodLevelChange(org.bukkit.event.entity.FoodLevelChangeEvent event) {
        if (event.getEntity() instanceof Player p && plugin.getGodManager().isGod(p.getUniqueId())) {
            event.setCancelled(true);
            p.setFoodLevel(20);
        }
    }

    /** Prevent players in god mode from catching on fire. */
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onEntityCombust(org.bukkit.event.entity.EntityCombustEvent event) {
        if (event.getEntity() instanceof Player p && plugin.getGodManager().isGod(p.getUniqueId())) {
            event.setCancelled(true);
        }
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Perk Commands
    // ──────────────────────────────────────────────────────────────────────────

    @Command("heal")
    @Description("Heal yourself or another player")
    @CommandPermission("bharatcore.perks.heal")
    public void heal(CommandSender sender, @Optional @Suggest("@players") String targetName) {
        if (!(sender instanceof Player) && targetName == null) {
            CC.send(sender, "<error>Console usage: /heal <player>|*");
            return;
        }

        if (sender instanceof Player sp && onCooldown(sp, "heal")) return;

        if (targetName != null && (targetName.equals("*") || targetName.equals("@a") || targetName.equals("**"))) {
            if (sender instanceof Player sp && !sp.hasPermission("bharatcore.perks.heal.others")) {
                CC.send(sender, "<error>You don't have permission to heal others!");
                return;
            }
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.setHealth(p.getMaxHealth());
                p.setFoodLevel(20);
                p.setFireTicks(0);
                p.getActivePotionEffects().forEach(effect -> p.removePotionEffect(effect.getType()));
                CC.send(p, "<success>You have been healed!");
            }
            CC.send(sender, "<success>You healed <white>everyone<success>!");
            return;
        }

        Player p = (targetName != null) ? Bukkit.getPlayer(targetName) : (Player) sender;
        
        if (p == null) {
            CC.send(sender, "<error>Player not found.");
            return;
        }

        if (sender instanceof Player sp && targetName != null && !sp.getName().equalsIgnoreCase(p.getName()) && !sp.hasPermission("bharatcore.perks.heal.others")) {
            CC.send(sender, "<error>You don't have permission to heal others!");
            return;
        }

        p.setHealth(p.getMaxHealth());
        p.setFoodLevel(20);
        p.setFireTicks(0);
        p.getActivePotionEffects().forEach(effect -> p.removePotionEffect(effect.getType()));

        CC.send(p, "<success>You have been healed!");
        if (targetName != null && (!sender.getName().equalsIgnoreCase(p.getName()))) {
            CC.send(sender, "<success>You healed <white>" + p.getName() + "<success>!");
        }
    }

    @Command("feed")
    @Description("Restore your hunger")
    @CommandPermission("bharatcore.perks.feed")
    public void feed(CommandSender sender, @Optional @Suggest("@players") String targetName) {
        if (!(sender instanceof Player) && targetName == null) {
            CC.send(sender, "<error>Console usage: /feed <player>|*");
            return;
        }

        if (sender instanceof Player sp && onCooldown(sp, "feed")) return;

        if (targetName != null && (targetName.equals("*") || targetName.equals("@a") || targetName.equals("**"))) {
            if (sender instanceof Player sp && !sp.hasPermission("bharatcore.perks.feed.others")) {
                CC.send(sender, "<error>You don't have permission to feed others!");
                return;
            }
            for (Player p : Bukkit.getOnlinePlayers()) {
                p.setFoodLevel(20);
                p.setSaturation(20);
                CC.send(p, "<success>Your hunger has been restored!");
            }
            CC.send(sender, "<success>You fed <white>everyone<success>!");
            return;
        }

        Player p = (targetName != null) ? Bukkit.getPlayer(targetName) : (Player) sender;
        
        if (p == null) {
            CC.send(sender, "<error>Player not found.");
            return;
        }

        if (sender instanceof Player sp && targetName != null && !sp.getName().equalsIgnoreCase(p.getName()) && !sp.hasPermission("bharatcore.perks.feed.others")) {
            CC.send(sender, "<error>You don't have permission to feed others!");
            return;
        }

        p.setFoodLevel(20);
        p.setSaturation(20);
        CC.send(p, "<success>Your hunger has been restored!");
        if (targetName != null && (!sender.getName().equalsIgnoreCase(p.getName()))) {
            CC.send(sender, "<success>You fed <white>" + p.getName() + "<success>!");
        }
    }

    @Command("ptime")
    @Description("Set your personal time")
    @CommandPermission("bharatcore.perks.ptime")
    public void ptime(Player p, @Default("reset") String time) {
        if (onCooldown(p, "ptime")) return;

        if (time.equalsIgnoreCase("reset")) {
            p.resetPlayerTime();
            CC.send(p, "<success>Your personal time has been reset to server time.");
            return;
        }

        long ticks;
        switch (time.toLowerCase()) {
            case "day"      -> ticks = 1000;
            case "noon"     -> ticks = 6000;
            case "night"    -> ticks = 13000;
            case "midnight" -> ticks = 18000;
            default -> {
                try {
                    ticks = Long.parseLong(time);
                } catch (NumberFormatException e) {
                    CC.send(p, "<error>Invalid time! Use: day, noon, night, midnight, reset, or a number.");
                    return;
                }
            }
        }
        p.setPlayerTime(ticks, false);
        CC.send(p, "<success>Your personal time has been set to <white>" + time + "<success>.");
    }

    @Command("pweather")
    @Description("Set your personal weather")
    @CommandPermission("bharatcore.perks.pweather")
    public void pweather(Player p, @Default("reset") String weather) {
        if (onCooldown(p, "pweather")) return;

        if (weather.equalsIgnoreCase("reset")) {
            p.resetPlayerWeather();
            CC.send(p, "<success>Your personal weather has been reset to server weather.");
            return;
        }

        if (weather.equalsIgnoreCase("sun") || weather.equalsIgnoreCase("clear")) {
            p.setPlayerWeather(WeatherType.CLEAR);
            CC.send(p, "<success>Your personal weather has been set to <white>SUNNY<success>.");
        } else if (weather.equalsIgnoreCase("rain") || weather.equalsIgnoreCase("storm")) {
            p.setPlayerWeather(WeatherType.DOWNFALL);
            CC.send(p, "<success>Your personal weather has been set to <white>RAINING<success>.");
        } else {
            CC.send(p, "<error>Invalid weather! Use: sun, rain, or reset.");
        }
    }

    @Command({"craft", "workbench", "wb"})
    @Description("Open a virtual crafting table")
    @CommandPermission("bharatcore.perks.craft")
    public void craft(Player p) {
        if (onCooldown(p, "craft")) return;
        p.openWorkbench(p.getLocation(), true);
        p.setMetadata("bharatcore_virtual_inv", new org.bukkit.metadata.FixedMetadataValue(plugin, p.getOpenInventory().getTopInventory()));
    }

    @Command({"enderchest", "ec"})
    @Description("Open your virtual ender chest")
    @CommandPermission("bharatcore.perks.ec")
    public void enderchest(Player p) {
        if (onCooldown(p, "ec")) return;
        p.openInventory(p.getEnderChest());
    }

    @Command("anvil")
    @Description("Open a virtual anvil")
    @CommandPermission("bharatcore.perks.anvil")
    public void anvil(Player p) {
        if (onCooldown(p, "anvil")) return;
        p.openAnvil(p.getLocation(), true);
        p.setMetadata("bharatcore_virtual_inv", new org.bukkit.metadata.FixedMetadataValue(plugin, p.getOpenInventory().getTopInventory()));
    }

    @Command("grindstone")
    @Description("Open a virtual grindstone")
    @CommandPermission("bharatcore.perks.grindstone")
    public void grindstone(Player p) {
        if (onCooldown(p, "grindstone")) return;
        p.openGrindstone(p.getLocation(), true);
        p.setMetadata("bharatcore_virtual_inv", new org.bukkit.metadata.FixedMetadataValue(plugin, p.getOpenInventory().getTopInventory()));
    }

    @Command("stonecutter")
    @Description("Open a virtual stonecutter")
    @CommandPermission("bharatcore.perks.stonecutter")
    public void stonecutter(Player p) {
        if (onCooldown(p, "stonecutter")) return;
        p.openStonecutter(p.getLocation(), true);
        p.setMetadata("bharatcore_virtual_inv", new org.bukkit.metadata.FixedMetadataValue(plugin, p.getOpenInventory().getTopInventory()));
    }

    @Command("loom")
    @Description("Open a virtual loom")
    @CommandPermission("bharatcore.perks.loom")
    public void loom(Player p) {
        if (onCooldown(p, "loom")) return;
        p.openLoom(p.getLocation(), true);
        p.setMetadata("bharatcore_virtual_inv", new org.bukkit.metadata.FixedMetadataValue(plugin, p.getOpenInventory().getTopInventory()));
    }

    @Command("cartography")
    @Description("Open a virtual cartography table")
    @CommandPermission("bharatcore.perks.cartography")
    public void cartography(Player p) {
        if (onCooldown(p, "cartography")) return;
        p.openCartographyTable(p.getLocation(), true);
        p.setMetadata("bharatcore_virtual_inv", new org.bukkit.metadata.FixedMetadataValue(plugin, p.getOpenInventory().getTopInventory()));
    }

    @Command("smithing")
    @Description("Open a virtual smithing table")
    @CommandPermission("bharatcore.perks.smithing")
    public void smithing(Player p) {
        if (onCooldown(p, "smithing")) return;
        p.openSmithingTable(p.getLocation(), true);
        p.setMetadata("bharatcore_virtual_inv", new org.bukkit.metadata.FixedMetadataValue(plugin, p.getOpenInventory().getTopInventory()));
    }

    @Command("enchant")
    @Description("Open a virtual enchanting table")
    @CommandPermission("bharatcore.perks.enchant")
    public void enchant(Player p) {
        if (onCooldown(p, "enchant")) return;
        p.openEnchanting(p.getLocation(), true);
        p.setMetadata("bharatcore_virtual_inv", new org.bukkit.metadata.FixedMetadataValue(plugin, p.getOpenInventory().getTopInventory()));
    }

    @Command("enchantadmin")
    @Description("Directly apply an enchantment to the item in your hand")
    @CommandPermission("bharatcore.enchant.admin")
    public void enchantAdmin(Player sender, 
                             @revxrsal.commands.annotation.Suggest("@enchantments") org.bukkit.enchantments.Enchantment enchantment, 
                             @Default("1") int level) {
        ItemStack item = sender.getInventory().getItemInMainHand();
        
        if (item.getType() == Material.AIR) {
            CC.send(sender, "<error>You must be holding an item to enchant it!");
            return;
        }

        if (level < 0 || level > 255) {
            CC.send(sender, "<error>Enchantment level must be between 0 and 255!");
            return;
        }

        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        String enchantName = enchantment.getKey().getKey();
        if (level == 0) {
            meta.removeEnchant(enchantment);
            item.setItemMeta(meta);
            CC.send(sender, "<success>Removed <white>" + enchantName + "<success> from your item.");
        } else {
            // This will ALWAYS replace the old level with the new one
            meta.addEnchant(enchantment, level, true);
            item.setItemMeta(meta);
            CC.send(sender, "<success>Applied <white>" + enchantName + " " + level + "<success> to your item (replaced old level).");
        }
    }

    @Command("hat")
    @Description("Wear the item in your hand as a hat")
    @CommandPermission("bharatcore.perks.hat")
    public void hat(Player p) {
        if (onCooldown(p, "hat")) return;

        ItemStack inHand = p.getInventory().getItemInMainHand();
        if (inHand.getType() == Material.AIR) {
            CC.send(p, "<error>You must be holding an item to use it as a hat!");
            return;
        }

        ItemStack currentHat = p.getInventory().getHelmet();
        p.getInventory().setHelmet(inHand);
        p.getInventory().setItemInMainHand(currentHat);
        CC.send(p, "<success>Enjoy your new hat!");
    }

    @Command("condense")
    @Description("Turn ingots into blocks automatically")
    @CommandPermission("bharatcore.perks.condense")
    public void condense(Player p) {
        if (onCooldown(p, "condense")) return;

        Map<Material, Material> map = new HashMap<>();
        map.put(Material.IRON_INGOT,      Material.IRON_BLOCK);
        map.put(Material.GOLD_INGOT,      Material.GOLD_BLOCK);
        map.put(Material.DIAMOND,         Material.DIAMOND_BLOCK);
        map.put(Material.EMERALD,         Material.EMERALD_BLOCK);
        map.put(Material.LAPIS_LAZULI,    Material.LAPIS_BLOCK);
        map.put(Material.REDSTONE,        Material.REDSTONE_BLOCK);
        map.put(Material.COAL,            Material.COAL_BLOCK);
        map.put(Material.COPPER_INGOT,    Material.COPPER_BLOCK);
        map.put(Material.NETHERITE_INGOT, Material.NETHERITE_BLOCK);

        int condensedCount = 0;
        for (Map.Entry<Material, Material> entry : map.entrySet()) {
            int amount = 0;
            for (ItemStack item : p.getInventory().getContents()) {
                if (item != null && item.getType() == entry.getKey()) {
                    amount += item.getAmount();
                }
            }
            int blocks = amount / 9;
            if (blocks > 0) {
                p.getInventory().remove(entry.getKey());
                int remaining = amount % 9;
                if (remaining > 0) p.getInventory().addItem(new ItemStack(entry.getKey(), remaining));
                Map<Integer, ItemStack> overflow = p.getInventory().addItem(new ItemStack(entry.getValue(), blocks));
                if (!overflow.isEmpty()) {
                    for (ItemStack item : overflow.values()) {
                        p.getWorld().dropItemNaturally(p.getLocation(), item);
                    }
                }
                condensedCount += blocks;
            }
        }

        if (condensedCount > 0) {
            CC.send(p, "<success>Condensed your ingots into <white>" + condensedCount + " <success>blocks!");
        } else {
            CC.send(p, "<error>No items to condense in your inventory.");
        }
    }

    @Command("top")
    @Description("Teleport to the highest block")
    @CommandPermission("bharatcore.perks.top")
    public void top(Player p) {
        if (onCooldown(p, "top")) return;
        Block highest = p.getWorld().getHighestBlockAt(p.getLocation());
        p.teleport(highest.getLocation().add(0.5, 1, 0.5).setDirection(p.getLocation().getDirection()));
        CC.send(p, "<success>Teleported to the top!");
    }

    @Command("near")
    @Description("See nearby players")
    @CommandPermission("bharatcore.perks.near")
    public void near(Player p) {
        if (onCooldown(p, "near")) return;

        double radius = 200;
        StringBuilder sb = new StringBuilder("<#7AFB00><bold>Nearby Players:</bold> ");
        boolean found = false;

        for (Player target : p.getWorld().getPlayers()) {
            if (target == p) continue;
            double dist = p.getLocation().distance(target.getLocation());
            if (dist <= radius) {
                if (found) sb.append("<gray>, ");
                sb.append("<white>").append(target.getName()).append(" <gray>(").append((int) dist).append("m)");
                found = true;
            }
        }

        if (!found) {
            CC.send(p, "<error>No players nearby.");
        } else {
            CC.send(p, sb.toString());
        }
    }

    @Command({"trash", "disposal"})
    @Description("Open a trash menu")
    @CommandPermission("bharatcore.perks.trash")
    public void trash(Player p) {
        if (onCooldown(p, "trash")) return;
        p.openInventory(Bukkit.createInventory(null, 36, CC.parseMixed("<error>Disposal (Items will be deleted)")));
    }

    @Command({"repair", "fix"})
    @Description("Repair the item in your hand or all items")
    @CommandPermission("bharatcore.perks.repair")
    public void repair(Player p, @Optional @Suggest({"hand", "all"}) String mode) {
        if (mode != null && mode.equalsIgnoreCase("all")) {
            if (!p.hasPermission("bharatcore.perks.repair.all")) {
                CC.send(p, "<error>You don't have permission to repair all items!");
                return;
            }
            if (onCooldown(p, "repair")) return;
            
            boolean repairedAny = false;
            // Repair main inventory
            for (ItemStack item : p.getInventory().getContents()) {
                if (item != null && item.getType() != Material.AIR) {
                    ItemMeta meta = item.getItemMeta();
                    if (meta instanceof Damageable damageable && damageable.getDamage() > 0) {
                        damageable.setDamage(0);
                        item.setItemMeta(meta);
                        repairedAny = true;
                    }
                }
            }
            // Repair armor
            for (ItemStack item : p.getInventory().getArmorContents()) {
                if (item != null && item.getType() != Material.AIR) {
                    ItemMeta meta = item.getItemMeta();
                    if (meta instanceof Damageable damageable && damageable.getDamage() > 0) {
                        damageable.setDamage(0);
                        item.setItemMeta(meta);
                        repairedAny = true;
                    }
                }
            }
            
            if (repairedAny) {
                CC.send(p, "<success>All your items have been repaired!");
                com.sryel.bharatcore.manager.SoundManager.play(p, "perks.repair");
            } else {
                CC.send(p, "<error>You don't have any items that need repairing.");
            }
            return;
        }

        if (onCooldown(p, "repair")) return;

        ItemStack item = p.getInventory().getItemInMainHand();
        if (item.getType() == Material.AIR) {
            CC.send(p, "<error>You must be holding an item to repair it!");
            return;
        }

        ItemMeta meta = item.getItemMeta();
        if (!(meta instanceof Damageable damageable)) {
            CC.send(p, "<error>This item cannot be repaired!");
            return;
        }

        if (damageable.getDamage() == 0) {
            CC.send(p, "<warning>This item is already at full durability.");
            return;
        }

        damageable.setDamage(0);
        item.setItemMeta(meta);
        CC.send(p, plugin.getConfig().getString("perk-settings.repair-success", "&bPERKS <primary>• <neutral>Your item has been <success>repaired<neutral>."));
        com.sryel.bharatcore.manager.SoundManager.play(p, "perks.repair");
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  New Perks
    // ──────────────────────────────────────────────────────────────────────────

    @Command({"ext", "extinguish"})
    @Description("Extinguish fire on yourself or another player")
    @CommandPermission("bharatcore.perks.ext")
    public void ext(CommandSender sender, @Optional @Suggest("@players") Player target) {
        if (!(sender instanceof Player) && target == null) {
            CC.send(sender, "<error>Console usage: /ext <player>");
            return;
        }
        if (sender instanceof Player sp && onCooldown(sp, "ext")) return;

        Player p = (target != null) ? target : (Player) sender;
        if (sender instanceof Player sp && target != null && !sp.hasPermission("bharatcore.perks.ext.others")) {
            CC.send(sender, "<error>You don't have permission to extinguish others!");
            return;
        }

        if (p.getFireTicks() <= 0) {
            CC.send(sender, "<warning>" + p.getName() + " is not on fire!");
            return;
        }

        p.setFireTicks(0);
        CC.send(p, "<success>You have been extinguished!");
        if (target != null) {
            CC.send(sender, "<success>You extinguished <white>" + target.getName() + "<success>!");
        }
    }

    @Command("god")
    @Description("Toggle invincibility for yourself or another player")
    @CommandPermission("bharatcore.perks.god")
    public void god(CommandSender sender, @Optional @Suggest("@players") Player target) {
        if (!(sender instanceof Player) && target == null) {
            CC.send(sender, "<error>Console usage: /god <player>");
            return;
        }
        if (sender instanceof Player sp && onCooldown(sp, "god")) return;

        Player p = (target != null) ? target : (Player) sender;
        if (sender instanceof Player sp && target != null && !sp.hasPermission("bharatcore.perks.god.others")) {
            CC.send(sender, "<error>You don't have permission to toggle god mode for others!");
            return;
        }

        boolean wasGod = plugin.getGodManager().isGod(p.getUniqueId());
        
        if (wasGod) {
            plugin.getGodManager().disableGodMode(p);
            CC.send(sender, "<gray>Disabled god mode for <white>" + p.getName() + "<gray>.");
        } else {
            plugin.getGodManager().enableGodMode(p);
            CC.send(sender, "<gray>Enabled god mode for <white>" + p.getName() + "<gray>.");
        }
    }

    @Command({"ci", "clearinventory", "clearinv"})
    @Description("Clear your own or another player's inventory")
    @CommandPermission("bharatcore.perks.ci")
    public void clearInventory(CommandSender sender, @Optional @Suggest("@players") Player target) {
        if (!(sender instanceof Player) && target == null) {
            CC.send(sender, "<error>Console usage: /ci <player>");
            return;
        }
        if (sender instanceof Player sp && onCooldown(sp, "ci")) return;

        Player p = (target != null) ? target : (Player) sender;
        if (sender instanceof Player sp && target != null && !sp.hasPermission("bharatcore.perks.ci.others")) {
            CC.send(sender, "<error>You don't have permission to clear others' inventory!");
            return;
        }

        p.getInventory().clear();
        CC.send(p, "<success>Your inventory has been cleared!");
        if (target != null) {
            CC.send(sender, "<success>Cleared <white>" + p.getName() + "'s<success> inventory!");
        }
    }

    @Command("suicide")
    @Description("End your own life")
    @CommandPermission("bharatcore.perks.suicide")
    public void suicide(Player p) {
        if (onCooldown(p, "suicide")) return;

        // Temporarily remove god mode so suicide works
        boolean wasGod = plugin.getGodManager().isGod(p.getUniqueId());
        if (wasGod) {
            plugin.getGodManager().disableGodMode(p);
        }
        p.setHealth(0);
        if (wasGod) {
            // Re-add god mode so it persists after respawn if they still have perm
            plugin.getGodManager().enableGodMode(p);
        }
    }

    @Command("skull")
    @Description("Get a player head with your skin")
    @CommandPermission("bharatcore.perks.skull")
    public void skull(Player sender, @Optional Player target) {
        if (onCooldown(sender, "skull")) return;

        Player owner = (target != null) ? target : sender;
        if (target != null && !sender.hasPermission("bharatcore.perks.skull.others")) {
            CC.send(sender, "<error>You don't have permission to get other players' skulls!");
            return;
        }

        double cost = plugin.getConfig().getDouble("perks.skull-cost", 5000.0);
        if (cost > 0 && !sender.hasPermission("bharatcore.perks.skull.bypasscost")) {
            if (!plugin.getEconomyManager().has(sender.getUniqueId(), cost)) {
                CC.send(sender, "<error>You need <white>" + plugin.getEconomyManager().format(cost) + " <error>to get a player skull!");
                return;
            }
            plugin.getEconomyManager().withdraw(sender.getUniqueId(), cost);
            CC.send(sender, "<error>-" + plugin.getEconomyManager().format(cost) + " <gray>(Player Skull Fee)");
        }

        ItemStack skull = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) skull.getItemMeta();
        meta.setOwningPlayer(owner);
        meta.displayName(CC.parseMixed("<white>" + owner.getName() + "'s Head"));
        skull.setItemMeta(meta);

        java.util.Map<Integer, ItemStack> leftover = sender.getInventory().addItem(skull);
        if (!leftover.isEmpty()) {
            CC.send(sender, "<error>Your inventory is full!");
        } else {
            CC.send(sender, "<success>Added <white>" + owner.getName() + "'s head<success> to your inventory!");
        }
    }

    @Command("perks")
    @Description("Open the perks selection menu")
    public void perks(Player sender) {
        if (!plugin.isModuleEnabled("perks")) {
            CC.send(sender, "<error>The perks module is disabled.");
            return;
        }
        new PerksMenu(sender, 1).open();
    }
}
