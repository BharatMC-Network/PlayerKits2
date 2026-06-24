package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Optional;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.annotation.Named;
import revxrsal.commands.bukkit.annotation.CommandPermission;
import revxrsal.commands.annotation.Suggest;


@Command("arena")
@CommandPermission("bharatpvp.arena.manage")

public class ArenaCommand {
    private final BharatPVP plugin;

    public ArenaCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("arena")
    @Subcommand("help")
    public void help(Player player) {
        player.sendMessage(" §8§l» §b§lArena Administration");
        player.sendMessage(" §e/arena create <name> §7- Initialize a template");
        player.sendMessage(" §e/arena tp <name> §7- Teleport to arena world");
        player.sendMessage(" §e/arena list §7- List all cloud templates");
        player.sendMessage(" §e/arena gui §7- Open interactive management menu");
        player.sendMessage(" §e/arena link <arena> <kit> §7- Allow a kit in this arena");
        player.sendMessage(" §e/arena unlink <arena> <kit> §7- Block a kit");
        player.sendMessage(" §e/arena setspawn <1|2> §7- Set duel spawns");
        player.sendMessage(" §e/arena center §7- Set middle of boundaries");
        player.sendMessage(" §e/arena setcorners §7- Set map boundaries");
        player.sendMessage(" §e/arena type <NORMAL|SUMO|BOXING> §7- Set behavior");
        player.sendMessage(" §e/arena delete <name> §7- Wipe from database");
        player.sendMessage(" §e/arena reload §7- Force refresh caches");
    }


