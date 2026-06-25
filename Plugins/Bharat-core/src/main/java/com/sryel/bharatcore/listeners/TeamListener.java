package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.TeamManager;
import com.sryel.bharatcore.model.Team;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.TeamGUI;
import com.sryel.bharatcore.utils.SchedulerUtil;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class TeamListener implements Listener {

    private final BharatCore plugin;
    private final TeamManager manager;
    private final NamespacedKey ACTION_KEY;
    private final NamespacedKey DATA_KEY;

    private static final Map<UUID, Long> pendingTeamCreation = new ConcurrentHashMap<>();
    private static final Map<UUID, Long> pendingTeamInvite = new ConcurrentHashMap<>();
    private static final Map<UUID, Long> pendingTeamRename = new ConcurrentHashMap<>();
    private static final Map<UUID, Long> pendingAllyRequest = new ConcurrentHashMap<>();

    @EventHandler
    public void onPlayerQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        pendingTeamCreation.remove(uuid);
        pendingTeamInvite.remove(uuid);
        pendingTeamRename.remove(uuid);
        pendingAllyRequest.remove(uuid);
        manager.clearAllInvites(uuid); // Clear memory leak
    }


    public TeamListener(BharatCore plugin) {
        this.plugin = plugin;
        this.manager = plugin.getTeamManager();
        this.ACTION_KEY = new NamespacedKey(plugin, "team_action");
        this.DATA_KEY = new NamespacedKey(plugin, "team_data");
    }

    public static void startTeamNameInput(Player player) {
        pendingTeamCreation.put(player.getUniqueId(), System.currentTimeMillis() + 30_000);
    }
    public static void startTeamInviteInput(Player player) {
        pendingTeamInvite.put(player.getUniqueId(), System.currentTimeMillis() + 30_000);
    }
    public static void startTeamRenameInput(Player player) {
        pendingTeamRename.put(player.getUniqueId(), System.currentTimeMillis() + 30_000);
    }
    public static void startAllyRequestInput(Player player, Team team) {
        pendingAllyRequest.put(player.getUniqueId(), System.currentTimeMillis() + 30_000);
    }

    private static boolean isPending(UUID uuid, Map<UUID, Long> map) {
        Long expiry = map.get(uuid);
        if (expiry == null) return false;
        if (System.currentTimeMillis() > expiry) {
            map.remove(uuid);
            return false;
        }
        return true;
    }

    @EventHandler
    public void onPvp(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player victim)) return;

        Player attacker = null;
        if (event.getDamager() instanceof Player p) {
            attacker = p;
        } else if (event.getDamager() instanceof Projectile proj && proj.getShooter() instanceof Player p) {
            attacker = p;
        }

        if (attacker == null || attacker == victim) return;

        Team teamA = manager.getTeam(attacker.getUniqueId());
        Team teamV = manager.getTeam(victim.getUniqueId());

        // --- Same-team PvP protection ---
        if (teamA != null && teamV != null && teamA.getLeader().equals(teamV.getLeader())) {
            if (!teamA.isFriendlyFire()) {
                event.setCancelled(true);
                CC.send(attacker, "&cSafe PvP is ON. You cannot damage your teammates.");
            }
            return; // No need to check allies if same team
        }

        // --- Allied-team PvP protection ---
        if (manager.areAllied(attacker.getUniqueId(), victim.getUniqueId())) {
            event.setCancelled(true);
            CC.send(attacker, "&6[Allies] &cYou cannot damage allied team members!");
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onChatInput(AsyncChatEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        
        boolean creating = isPending(uuid, pendingTeamCreation);
        boolean inviting = isPending(uuid, pendingTeamInvite);
        boolean renaming = isPending(uuid, pendingTeamRename);
        boolean requestingAlly = isPending(uuid, pendingAllyRequest);

        if (!creating && !inviting && !renaming && !requestingAlly) return;
        
        event.setCancelled(true);
        String input = PlainTextComponentSerializer.plainText().serialize(event.message()).trim();
        
        if (input.equalsIgnoreCase("cancel")) {
            pendingTeamCreation.remove(uuid);
            pendingTeamInvite.remove(uuid);
            pendingTeamRename.remove(uuid);
            pendingAllyRequest.remove(uuid);
            CC.send(player, "&cAction cancelled.");
            return;
        }

        String prefix = plugin.getConfig().getString("team-settings.prefix", "&8» ");

        Team team = manager.getTeam(uuid);

        if (creating) {
            pendingTeamCreation.remove(uuid);
            if (validateName(player, input, prefix)) {
                SchedulerUtil.runAsync(() -> {
                    manager.createTeam(player.getUniqueId(), input);
                    SchedulerUtil.runSync(() -> {
                        CC.send(player, prefix + "&aTeam '&f" + input + "&a' created! You are the leader.");
                        CC.send(player, prefix + "&7Use &f/team &7to view your team.");
                    });
                });
            }
        } else if (inviting) {
            pendingTeamInvite.remove(uuid);
            if (team != null && team.isModerator(uuid)) {
                Player target = org.bukkit.Bukkit.getPlayer(input);
                if (target == null) {
                    CC.send(player, prefix + "&cPlayer not found.");
                } else {
                    manager.invitePlayer(team.getLeader(), target.getUniqueId());
                    CC.send(player, prefix + "&aInvited &f" + target.getName() + " &ato the team.");
                    CC.send(target, prefix + "&aYou have been invited to team &f" + team.getName() + "&a!");
                    CC.send(target, prefix + "&7Use &f/team accept " + team.getName() + " &7to join.");
                }
            }
        } else if (renaming) {
            pendingTeamRename.remove(uuid);
            if (team != null && team.getLeader().equals(uuid)) {
                if (validateName(player, input, prefix)) {
                    team.setName(input);
                    CC.send(player, prefix + "&aTeam renamed to &f" + input + "&a.");
                }
            }
        } else if (requestingAlly) {
            pendingAllyRequest.remove(uuid);
            if (team != null && team.getLeader().equals(uuid)) {
                Team targetTeam = manager.getTeamByName(input);
                if (targetTeam == null) {
                    CC.send(player, prefix + "&cTeam '&f" + input + "&c' not found.");
                } else if (targetTeam.getName().equalsIgnoreCase(team.getName())) {
                    CC.send(player, prefix + "&cYou cannot ally with your own team.");
                } else if (team.isAlly(targetTeam.getLeader())) {
                    CC.send(player, prefix + "&cYou are already allied with &f" + targetTeam.getName() + "&c.");
                } else {
                    manager.requestAlly(team.getLeader(), targetTeam.getLeader());
                    CC.send(player, prefix + "&aSent an ally request to &f" + targetTeam.getName() + "&a!");
                    targetTeam.broadcast(prefix + "&e&lALLY REQUEST! &f" + team.getName() + " &ewants to form an alliance!");
                    targetTeam.broadcast(prefix + "&7Use &a/team ally accept " + team.getName() + " &7or &cdeny&7.");
                }
            }
        }
    }

    private boolean validateName(Player player, String name, String prefix) {
        String regex = plugin.getConfig().getString("team-settings.name-regex", "^[a-zA-Z]+$");
        int maxLength = plugin.getConfig().getInt("team-settings.max-name-length", 12);

        if (!name.matches(regex)) {
            CC.send(player, prefix + "&cInvalid name! Only letters allowed (A-Z).");
            return false;
        }
        if (name.length() > maxLength) {
            CC.send(player, prefix + "&cTeam name cannot exceed " + maxLength + " characters.");
            return false;
        }
        for (String word : plugin.getConfigManager().teamForbiddenWords) {
            if (name.toLowerCase().contains(word.toLowerCase())) {
                CC.send(player, prefix + "&cThat name contains a forbidden word.");
                return false;
            }
        }
        if (manager.getTeamByName(name) != null) {
            CC.send(player, prefix + "&cThat team name is already taken!");
            return false;
        }
        return true;
    }

    @EventHandler
    public void onGuiClick(InventoryClickEvent event) {
        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        PersistentDataContainer pdc = item.getItemMeta().getPersistentDataContainer();
        if (!pdc.has(ACTION_KEY, PersistentDataType.STRING)) return;

        event.setCancelled(true);
        Player p = (Player) event.getWhoClicked();
        String action = pdc.get(ACTION_KEY, PersistentDataType.STRING);
        String data = pdc.get(DATA_KEY, PersistentDataType.STRING);

        if (action == null || action.equals("none")) return;

        switch (action) {
            case "open_list" -> {
                int page = data != null ? Integer.parseInt(data) : 1;
                TeamGUI.openTeamList(p, plugin, page);
            }
            case "view_team" -> {
                Team team = manager.getTeamByName(data);
                if (team != null) TeamGUI.openTeamInfo(p, team);
            }
            case "create_warp" -> {
                p.closeInventory();
                CC.send(p, "\n<#00fbff><bold>CREATE WARP</bold>\n<gray>Type <white>/team setwarp <name> <gray>in chat to set a warp here!\n");
            }
            case "create_home" -> {
                p.closeInventory();
                CC.send(p, "\n<#00fbff><bold>CREATE HOME</bold>\n<gray>Type <white>/team sethome <name> <gray>in chat to set a home here!\n");
            }
            case "manage_member" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && team.isModerator(p.getUniqueId()) && data != null) {
                    UUID targetId = UUID.fromString(data);
                    if (targetId.equals(team.getLeader())) {
                        CC.send(p, "&cYou cannot manage the leader.");
                        return;
                    }
                    if (event.isRightClick()) {
                        TeamGUI.openMemberStats(p, team, targetId);
                    } else {
                        TeamGUI.openMemberManager(p, team, targetId);
                    }
                }
            }
            case "promote_member" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && team.isModerator(p.getUniqueId()) && data != null) {
                    UUID targetId = UUID.fromString(data);
                    com.sryel.bharatcore.model.TeamRole pRole = team.getRole(p.getUniqueId());
                    com.sryel.bharatcore.model.TeamRole tRole = team.getRole(targetId);
                    if (pRole.getWeight() > 2 && pRole.getWeight() > tRole.getWeight()) {
                        com.sryel.bharatcore.model.TeamRole nextRole = null;
                        if (tRole == com.sryel.bharatcore.model.TeamRole.MEMBER) nextRole = com.sryel.bharatcore.model.TeamRole.MODERATOR;
                        else if (tRole == com.sryel.bharatcore.model.TeamRole.MODERATOR && pRole.getWeight() > com.sryel.bharatcore.model.TeamRole.ADMIN.getWeight()) nextRole = com.sryel.bharatcore.model.TeamRole.ADMIN;
                        
                        if (nextRole != null) {
                            team.addMember(targetId, nextRole);
                            manager.syncMemberRole(team.getLeader(), targetId, nextRole);
                            CC.send(p, "&aPromoted &f" + org.bukkit.Bukkit.getOfflinePlayer(targetId).getName() + "&a to &e" + nextRole.name());
                            TeamGUI.openMemberManager(p, team, targetId);
                        } else {
                            CC.send(p, "&cYou cannot promote this member any higher.");
                        }
                    } else {
                        CC.send(p, "&cYou don't have permission to promote this member.");
                    }
                }
            }
            case "demote_member" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && team.isModerator(p.getUniqueId()) && data != null) {
                    UUID targetId = UUID.fromString(data);
                    com.sryel.bharatcore.model.TeamRole pRole = team.getRole(p.getUniqueId());
                    com.sryel.bharatcore.model.TeamRole tRole = team.getRole(targetId);
                    if (pRole.getWeight() > 2 && pRole.getWeight() > tRole.getWeight()) {
                        com.sryel.bharatcore.model.TeamRole prevRole = null;
                        if (tRole == com.sryel.bharatcore.model.TeamRole.ADMIN) prevRole = com.sryel.bharatcore.model.TeamRole.MODERATOR;
                        else if (tRole == com.sryel.bharatcore.model.TeamRole.MODERATOR) prevRole = com.sryel.bharatcore.model.TeamRole.MEMBER;
                        
                        if (prevRole != null) {
                            team.addMember(targetId, prevRole);
                            manager.syncMemberRole(team.getLeader(), targetId, prevRole);
                            CC.send(p, "&aDemoted &f" + org.bukkit.Bukkit.getOfflinePlayer(targetId).getName() + "&a to &e" + prevRole.name());
                            TeamGUI.openMemberManager(p, team, targetId);
                        } else {
                            CC.send(p, "&cThis member is already at the lowest rank.");
                        }
                    } else {
                        CC.send(p, "&cYou don't have permission to demote this member.");
                    }
                }
            }
            case "transfer_leader" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && team.getLeader().equals(p.getUniqueId()) && data != null) {
                    UUID targetId = UUID.fromString(data);
                    manager.transferLeadership(team, targetId);
                    CC.send(p, "&aOwnership successfully transferred to &f" + org.bukkit.Bukkit.getOfflinePlayer(targetId).getName());
                    TeamGUI.openTeamInfo(p, manager.getTeam(targetId));
                }
            }
            case "kick_member" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && team.isModerator(p.getUniqueId()) && data != null) {
                    UUID targetId = UUID.fromString(data);
                    com.sryel.bharatcore.model.TeamRole pRole = team.getRole(p.getUniqueId());
                    com.sryel.bharatcore.model.TeamRole tRole = team.getRole(targetId);
                    if (pRole.getWeight() > tRole.getWeight()) {
                        manager.removeMember(team, targetId);
                        CC.send(p, "&aKicked &f" + org.bukkit.Bukkit.getOfflinePlayer(targetId).getName() + " &afrom the team.");
                        TeamGUI.openTeamInfo(p, team);
                    } else {
                        CC.send(p, "&cYou cannot kick someone with an equal or higher role!");
                    }
                }
            }
            case "view_stats" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && data != null) {
                    UUID targetId = UUID.fromString(data);
                    TeamGUI.openMemberStats(p, team, targetId);
                }
            }
            case "open_homes" -> {
                Team team = manager.getTeamByName(data);
                if (team != null) {
                    if (event.isRightClick() && team.isModerator(p.getUniqueId())) {
                        if (team.getHomes().size() >= team.getMaxHomes() && team.getHome("home") == null) {
                            CC.send(p, "&cYour team has reached the maximum number of homes (" + team.getMaxHomes() + ").");
                            return;
                        }
                        team.setHome("home", p.getLocation());
                        CC.send(p, "&aTeam default home set to your current location!");
                        TeamGUI.openTeamInfo(p, team);
                    } else if (event.isLeftClick()) {
                        if (!team.isMember(p.getUniqueId())) {
                            CC.send(p, "&cYou must be a member of this team to view homes.");
                            return;
                        }
                        TeamGUI.openTeamHomes(p, team);
                    }
                }
            }
            case "open_warps" -> {
                Team team = manager.getTeamByName(data);
                if (team != null) {
                    if (!team.isMember(p.getUniqueId())) {
                        CC.send(p, "&cYou must be a member of this team to view warps.");
                        return;
                    }
                    TeamGUI.openTeamWarps(p, team);
                }
            }
            case "warp_action" -> {
                String[] parts = data.split(":");
                Team team = manager.getTeamByName(parts[0]);
                if (team != null) {
                    String warpName = parts[1];
                    if (event.isRightClick() && team.isModerator(p.getUniqueId())) {
                        team.removeWarp(warpName);
                        CC.send(p, "&aDeleted warp '&e" + warpName + "&a'.");
                        TeamGUI.openTeamWarps(p, team);
                    } else if (event.isLeftClick()) {
                        org.bukkit.Location loc = team.getWarp(warpName);
                        if (loc != null) {
                            p.teleportAsync(loc).thenAccept(success -> {
                                if (success) CC.send(p, "&aTeleported to team warp '&e" + warpName + "&a'.");
                                else CC.send(p, "&cFailed to teleport to team warp.");
                            });
                        }
                    }
                }
            }
            case "home_action" -> {
                String[] parts = data.split(":");
                Team team = manager.getTeamByName(parts[0]);
                if (team != null) {
                    String homeName = parts[1];
                    if (event.isRightClick() && team.isModerator(p.getUniqueId())) {
                        team.removeHome(homeName);
                        CC.send(p, "&aDeleted home '&e" + homeName + "&a'.");
                        TeamGUI.openTeamHomes(p, team);
                    } else if (event.isLeftClick()) {
                        org.bukkit.Location loc = team.getHome(homeName);
                        if (loc != null) {
                            p.teleportAsync(loc).thenAccept(success -> {
                                if (success) CC.send(p, "&aTeleported to team home '&e" + homeName + "&a'.");
                                else CC.send(p, "&cFailed to teleport to team home.");
                            });
                        }
                    }
                }
            }
            case "leave_team" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.isMember(p.getUniqueId())) {
                    manager.removeMember(team, p.getUniqueId());
                    CC.send(p, "&aYou have successfully left the team.");
                    p.closeInventory();
                }
            }
            case "disband_team" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    TeamGUI.openDisbandConfirmation(p, team);
                }
            }
            case "disband_team_confirmed" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    manager.disbandTeam(team.getLeader());
                    CC.send(p, "&c&lTEAM DISBANDED! &7Your team and its data have been removed.");
                    p.closeInventory();
                }
            }
            case "create_team" -> {
                p.closeInventory();
                startTeamNameInput(p);
                CC.send(p, "\n<#00fbff><bold>CREATE TEAM</bold>\n<gray>Type your team name in chat. <#666666>(Letters only, max 12)\n<gray>Type <white>cancel <gray>to abort.\n");
            }
            case "invite_player" -> {
                p.closeInventory();
                startTeamInviteInput(p);
                CC.send(p, "\n<#00fbff><bold>INVITE PLAYER</bold>\n<gray>Type the player's exact name in chat.\n<gray>Type <white>cancel <gray>to abort.\n");
            }
            case "rename_team" -> {
                p.closeInventory();
                startTeamRenameInput(p);
                CC.send(p, "\n<#00fbff><bold>RENAME TEAM</bold>\n<gray>Type your new team name in chat. <#666666>(Letters only, max 12)\n<gray>Type <white>cancel <gray>to abort.\n");
            }
            case "toggle_pvp" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.isModerator(p.getUniqueId())) {
                    team.setFriendlyFire(!team.isFriendlyFire());
                    team.setDirty(true);
                    TeamGUI.openTeamInfo(p, team);
                }
            }
            case "toggle_access" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    team.setOpen(!team.isOpen());
                    team.setDirty(true);
                    TeamGUI.openTeamInfo(p, team);
                }
            }
            case "open_ec" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.isMember(p.getUniqueId())) {
                    p.closeInventory();
                    p.performCommand("team ec");
                }
            }
            case "open_upgrades" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.isModerator(p.getUniqueId())) {
                    TeamGUI.openTeamProgression(p, team);
                }
            }
            case "rank_up" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    com.sryel.bharatcore.model.TeamLevel nextLevel = plugin.getConfigManager().teamLevels.get(team.getLevel() + 1);
                    if (nextLevel == null) {
                        CC.send(p, "&cYour team is already at max level!");
                        return;
                    }
                    
                    if (team.getTotalMobsKilled() < nextLevel.getReqMobsKilled() ||
                        team.getTotalBlocksBroken() < nextLevel.getReqBlocksBroken() ||
                        team.getKills() < nextLevel.getReqPlayerKills()) {
                        CC.send(p, "&cYou have not met all the task requirements to rank up!");
                        return;
                    }
                    
                    // Deduct Shards and Eco
                    if (team.getBalance() < nextLevel.getCostShards()) {
                        CC.send(p, "&cYour Team Bank does not have enough Shards to rank up!");
                        return;
                    }
                    
                    if (plugin.getEconomyManager().getBalance(p.getUniqueId()) < nextLevel.getCostEco()) {
                        CC.send(p, "&cYou do not have enough money to rank up the team! ($" + nextLevel.getCostEco() + ")");
                        return;
                    }
                    
                    // Charge
                    team.withdraw(nextLevel.getCostShards());
                    plugin.getEconomyManager().withdraw(p.getUniqueId(), nextLevel.getCostEco());
                    
                    // Level Up
                    team.addLevel();
                    team.broadcast("&b&lTEAM RANK UP! &7Your team is now Level &f" + team.getLevel() + "&7!");
                    manager.addLog(team, "[Upgrades] " + p.getName() + " ranked the team up to level " + team.getLevel());
                    
                    TeamGUI.openTeamProgression(p, team);
                } else {
                    CC.send(p, "&cOnly the Team Leader can Rank Up the team.");
                }
            }
            case "open_logs" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.isMember(p.getUniqueId())) {
                    TeamGUI.openTeamLogs(p, team);
                }
            }
            case "open_mailbox" -> {
                Team team = manager.getTeamByName(data);
                if (team != null) {
                    if (team.isMember(p.getUniqueId()) || p.hasPermission("bharatcore.admin")) {
                        TeamGUI.openMailbox(p, team);
                    }
                }
            }
            case "take_mailbox" -> {
                String[] parts = data.split(":");
                Team team = manager.getTeamByName(parts[0]);
                if (team != null && (team.isMember(p.getUniqueId()) || p.hasPermission("bharatcore.admin"))) {
                    int id = Integer.parseInt(parts[1]);
                    
                    ItemStack giveItem = item.clone();
                    org.bukkit.inventory.meta.ItemMeta meta = giveItem.getItemMeta();
                    if (meta != null && meta.hasLore()) {
                        java.util.List<String> lore = meta.getLore();
                        // Remove the 3 lines added by GUI
                        if (lore.size() >= 3) {
                            lore = lore.subList(0, lore.size() - 3);
                        }
                        meta.setLore(lore);
                        meta.getPersistentDataContainer().remove(ACTION_KEY);
                        meta.getPersistentDataContainer().remove(DATA_KEY);
                        giveItem.setItemMeta(meta);
                    }
                    
                    if (p.getInventory().firstEmpty() != -1) {
                        p.getInventory().addItem(giveItem);
                        manager.removeMailboxItem(id);
                        CC.send(p, "&aClaimed item from team mailbox!");
                        TeamGUI.openMailbox(p, team);
                    } else {
                        CC.send(p, "&cYour inventory is full!");
                    }
                }
            }
            case "open_color" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    TeamGUI.openTeamColor(p, team);
                }
            }
            case "open_allies" -> {
                Team team = manager.getTeamByName(data);
                if (team != null) {
                    TeamGUI.openTeamAllies(p, team);
                }
            }
            case "ally_action" -> {
                // data = allied team name
                Team myTeam     = manager.getTeam(p.getUniqueId());
                Team alliedTeam = manager.getTeamByName(data);
                if (myTeam == null || alliedTeam == null) return;

                if (event.isRightClick() && myTeam.getLeader().equals(p.getUniqueId())) {
                    // Break the alliance
                    manager.removeAlly(myTeam.getLeader(), alliedTeam.getLeader());
                    myTeam.broadcast(plugin.getConfig().getString("team-settings.prefix", "&8» ")
                            + "&cAlliance with &f" + alliedTeam.getName() + "&c has been broken.");
                    alliedTeam.broadcast(plugin.getConfig().getString("team-settings.prefix", "&8» ")
                            + "&c&lALLIANCE BROKEN! &f" + myTeam.getName() + "&c removed you as an ally.");
                    manager.addLog(myTeam, "[Diplomacy] " + p.getName() + " broke alliance with " + alliedTeam.getName());
                    manager.addLog(alliedTeam, "[Diplomacy] " + myTeam.getName() + " broke the alliance.");
                    // Refresh allies GUI
                    TeamGUI.openTeamAllies(p, myTeam);
                } else {
                    // Left-click: view allied team info
                    TeamGUI.openTeamInfo(p, alliedTeam);
                }
            }
            case "start_ally_request" -> {
                // Leader starts an ally request by typing in chat
                Team myTeam = manager.getTeamByName(data);
                if (myTeam == null || !myTeam.getLeader().equals(p.getUniqueId())) return;
                p.closeInventory();
                startAllyRequestInput(p, myTeam);
                CC.send(p, "\n<#00fbff><bold>SEND ALLY REQUEST</bold>\n<gray>Type the target team's name in chat.\n<gray>Type <white>cancel <gray>to abort.\n");
            }
            case "buy_slot" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    int maxExtraMembers = plugin.getConfig().getInt("team-settings.upgrade-max-members", 5);
                    if (team.getExtraSlots() >= maxExtraMembers) {
                        CC.send(p, "&cYour team has already purchased the maximum number of extra member slots.");
                        return;
                    }
                    int price = (team.getExtraSlots() + 1) * 100;
                    if (team.withdraw(price)) {
                        team.setExtraSlots(team.getExtraSlots() + 1);
                        manager.addLog(team, "[Upgrades] " + p.getName() + " purchased an extra slot for " + price + " Shards from Team Bank.");
                        CC.send(p, "&aSuccessfully purchased an extra team slot!");
                        TeamGUI.openTeamProgression(p, team);
                    } else {
                        CC.send(p, "&cNot enough Shards in Team Bank! (" + price + " required)");
                    }
                }
            }
            case "buy_ally_slot" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    int price = (team.getExtraAllies() + 1) * 250;
                    if (team.withdraw(price)) {
                        team.setExtraAllies(team.getExtraAllies() + 1);
                        manager.addLog(team, "[Upgrades] " + p.getName() + " purchased +1 Max Ally limit for " + price + " Shards from Team Bank.");
                        CC.send(p, "&aSuccessfully purchased an extra ally slot!");
                        TeamGUI.openTeamProgression(p, team);
                    } else {
                        CC.send(p, "&cNot enough Shards in Team Bank! (" + price + " required)");
                    }
                }
            }
            case "buy_home_slot" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    int maxExtraHomes = plugin.getConfig().getInt("team-settings.upgrade-max-homes", 2);
                    if (team.getExtraHomes() >= maxExtraHomes) {
                        CC.send(p, "&cYour team has already purchased the maximum number of extra homes.");
                        return;
                    }
                    int price = (team.getExtraHomes() + 1) * 150;
                    if (team.withdraw(price)) {
                        team.setExtraHomes(team.getExtraHomes() + 1);
                        manager.addLog(team, "[Upgrades] " + p.getName() + " purchased +1 Max Homes limit for " + price + " Shards from Team Bank.");
                        CC.send(p, "&aSuccessfully purchased an extra team home!");
                        TeamGUI.openTeamProgression(p, team);
                    } else {
                        CC.send(p, "&cNot enough Shards in Team Bank! (" + price + " required)");
                    }
                }
            }
            case "buy_warp_slot" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    int maxExtraWarps = plugin.getConfig().getInt("team-settings.upgrade-max-warps", 4);
                    if (team.getExtraWarps() >= maxExtraWarps) {
                        CC.send(p, "&cYour team has already purchased the maximum number of extra warps.");
                        return;
                    }
                    int price = (team.getExtraWarps() + 1) * 200;
                    if (team.withdraw(price)) {
                        team.setExtraWarps(team.getExtraWarps() + 1);
                        manager.addLog(team, "[Upgrades] " + p.getName() + " purchased +1 Max Warps limit for " + price + " Shards from Team Bank.");
                        CC.send(p, "&aSuccessfully purchased an extra team warp!");
                        TeamGUI.openTeamProgression(p, team);
                    } else {
                        CC.send(p, "&cNot enough Shards in Team Bank! (" + price + " required)");
                    }
                }
            }
            case "set_color" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    team.setTeamColor(data);
                    team.setDirty(true);
                    manager.addLog(team, "[System] " + p.getName() + " changed team color to " + data);
                    CC.send(p, "&aTeam color updated to " + data + " This Color&a.");
                    TeamGUI.openTeamProgression(p, team);
                }
            }
            case "close" -> p.closeInventory();
        }
    }

    @EventHandler
    public void onInventoryClose(InventoryCloseEvent event) {
        if (!(event.getPlayer() instanceof Player p)) return;
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) return;
        
        if (event.getInventory().equals(team.getEnderchest())) {
            team.setDirty(true);
            SchedulerUtil.runAsync(() -> manager.saveTeamSync(team));
        }
    }
}

