package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerResolution;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import java.time.Duration;

public class StaffCommands {

    private final BharatCore plugin;

    public StaffCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("announce")
    @CommandPermission("bharatcore.broadcast")
    @Description("Broadcast an announcement title to everyone in red")
    public void announce(CommandSender sender, String message) {
        String title = "<error>Announcement";
        String subtitle = "<white>" + message;

        int time = plugin.getConfig().getInt("chat-settings.broadcast-settings.title-timespan", 4);
        Title titleComp = Title.title(CC.parseMixed(title), CC.parseMixed(subtitle), 
                Title.Times.times(Duration.ofMillis(500), Duration.ofSeconds(time), Duration.ofMillis(500)));
        
        for (Player p : Bukkit.getOnlinePlayers()) {
            p.showTitle(titleComp);
            if (plugin.getConfig().getBoolean("chat-settings.broadcast-settings.enable-sounds", true)) {
                p.playSound(p.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 2f);
                p.playSound(p.getLocation(), Sound.BLOCK_NOTE_BLOCK_BELL, 1f, 1f);
            }
        }
        CC.send(sender, "<success>Sent announcement!");
    }

    @Command("vanish")
    @CommandPermission("bharatcore.staff.vanish")
    @Description("Toggle vanish status for yourself or others")
    public void vanish(CommandSender sender, @Optional @Suggest("@players") Player target) {
        // Console must specify a target
        if (!(sender instanceof Player) && target == null) {
            CC.send(sender, "<error>Console usage: /vanish <player>");
            return;
        }
        Player p = (target == null) ? (Player) sender : target;
        if (sender instanceof Player sp && target != null && !sp.hasPermission("bharatcore.vanish.others")) {
            CC.send(sender, "<error>No permission to toggle vanish for others.");
            return;
        }

        plugin.getStaffManager().toggleVanish(p);
        boolean vanished = plugin.getStaffManager().isVanished(p.getUniqueId());
        plugin.getAuditManager().log(sender, "VANISH", (vanished ? "Enabled" : "Disabled") + " for " + p.getName());

        String status = vanished ? "<success>Enabled" : "<error>Disabled";
        CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Vanish " + status + " <gray>for <secondary>" + p.getName());
    }

    @Command("vanish auto")
    @CommandPermission("bharatcore.staff.vanish")
    @Description("Toggle whether you automatically vanish when joining the server")
    public void autoVanish(Player sender, @Optional String state) {
        if (state == null) {
            plugin.getStaffManager().toggleAutoVanishPreference(sender);
        } else if (state.equalsIgnoreCase("enable") || state.equalsIgnoreCase("on") || state.equalsIgnoreCase("true")) {
            plugin.getStaffManager().setAutoVanishPreference(sender, true);
        } else if (state.equalsIgnoreCase("disable") || state.equalsIgnoreCase("off") || state.equalsIgnoreCase("false")) {
            plugin.getStaffManager().setAutoVanishPreference(sender, false);
        } else {
            CC.send(sender, "<error>Usage: /vanish auto [enable|disable]");
        }
    }



    @Command("flyspeed")
    @CommandPermission("bharatcore.speed")
    @Description("Set fly speed for yourself or a target")
    public void flySpeed(CommandSender sender, @Range(min = 0, max = 10) float speed, @Optional @Suggest("@players") Player target) {
        if (!(sender instanceof Player) && target == null) {
            CC.send(sender, "<error>Console usage: /flyspeed <speed> <player>");
            return;
        }
        Player p = (target == null) ? (Player) sender : target;
        if (sender instanceof Player sp && target != null && !sp.hasPermission("bharatcore.speed.others")) {
            CC.send(sender, "<error>No permission to set fly speed for others.");
            return;
        }

        p.setFlySpeed(speed / 10f);
        String senderName = (sender instanceof Player sp) ? sp.getName() : "Console";
        String msg = "<secondary>STAFF <color:#666666>• <gray>Fly speed set to <secondary>" + speed;
        CC.send(sender, msg + " <gray>for <secondary>" + p.getName());
        CC.send(p, msg + " <gray>by <secondary>" + senderName);
    }