    @Subcommand("delete")
    @Description("Delete an arena template forever")
    public void deleteArena(Player player, @Suggest("templates") String name) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement("DELETE FROM arena_meta WHERE name = ?")) {
                ps.setString(1, name.toLowerCase());
                ps.executeUpdate();
                player.sendMessage("§c[Arena] Template §e" + name + " §chas been wiped from the cloud.");
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    @Subcommand("gui")
    public void openGui(Player player) {
        net.bharatmc.pvp.ui.ArenaAdminGui.open(player);
    }

    @Subcommand("create")
    @Description("Register a new arena template")
    public void createArena(Player player, String name) {
        saveMeta(name, "display_name", name);
        player.sendMessage("§a[Arena] Template §e" + name + " §ahas been created into the cloud database!");
        player.sendMessage("§7Next steps: /arena tp " + name + " and set spawns.");
    }

    @Subcommand("list")
    @Description("List all registered arena templates")
    public void listArenas(Player player) {
        player.sendMessage(" §8§l» §6§lRegistered Arena Templates");
        for (String template : plugin.getMapManager().getTemplates().keySet()) {
            player.sendMessage(" §8- §e" + template + " §7(" + plugin.getMapManager().getTemplates().get(template).arenaType + ")");
        }
    }

    @Subcommand("author")
    public void setAuthor(Player player, @Suggest("templates") @Named("template") String template, @Named("author") String author) {

        saveMeta(template, "author", author);
        player.sendMessage("§a[DB] Author set to: §e" + author);
    }

    @Subcommand("displayname")
    public void setDisplayName(Player player, @Suggest("templates") @Named("template") String template, @Named("name") String name) {

        saveMeta(template, "display_name", name);
        player.sendMessage("§a[DB] Display name set to: §e" + name);
    }

    @Subcommand("type")
    public void setType(Player player, @Suggest("templates") @Named("template") String template, @Suggest("NORMAL SUMO BOXING") @Named("type") String type) {

        saveMeta(template, "arena_type", type.toUpperCase());
        player.sendMessage("§a[DB] Arena type set to: §b" + type.toUpperCase());
    }

    @Subcommand("seticon")
    public void setIcon(Player player, @Suggest("templates") @Named("template") String template) {

        org.bukkit.Material mat = player.getInventory().getItemInMainHand().getType();
        if (mat.isAir()) {
            player.sendMessage("§cHold an item in your hand first!");
            return;
        }
        saveMeta(template, "icon_material", mat.name());
        player.sendMessage("§a[DB] Icon for " + template + " set to: §e" + mat.name());
    }

    private void saveMeta(String name, String column, String value) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String sql = "INSERT INTO arena_meta (name, " + column + ") VALUES (?, ?) ON CONFLICT (name) DO UPDATE SET " + column + " = EXCLUDED." + column + ";";
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection(); 
                 java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, name.toLowerCase());
                ps.setString(2, value);
                ps.executeUpdate();
                triggerSync("template", name);
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    private void savePart(String name, String type, org.bukkit.Location loc) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String sql = "INSERT INTO arena_meta (name, " + type + ") VALUES (?, ?) ON CONFLICT (name) DO UPDATE SET " + type + " = EXCLUDED." + type + ";";
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection(); 
                 java.sql.PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, name.toLowerCase());
                ps.setString(2, loc.getX() + ":" + loc.getY() + ":" + loc.getZ() + ":" + loc.getYaw() + ":" + loc.getPitch());
                ps.executeUpdate();
                
                // Alert other servers to reload this template!
                triggerSync("template", name);
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    private void triggerSync(String type, String name) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("type", "arena_sync");

        json.addProperty("name", name);
        plugin.getRedisManager().publish("bharatpvp:meta_sync", json);
    }

    @Subcommand("tp")
    @CommandPermission("bharatpvp.admin")
    public void tpArena(Player player, @Named("map") String map) {

        if (!plugin.getMapManager().isWorldLoaded(map)) {
            player.sendMessage("§eLoading " + map + " from cloud...");
            plugin.getMapManager().loadWorld(map);
        }
        
        org.bukkit.World world = org.bukkit.Bukkit.getWorld(map);
        if (world == null) {
            player.sendMessage("§cFailed to load world " + map + "!");
            return;
        }

        player.teleport(world.getSpawnLocation());
        player.sendMessage("§aTeleported to " + map + "!");
    }

    @Subcommand({"spawn1", "pos1"})
    public void setSpawn1(Player player, @Suggest("templates") @Named("template") String template) {

        savePart(template, "spawn1", player.getLocation());
        player.sendMessage("§a[DB] Spawn-1 set!");
    }

    @Subcommand({"spawn2", "pos2"})
    public void setSpawn2(Player player, @Suggest("templates") @Named("template") String template) {

        savePart(template, "spawn2", player.getLocation());
        player.sendMessage("§a[DB] Spawn-2 set!");
    }


    @Subcommand("corner1")
    public void setCorner1(Player player, @Suggest("templates") @Named("template") String template) {

        savePart(template, "corner1", player.getLocation());
        player.sendMessage("§b[DB] Corner-1 set!");
    }

    @Subcommand("corner2")
    public void setCorner2(Player player, @Suggest("templates") @Named("template") String template) {

        savePart(template, "corner2", player.getLocation());
        player.sendMessage("§b[DB] Corner-2 set!");
    }

    @Subcommand("center")
    public void setCenter(Player player, @Suggest("templates") @Named("template") String template) {

        savePart(template, "center", player.getLocation());
        player.sendMessage("§e[DB] Center-Point set!");
    }

    @Subcommand({"setsafezone", "safezone"})
    public void setSafezone(Player player, @Suggest("templates") @Named("template") String template, @Named("radius") double radius, @Named("height") double height, @Named("depth") double depth) {


        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement(
                         "UPDATE arena_meta SET safezone_radius = ?, safezone_height = ?, safezone_depth = ?, center = ? WHERE name = ?")) {
                ps.setDouble(1, radius);
                ps.setDouble(2, height);
                ps.setDouble(3, depth);
                ps.setString(4, player.getLocation().getX() + ":" + player.getLocation().getY() + ":" + player.getLocation().getZ() + ":" + player.getLocation().getYaw() + ":" + player.getLocation().getPitch());
                ps.setString(5, template.toLowerCase());
                ps.executeUpdate();
                
                triggerSync("template", template);
                player.sendMessage("§a[SafeZone] Protected zone for §e" + template + " §aset to Radius:§b" + radius + " §fH:§b" + height + " §fD:§b" + depth);
                player.sendMessage("§7(Center set to your current location)");
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    @Subcommand("link")
    public void linkKit(Player player, @Suggest("templates") @Named("template") String template, @Suggest("kits") @Named("kit") String kitName) {

        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement("SELECT modes FROM arena_meta WHERE name = ?")) {
                ps.setString(1, template.toLowerCase());
                java.util.List<String> modes = new java.util.ArrayList<>();
                java.sql.ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    String existing = rs.getString("modes");
                    if (existing != null && !existing.isEmpty()) {
                        modes.addAll(java.util.Arrays.asList(existing.split(",")));
                    }
                }
                
                if (!modes.contains(kitName.toLowerCase())) {
                    modes.add(kitName.toLowerCase());
                    String joined = String.join(",", modes);
                    saveMeta(template, "modes", joined);
                    player.sendMessage("§a[Link] Linked §e" + kitName + " §ato arena §b" + template);
                } else {
                    player.sendMessage("§cThis kit is already linked to this arena!");
                }
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    @Subcommand("unlink")
    public void unlinkKit(Player player, @Suggest("templates") @Named("template") String template, @Suggest("kits") @Named("kit") String kitName) {

        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement("SELECT modes FROM arena_meta WHERE name = ?")) {
                ps.setString(1, template.toLowerCase());
                java.sql.ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    String existing = rs.getString("modes");
                    if (existing != null) {
                        java.util.List<String> modes = new java.util.ArrayList<>(java.util.Arrays.asList(existing.split(",")));
                        if (modes.remove(kitName.toLowerCase())) {
                            saveMeta(template, "modes", String.join(",", modes));
                            player.sendMessage("§c[Unlink] Removed §e" + kitName + " §afrom arena §b" + template);
                        }
                    }
                }
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    @Subcommand("cam")
    @Description("Record cinematic camera paths for an arena")
    public void setCam(Player player, @Suggest("templates") String template, @Named("shot") int shot, @Suggest("start end") String type) {
        if (shot < 1 || shot > 5) {
            player.sendMessage("§cShot number must be between 1 and 5!");
            return;
        }

        String locationStr = player.getLocation().getX() + "," + 
                             player.getLocation().getY() + "," + 
                             player.getLocation().getZ() + "," + 
                             player.getLocation().getYaw() + "," + 
                             player.getLocation().getPitch();

        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection()) {
                // 1. Get current paths
                com.google.gson.JsonObject paths = new com.google.gson.JsonObject();
                try (java.sql.PreparedStatement ps = conn.prepareStatement("SELECT cinematic_paths FROM arena_meta WHERE name = ?")) {
                    ps.setString(1, template.toLowerCase());
                    java.sql.ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        String json = rs.getString("cinematic_paths");
                        if (json != null && !json.equals("{}") && !json.isEmpty()) {
                            paths = com.google.gson.JsonParser.parseString(json).getAsJsonObject();
                        }
                    }
                }

                // 2. Update specific shot
                com.google.gson.JsonObject shotObj = paths.has(String.valueOf(shot)) ? 
                    paths.getAsJsonObject(String.valueOf(shot)) : new com.google.gson.JsonObject();
                
                shotObj.addProperty(type.toLowerCase(), locationStr);
                paths.add(String.valueOf(shot), shotObj);

                // 3. Save back
                try (java.sql.PreparedStatement ps = conn.prepareStatement("UPDATE arena_meta SET cinematic_paths = ? WHERE name = ?")) {
                    ps.setObject(1, paths.toString(), java.sql.Types.OTHER); // JSONB
                    ps.setString(2, template.toLowerCase());
                    ps.executeUpdate();
                }

                triggerSync("template", template);
                player.sendMessage("§a[Cinematic] Captured §e" + type.toUpperCase() + " §afor Shot§b#" + shot + " §ain " + template);
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }



    @Subcommand("reload")
    public void reload(Player player) {
        plugin.reloadConfig();
        player.sendMessage(Component.text("System reloaded!", NamedTextColor.AQUA));
    }
}
