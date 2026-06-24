package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Named;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.bukkit.annotation.CommandPermission;

@Command({"battlekit", "bk"})
@CommandPermission("bharatpvp.battlekit.create")
public class BattleKitCommand {

    private final BharatPVP plugin;

    public BattleKitCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Subcommand("help")
    public void help(Player player) {
        player.sendMessage(" §8§l» §6§lBattleKit Admin Help");
        player.sendMessage(" §e/battlekit list §7- Show all registered kits");
        player.sendMessage(" §e/battlekit create <name> §7- Save your inventory as a new kit");
        player.sendMessage(" §e/battlekit setinv <name> §7- Update an existing kit layout");
        player.sendMessage(" §e/battlekit setslot <name> <slot> §7- Pin to GUI slot (0-53)");
        player.sendMessage(" §e/battlekit seticon <name> §7- Set hand item as menu icon");
        player.sendMessage(" §e/battlekit settype <name> <type> §7- NORMAL, SUMO, BOXING");
        player.sendMessage(" §e/battlekit settrims <name> <v> §7- Allow/Block armor trims");
        player.sendMessage(" §e/battlekit delete <name> §7- Remove kit from network");
        player.sendMessage(" §e/battlekit info <name> §7- View technical kit data");
        player.sendMessage(" §e/battlekit ranked <name> <v> §7- Toggle ranked matchmaking");
        player.sendMessage(" §e/battlekit build <name> <v> §7- Toggle block placing/breaking");
        player.sendMessage(" §e/battlekit destroyarena <name> <v> §7- Toggle full arena destruction");
    }


    @Subcommand("create")
    @Description("Initialize a new kit with a professional template")
    public void createKit(Player player, @Named("name") String name) {
        // 1. Generate the Template Items
        ItemStack sword = createUnbreakable(org.bukkit.Material.DIAMOND_SWORD);
        ItemStack pearls = new ItemStack(org.bukkit.Material.ENDER_PEARL, 16);
        ItemStack heal = new ItemStack(org.bukkit.Material.SPLASH_POTION);
        org.bukkit.inventory.meta.PotionMeta meta = (org.bukkit.inventory.meta.PotionMeta) heal.getItemMeta();
        meta.setBasePotionType(org.bukkit.potion.PotionType.STRONG_HEALING);
        heal.setItemMeta(meta);

        ItemStack[] templateItems = new ItemStack[36];
        templateItems[0] = sword;
        templateItems[1] = pearls;
        for (int i = 2; i < 36; i++) templateItems[i] = heal;

        String encodedTemplate = plugin.getKitManager().serializeItems(templateItems);
        
        // 2. Default to hidden (Slot -1) for manual customization
        final int finalSlot = -1;

        // 3. Save to DB (Only if NOT exists)
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String checkSql = "SELECT 1 FROM server_kits WHERE name = ?";
            String insertSql = "INSERT INTO server_kits (name, data, display_name, gui_slot) VALUES (?, ?, ?, ?);";
            
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection()) {
                // Check existence
                try (java.sql.PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
                    checkPs.setString(1, name.toLowerCase());
                    if (checkPs.executeQuery().next()) {
                        player.sendMessage("§cKit '" + name + "' already exists! Use /battlekit setinv to update it.");
                        return;
                    }
                }

                // Insert
                try (java.sql.PreparedStatement insertPs = conn.prepareStatement(insertSql)) {
                    insertPs.setString(1, name.toLowerCase());
                    insertPs.setString(2, encodedTemplate);
                    insertPs.setString(3, name);
                    insertPs.setInt(4, finalSlot);
                    insertPs.executeUpdate();
                }
                
                plugin.getKitManager().loadKits(); // Reload cache
                
                plugin.getServer().getRegionScheduler().run(plugin, player.getLocation(), t -> {
                    player.getInventory().clear();
                    player.getInventory().setContents(templateItems);
                    player.sendMessage("§a[BattleKit] New kit §e" + name + " §acreated with a pro template!");
                    player.sendMessage("§7Modify your items and use §f/battlekit setinv " + name + " §7to save your real layout.");
                    triggerSync(name);
                });

            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    private org.bukkit.inventory.ItemStack createUnbreakable(org.bukkit.Material mat) {
        org.bukkit.inventory.ItemStack item = new org.bukkit.inventory.ItemStack(mat);
        org.bukkit.inventory.meta.ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setUnbreakable(true);
            item.setItemMeta(meta);
        }
        return item;
    }