    @Command("walkspeed")
    @CommandPermission("bharatcore.speed")
    @Description("Set walk speed for yourself or a target")
    public void walkSpeed(CommandSender sender, @Range(min = -10, max = 10) float speed, @Optional @Suggest("@players") Player target) {
        if (!(sender instanceof Player) && target == null) {
            CC.send(sender, "<error>Console usage: /walkspeed <speed> <player>");
            return;
        }
        Player p = (target == null) ? (Player) sender : target;
        if (sender instanceof Player sp && target != null && !sp.hasPermission("bharatcore.speed.others")) {
            CC.send(sender, "<error>No permission to set walk speed for others.");
            return;
        }

        p.setWalkSpeed(speed / 10f);
        String senderName = (sender instanceof Player sp) ? sp.getName() : "Console";
        String msg = "<secondary>STAFF <color:#666666>• <gray>Walk speed set to <secondary>" + speed;
        CC.send(sender, msg + " <gray>for <secondary>" + p.getName());
        CC.send(p, msg + " <gray>by <secondary>" + senderName);
    }

    @Command({"gm", "gamemode"})
    @CommandPermission("bharatcore.gamemode")
    @Description("Change your gamemode")
    // @Suggest("c|s|a|sp|creative|survival|adventure|spectator")
    public void gamemode(CommandSender sender, String mode, @Optional @Suggest("@players") Player target) {
        GameMode gm = switch (mode.toLowerCase()) {
            case "c", "creative", "1" -> GameMode.CREATIVE;
            case "s", "survival", "0" -> GameMode.SURVIVAL;
            case "a", "adventure", "2" -> GameMode.ADVENTURE;
            case "sp", "spectator", "3" -> GameMode.SPECTATOR;
            default -> null;
        };

        if (gm == null) {
            CC.send(sender, "<error>Invalid gamemode.");
            return;
        }

        if (!sender.hasPermission("bharatcore.gamemode." + gm.name().toLowerCase()) && !sender.hasPermission("bharatcore.gamemode.*")) {
            CC.send(sender, "<error>No permission for " + gm.name() + " mode.");
            return;
        }

        Player p = target;
        if (p == null) {
            if (!(sender instanceof Player playerSender)) {
                CC.send(sender, "<error>Console must specify a player.");
                return;
            }
            p = playerSender;
        } else if (!sender.hasPermission("bharatcore.gamemode.others")) {
            CC.send(sender, "<error>No permission to change others' gamemode.");
            return;
        }

        p.setGameMode(gm);
        plugin.getAuditManager().log(sender, "GAMEMODE", "Set " + p.getName() + " to " + gm.name());
        String gmText = gm.name();
        String prefix = plugin.getConfig().getString("staff-settings.gamemode.prefix", "<color:#d14dff>[Gamemode] </color>");

        if (p == sender) {
            CC.send(sender, prefix + "<success>Gamemode set to <warning>" + gmText);
        } else {
            CC.send(sender, prefix + "<success>Set <warning>" + p.getName() + " <success>to <warning>" + gmText);
            CC.send(p, prefix + "<success>Your gamemode was set to <warning>" + gmText + " <success>by <warning>" + sender.getName());
        }

        // Title & Sound
        if (plugin.getConfig().getBoolean("staff-settings.gamemode.enable-sound", true)) {
            p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
        }
        if (plugin.getConfig().getBoolean("staff-settings.gamemode.enable-title", true)) {
            p.showTitle(Title.title(
                CC.parseMixed("<success>Gamemode Updated"),
                CC.parseMixed("<gray>Now: <warning>" + gmText),
                Title.Times.times(Duration.ofMillis(250), Duration.ofMillis(1500), Duration.ofMillis(500))
            ));
        }
    }

    @Command("gmc") @CommandPermission("bharatcore.gamemode.creative") public void gmc(CommandSender s, @Optional Player t) { gamemode(s, "c", t); }
    @Command("gms") @CommandPermission("bharatcore.gamemode.survival") public void gms(CommandSender s, @Optional Player t) { gamemode(s, "s", t); }
    @Command("gma") @CommandPermission("bharatcore.gamemode.adventure") public void gma(CommandSender s, @Optional Player t) { gamemode(s, "a", t); }
    @Command("gmsp") @CommandPermission("bharatcore.gamemode.spectator") public void gmsp(CommandSender s, @Optional Player t) { gamemode(s, "sp", t); }

