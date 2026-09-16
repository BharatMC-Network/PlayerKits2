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



    @EventHandler
    public void onPlayerQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        manager.clearAllInvites(uuid); // Clear memory leak
    }


    public TeamListener(BharatCore plugin) {
        this.plugin = plugin;
        this.manager = plugin.getTeamManager();
        this.ACTION_KEY = new NamespacedKey(plugin, "team_action");
        this.DATA_KEY = new NamespacedKey(plugin, "team_data");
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
                CC.send(attacker, "<error>Safe PvP is ON. You cannot damage your teammates.");
            }
            return; // No need to check allies if same team
        }

        // --- Allied-team PvP protection ---
        if (manager.areAllied(attacker.getUniqueId(), victim.getUniqueId())) {
            event.setCancelled(true);
            CC.send(attacker, "<primary>[Allies] <error>You cannot damage allied team members!");
        }
    }



    private boolean validateName(Player player, String name, String prefix) {
        String regex = plugin.getConfig().getString("team-settings.name-regex", "^[a-zA-Z]+$");
        int maxLength = plugin.getConfig().getInt("team-settings.max-name-length", 12);

        if (!name.matches(regex)) {
            CC.send(player, prefix + "<error>Invalid name! Only letters allowed (A-Z).");
            return false;
        }
        if (name.length() > maxLength) {
            CC.send(player, prefix + "<error>Team name cannot exceed " + maxLength + " characters.");
            return false;
        }
        for (String word : plugin.getConfigManager().teamForbiddenWords) {
            if (name.toLowerCase().contains(word.toLowerCase())) {
                CC.send(player, prefix + "<error>That name contains a forbidden word.");
                return false;
            }
        }
        if (manager.getTeamByName(name) != null) {
            CC.send(player, prefix + "<error>That team name is already taken!");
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
                com.sryel.bharatcore.utils.DialogManager.showTextInput(p, "Create Warp", "Warp Name:", "", (input) -> {
                    p.performCommand("team setwarp " + input);
                }, null);
            }
            case "create_home" -> {
                com.sryel.bharatcore.utils.DialogManager.showTextInput(p, "Create Home", "Home Name:", "", (input) -> {
                    p.performCommand("team sethome " + input);
                }, null);
            }
            case "manage_member" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && team.isModerator(p.getUniqueId()) && data != null) {
                    UUID targetId = UUID.fromString(data);
                    if (targetId.equals(team.getLeader())) {
                        CC.send(p, "<error>You cannot manage the leader.");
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
                            CC.send(p, "<success>Promoted <highlight>" + org.bukkit.Bukkit.getOfflinePlayer(targetId).getName() + "<success> to <warning>" + nextRole.name());
                            TeamGUI.openMemberManager(p, team, targetId);
                        } else {
                            CC.send(p, "<error>You cannot promote this member any higher.");
                        }
                    } else {
                        CC.send(p, "<error>You don't have permission to promote this member.");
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
                            CC.send(p, "<success>Demoted <highlight>" + org.bukkit.Bukkit.getOfflinePlayer(targetId).getName() + "<success> to <warning>" + prevRole.name());
                            TeamGUI.openMemberManager(p, team, targetId);
                        } else {
                            CC.send(p, "<error>This member is already at the lowest rank.");
                        }
                    } else {
                        CC.send(p, "<error>You don't have permission to demote this member.");
                    }
                }
            }
            case "transfer_leader" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && team.getLeader().equals(p.getUniqueId()) && data != null) {
                    UUID targetId = UUID.fromString(data);
                    manager.transferLeadership(team, targetId);
                    CC.send(p, "<success>Ownership successfully transferred to <highlight>" + org.bukkit.Bukkit.getOfflinePlayer(targetId).getName());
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
                        CC.send(p, "<success>Kicked <highlight>" + org.bukkit.Bukkit.getOfflinePlayer(targetId).getName() + " <success>from the team.");
                        TeamGUI.openTeamInfo(p, team);
                    } else {
                        CC.send(p, "<error>You cannot kick someone with an equal or higher role!");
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
                            CC.send(p, "<error>Your team has reached the maximum number of homes (" + team.getMaxHomes() + ").");
                            return;
                        }
                        team.setHome("home", p.getLocation());
                        CC.send(p, "<success>Team default home set to your current location!");
                        TeamGUI.openTeamInfo(p, team);
                    } else if (event.isLeftClick()) {
                        if (!team.isMember(p.getUniqueId())) {
                            CC.send(p, "<error>You must be a member of this team to view homes.");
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
                        CC.send(p, "<error>You must be a member of this team to view warps.");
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
                        CC.send(p, "<success>Deleted warp '<warning>" + warpName + "<success>'.");
                        TeamGUI.openTeamWarps(p, team);
                    } else if (event.isLeftClick()) {
                        org.bukkit.Location loc = team.getWarp(warpName);
                        if (loc != null) {
                            p.teleportAsync(loc).thenAccept(success -> {
                                if (success) CC.send(p, "<success>Teleported to team warp '<warning>" + warpName + "<success>'.");
                                else CC.send(p, "<error>Failed to teleport to team warp.");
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
                        CC.send(p, "<success>Deleted home '<warning>" + homeName + "<success>'.");
                        TeamGUI.openTeamHomes(p, team);
                    } else if (event.isLeftClick()) {
                        org.bukkit.Location loc = team.getHome(homeName);
                        if (loc != null) {
                            p.teleportAsync(loc).thenAccept(success -> {
                                if (success) CC.send(p, "<success>Teleported to team home '<warning>" + homeName + "<success>'.");
                                else CC.send(p, "<error>Failed to teleport to team home.");
                            });
                        }
                    }
                }
            }
            case "leave_team" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.isMember(p.getUniqueId())) {
                    manager.removeMember(team, p.getUniqueId());
                    CC.send(p, "<success>You have successfully left the team.");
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
                    CC.send(p, "<error>&lTEAM DISBANDED! <neutral>Your team and its data have been removed.");
                    p.closeInventory();
                }
            }
            case "create_team" -> {
                com.sryel.bharatcore.utils.DialogManager.showTextInput(p, "Create Team", "Team Name:", "", (input) -> {
                    p.performCommand("team create " + input);
                }, () -> {
                    TeamGUI.openTeamList(p, plugin, 1);
                });
            }
            case "invite_player" -> {
                com.sryel.bharatcore.utils.DialogManager.showTextInput(p, "Invite Player", "Player Name:", "", (input) -> {
                    p.performCommand("team invite " + input);
                }, null);
            }
            case "rename_team" -> {
                com.sryel.bharatcore.utils.DialogManager.showTextInput(p, "Rename Team", "New Name:", "", (input) -> {
                    p.performCommand("team rename " + input);
                }, null);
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
                        CC.send(p, "<error>Your team is already at max level!");
                        return;
                    }
                    
                    if (team.getTotalMobsKilled() < nextLevel.getReqMobsKilled() ||
                        team.getTotalBlocksBroken() < nextLevel.getReqBlocksBroken() ||
                        team.getKills() < nextLevel.getReqPlayerKills()) {
                        CC.send(p, "<error>You have not met all the task requirements to rank up!");
                        return;
                    }
                    
                    // Deduct Shards and Eco
                    if (team.getBalance() < nextLevel.getCostShards()) {
                        CC.send(p, "<error>Your Team Bank does not have enough Shards to rank up!");
                        return;
                    }
                    
                    if (plugin.getEconomyManager().getBalance(p.getUniqueId()) < nextLevel.getCostEco()) {
                        CC.send(p, "<error>You do not have enough money to rank up the team! ($" + nextLevel.getCostEco() + ")");
                        return;
                    }
                    
                    // Charge
                    team.withdraw(nextLevel.getCostShards());
                    plugin.getEconomyManager().withdraw(p.getUniqueId(), nextLevel.getCostEco());
                    
                    // Level Up
                    team.addLevel();
                    team.broadcast("&b&lTEAM RANK UP! <neutral>Your team is now Level <highlight>" + team.getLevel() + "<neutral>!");
                    manager.addLog(team, "[Upgrades] " + p.getName() + " ranked the team up to level " + team.getLevel());
                    
                    TeamGUI.openTeamProgression(p, team);
                } else {
                    CC.send(p, "<error>Only the Team Leader can Rank Up the team.");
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
                        CC.send(p, "<success>Claimed item from team mailbox!");
                        TeamGUI.openMailbox(p, team);
                    } else {
                        CC.send(p, "<error>Your inventory is full!");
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
                    myTeam.broadcast(plugin.getConfig().getString("team-settings.prefix", "<neutral>» ")
                            + "<error>Alliance with <highlight>" + alliedTeam.getName() + "<error> has been broken.");
                    alliedTeam.broadcast(plugin.getConfig().getString("team-settings.prefix", "<neutral>» ")
                            + "<error>&lALLIANCE BROKEN! <highlight>" + myTeam.getName() + "<error> removed you as an ally.");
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
                com.sryel.bharatcore.utils.DialogManager.showTextInput(p, "Send Ally Request", "Target Team Name:", "", (input) -> {
                    p.performCommand("team ally " + input);
                }, () -> {
                    TeamGUI.openTeamAllies(p, myTeam);
                });
            }
            case "buy_slot" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    int maxExtraMembers = plugin.getConfig().getInt("team-settings.upgrade-max-members", 5);
                    if (team.getExtraSlots() >= maxExtraMembers) {
                        CC.send(p, "<error>Your team has already purchased the maximum number of extra member slots.");
                        return;
                    }
                    int price = (team.getExtraSlots() + 1) * 100;
                    if (team.withdraw(price)) {
                        team.setExtraSlots(team.getExtraSlots() + 1);
                        manager.addLog(team, "[Upgrades] " + p.getName() + " purchased an extra slot for " + price + " Shards from Team Bank.");
                        CC.send(p, "<success>Successfully purchased an extra team slot!");
                        TeamGUI.openTeamProgression(p, team);
                    } else {
                        CC.send(p, "<error>Not enough Shards in Team Bank! (" + price + " required)");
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
                        CC.send(p, "<success>Successfully purchased an extra ally slot!");
                        TeamGUI.openTeamProgression(p, team);
                    } else {
                        CC.send(p, "<error>Not enough Shards in Team Bank! (" + price + " required)");
                    }
                }
            }
            case "buy_home_slot" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    int maxExtraHomes = plugin.getConfig().getInt("team-settings.upgrade-max-homes", 2);
                    if (team.getExtraHomes() >= maxExtraHomes) {
                        CC.send(p, "<error>Your team has already purchased the maximum number of extra homes.");
                        return;
                    }
                    int price = (team.getExtraHomes() + 1) * 150;
                    if (team.withdraw(price)) {
                        team.setExtraHomes(team.getExtraHomes() + 1);
                        manager.addLog(team, "[Upgrades] " + p.getName() + " purchased +1 Max Homes limit for " + price + " Shards from Team Bank.");
                        CC.send(p, "<success>Successfully purchased an extra team home!");
                        TeamGUI.openTeamProgression(p, team);
                    } else {
                        CC.send(p, "<error>Not enough Shards in Team Bank! (" + price + " required)");
                    }
                }
            }
            case "buy_warp_slot" -> {
                Team team = manager.getTeamByName(data);
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    int maxExtraWarps = plugin.getConfig().getInt("team-settings.upgrade-max-warps", 4);
                    if (team.getExtraWarps() >= maxExtraWarps) {
                        CC.send(p, "<error>Your team has already purchased the maximum number of extra warps.");
                        return;
                    }
                    int price = (team.getExtraWarps() + 1) * 200;
                    if (team.withdraw(price)) {
                        team.setExtraWarps(team.getExtraWarps() + 1);
                        manager.addLog(team, "[Upgrades] " + p.getName() + " purchased +1 Max Warps limit for " + price + " Shards from Team Bank.");
                        CC.send(p, "<success>Successfully purchased an extra team warp!");
                        TeamGUI.openTeamProgression(p, team);
                    } else {
                        CC.send(p, "<error>Not enough Shards in Team Bank! (" + price + " required)");
                    }
                }
            }
            case "set_color" -> {
                Team team = manager.getTeam(p.getUniqueId());
                if (team != null && team.getLeader().equals(p.getUniqueId())) {
                    team.setTeamColor(data);
                    team.setDirty(true);
                    manager.addLog(team, "[System] " + p.getName() + " changed team color to " + data);
                    CC.send(p, "<success>Team color updated to " + data + " This Color<success>.");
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