    @Subcommand({"edit", "load"})
    public void editKit(Player player, @Suggest("kits") @Named("name") String name) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement("SELECT data FROM server_kits WHERE name = ?")) {
                ps.setString(1, name.toLowerCase());
                java.sql.ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    String encoded = rs.getString("data");
                    ItemStack[] items = plugin.getKitManager().deserializeItems(encoded);
                    plugin.getServer().getRegionScheduler().run(plugin, player.getLocation(), t -> {
                        player.getInventory().setContents(items);
                        player.sendMessage("§e[BattleKit] Loaded '" + name + "' for editing.");
                    });
                } else {
                    player.sendMessage("§cKit not found!");
                }
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    @Subcommand("delete")
    public void deleteKit(Player player, @Suggest("kits") @Named("name") String name) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement("DELETE FROM server_kits WHERE name = ?")) {
                ps.setString(1, name.toLowerCase());
                ps.executeUpdate();
                triggerSync(name);
                player.sendMessage("§c[BattleKit] Deleted kit: §f" + name);
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    @Subcommand("seticon")
    @Description("Set the icon for a kit. If no material is provided, uses item in hand.")
    public void setIcon(Player player, @Suggest("kits") @Named("name") String name, @revxrsal.commands.annotation.Optional @Suggest("materials") @Named("material") String materialName) {
        Material mat;
        if (materialName == null || materialName.isEmpty()) {
            mat = player.getInventory().getItemInMainHand().getType();
            if (mat.isAir()) {
                player.sendMessage("§cHold an item or specify a material!");
                return;
            }
        } else {
            mat = Material.matchMaterial(materialName);
            if (mat == null) {
                player.sendMessage("§cInvalid material: " + materialName);
                return;
            }
        }
        updateMeta(name, "icon_material", mat.name());
        player.sendMessage("§a[BattleKit] Icon for " + name + " set to: §e" + mat.name());
    }

    @Subcommand("setdisplayname")
    public void setDisplayName(Player player, @Suggest("kits") @Named("name") String name, @Named("displayName") String displayName) {
        updateMeta(name, "display_name", displayName);
        player.sendMessage("§a[BattleKit] Display name for " + name + " set to: §e" + displayName);
    }

    @Subcommand("settype")
    public void setType(Player player, @Suggest("kits") @Named("name") String name, @Suggest("NORMAL SUMO BOXING") @Named("type") String type) {
        updateMeta(name, "kit_type", type.toUpperCase());
        player.sendMessage("§a[BattleKit] Kit type for " + name + " set to: §b" + type.toUpperCase());
    }

    @Subcommand("setinv")
    @Description("Save current inventory and armor as the kit layout")
    public void setInv(Player player, @Suggest("kits") @Named("name") String name) {
        // Capture live inventory + armor (Minecraft 1.21.x contents includes all)
        ItemStack[] contents = player.getInventory().getContents();
        String encoded = plugin.getKitManager().serializeItems(contents);

        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String sql = "UPDATE server_kits SET data = ? WHERE name = ?";
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, encoded);
                ps.setString(2, name.toLowerCase());
                int affected = ps.executeUpdate();
                
                if (affected > 0) {
                    plugin.getKitManager().loadKits();
                    triggerSync(name);
                    player.sendMessage("§a[BattleKit] Current inventory saved to kit: §e" + name);
                } else {
                    player.sendMessage("§cKit '" + name + "' does not exist! Use /battlekit create first.");
                }
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    @Subcommand("setslot")
    @Description("Set the GUI slot for this kit")
    public void setSlot(Player player, @Suggest("kits") @Named("name") String name, @Named("slot") int slot) {
        if (slot < 0 || slot > 53) {
            player.sendMessage("§cSlot must be between 0 and 53!");
            return;
        }

        // Check for overlap
        for (String kitId : plugin.getKitManager().getKits()) {
            if (kitId.equalsIgnoreCase(name)) continue;
            net.bharatmc.pvp.database.DatabaseManager.ServerKitData other = plugin.getKitManager().getKitData(kitId);
            if (other != null && other.guiSlot() == slot) {
                player.sendMessage("§c[!] Slot " + slot + " is already occupied by kit: §e" + kitId);
                player.sendMessage("§7Please clear that slot or pick another one.");
                return;
            }
        }

        updateMeta(name, "gui_slot", slot); // Pass as Integer
        player.sendMessage("§a[BattleKit] Slot for " + name + " set to: §e" + slot);
    }

    @Subcommand("buildmode")
    @Description("Toggle admin build mode")
    public void toggleBuild(Player player) {
        player.performCommand("build");
    }

    @Subcommand("settrims")
    @Description("Enable/Disable trims for this kit")
    public void setTrims(Player player, @Suggest("kits") @Named("name") String name, @Named("allowed") boolean allowed) {
        updateMeta(name, "trims_allowed", allowed); // Pass as Boolean
        player.sendMessage("§a[BattleKit] Trims allowed for " + name + ": §e" + allowed);
    }

    @Subcommand("autopots")
    @Description("Enable/Disable auto strength/speed/heal at start")
    public void setAutoPots(Player player, @Suggest("kits") @Named("name") String name, @Named("enabled") boolean enabled) {
        updateMeta(name, "auto_pots", enabled);
        player.sendMessage("§a[BattleKit] Auto Pots for " + name + ": §e" + (enabled ? "ENABLED" : "DISABLED"));
    }

    @Subcommand("ranked")
    @Description("Enable/Disable this kit in Ranked Matchmaking")
    public void setRanked(Player player, @Suggest("kits") @Named("name") String name, @Named("enabled") boolean enabled) {
        updateMeta(name, "ranked_enabled", enabled);
        player.sendMessage("§a[BattleKit] Ranked Queue for " + name + ": §e" + (enabled ? "ENABLED" : "DISABLED"));
    }

    @Subcommand("build")
    @Description("Toggle whether block placing/breaking and explosions are allowed for this kit (e.g. Crystal PvP, UHC)")
    public void toggleBuild(Player player, @Suggest("kits") @Named("name") String name, @Named("enabled") boolean enabled) {
        if (plugin.getKitManager().getKitData(name) == null) {
            player.sendMessage("§cKit not found!");
            return;
        }

        updateMeta(name, "build_enabled", enabled);
        player.sendMessage("§aKit " + name + " build protection has been set to: " + enabled);
        
        // Sync
        plugin.getServer().getAsyncScheduler().runDelayed(plugin, t -> {
            com.google.gson.JsonObject syncJson = new com.google.gson.JsonObject();
            syncJson.addProperty("type", "kit_sync");
            syncJson.addProperty("name", name);
            plugin.getRedisManager().publish("pvp:sync_kits", syncJson);
        }, 1, java.util.concurrent.TimeUnit.SECONDS);
    }

    @Subcommand("destroyarena")
    @Description("Toggle whether this kit allows full arena destruction (e.g. Spleef, TNT Run, Standard UHC)")
    public void toggleDestroyArena(Player player, @Suggest("kits") @Named("name") String name, @Named("enabled") boolean enabled) {
        if (plugin.getKitManager().getKitData(name) == null) {
            player.sendMessage("§cKit not found!");
            return;
        }

        updateMeta(name, "arena_destruction_enabled", enabled);
        player.sendMessage("§aKit " + name + " full arena destruction has been set to: " + enabled);
        
        // Sync
        plugin.getServer().getAsyncScheduler().runDelayed(plugin, t -> {
            com.google.gson.JsonObject syncJson = new com.google.gson.JsonObject();
            syncJson.addProperty("type", "kit_sync");
            syncJson.addProperty("name", name);
            plugin.getRedisManager().publish("pvp:sync_kits", syncJson);
        }, 1, java.util.concurrent.TimeUnit.SECONDS);
    }

    @Subcommand("list")
    @Description("List all active server kits")
    public void listKits(Player player) {
        player.sendMessage(" §8§l» §e§lAvailable Server Kits");
        java.util.List<String> kits = plugin.getKitManager().getKits();
        if (kits.isEmpty()) {
            player.sendMessage(" §7(No kits found in database)");
        } else {
            for (String kitId : kits) {
                player.sendMessage(" §7- §f" + kitId);
            }
        }
    }

    @Subcommand("info")
    @Description("Show detailed configuration for a kit")
    public void infoKit(Player player, @Suggest("kits") @Named("name") String name) {
        net.bharatmc.pvp.database.DatabaseManager.ServerKitData data = plugin.getKitManager().getKitData(name);
        if (data == null) {
            player.sendMessage("§cKit '" + name + "' not found in cache!");
            return;
        }
        player.sendMessage(" §8§l» §b§lKit Specifications: §f" + data.name());
        player.sendMessage(" §7Display Name: §e" + data.displayName());
        player.sendMessage(" §7GUI Slot: §f" + data.guiSlot());
        player.sendMessage(" §7Icon Material: §f" + data.icon());
        player.sendMessage(" §7Category: §f" + data.type());
        player.sendMessage(" §7Trims Allowed: §f" + (data.trimsAllowed() ? "§aYes" : "§cNo"));
        player.sendMessage(" §7Ranked Enabled: §f" + (data.rankedEnabled() ? "§aYes" : "§cNo"));
        player.sendMessage(" §7Build Enabled: §f" + (data.buildEnabled() ? "§aYes" : "§cNo"));
        player.sendMessage(" §7Arena Destruction: §f" + (data.arenaDestructionEnabled() ? "§aYes" : "§cNo"));
    }

    private void updateMeta(String name, String column, Object value) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String sql = "UPDATE server_kits SET " + column + " = ? WHERE name = ?";
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setObject(1, value);
                ps.setString(2, name.toLowerCase());
                ps.executeUpdate();
                
                plugin.getKitManager().loadKits(); // Reload local
                triggerSync(name); // Reload network
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    private void triggerSync(String kitName) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("type", "kit_sync"); // Standardized sync type
        json.addProperty("name", kitName);
        plugin.getRedisManager().publish("bharatpvp:meta_sync", json);
    }
}
