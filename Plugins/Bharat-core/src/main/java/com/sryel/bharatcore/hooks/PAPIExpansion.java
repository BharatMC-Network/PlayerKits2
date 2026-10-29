package com.sryel.bharatcore.hooks;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.model.Team;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.clip.placeholderapi.expansion.Relational;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;
import java.util.List;

public class PAPIExpansion extends PlaceholderExpansion implements Relational {

    private String formatShortTime(long sec) {
        long m = sec / 60;
        long h = m / 60;
        long d = h / 24;
        if (d > 0) return d + "d";
        if (h > 0) return h + "h";
        if (m > 0) return m + "m";
        return sec + "s";
    }

    private final BharatCore plugin;

    public PAPIExpansion(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean canRegister() {
        return true;
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public @NotNull String getAuthor() {
        return "brdshado";
    }

    @Override
    public @NotNull String getIdentifier() {
        return "bharatcore";
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getPluginMeta().getVersion();
    }

    @Override
    public String onRequest(OfflinePlayer offlinePlayer, @NotNull String identifier) {
        if (offlinePlayer == null) return "";
        UUID uuid = offlinePlayer.getUniqueId();

        // %bharatcore_equipped_color%
        // Returns the actual raw MiniMessage string (e.g. <red> or <gradient:#ff0000:#ffff00>)
        if (identifier.equalsIgnoreCase("equipped_color") && plugin.isModuleEnabled("chatcolor")) {
            if (plugin.getNickManager().isNicked(uuid)) return "<gray>";

            String equippedId = plugin.getChatColorManager().getEquipped(uuid);
            if (equippedId == null) return "<gray>";

            // Thread-safe permission check (Read-Only)
            if (offlinePlayer.isOnline() && offlinePlayer.getPlayer() != null) {
                boolean hasSolid = offlinePlayer.getPlayer().hasPermission("bharatcore.chatcolor.solid." + equippedId);
                boolean hasGrad = offlinePlayer.getPlayer().hasPermission("bharatcore.chatcolor.gradient." + equippedId);
                boolean isUnlocked = plugin.getChatColorManager().hasUnlocked(uuid, equippedId);
                if (!hasSolid && !hasGrad && !isUnlocked) return "";
            }

            YamlConfiguration colorCfg = plugin.getConfigManager().chatColorMenuConfig;
            if (colorCfg.contains("solid-colors." + equippedId + ".color-tag")) {
                return colorCfg.getString("solid-colors." + equippedId + ".color-tag");
            } else if (colorCfg.contains("gradients." + equippedId + ".color-tag")) {
                return colorCfg.getString("gradients." + equippedId + ".color-tag");
            }
            return "<gray>";
        }

        // %bharatcore_equipped_color_id%
        if (identifier.equalsIgnoreCase("equipped_color_id") && plugin.isModuleEnabled("chatcolor")) {
            if (plugin.getNickManager().isNicked(uuid)) return "None";
            
            String id = plugin.getChatColorManager().getEquipped(uuid);
            return id != null ? id : "None";
        }

        // %bharatcore_equipped_tag%
        if (identifier.equalsIgnoreCase("equipped_tag") && plugin.isModuleEnabled("tags")) {
            if (plugin.getNickManager().isNicked(uuid)) return "";

            String tagId = plugin.getTagsManager().getEquipped(uuid);
            if (tagId == null) return "";

            YamlConfiguration tCfg = plugin.getConfigManager().tagsMenuConfig;
            org.bukkit.configuration.ConfigurationSection tagNode = tCfg.getConfigurationSection("tags." + tagId);
            
            if (tagNode != null) {
                if (offlinePlayer.isOnline() && offlinePlayer.getPlayer() != null) {
                    Player p = offlinePlayer.getPlayer();
                    boolean hasPerm = false;
                    if (tagNode.getInt("price", -1) == 0) {
                        hasPerm = true;
                    } else {
                        String customPerm = tagNode.getString("permission");
                        if (customPerm != null && !customPerm.isEmpty() && p.hasPermission(customPerm)) {
                            hasPerm = true;
                        } else if (p.hasPermission("bharatcore.tag." + tagId) || p.hasPermission("bharatcore.tag.*")) {
                            hasPerm = true;
                        }
                    }
                    if (!hasPerm) return "";
                }
                return tagNode.getString("tag-string", "");
            }
            return "";
        }

        // %bharatcore_equipped_namecolor%
        if (identifier.equalsIgnoreCase("equipped_namecolor") && plugin.isModuleEnabled("namecolor")) {
            if (plugin.getNickManager().isNicked(uuid)) return "";

            String colorId = plugin.getNameColorManager().getEquipped(uuid);
            if (colorId == null) return "";

            YamlConfiguration nCfg = plugin.getConfigManager().nameColorMenuConfig;
            org.bukkit.configuration.ConfigurationSection colorNode = nCfg.getConfigurationSection("name-colors." + colorId);
            
            if (colorNode != null) {
                if (offlinePlayer.isOnline() && offlinePlayer.getPlayer() != null) {
                    Player p = offlinePlayer.getPlayer();
                    boolean hasPerm = false;
                    if (colorNode.getInt("price", -1) == 0) {
                        hasPerm = true;
                    } else if (p.hasPermission("bharatcore.namecolor." + colorId) || p.hasPermission("bharatcore.namecolor.*")) {
                        hasPerm = true;
                    }
                    if (!hasPerm) return "";
                }
                return colorNode.getString("tag-string", "");
            }
            return "";
        }

        // %bharatcore_colored_name%, %bharatcore_player%, %bharatcore_player_name%
        if (identifier.equalsIgnoreCase("colored_name") || identifier.equalsIgnoreCase("player") || identifier.equalsIgnoreCase("player_name")) {
            String nick = plugin.getNickManager().getNick(uuid);
            if (nick != null) return nick;
            
            if (!plugin.isModuleEnabled("namecolor")) return offlinePlayer.getName();
            
            String colorId = plugin.getNameColorManager().getEquipped(uuid);
            if (colorId == null) return offlinePlayer.getName();

            YamlConfiguration nCfg = plugin.getConfigManager().nameColorMenuConfig;
            org.bukkit.configuration.ConfigurationSection colorNode = nCfg.getConfigurationSection("name-colors." + colorId);
            
            if (colorNode != null) {
                if (offlinePlayer.isOnline() && offlinePlayer.getPlayer() != null) {
                    Player p = offlinePlayer.getPlayer();
                    boolean hasPerm = false;
                    if (colorNode.getInt("price", -1) == 0) {
                        hasPerm = true;
                    } else if (p.hasPermission("bharatcore.namecolor." + colorId) || p.hasPermission("bharatcore.namecolor.*")) {
                        hasPerm = true;
                    }
                    if (!hasPerm) return offlinePlayer.getName();
                }
                String tag = colorNode.getString("tag-string", "");
                return !tag.isEmpty() ? tag + offlinePlayer.getName() : offlinePlayer.getName();
            }
            return offlinePlayer.getName();
        }

        // %bharatcore_is_nicked%
        if (identifier.equalsIgnoreCase("is_nicked")) {
            return String.valueOf(plugin.getNickManager().isNicked(uuid));
        }

        // %bharatcore_is_vanished%
        if (identifier.equalsIgnoreCase("is_vanished")) {
            return String.valueOf(plugin.getStaffManager().isVanished(uuid));
        }

        // %bharatcore_online% — visible player count (excludes vanished staff)
        if (identifier.equalsIgnoreCase("online")) {
            long visible = Bukkit.getOnlinePlayers().stream()
                    .filter(p -> !plugin.getStaffManager().isVanished(p.getUniqueId()))
                    .count();
            return String.valueOf(visible);
        }

        // %bharatcore_max_players%
        if (identifier.equalsIgnoreCase("max_players")) {
            return String.valueOf(Bukkit.getMaxPlayers());
        }


        // %bharatcore_homes_count%
        if (identifier.equalsIgnoreCase("homes_count") && plugin.isModuleEnabled("homes")) {
            return String.valueOf(plugin.getHomesManager().getHomes(uuid).size());
        }

        // --- Team Top-N Leaderboards ---
        if (identifier.toLowerCase().startsWith("team_top_") && plugin.isModuleEnabled("teams")) {
            String[] parts = identifier.split("_");
            if (parts.length >= 4) {
                try {
                    int rank = Integer.parseInt(parts[2]);
                    String field = parts[3];
                    List<Team> top = plugin.getTeamManager().getTopTeams();
                    if (rank > 0 && rank <= top.size()) {
                        Team t = top.get(rank - 1);
                        switch (field.toLowerCase()) {
                            case "name": return t.getName();
                            case "score": return String.format("%.0f", plugin.getTeamManager().calculateTeamScore(t));
                            case "kills": return String.valueOf(t.getKills());
                            case "deaths": return String.valueOf(t.getDeaths());
                            case "level": return String.valueOf(t.getLevel());
                            case "members": return String.valueOf(t.getRoles().size());
                            case "bank": return String.format("%.2f", t.getBalance());
                            case "leader": 
                                OfflinePlayer ldr = Bukkit.getOfflinePlayer(t.getLeader());
                                return ldr.getName() != null ? ldr.getName() : "?";
                        }
                    }
                } catch (NumberFormatException ignored) {}
                return "";
            }
        }

        // --- Team Statistics ---
        if (plugin.isModuleEnabled("teams")) {
            Team team = plugin.getTeamManager().getTeam(uuid);
            
            // %bharatcore_team_name% or %bharatcore_teams_name%
            if (identifier.equalsIgnoreCase("team_name") || identifier.equalsIgnoreCase("teams_name")) {
                return team != null ? team.getName() : "No Team";
            }
            // %bharatcore_team_prefix% or %bharatcore_teams_prefix%
            if (identifier.equalsIgnoreCase("team_prefix") || identifier.equalsIgnoreCase("teams_prefix")) {
                return team != null ? "<neutral>[" + team.getTeamColor() + team.getName() + "<neutral>] " : "";
            }
            // %bharatcore_team_leader% or %bharatcore_teams_leader%
            if (identifier.equalsIgnoreCase("team_leader") || identifier.equalsIgnoreCase("teams_leader")) {
                return team != null ? Bukkit.getOfflinePlayer(team.getLeader()).getName() : "None";
            }
            // %bharatcore_team_count% or %bharatcore_teams_count%
            if (identifier.equalsIgnoreCase("team_count") || identifier.equalsIgnoreCase("teams_count")) {
                return team != null ? String.valueOf(team.getRoles().size()) : "0";
            }
            // %bharatcore_team_level% or %bharatcore_teams_level%
            if (identifier.equalsIgnoreCase("team_level") || identifier.equalsIgnoreCase("teams_level")) {
                return team != null ? String.valueOf(team.getLevel()) : "0";
            }

            // %bharatcore_money%
            if (identifier.equalsIgnoreCase("money")) {
                return String.format("%.2f", plugin.getEconomyManager().getBalance(uuid));
            }

            // %bharatcore_money_formatted%
            if (identifier.equalsIgnoreCase("money_formatted")) {
                return plugin.getEconomyManager().format(plugin.getEconomyManager().getBalance(uuid));
            }
            // %bharatcore_team_level_progress%
            if (identifier.equalsIgnoreCase("team_level_progress")) {
                return team != null ? String.valueOf(team.getLevel()) : "0";
            }
            // %bharatcore_team_balance%
            if (identifier.equalsIgnoreCase("team_balance")) {
                return team != null ? String.format("%.2f", team.getBalance()) : "0";
            }
            // %bharatcore_team_kills%
            if (identifier.equalsIgnoreCase("team_kills")) {
                return team != null ? String.valueOf(team.getKills()) : "0";
            }
            // %bharatcore_team_deaths%
            if (identifier.equalsIgnoreCase("team_deaths")) {
                return team != null ? String.valueOf(team.getDeaths()) : "0";
            }
            // %bharatcore_team_kd%
            if (identifier.equalsIgnoreCase("team_kd")) {
                double kd = team == null ? 0 : (team.getDeaths() == 0 ? team.getKills() : (double) team.getKills() / team.getDeaths());
                return String.format("%.2f", kd);
            }
            // %bharatcore_team_role%
            if (identifier.equalsIgnoreCase("team_role")) {
                return team != null ? team.getRole(uuid).name() : "NONE";
            }
            // %bharatcore_team_score%
            if (identifier.equalsIgnoreCase("team_score")) {
                return team != null ? String.format("%.0f", plugin.getTeamManager().calculateTeamScore(team)) : "0";
            }
            // %bharatcore_team_rank%
            if (identifier.equalsIgnoreCase("team_rank")) {
                if (team == null) return "—";
                List<Team> top = plugin.getTeamManager().getTopTeams();
                int rank = top.indexOf(team) + 1;
                return rank > 0 ? String.valueOf(rank) : "—";
            }

            // --- PERSONAL STATS ---
            PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
            // %bharatcore_kills%
            if (identifier.equalsIgnoreCase("kills")) {
                return profile != null ? String.valueOf(profile.getKills()) : "0";
            }
            // %bharatcore_deaths%
            if (identifier.equalsIgnoreCase("deaths")) {
                return profile != null ? String.valueOf(profile.getDeaths()) : "0";
            }
            // %bharatcore_kd%
            if (identifier.equalsIgnoreCase("kd")) {
                double kd = profile == null ? 0 : (profile.getDeaths() == 0 ? profile.getKills() : (double) profile.getKills() / profile.getDeaths());
                return String.format("%.2f", kd);
            }

            // --- JAIL ---
            if (identifier.startsWith("jail_recent_") && plugin.isModuleEnabled("jail")) {
                try {
                    int num = Integer.parseInt(identifier.replace("jail_recent_", ""));
                    java.util.List<com.sryel.bharatcore.manager.JailManager.JailedPlayer> recent = new java.util.ArrayList<>(plugin.getJailManager().getJailedPlayers());
                    recent.sort((a, b) -> Long.compare(b.jailedAt, a.jailedAt));
                    
                    if (num > 0 && num <= recent.size()) {
                        com.sryel.bharatcore.manager.JailManager.JailedPlayer jp = recent.get(num - 1);
                        String name = Bukkit.getOfflinePlayer(jp.uuid).getName();
                        if (name == null) name = "Unknown";
                        
                        int count = plugin.getJailManager().getJailCount(jp.uuid);
                        long secLeft = jp.timeLeft / 1000;
                        long totalSec = jp.initialTime / 1000;
                        
                        String timeLeft = formatShortTime(secLeft);
                        String totalTime = formatShortTime(totalSec);
                        
                        String reason = jp.reason != null ? jp.reason : "Unknown";
                        if (reason.length() > 10) reason = reason.substring(0, 10);
                        
                        return count + "x " + name + " - " + timeLeft + "/" + totalTime + " - " + reason;
                    } else {
                        return "None";
                    }
                } catch (Exception e) {
                    return "Invalid Number";
                }
            }
            if (identifier.equalsIgnoreCase("jail_title") && plugin.isModuleEnabled("jail")) {
                int count = plugin.getJailManager().getJailCount(uuid);
                if (count >= 10) return "\u00264[Most Wanted]";
                if (count >= 6) return "<error>[Mob Boss]";
                if (count >= 3) return "<primary>[Thief]";
                if (count >= 1) return "<warning>[Pickpocket]";
                return "";
            }

            // --- HOMES ---
            // %bharatcore_homes_count%
            if (identifier.equalsIgnoreCase("homes_count")) {
                return String.valueOf(plugin.getHomesManager().getHomesCount(uuid));
            }
            // %bharatcore_homes_limit%
            if (identifier.equalsIgnoreCase("homes_limit")) {
                Player onlinePlayer = offlinePlayer.getPlayer();
                return onlinePlayer != null ? String.valueOf(plugin.getHomesManager().getMaxHomes(onlinePlayer)) : "1";
            }

            // --- COSMETICS ---
            // %bharatcore_tag%
            if (identifier.equalsIgnoreCase("tag")) {
                return profile != null && profile.getActiveTag() != null ? profile.getActiveTag() : "";
            }
            // %bharatcore_nick%
            if (identifier.equalsIgnoreCase("nick")) {
                return profile != null && profile.getNickname() != null ? profile.getNickname() : offlinePlayer.getName();
            }
        }

        // --- Combat & Profile Statistics ---
        if (plugin.getProfileManager() != null) {
            PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
            if (profile == null) return "0";

            if (identifier.equalsIgnoreCase("kills")) return String.valueOf(profile.getKills());
            if (identifier.equalsIgnoreCase("deaths")) return String.valueOf(profile.getDeaths());
            if (identifier.equalsIgnoreCase("kdr")) {
                if (profile.getDeaths() == 0) return String.format("%.2f", (double) profile.getKills());
                return String.format("%.2f", (double) profile.getKills() / profile.getDeaths());
            }
            if (identifier.equalsIgnoreCase("playtime")) return String.valueOf(profile.getPlaytimeSeconds());
            if (identifier.equalsIgnoreCase("playtime_formatted")) {
                long totalSeconds = profile.getPlaytimeSeconds();
                long hours = totalSeconds / 3600;
                long minutes = (totalSeconds % 3600) / 60;
                return hours + "h " + minutes + "m";
            }
            if (identifier.equalsIgnoreCase("balance")) {
                return String.format("%.2f", profile.getBalance());
            }
            if (identifier.equalsIgnoreCase("balance_formatted")) {
                return plugin.getEconomyManager().format(profile.getBalance());
            }
            if (identifier.equalsIgnoreCase("shards_balance")) {
                return String.format("%.2f", profile.getShards());
            }
            if (identifier.equalsIgnoreCase("shards_formatted") || identifier.equalsIgnoreCase("shards")) {
                return plugin.getShardsManager().format(profile.getShards());
            }
            if (identifier.equalsIgnoreCase("shards_raw")) {
                return String.valueOf(profile.getShards());
            }

            if (identifier.equalsIgnoreCase("afk_session")) {
                return String.format("%.2f", plugin.getAfkZoneManager().getSessionEarnings(uuid));
            }

            if (identifier.equalsIgnoreCase("afk_session_formatted")) {
                return plugin.getShardsManager().format(plugin.getAfkZoneManager().getSessionEarnings(uuid));
            }

            // %bharatcore_meta_<key>%
            if (identifier.toLowerCase().startsWith("meta_")) {
                String key = identifier.substring(5);
                String val = profile.getMetadata(key);
                return val != null ? val : "";
            }

            // %bharatcore_has_meta_<key>_<value>%
            if (identifier.toLowerCase().startsWith("has_meta_")) {
                String sub = identifier.substring(9);
                String[] parts = sub.split("_", 2);
                if (parts.length == 2) {
                    String key = parts[0];
                    String expected = parts[1];
                    String actual = profile.getMetadata(key);
                    return String.valueOf(expected.equalsIgnoreCase(actual));
                }
            }
        }

        // Support %bharatcore_coins%, %bharatcore_balance%, %bharatcore_bmc_coins%
        String lowerId = identifier.toLowerCase();
        if (lowerId.equals("coins") || lowerId.equals("balance") || lowerId.equals("amount")
                || lowerId.equals("bmc_coins") || lowerId.equals("bmc_balance")
                || lowerId.equals("coins_formatted") || lowerId.equals("balance_formatted")) {
            String param = lowerId.startsWith("bmc_") ? lowerId.substring(4) : lowerId;
            return new com.sryel.bharatcore.hooks.BMCPlaceholderExpansion(plugin, "bmc").onRequest(offlinePlayer, param);
        }

        return null;
    }

    // -------------------------------------------------------------------------
    // Relational placeholder: %rel_bharatcore_display_name%
    //
    // TAB plugin calls this with:
    //   one = the player being shown in the tablist (subject)
    //   two = the viewer (player looking at the tab)
    //
    // Staff viewers (bharatcore.staff / .admin / .staff.whois) see:
    //   Shadow (RealName)
    // All other viewers see:
    //   Shadow    (or RealName if not nicked)
    //
    // Configure TAB's tablist-name format to use this placeholder:
    //   tablist-name: "%rel_bharatcore_display_name%"
    // -------------------------------------------------------------------------
    @Override
    public String onPlaceholderRequest(Player one, Player two, @NotNull String identifier) {
        if (!identifier.equalsIgnoreCase("display_name")) return null;
        if (one == null || two == null) return null;

        // TAB convention: one = subject (shown in tab), two = viewer
        Player subject = one;
        Player viewer  = two;

        boolean isNicked = plugin.getNickManager().isNicked(subject.getUniqueId());
        String nick      = plugin.getNickManager().getNick(subject.getUniqueId());
        String realName  = subject.getName();

        boolean viewerIsStaff = viewer.hasPermission("bharatcore.staff")
                || viewer.hasPermission("bharatcore.admin")
                || viewer.hasPermission("bharatcore.staff.whois");

        if (isNicked && nick != null) {
            if (viewerIsStaff) {
                // Staff see: Shadow (RealName)
                return "<gray>" + nick + " <dark_gray>(<white>" + realName + "<dark_gray>)";
            } else {
                return "<gray>" + nick;
            }
        }
        return "<gray>" + realName;
    }
}