    @Command({"tp", "teleport"})
    @Description("Teleport to a player or coordinates")
    public void tpUnified(
            CommandSender sender,
            @Suggest("@players") String arg1,
            @Optional @Suggest("@players") String arg2,
            @Optional String arg3,
            @Optional String arg4,
            @Optional String arg5,
            @Optional String arg6
    ) {
        if (arg2 == null) {
            // Case 1: /tp <player>
            if (!(sender instanceof Player playerSender)) {
                CC.send(sender, "<error>Console must specify a destination.");
                return;
            }
            if (!playerSender.hasPermission("bharatcore.teleport")) {
                CC.send(playerSender, "<error>I'm sorry, but you do not have permission to perform this command.");
                return;
            }
            Player target = org.bukkit.Bukkit.getPlayer(arg1);
            if (target == null) {
                CC.send(playerSender, "<error>Player not found: " + arg1);
                return;
            }
            playerSender.teleport(target.getLocation());
            CC.send(playerSender, "<secondary>STAFF <color:#666666>• <gray>Teleported to <secondary>" + target.getName());
            
        } else if (arg3 == null) {
            // Case 2: /tp <player> <destination>
            if (!sender.hasPermission("bharatcore.teleport.others")) {
                CC.send(sender, "<error>I'm sorry, but you do not have permission to perform this command.");
                return;
            }
            Player target = org.bukkit.Bukkit.getPlayer(arg1);
            Player destination = org.bukkit.Bukkit.getPlayer(arg2);
            if (target == null) {
                CC.send(sender, "<error>Player not found: " + arg1);
                return;
            }
            if (destination == null) {
                CC.send(sender, "<error>Player not found: " + arg2);
                return;
            }
            target.teleport(destination.getLocation());
            CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Teleported <secondary>" + target.getName() + " <gray>to <secondary>" + destination.getName());
            
        } else {
            // Cases 3 and 4 (3+ arguments)
            if (isNumericOrRelative(arg1)) {
                // Case 3: /tp <x> <y> <z> [yaw] [pitch]
                if (!(sender instanceof Player playerSender)) {
                    CC.send(sender, "<error>Console must specify a player to teleport.");
                    return;
                }
                if (!playerSender.hasPermission("bharatcore.teleport")) {
                    CC.send(playerSender, "<error>I'm sorry, but you do not have permission to perform this command.");
                    return;
                }
                
                double locX = parseCoordinate(playerSender.getLocation().getX(), arg1);
                double locY = parseCoordinate(playerSender.getLocation().getY(), arg2);
                double locZ = parseCoordinate(playerSender.getLocation().getZ(), arg3);
                
                float locYaw = arg4 != null ? (float) parseCoordinate(playerSender.getLocation().getYaw(), arg4) : playerSender.getLocation().getYaw();
                float locPitch = arg5 != null ? (float) parseCoordinate(playerSender.getLocation().getPitch(), arg5) : playerSender.getLocation().getPitch();
                
                org.bukkit.Location loc = new org.bukkit.Location(playerSender.getWorld(), locX, locY, locZ, locYaw, locPitch);
                playerSender.teleport(loc);
                CC.send(playerSender, "<secondary>STAFF <color:#666666>• <gray>Teleported to <secondary>" + String.format("%.1f, %.1f, %.1f", locX, locY, locZ));
                
            } else {
                // Case 4: /tp <player> <x> <y> <z> [yaw] [pitch]
                if (!sender.hasPermission("bharatcore.teleport.others")) {
                    CC.send(sender, "<error>I'm sorry, but you do not have permission to perform this command.");
                    return;
                }
                
                Player target = org.bukkit.Bukkit.getPlayer(arg1);
                if (target == null) {
                    CC.send(sender, "<error>Player not found: " + arg1);
                    return;
                }
                
                double locX = parseCoordinate(target.getLocation().getX(), arg2);
                double locY = parseCoordinate(target.getLocation().getY(), arg3);
                double locZ = parseCoordinate(target.getLocation().getZ(), arg4);
                
                float locYaw = arg5 != null ? (float) parseCoordinate(target.getLocation().getYaw(), arg5) : target.getLocation().getYaw();
                float locPitch = arg6 != null ? (float) parseCoordinate(target.getLocation().getPitch(), arg6) : target.getLocation().getPitch();
                
                org.bukkit.Location loc = new org.bukkit.Location(target.getWorld(), locX, locY, locZ, locYaw, locPitch);
                target.teleport(loc);
                CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Teleported <secondary>" + target.getName() + " <gray>to <secondary>" + String.format("%.1f, %.1f, %.1f", locX, locY, locZ));
            }
        }
    }

    private double parseCoordinate(double current, String input) {
        try {
            if (input.startsWith("~")) {
                if (input.length() == 1) return current;
                return current + Double.parseDouble(input.substring(1));
            }
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return current;
        }
    }

    @Command({"tphere", "s"})
    @CommandPermission("bharatcore.teleport.others")
    @Description("Teleport a player to you")
    public void tpHere(Player sender, @Suggest("@players") Player target) {
        target.teleport(sender.getLocation());
        CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Teleported <secondary>" + target.getName() + " <gray>to your location.");
        CC.send(target, "<secondary>STAFF <color:#666666>• <gray>You were teleported to <secondary>" + sender.getName());
    }

    @Command("tpall")
    @CommandPermission("bharatcore.teleport.all")
    @Description("Teleport all online players to you")
    public void tpAll(Player sender) {
        plugin.getAuditManager().log(sender, "TELEPORT ALL", "Teleported all players to self");
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (p.equals(sender)) continue;
            p.teleport(sender.getLocation());
            CC.send(p, "<secondary>STAFF <color:#666666>• <gray>All players were teleported to <secondary>" + sender.getName());
        }
        CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Teleported all players to your location.");
    }

    @Command("invsee")
    @CommandPermission("bharatcore.staff.invsee")
    @Description("View a player's inventory")
    public void invsee(Player sender, @Suggest("@players") String targetName) {
        if (sender.getName().equalsIgnoreCase(targetName)) {
            CC.send(sender, "<error>You cannot invsee yourself.");
            return;
        }

        org.bukkit.OfflinePlayer target = Bukkit.getOfflinePlayer(targetName);
        if (target == null || (!target.hasPlayedBefore() && !target.isOnline())) {
            CC.send(sender, "<error>Player not found.");
            return;
        }

        plugin.getProfileManager().loadProfile(target.getUniqueId(), targetName).thenAccept(profile -> {
            plugin.getAuditManager().log(sender, "INVSEE", "Inspecting " + targetName);
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                sender.openInventory(new com.sryel.bharatcore.gui.InvSeeMenu(sender, target.getUniqueId(), targetName).getInventory());
            });
        });
    }

    @Command("endersee")
    @CommandPermission("bharatcore.staff.endersee")
    @Description("View a player's enderchest")
    public void endersee(Player sender, @Suggest("@players") String targetName) {
        if (sender.getName().equalsIgnoreCase(targetName)) {
            sender.openInventory(sender.getEnderChest());
            return;
        }

        org.bukkit.OfflinePlayer target = Bukkit.getOfflinePlayer(targetName);
        if (target == null || (!target.hasPlayedBefore() && !target.isOnline())) {
            CC.send(sender, "<error>Player not found.");
            return;
        }

        plugin.getProfileManager().loadProfile(target.getUniqueId(), targetName).thenAccept(profile -> {
            plugin.getAuditManager().log(sender, "ENDERSEE", "Inspecting " + targetName);
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                new com.sryel.bharatcore.gui.EnderSeeMenu(sender, target.getUniqueId(), targetName).open();
            });
        });
    }

    @Command("freeze")
    @CommandPermission("bharatcore.staff.freeze")
    @Description("Freeze/Unfreeze a player")
    public void freeze(CommandSender sender, @Suggest("@players") Player target) {
        if (target.hasPermission("bharatcore.freeze.exempt")) {
            CC.send(sender, "<error>You cannot freeze this player.");
            return;
        }
        plugin.getFreezeManager().toggleFreeze(target);
        boolean frozen = plugin.getFreezeManager().isFrozen(target.getUniqueId());
        plugin.getAuditManager().log(sender, "FREEZE", (frozen ? "Froze" : "Unfroze") + " " + target.getName());
        CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>" + (frozen ? "<error>Frozen" : "<success>Unfrozen") + " <secondary>" + target.getName());
    }

    @Command("unfreeze")
    @CommandPermission("bharatcore.staff.freeze")
    public void unfreeze(CommandSender sender, @Suggest("@players") Player target) {
        if (!plugin.getFreezeManager().isFrozen(target.getUniqueId())) {
            CC.send(sender, "<error>That player is not frozen.");
            return;
        }
        plugin.getFreezeManager().setFrozen(target, false, false);
        CC.send(sender, "<secondary>STAFF <color:#666666>• <success>Unfrozen <secondary>" + target.getName());
    }

    @Command({"ss", "screenshare"})
    @CommandPermission("bharatcore.staff.ss")
    @Description("Force a player into a Screen-Share GUI")
    public void screenShare(Player sender, @Suggest("@players") Player target) {
        if (target.hasPermission("bharatcore.freeze.exempt")) {
            CC.send(sender, "<error>You cannot freeze this player.");
            return;
        }

        if (plugin.getFreezeManager().isScreenShareFrozen(target.getUniqueId())) {
            plugin.getFreezeManager().setFrozen(target, false, false);
            plugin.getAuditManager().log(sender, "SCREEN-SHARE", "Removed Screen-Share from " + target.getName());
            CC.send(sender, "<secondary>STAFF <color:#666666>• <success>Removed Screen-Share from <secondary>" + target.getName());
        } else {
            plugin.getFreezeManager().setFrozen(target, true, true);
            plugin.getAuditManager().log(sender, "SCREEN-SHARE", "Forced Screen-Share GUI on " + target.getName());
            CC.send(sender, "<secondary>STAFF <color:#666666>• <success>Forced Screen-Share on <secondary>" + target.getName());
        }
    }

    @Command("audit")
    @CommandPermission("bharatcore.audit.admin")
    @Description("Toggle server-wide audit broadcasting")
    public void toggleAudit(CommandSender sender) {
        boolean current = plugin.getConfig().getBoolean("staff-settings.audit-broadcast", true);
        boolean newState = !current;
        plugin.getConfig().set("staff-settings.audit-broadcast", newState);
        plugin.saveConfig();
        
        String status = newState ? "<success>Enabled" : "<error>Disabled";
        CC.send(sender, "<secondary>AUDIT <color:#666666>• <gray>Admin broadcasting " + status);
        plugin.getAuditManager().log(sender, "AUDIT_CONFIG", "Broadcasting set to " + newState);
    }

    @Command({"spectate", "vsp"})
    @CommandPermission("bharatcore.spectate")
    @Description("Spectate a player and return to your location when finished")
    public void spectate(Player sender, @Optional @Suggest("@players") Player target) {
        plugin.getSpectateManager().toggleSpectate(sender, target);
    }

    @Command("rename")
    @CommandPermission("bharatcore.staff.rename")
    @Description("Rename the item in your hand with MiniMessage support")
    public void rename(Player p, String name) {
        org.bukkit.inventory.ItemStack item = p.getInventory().getItemInMainHand();
        if (item.getType() == org.bukkit.Material.AIR) {
            CC.send(p, "<error>You must be holding an item to rename it!");
            return;
        }
        org.bukkit.inventory.meta.ItemMeta meta = item.getItemMeta();
        meta.displayName(CC.parseMixed(name));
        item.setItemMeta(meta);
        CC.send(p, "<success>Item renamed!");
    }

    @Command("lore")
    @CommandPermission("bharatcore.staff.lore")
    @Description("Manage item lore with MiniMessage support")
    public void lore(Player p, String action, String text) {
        org.bukkit.inventory.ItemStack item = p.getInventory().getItemInMainHand();
        if (item.getType() == org.bukkit.Material.AIR) {
            CC.send(p, "<error>You must be holding an item!");
            return;
        }
        org.bukkit.inventory.meta.ItemMeta meta = item.getItemMeta();
        java.util.List<net.kyori.adventure.text.Component> lore = meta.lore();
        if (lore == null) lore = new java.util.ArrayList<>();

        switch (action.toLowerCase()) {
            case "add" -> lore.add(CC.parseMixed(text));
            case "set" -> {
                lore.clear();
                for (String line : text.split("\\|")) {
                    lore.add(CC.parseMixed(line));
                }
            }
            case "clear" -> lore.clear();
            default -> {
                CC.send(p, "<error>Invalid action! Use: add, set (use | for lines), clear");
                return;
            }
        }
        meta.lore(lore);
        item.setItemMeta(meta);
        CC.send(p, "<success>Item lore updated!");
    }

    private boolean isNumericOrRelative(String str) {
        if (str == null) return false;
        if (str.startsWith("~")) return true;
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Command({"list", "online"})
    @Description("Show all online players")
    public void list(CommandSender sender) {
        boolean canSeeVanished = sender.hasPermission("bharatcore.staff.seevanish");

        java.util.List<Player> visible = new java.util.ArrayList<>();
        java.util.List<Player> vanished = new java.util.ArrayList<>();

        for (Player p : Bukkit.getOnlinePlayers()) {
            if (plugin.getStaffManager().isVanished(p.getUniqueId())) {
                vanished.add(p);
            } else {
                visible.add(p);
            }
        }

        int visibleCount = visible.size();
        int totalCount = canSeeVanished ? visibleCount + vanished.size() : visibleCount;

        CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        if (canSeeVanished) {
            CC.send(sender, "  <highlight>Online Players <neutral>(<success>" + visibleCount + " visible <neutral>+ <neutral>" + vanished.size() + " vanished<neutral>)");
        } else {
            CC.send(sender, "  <highlight>Online Players <neutral>(<success>" + visibleCount + "/" + Bukkit.getMaxPlayers() + "<neutral>)");
        }

        CC.send(sender, "");

        // Visible players
        if (!visible.isEmpty()) {
            StringBuilder vis = new StringBuilder("  <success>● <highlight>");
            for (int i = 0; i < visible.size(); i++) {
                vis.append(visible.get(i).getName());
                if (i < visible.size() - 1) vis.append("<neutral>, <highlight>");
            }
            CC.send(sender, vis.toString());
        }

        // Vanished players — only shown to staff with seevanish perm
        if (canSeeVanished && !vanished.isEmpty()) {
            CC.send(sender, "");
            StringBuilder van = new StringBuilder("  <neutral>◌ <neutral>[V] <neutral>");
            for (int i = 0; i < vanished.size(); i++) {
                van.append(vanished.get(i).getName());
                if (i < vanished.size() - 1) van.append("<neutral>, <neutral>");
            }
            CC.send(sender, van.toString());
        }

        if (visibleCount == 0 && (vanished.isEmpty() || !canSeeVanished)) {
            CC.send(sender, "  <neutral>No players online.");
        }

        CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    @Command({"whois", "realname", "seen"})
    @CommandPermission("bharatcore.staff.whois")
    @Description("Check information about a player")
    public void whois(CommandSender sender, @Suggest("@players") String targetName) {
        plugin.getNickManager().resolvePlayer(targetName).thenAccept(resolution -> {
            SchedulerUtil.runSync(() -> {
                if (!resolution.isFound()) {
                    CC.send(sender, "<error>Player not found (neither by real name nor nickname): " + targetName);
                    return;
                }

                CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                CC.send(sender, "  &b&lWHOIS <neutral>&l» <highlight>" + resolution.getRealName());
                CC.send(sender, "");

                if (resolution.isOnline() && resolution.getOnlinePlayer() != null) {
                    Player target = resolution.getOnlinePlayer();
                    CC.send(sender, "  <neutral>Status: <success>Online");
                    CC.send(sender, "  <neutral>Real Name: <highlight>" + resolution.getRealName());
                    CC.send(sender, "  <neutral>UUID: <highlight>" + resolution.getUuid());
                    CC.send(sender, "  <neutral>IP: <highlight>" + target.getAddress().getAddress().getHostAddress());
                    CC.send(sender, "  <neutral>Gamemode: <highlight>" + target.getGameMode().name());
                    CC.send(sender, "  <neutral>Health: <highlight>" + Math.round(target.getHealth()) + "<neutral>/<highlight>" + Math.round(target.getMaxHealth()));
                    CC.send(sender, "  <neutral>Location: <highlight>" + target.getWorld().getName() + " <neutral>(<highlight>" + target.getLocation().getBlockX() + "<neutral>, <highlight>" + target.getLocation().getBlockY() + "<neutral>, <highlight>" + target.getLocation().getBlockZ() + "<neutral>)");
                    if (resolution.getNickname() != null) {
                        CC.send(sender, "  <neutral>Nickname: &r" + resolution.getNickname());
                    }
                } else {
                    CC.send(sender, "  <neutral>Status: <error>Offline");
                    CC.send(sender, "  <neutral>Real Name: <highlight>" + resolution.getRealName());
                    CC.send(sender, "  <neutral>UUID: <highlight>" + resolution.getUuid());
                    if (resolution.getNickname() != null) {
                        CC.send(sender, "  <neutral>Nickname: &r" + resolution.getNickname());
                    }
                    if (resolution.getOfflinePlayer() != null) {
                        long lastPlayed = resolution.getOfflinePlayer().getLastPlayed();
                        if (lastPlayed > 0) {
                            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("MMM dd, yyyy HH:mm:ss");
                            CC.send(sender, "  <neutral>Last Seen: <highlight>" + sdf.format(new java.util.Date(lastPlayed)));
                        }
                    }
                }
                CC.send(sender, "<neutral>&m━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
            });
        }).exceptionally(err -> {
            SchedulerUtil.runSync(() -> CC.send(sender, "<error>Error looking up player: " + err.getMessage()));
            return null;
        });
    }

    @Command("sudo")
    @CommandPermission("bharatcore.staff.sudo")
    @Description("Force a player to execute a command or send a message")
    public void sudo(CommandSender sender, @Suggest("@players") Player target, String commandOrMsg) {
        if (target.hasPermission("bharatcore.sudo.exempt") && !sender.hasPermission("bharatcore.admin")) {
            CC.send(sender, "<error>You cannot sudo this player.");
            return;
        }
        
        plugin.getAuditManager().log(sender, "SUDO", "Forced " + target.getName() + " to run: " + commandOrMsg);
        
        if (commandOrMsg.startsWith("c:")) {
            target.chat(commandOrMsg.substring(2));
            CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Forced <secondary>" + target.getName() + " <gray>to chat: <white>" + commandOrMsg.substring(2));
        } else {
            target.performCommand(commandOrMsg);
            CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Forced <secondary>" + target.getName() + " <gray>to run: <white>/" + commandOrMsg);
        }
    }

    @Command({"burn", "ignite"})
    @CommandPermission("bharatcore.staff.burn")
    @Description("Set a player on fire")
    public void burn(CommandSender sender, @Suggest("@players") Player target, @Optional Integer seconds) {
        if (target.hasPermission("bharatcore.burn.exempt")) {
            CC.send(sender, "<error>You cannot burn this player.");
            return;
        }
        int ticks = (seconds != null ? seconds : 5) * 20;
        target.setFireTicks(ticks);
        plugin.getAuditManager().log(sender, "BURN", "Set " + target.getName() + " on fire for " + (ticks/20) + "s");
        CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Set <secondary>" + target.getName() + " <gray>on fire for " + (ticks/20) + " seconds.");
    }

    @Command({"give", "i"})
    @CommandPermission("bharatcore.staff.give")
    @Description("Give an item to a player")
    public void give(CommandSender sender, @Suggest("@players") String targetName, org.bukkit.Material material, @Optional Integer amount) {
        Player target = Bukkit.getPlayer(targetName);
        if (target == null) {
            CC.send(sender, "<error>Player " + targetName + " not found or is offline.");
            return;
        }

        int amt = amount != null ? amount : 1;
        org.bukkit.inventory.ItemStack item = new org.bukkit.inventory.ItemStack(material, amt);

        java.util.HashMap<Integer, org.bukkit.inventory.ItemStack> leftOver = target.getInventory().addItem(item);
        if (!leftOver.isEmpty()) {
            for (org.bukkit.inventory.ItemStack drop : leftOver.values()) {
                target.getWorld().dropItemNaturally(target.getLocation(), drop);
            }
            CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Inventory full, dropped items for <secondary>" + target.getName());
        } else {
            CC.send(sender, "<secondary>STAFF <color:#666666>• <gray>Gave <white>" + amt + "x " + material.name() + " <gray>to <secondary>" + target.getName());
        }
        CC.send(target, "<secondary>ITEM <color:#666666>• <gray>You received <white>" + amt + "x " + material.name());
        if (sender instanceof Player p) {
            plugin.getAuditManager().log(p, "GIVE", "Gave " + amt + "x " + material.name() + " to " + target.getName());
        } else {
            plugin.getAuditManager().log(sender, "GIVE", "[Console] Gave " + amt + "x " + material.name() + " to " + target.getName());
        }
    }
}
