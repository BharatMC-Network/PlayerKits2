package com.sryel.bharatcore.utils;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.Team;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class TeamGUI {

    private static final NamespacedKey ACTION_KEY = new NamespacedKey(BharatCore.getInstance(), "team_action");
    private static final NamespacedKey DATA_KEY   = new NamespacedKey(BharatCore.getInstance(), "team_data");

    public static class TeamMenuHolder implements org.bukkit.inventory.InventoryHolder {
        private final String type;
        public TeamMenuHolder(String type) { this.type = type; }
        @Override public Inventory getInventory() { return null; }
        public String getType() { return type; }
    }

    // ── Slot Layout (54-slot / 6-row inventory) ───────────────────────────────
    //
    //  ROW 0  (slots  0– 8)  ← Info + ALL action buttons (was wasted glass row)
    //   [0] Overview  [1] TeamList  [2] Invite  [3] Rename  [4] LeaderHead  [5] Home  [6] Allies  [7] Logs  [8] Warning/Glass
    //
    //  ROW 1–4 (slots 9–44)  ← Member heads (up to 36 members)
    //
    //  ROW 5  (slots 45–53)  ← Glass border + core member-only actions
    //   [45] Glass  [46] Upgrades  [47] FriendlyFire  [48] Access  [49] EC  [50-52] Glass  [53] Disband/Leave
    // ─────────────────────────────────────────────────────────────────────────

    public static void openNoTeamGUI(Player viewer, BharatCore plugin) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockNoTeamGUI(viewer, plugin);
            return;
        }

        Inventory inv = Bukkit.createInventory(null, 27, CC.parseMixed("&8&lBharatMC Teams"));

        // [11] Create Team
        inv.setItem(11, createItem(Material.EMERALD, "&a&lCreate Team", "close", "gui",
                "&7Use &b/team create <name> &7to start your own team!"));

        // [13] View Teams List
        inv.setItem(13, createItem(Material.PAPER, "&e&lView Teams", "open_list", "1",
                "&7Browse all the teams on the server."));

        // [15] Top Teams
        inv.setItem(15, createItem(Material.GOLD_BLOCK, "&6&lTop Teams", "open_top", "1",
                "&7See the most powerful teams on the server."));

        viewer.openInventory(inv);
    }

    private static void openBedrockNoTeamGUI(Player viewer, BharatCore plugin) {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("BharatMC Teams")
            .content("You are not currently in a team.");

        List<Runnable> actions = new ArrayList<>();

        form.button("§2Create Team\n§8Enter a team name");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
            // Open a Cumulus CustomForm with text input for team name
            org.geysermc.cumulus.form.CustomForm.Builder nameForm = org.geysermc.cumulus.form.CustomForm.builder()
                .title("Create Team")
                .input("Team Name", "Enter your team name...", "");
            nameForm.validResultHandler((nf, nResponse) -> {
                String name = nResponse.asInput();
                if (name != null && !name.isEmpty()) {
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () ->
                        viewer.performCommand("team create " + name.trim())
                    );
                }
            });
            com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, nameForm.build());
        }));

        form.button("§0View Teams\n§8Browse all teams");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamList(viewer, plugin, 1)));

        form.button("§6Top Teams\n§8View Leaderboard");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamTop(viewer, plugin)));

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    public static void openTeamInfo(Player viewer, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockTeamInfo(viewer, team);
            return;
        }

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("info"), 54, CC.parseMixed("<#00fbff>Team: " + team.getName()));

        // Bottom border (full row 5 glass, overridden by actions below)
        ItemStack borderGlass = createItem(Material.LIGHT_BLUE_STAINED_GLASS_PANE, " ", "none", null);
        for (int i = 45; i < 54; i++) inv.setItem(i, borderGlass);

        OfflinePlayer leader    = Bukkit.getOfflinePlayer(team.getLeader());
        String leaderName       = leader.getName() != null ? leader.getName() : "Unknown";
        boolean isViewerLeader  = team.getLeader().equals(viewer.getUniqueId());
        boolean isViewerMod     = team.isModerator(viewer.getUniqueId());
        boolean isViewerMember  = team.isMember(viewer.getUniqueId());
        int allyCount           = team.getAllies().size();

        // ── ROW 0: Info + Buttons ─────────────────────────────────────────

        // [0] Team Overview
        double kd = team.getDeaths() == 0 ? team.getKills() : (double) team.getKills() / team.getDeaths();
        inv.setItem(0, createItem(Material.BOOK, "&b&lTeam Overview", "none", null,
                "&7Name: &f" + team.getName(),
                "&7Leader: &6" + leaderName,
                "&7Members: &f" + team.getRoles().size() + " &8/ &7" + BharatCore.getInstance().getTeamManager().getTotalLimit(team),
                "&7Allies: &a" + allyCount,
                "",
                "&b&lDESCRIPTION:",
                "&f" + team.getDescription(),
                "",
                "&3&lSTATISTICS:",
                "&8» &7Kills: &f" + team.getKills(),
                "&8» &7Deaths: &f" + team.getDeaths(),
                "&8» &7K/D Ratio: &f" + String.format("%.2f", kd)));

        // [1] Team List
        inv.setItem(1, createItem(Material.ENDER_EYE, "&aTeam List", "open_list", "1",
                "&7Click to browse all teams"));

        // [2] Invite Player (mod+ only)
        if (isViewerMod) {
            inv.setItem(2, createItem(Material.WRITABLE_BOOK, "&eInvite Player", "invite_player", team.getName(),
                    "&7Click to invite someone"));
        } else {
            inv.setItem(2, borderGlass);
        }

        // [3] Rename Team (leader only)
        if (isViewerLeader) {
            inv.setItem(3, createItem(Material.NAME_TAG, "&eRename Team", "rename_team", team.getName(),
                    "&7Click to rename your team"));
        } else {
            inv.setItem(3, borderGlass);
        }

        // [4] Leader Head (centre of top row)
        inv.setItem(4, createPlayerHead(leader, "&66 &b👑 " + leaderName, "none", null,
                "&7Role: &6Leader",
                "&7Status: " + (leader.isOnline() ? "&aOnline" : "&cOffline"),
                "",
                "&7Members: &f" + team.getAllMembers().size() + " / " + team.getMaxMembers()));

        // [5] Team Home
        if (isViewerMember) {
            inv.setItem(5, createItem(Material.RED_BED, "&bTeam Homes", "open_homes", team.getName(),
                    "&7Homes: &f" + team.getHomes().size() + " / " + team.getMaxHomes(),
                    "",
                    "&fLeft-Click &7to view Homes",
                    isViewerMod ? "&eRight-Click &7to set new home here" : ""));
        } else {
            inv.setItem(5, borderGlass);
        }

        // [6] Team Warps
        if (isViewerMember) {
            inv.setItem(6, createItem(Material.ENDER_PEARL, "&bTeam Warps", "open_warps", team.getName(),
                    "&7Warps: &f" + team.getWarps().size() + " / " + team.getMaxWarps(),
                    "",
                    "&fLeft-Click &7to view Warps"));
        } else {
            inv.setItem(6, borderGlass);
        }

        // [7] Team Allies
        inv.setItem(7, createItem(Material.SHIELD, "&b&lAlliances", "open_allies", team.getName(),
                "&7View and manage ally teams.",
                "",
                "&7Allies: &f" + allyCount + " / " + team.getMaxAllies(),
                "",
                isViewerLeader ? "&eClick to manage allies" : "&7Click to view allies"));

        // [8] Limit Warning if active, else glass
        if (team.getPendingKickTimestamp() > 0) {
            long remaining = team.getPendingKickTimestamp() - System.currentTimeMillis();
            String timeStr = remaining > 0
                    ? (remaining / 3600000) + "h " + ((remaining % 3600000) / 60000) + "m"
                    : "EXPIRED";
            inv.setItem(8, createItem(Material.CLOCK, "&c&lLIMIT WARNING", "none", null,
                    "&7Your team exceeds the rank limit.",
                    "&7Time remaining: &f" + timeStr,
                    "&7Upgrade slots or members will be kicked."));
        } else {
            inv.setItem(8, borderGlass);
        }

        // ── ROW 1–4: Member Heads ─────────────────────────────────────────
        int slot = 9;
        for (Map.Entry<UUID, com.sryel.bharatcore.model.TeamRole> entry : team.getRoles().entrySet()) {
            UUID memberId = entry.getKey();
            com.sryel.bharatcore.model.TeamRole role = entry.getValue();
            if (slot > 44) break;
            if (memberId.equals(team.getLeader())) continue; // leader shown at [4]

            OfflinePlayer member = Bukkit.getOfflinePlayer(memberId);
            String memberName    = member.getName() != null ? member.getName() : "Unknown";

            String rolePrefix;
            if      (role == com.sryel.bharatcore.model.TeamRole.ADMIN)     rolePrefix = "&b⚔ ";
            else if (role == com.sryel.bharatcore.model.TeamRole.MODERATOR) rolePrefix = "&e⛏ ";
            else                                                              rolePrefix = "&7";

            List<String> lore = new ArrayList<>();
            lore.add("&7Role: &f" + role.name());
            lore.add("&7Status: " + (member.isOnline() ? "&a● Online" : "&c○ Offline"));
            lore.add("");
            if (isViewerMod) {
                lore.add("&e&lMANAGEMENT:");
                lore.add("&8» &fLeft-Click: &eManage Member");
                lore.add("&8» &fRight-Click: &bView Member Stats");
            } else if (isViewerMember) {
                lore.add("&e&lMANAGEMENT:");
                lore.add("&8» &fLeft-Click: &bView Member Stats");
            }

            inv.setItem(slot++, createPlayerHead(member, rolePrefix + memberName,
                    isViewerMod ? "manage_member" : "none", memberId.toString(),
                    lore.toArray(new String[0])));
        }

        // ── ROW 5: Core Member Actions ────────────────────────────────────
        if (isViewerMember) {
            // [46] Upgrades -> Progression
            inv.setItem(46, createItem(Material.DIAMOND, "&bTeam Progression", "open_upgrades", team.getName(),
                    "&7Purchase extra slots and perks."));

            // [47] Friendly Fire
            String pvpStatus = team.isFriendlyFire() ? "&a&lENABLED" : "&c&lDISABLED";
            inv.setItem(47, createItem(Material.DIAMOND_SWORD, "&6&lFriendly Fire",
                    isViewerMod ? "toggle_pvp" : "none", team.getName(),
                    "&7Teammates can damage each other.",
                    "",
                    "&7Status: " + pvpStatus,
                    isViewerMod ? "&e&nClick to Toggle" : ""));

            // [48] Team Access
            String accessStatus = team.isOpen() ? "&a&lOPEN (Everyone)" : "&c&lCLOSED (Invite Only)";
            inv.setItem(48, createItem(Material.OAK_DOOR, "&6&lTeam Access",
                    isViewerLeader ? "toggle_access" : "none", team.getName(),
                    "&7Who can join your team.",
                    "",
                    "&7Status: " + accessStatus,
                    isViewerLeader ? "&e&nClick to Toggle" : ""));

            // [49] Ender Chest
            inv.setItem(49, createItem(Material.ENDER_CHEST, "&5Team Enderchest", "open_ec", team.getName(),
                    "&7Click to open the shared team Enderchest"));

            // [50] Mailbox
            inv.setItem(50, createItem(Material.CHEST_MINECART, "&6Team Mailbox", "open_mailbox", team.getName(),
                    "&7View items sent to your team by admins."));

            // [53] Disband / Leave
            if (isViewerLeader) {
                inv.setItem(53, createItem(Material.TNT, "&cDisband Team", "disband_team", team.getName(),
                        "&7Click to disband your team forever."));
            } else {
                inv.setItem(53, createItem(Material.RED_BED, "&cLeave Team", "leave_team", team.getName(),
                        "&7Click to leave the team."));
            }
        } else {
            inv.setItem(53, createItem(Material.BARRIER, "&cClose", "close", null));
        }

        viewer.openInventory(inv);
    }

    private static void openBedrockTeamInfo(Player viewer, Team team) {
        OfflinePlayer leader = Bukkit.getOfflinePlayer(team.getLeader());
        String leaderName = leader.getName() != null ? leader.getName() : "Unknown";
        boolean isViewerLeader  = team.getLeader().equals(viewer.getUniqueId());
        boolean isViewerMod     = team.isModerator(viewer.getUniqueId());
        boolean isViewerMember  = team.isMember(viewer.getUniqueId());

        double kd = team.getDeaths() == 0 ? team.getKills() : (double) team.getKills() / team.getDeaths();
        String ffStatus  = team.isFriendlyFire() ? "§aON" : "§cOFF";
        String accStatus = team.isOpen() ? "§aOPEN" : "§cINVITE ONLY";

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(team.getName() + " - Team Hub")
            .content(
                "Leader: " + leaderName + "\n" +
                "Members: " + team.getRoles().size() + " / " + BharatCore.getInstance().getTeamManager().getTotalLimit(team) + "\n" +
                "Allies: " + team.getAllies().size() + " / " + team.getMaxAllies() + "\n" +
                "K/D: " + String.format("%.2f", kd) + "\n\n" +
                team.getDescription() + "\n\n" +
                "Friendly Fire: " + ffStatus + "\n" +
                "Access: " + accStatus + "\n\n" +
                "Choose an action:");

        List<Runnable> actions = new ArrayList<>();

        // Team List (always)
        form.button("§1☰ Team List");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamList(viewer, BharatCore.getInstance(), 1)));

        if (isViewerMember) {
            // Homes
            form.button("§1🏠 Team Homes  §8(" + team.getHomes().size() + "/" + team.getMaxHomes() + ")");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamHomes(viewer, team)));

            // Warps
            form.button("§1⚡ Team Warps  §8(" + team.getWarps().size() + "/" + team.getMaxWarps() + ")");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamWarps(viewer, team)));

            // Members list (mod+)
            if (isViewerMod) {
                form.button("§0👥 Members §8(tap to manage)");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockMemberList(viewer, team)));
            }

            // Alliances
            form.button("§2⚔ Alliances  §8(" + team.getAllies().size() + ")");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamAllies(viewer, team)));

            // Progression
            form.button("§1💎 Team Progression");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamProgression(viewer, team)));

            // Enderchest
            form.button("§5📦 Team Enderchest");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> viewer.performCommand("team ec")));

            // Mailbox
            form.button("§6📫 Team Mailbox");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openMailbox(viewer, team)));

            // Logs (mod+)
            if (isViewerMod) {
                form.button("§8📜 Team Logs");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamLogs(viewer, team)));
            }

            // Invite (mod+)
            if (isViewerMod) {
                form.button("§0📩 Invite Player");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                    com.sryel.bharatcore.utils.DialogManager.showTextInput(viewer, "Invite Player", "Player Name:", "", (input) -> {
                        viewer.performCommand("team invite " + input);
                    }, () -> openTeamInfo(viewer, team));
                }));
            }

            // Rename (leader)
            if (isViewerLeader) {
                form.button("§0✏ Rename Team");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                    com.sryel.bharatcore.utils.DialogManager.showTextInput(viewer, "Rename Team", "New Team Name:", "", (input) -> {
                        viewer.performCommand("team rename " + input);
                    }, () -> openTeamInfo(viewer, team));
                }));
            }

            // Friendly Fire toggle (mod+ only)
            if (isViewerMod) {
                form.button((team.isFriendlyFire() ? "§2Friendly Fire: ON" : "§4Friendly Fire: OFF") + "  §8[Toggle]");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                    team.setFriendlyFire(!team.isFriendlyFire());
                    team.setDirty(true);
                    CC.send(viewer, "<green>Friendly fire is now " + (team.isFriendlyFire() ? "<green>enabled" : "<red>disabled"));
                    openTeamInfo(viewer, team);
                }));
            }

            // Team Access toggle (leader only)
            if (isViewerLeader) {
                form.button((team.isOpen() ? "§2Access: OPEN" : "§4Access: INVITE ONLY") + "  §8[Toggle]");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                    team.setOpen(!team.isOpen());
                    team.setDirty(true);
                    CC.send(viewer, "<green>Team access is now " + (team.isOpen() ? "<green>open" : "<red>invite only"));
                    openTeamInfo(viewer, team);
                }));
            }

            // Team Color (leader)
            if (isViewerLeader) {
                form.button("§5🎨 Team Color");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamColor(viewer, team)));
            }

            // Disband / Leave
            if (isViewerLeader) {
                form.button("§4💣 Disband Team");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openDisbandConfirmation(viewer, team)));
            } else {
                form.button("§4🚪 Leave Team");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openDisbandConfirmation(viewer, team)));
            }
        } else {
            // Non-member: alliances viewer only
            form.button("§2⚔ Alliances");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamAllies(viewer, team)));
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockMemberList(Player viewer, Team team) {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Members - " + team.getName())
            .content("Select a member to manage:");

        List<Runnable> actions = new ArrayList<>();
        form.button("§c[<] BACK TO TEAM");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, team)));

        for (Map.Entry<UUID, com.sryel.bharatcore.model.TeamRole> entry : team.getRoles().entrySet()) {
            UUID memberId = entry.getKey();
            com.sryel.bharatcore.model.TeamRole role = entry.getValue();
            OfflinePlayer member = Bukkit.getOfflinePlayer(memberId);
            String memberName = member.getName() != null ? member.getName() : "Unknown";
            boolean online = member.isOnline();

            String prefix = role == com.sryel.bharatcore.model.TeamRole.LEADER ? "§6👑 " :
                            role == com.sryel.bharatcore.model.TeamRole.ADMIN ? "§b⚔ " :
                            role == com.sryel.bharatcore.model.TeamRole.MODERATOR ? "§e⛏ " : "§7";
            String status = online ? "§a●" : "§c●";

            form.button(prefix + memberName + " " + status + "\n§8" + role.name());
            final UUID finalId = memberId;
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openMemberManager(viewer, team, finalId)));
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockTeamAllies(Player viewer, Team team) {
        Set<UUID> alliedLeaders = team.getAllies();
        boolean isLeader = team.getLeader().equals(viewer.getUniqueId());

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Allies")
            .content(alliedLeaders.isEmpty() ? "No allied teams.\nUse '/team ally <name>' to send an ally request." : "Select an ally to view:");

        List<Runnable> actions = new ArrayList<>();
        form.button("§c[<] BACK TO TEAM");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, team)));

        if (isLeader) {
            form.button("§a§lSend Ally Request\n§r§8Click to open input");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                com.sryel.bharatcore.utils.DialogManager.showTextInput(viewer, "Send Ally Request", "Target Team Name:", "", (input) -> {
                    viewer.performCommand("team ally add " + input);
                }, () -> openTeamInfo(viewer, team));
            }));
        }

        for (UUID leaderUuid : alliedLeaders) {
            Team allied = BharatCore.getInstance().getTeamManager().getTeamByLeader(leaderUuid);
            if (allied == null) continue;

            form.button("§b" + allied.getName());
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> viewer.performCommand("team info " + allied.getName())));
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockDisbandConfirmation(Player viewer, Team team) {
        boolean isLeader = team.getLeader().equals(viewer.getUniqueId());

        org.geysermc.cumulus.form.ModalForm.Builder form = org.geysermc.cumulus.form.ModalForm.builder()
            .title(isLeader ? "Confirm Disband" : "Confirm Leave")
            .content(isLeader ? "§cAre you SURE you want to disband your team? This cannot be undone!" : "§cAre you sure you want to leave the team?")
            .button1("§aYES, do it")
            .button2("§cNO, cancel");

        form.validResultHandler((f, response) -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                if (response.clickedFirst()) {
                    if (isLeader) {
                        viewer.performCommand("team disband");
                    } else {
                        viewer.performCommand("team leave");
                    }
                } else {
                    openTeamInfo(viewer, team);
                }
            });
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    // ── Allies GUI ────────────────────────────────────────────────────────────

    public static void openTeamAllies(Player viewer, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockTeamAllies(viewer, team);
            return;
        }

        Set<UUID> alliedLeaders = team.getAllies();
        boolean isLeader = team.getLeader().equals(viewer.getUniqueId());

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("allies"), 54,
                CC.parseMixed("<#00fbff>Allies — " + team.getName()));

        // Cyan border — top and bottom rows
        ItemStack border = createItem(Material.CYAN_STAINED_GLASS_PANE, " ", "none", null);
        for (int i = 0;  i < 9;  i++) inv.setItem(i, border);
        for (int i = 45; i < 54; i++) inv.setItem(i, border);

        if (alliedLeaders.isEmpty()) {
            inv.setItem(22, createItem(Material.BARRIER, "&cNo Allies Yet", "none", null,
                    "&7Your team has no allied teams.",
                    "",
                    "&7Ask another team leader to send",
                    "&7an ally request with:",
                    "&f/team ally " + team.getName()));
        } else {
            int slot = 9;
            for (UUID leaderUuid : alliedLeaders) {
                if (slot > 44) break;
                Team allied = BharatCore.getInstance().getTeamManager().getTeamByLeader(leaderUuid);
                if (allied == null) continue;

                OfflinePlayer allyLeader   = Bukkit.getOfflinePlayer(leaderUuid);
                String allyLeaderName      = allyLeader.getName() != null ? allyLeader.getName() : "Unknown";
                double allyKd              = allied.getDeaths() == 0 ? allied.getKills()
                        : (double) allied.getKills() / allied.getDeaths();

                List<String> lore = new ArrayList<>();
                lore.add("&7Leader: &6" + allyLeaderName);
                lore.add("&7Members: &f" + allied.getRoles().size());
                lore.add("&7K/D: &f" + String.format("%.2f", allyKd));
                lore.add("");
                lore.add("&7Left-Click: &eView team info");
                if (isLeader) lore.add("&7Right-Click: &cBreak alliance");

                inv.setItem(slot++, createPlayerHead(allyLeader,
                        "&b&l" + allied.getName(), "ally_action", allied.getName(),
                        lore.toArray(new String[0])));
            }
        }

        // Back button — slot 49 (centre of bottom border)
        inv.setItem(49, createItem(Material.ARROW, "&7Back to Team", "view_team", team.getName()));

        // Leader-only: send ally request — slot 45
        if (isLeader) {
            inv.setItem(45, createItem(Material.GOLDEN_SWORD, "&a&lSend Ally Request",
                    "start_ally_request", team.getName(),
                    "&7Click to open",
                    "&7ally request menu."));
        }

        viewer.openInventory(inv);
    }

    // ── Other GUIs ────────────────────────────────────────────────────────────

    public static void openDisbandConfirmation(Player viewer, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockDisbandConfirmation(viewer, team);
            return;
        }

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("disband"), 27, CC.parseMixed("<#FF0000>&lConfirm Disband?"));
        ItemStack glass = createItem(Material.GRAY_STAINED_GLASS_PANE, " ", "none", null);
        for (int i = 0; i < 27; i++) inv.setItem(i, glass);

        inv.setItem(11, createItem(Material.GREEN_TERRACOTTA, "&a&lCANCEL", "view_team", team.getName(),
                "&7Go back to team info"));
        inv.setItem(13, createItem(Material.BARRIER, "&c&lWARNING", "none", null,
                "&7Disbanding your team is &4&lPERMANENT&7.",
                "&7All progress, levels, and bank will be &clost&7."));
        inv.setItem(15, createItem(Material.RED_TERRACOTTA, "&c&lCONFIRM DISBAND", "disband_team_confirmed", team.getName(),
                "&7Click to disband team FOREVER"));

        viewer.openInventory(inv);
    }

    public static void openTeamList(Player viewer, BharatCore plugin, int page) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockTeamList(viewer, plugin, page);
            return;
        }

        List<Team> allTeams = new ArrayList<>(plugin.getTeamManager().getAllTeams());
        int totalTeams = allTeams.size();
        int pages = (int) Math.ceil(totalTeams / 18.0);
        if (pages == 0) pages = 1;
        int finalPage = Math.min(pages, Math.max(1, page));

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("list"), 36,
                CC.parseMixed("<#00fbff>Team List <gray>(Page " + finalPage + "/" + pages + ")"));

        ItemStack glass = createItem(Material.LIGHT_BLUE_STAINED_GLASS_PANE, " ", "none", null);
        for (int i = 27; i < 36; i++) inv.setItem(i, glass);

        int start = (finalPage - 1) * 18;
        int end   = Math.min(start + 18, totalTeams);

        int slot = 0;
        for (int i = start; i < end; i++) {
            Team team         = allTeams.get(i);
            OfflinePlayer ldr = Bukkit.getOfflinePlayer(team.getLeader());
            String ldrName    = ldr.getName() != null ? ldr.getName() : "Unknown";
            double kd         = team.getDeaths() == 0 ? team.getKills() : (double) team.getKills() / team.getDeaths();
            String access     = team.isOpen() ? "&a&lOPEN" : "&c&lCLOSED";

            inv.setItem(slot++, createPlayerHead(ldr, "&b&l" + team.getName(), "view_team", team.getName(),
                    "&7Leader: &f" + ldrName,
                    "&7Members: &f" + team.getRoles().size() + " &8/ &7" + plugin.getTeamManager().getTotalLimit(team),
                    "&7Allies: &a" + team.getAllies().size(),
                    "&7Access: " + access,
                    "",
                    "&3&lSTATISTICS:",
                    " &8» &7Kills: &f" + team.getKills(),
                    " &8» &7Deaths: &f" + team.getDeaths(),
                    " &8» &7K/D: &f" + String.format("%.2f", kd),
                    "",
                    "&e&nClick to view full info"));
        }

        if (finalPage > 1) inv.setItem(27, createItem(Material.ARROW, "&ePrevious Page", "open_list", String.valueOf(finalPage - 1)));
        if (finalPage < pages) inv.setItem(35, createItem(Material.ARROW, "&eNext Page", "open_list", String.valueOf(finalPage + 1)));

        Team playerTeam = plugin.getTeamManager().getTeam(viewer.getUniqueId());
        if (playerTeam == null) {
            inv.setItem(30, createItem(Material.EMERALD, "&a&lCreate Team", "create_team", null,
                    "&7Click to create a new team!"));
        }
        inv.setItem(31, createItem(Material.BARRIER, "&cClose", "close", null));
        viewer.openInventory(inv);
    }

    public static void openTeamTop(Player viewer, BharatCore plugin) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockTeamTop(viewer, plugin);
            return;
        }

        List<Team> topTeams = plugin.getTeamManager().getTopTeams();

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("top"), 27, CC.parseMixed("<#FFD700>&lTop Teams"));
        ItemStack glass = createItem(Material.ORANGE_STAINED_GLASS_PANE, " ", "none", null);
        for (int i = 0;  i < 9;  i++) inv.setItem(i, glass);
        for (int i = 18; i < 27; i++) inv.setItem(i, glass);

        for (int i = 0; i < Math.min(topTeams.size(), 9); i++) {
            Team team = topTeams.get(i);
            OfflinePlayer ldr = Bukkit.getOfflinePlayer(team.getLeader());
            inv.setItem(9 + i, createPlayerHead(ldr, "&6#" + (i + 1) + " &b&l" + team.getName(), "view_team", team.getName(),
                    "&7Leader: &f" + (ldr.getName() != null ? ldr.getName() : "Unknown"),
                    "&7Score: &e" + String.format("%.0f", plugin.getTeamManager().calculateTeamScore(team)),
                    "&7Level: &f" + team.getLevel(),
                    "&7Kills: &f" + team.getKills(),
                    "&7Deaths: &f" + team.getDeaths(),
                    "",
                    "&e&nClick to view info"));
        }
        inv.setItem(22, createItem(Material.BARRIER, "&cClose", "close", null));
        viewer.openInventory(inv);
    }

    public static void openTeamProgression(Player viewer, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockTeamProgression(viewer, team);
            return;
        }

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("progression"), 27, CC.parseMixed("<#00fbff>&lTeam Progression"));
        ItemStack glass     = createItem(Material.CYAN_STAINED_GLASS_PANE,  " ", "none", null);
        ItemStack darkGlass = createItem(Material.GRAY_STAINED_GLASS_PANE,  " ", "none", null);

        // Fill all with cyan glass first
        for (int i = 0; i < 27; i++) inv.setItem(i, glass);

        // Dark glass row divider (row 1: slots 9-17)
        for (int i = 9; i < 18; i++) inv.setItem(i, darkGlass);

        com.sryel.bharatcore.model.TeamLevel nextLevel =
            com.sryel.bharatcore.BharatCore.getInstance().getConfigManager().teamLevels.get(team.getLevel() + 1);

        // ── ROW 0: Level-up progress ─────────────────────────────────────────
        if (nextLevel == null) {
            // Max level - star in center
            inv.setItem(4, createItem(Material.NETHER_STAR, "&b&lMax Level Reached!", "none", null,
                    "&7Your team is at the maximum level."));
        } else {
            boolean reqKills  = team.getTotalMobsKilled()   >= nextLevel.getReqMobsKilled();
            boolean reqBlocks = team.getTotalBlocksBroken()  >= nextLevel.getReqBlocksBroken();
            boolean reqPKills = team.getKills()              >= nextLevel.getReqPlayerKills();

            // Slot 1: Player Kills
            inv.setItem(1, createItem(Material.DIAMOND_SWORD, "&cPlayer Kills", "none", null,
                    "&7Progress: &f" + team.getKills() + " / " + nextLevel.getReqPlayerKills(),
                    reqPKills ? "&a&l✔ COMPLETE" : "&c&l✘ INCOMPLETE"));

            // Slot 2: Mob Kills
            inv.setItem(2, createItem(Material.ZOMBIE_HEAD, "&2Mob Kills", "none", null,
                    "&7Progress: &f" + team.getTotalMobsKilled() + " / " + nextLevel.getReqMobsKilled(),
                    reqKills ? "&a&l✔ COMPLETE" : "&c&l✘ INCOMPLETE"));

            // Slot 4: Level Up button (CENTER)
            inv.setItem(4, createItem(Material.NETHER_STAR, "&b&lLevel Up → " + nextLevel.getLevel(), "rank_up", team.getName(),
                    "&7Rank up your team to unlock",
                    "&7new perks and higher limits!",
                    "",
                    "&eCost: &f" + nextLevel.getCostShards() + " Shards &a& $" + nextLevel.getCostEco(),
                    "&eClick to Rank Up!"));

            // Slot 6: Blocks Broken
            inv.setItem(6, createItem(Material.DIAMOND_PICKAXE, "&bBlocks Broken", "none", null,
                    "&7Progress: &f" + team.getTotalBlocksBroken() + " / " + nextLevel.getReqBlocksBroken(),
                    reqBlocks ? "&a&l✔ COMPLETE" : "&c&l✘ INCOMPLETE"));

            // Slot 7: Rewards
            inv.setItem(7, createItem(Material.BOOK, "&6Level " + nextLevel.getLevel() + " Rewards", "none", null,
                    "&7- Max Allies Bonus: +&f" + nextLevel.getMaxAlliesBonus(),
                    "&7- Max Members Bonus: +&f" + nextLevel.getMaxMembersBonus(),
                    "&7- Max Warps Bonus: +&f" + nextLevel.getMaxWarpsBonus(),
                    "&7- Max Homes Bonus: +&f" + nextLevel.getMaxHomesBonus(),
                    "&7- Unlock Colors: " + (nextLevel.isUnlockColors() ? "&aYes" : "&cNo"),
                    "&7- Eco Boost: &f" + (nextLevel.getEcoBoostMultiplier() * 100) + "%"));
        }

        // ── ROW 2: 4 purchasable upgrades ────────────────────────────────────
        // Layout: [18=Back][19=glass][20=Member][21=Ally][22=glass][23=Warp][24=Home][25=glass][26=glass]

        // Slot 18: Back
        inv.setItem(18, createItem(Material.ARROW, "&7← Back", "view_team", team.getName()));

        // Slot 20: +1 Member Slot
        int maxExtraMembers = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.upgrade-max-members", 5);
        if (team.getExtraSlots() >= maxExtraMembers) {
            inv.setItem(20, createItem(Material.PLAYER_HEAD, "&c&lMax Upgrades Reached", "none", null,
                    "&7You've purchased the max extra slots.",
                    "&7Current Limit: &f" + team.getMaxMembers() + " members."));
        } else {
            inv.setItem(20, createItem(Material.PLAYER_HEAD, "&a&l+1 Member Slot", "buy_slot", team.getName(),
                    "&7Increase your team's maximum",
                    "&7member capacity by &f1&7.",
                    "",
                    "&eCost: &f" + ((team.getExtraSlots() + 1) * 100) + " Shards",
                    "&eClick to purchase"));
        }

        // Slot 21: +1 Ally Slot
        inv.setItem(21, createItem(Material.SHIELD, "&a&l+1 Ally Slot", "buy_ally_slot", team.getName(),
                "&7Increase your team's maximum",
                "&7ally limit by &f1&7.",
                "",
                "&eCost: &f" + ((team.getExtraAllies() + 1) * 250) + " Shards",
                "&eClick to purchase"));

        // Slot 23: +1 Team Warp
        int maxExtraWarps = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.upgrade-max-warps", 4);
        if (team.getExtraWarps() >= maxExtraWarps) {
            inv.setItem(23, createItem(Material.ENDER_PEARL, "&c&lMax Upgrades Reached", "none", null,
                    "&7You've purchased the max extra warps.",
                    "&7Current Limit: &f" + team.getMaxWarps() + " warps."));
        } else {
            inv.setItem(23, createItem(Material.ENDER_PEARL, "&a&l+1 Team Warp", "buy_warp_slot", team.getName(),
                    "&7Unlock an additional warp",
                    "&7location for your team.",
                    "",
                    "&eCost: &f" + ((team.getExtraWarps() + 1) * 200) + " Shards",
                    "&eClick to purchase"));
        }

        // Slot 24: +1 Team Home
        int maxExtraHomes = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.upgrade-max-homes", 2);
        if (team.getExtraHomes() >= maxExtraHomes) {
            inv.setItem(24, createItem(Material.RED_BED, "&c&lMax Upgrades Reached", "none", null,
                    "&7You've purchased the max extra homes.",
                    "&7Current Limit: &f" + team.getMaxHomes() + " homes."));
        } else {
            inv.setItem(24, createItem(Material.RED_BED, "&a&l+1 Team Home", "buy_home_slot", team.getName(),
                    "&7Unlock an additional home",
                    "&7location for your team.",
                    "",
                    "&eCost: &f" + ((team.getExtraHomes() + 1) * 150) + " Shards",
                    "&eClick to purchase"));
        }

    }



    public static void openTeamWarps(Player viewer, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockTeamWarps(viewer, team);
            return;
        }

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("warps"), 36, CC.parseMixed("<#00fbff>&lTeam Warps"));
        ItemStack glass = createItem(Material.CYAN_STAINED_GLASS_PANE, " ", "none", null);
        for (int i = 0;  i < 9;  i++) inv.setItem(i, glass);
        for (int i = 27; i < 36; i++) inv.setItem(i, glass);

        boolean isMod = team.isModerator(viewer.getUniqueId());
        int slot = 9;
        
        if (team.getWarps().isEmpty()) {
            if (isMod) {
                inv.setItem(13, createItem(Material.EMERALD, "&a&lCreate Warp", "create_warp", team.getName(),
                        "&7Click to create a new team warp",
                        "&7at your current location."));
            } else {
                inv.setItem(13, createItem(Material.BARRIER, "&cNo Warps Set", "none", null,
                        "&7Your team has no warps set."));
            }
        } else {
            for (Map.Entry<String, org.bukkit.Location> entry : team.getWarps().entrySet()) {
                if (slot >= 27) break;
                String warpName = entry.getKey();
                List<String> lore = new ArrayList<>();
                lore.add("&7Location: &f" + entry.getValue().getBlockX() + ", " + entry.getValue().getBlockY() + ", " + entry.getValue().getBlockZ());
                lore.add("");
                lore.add("&fLeft-Click &7to Teleport");
                if (isMod) lore.add("&cRight-Click &7to Delete");

                inv.setItem(slot++, createItem(Material.ENDER_PEARL, "&b&l" + warpName.substring(0, 1).toUpperCase() + warpName.substring(1), "warp_action", team.getName() + ":" + warpName, lore.toArray(new String[0])));
            }
        }

        inv.setItem(31, createItem(Material.ARROW, "&7Back to Team", "view_team", team.getName()));
        viewer.openInventory(inv);
    }

    public static void openTeamHomes(Player viewer, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockTeamHomes(viewer, team);
            return;
        }

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("homes"), 36, CC.parseMixed("<#00fbff>&lTeam Homes"));
        ItemStack glass = createItem(Material.CYAN_STAINED_GLASS_PANE, " ", "none", null);
        for (int i = 0;  i < 9;  i++) inv.setItem(i, glass);
        for (int i = 27; i < 36; i++) inv.setItem(i, glass);

        boolean isMod = team.isModerator(viewer.getUniqueId());
        int slot = 9;
        
        if (team.getHomes().isEmpty()) {
            if (isMod) {
                inv.setItem(13, createItem(Material.EMERALD, "&a&lCreate Home", "create_home", team.getName(),
                        "&7Click to set a new team home",
                        "&7at your current location."));
            } else {
                inv.setItem(13, createItem(Material.BARRIER, "&cNo Homes Set", "none", null,
                        "&7Your team has no homes set."));
            }
        } else {
            for (Map.Entry<String, org.bukkit.Location> entry : team.getHomes().entrySet()) {
                if (slot >= 27) break;
                String homeName = entry.getKey();
                List<String> lore = new ArrayList<>();
                lore.add("&7Location: &f" + entry.getValue().getBlockX() + ", " + entry.getValue().getBlockY() + ", " + entry.getValue().getBlockZ());
                lore.add("");
                lore.add("&fLeft-Click &7to Teleport");
                if (isMod) lore.add("&cRight-Click &7to Delete");

                inv.setItem(slot++, createItem(Material.RED_BED, "&b&l" + homeName.substring(0, 1).toUpperCase() + homeName.substring(1), "home_action", team.getName() + ":" + homeName, lore.toArray(new String[0])));
            }
        }

        inv.setItem(31, createItem(Material.ARROW, "&7Back to Team", "view_team", team.getName()));
        viewer.openInventory(inv);
    }

    public static void openTeamLogs(Player viewer, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockTeamLogs(viewer, team);
            return;
        }

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("logs"), 36, CC.parseMixed("<#00fbff>&lTeam History"));
        ItemStack glass = createItem(Material.GRAY_STAINED_GLASS_PANE, " ", "none", null);
        for (int i = 0;  i < 9;  i++) inv.setItem(i, glass);
        for (int i = 27; i < 36; i++) inv.setItem(i, glass);

        List<String> logs = team.getLogs();
        int slot = 9;
        for (int i = 0; i < Math.min(logs.size(), 18); i++) {
            inv.setItem(slot++, createItem(Material.PAPER, "&fLog #" + (i + 1), "none", null,
                    "&7" + logs.get(i)));
        }
        inv.setItem(31, createItem(Material.ARROW, "&7Back", "view_team", team.getName()));
        viewer.openInventory(inv);
    }

    public static void openTeamColor(Player viewer, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockTeamColor(viewer, team);
            return;
        }

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("color"), 27, CC.parseMixed("<#00fbff>&lTeam Color"));
        String[]   colors = {"#ff0000","#ffaa00","#ffff00","#00ff00","#00fbff","#0000ff","#aa00ff","#ff00ff","#ffffff"};
        Material[] mats   = {Material.RED_WOOL, Material.ORANGE_WOOL, Material.YELLOW_WOOL, Material.LIME_WOOL,
                Material.CYAN_WOOL, Material.BLUE_WOOL, Material.PURPLE_WOOL, Material.MAGENTA_WOOL, Material.WHITE_WOOL};

        for (int i = 0; i < colors.length; i++) {
            inv.setItem(10 + i - (i > 6 ? 1 : 0),
                    createItem(mats[i], CC.translate(colors[i] + "Select Color"), "set_color", colors[i],
                            "&7Preview: " + colors[i] + "Team Name"));
        }
        inv.setItem(18, createItem(Material.ARROW, "&7Back", "open_upgrades", team.getName()));
        viewer.openInventory(inv);
    }

    // ── Item Builders ─────────────────────────────────────────────────────────

    private static ItemStack createItem(Material mat, String name, String action, String data, String... lore) {
        ItemStack item = new ItemStack(mat);
        ItemMeta  meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(CC.parseMixed(name));
            List<Component> loreList = new ArrayList<>();
            for (String line : lore) loreList.add(CC.parseMixed(line));
            meta.lore(loreList);
            meta.getPersistentDataContainer().set(ACTION_KEY, PersistentDataType.STRING, action);
            if (data != null) meta.getPersistentDataContainer().set(DATA_KEY, PersistentDataType.STRING, data);
            item.setItemMeta(meta);
        }
        return item;
    }

    private static ItemStack createPlayerHead(OfflinePlayer player, String name, String action, String data, String... lore) {
        ItemStack item = new ItemStack(Material.PLAYER_HEAD);
        SkullMeta meta = (SkullMeta) item.getItemMeta();
        if (meta != null) {
            com.destroystokyo.paper.profile.PlayerProfile cached = BharatCore.getInstance().getCacheManager().getCachedProfile(player.getUniqueId());
            if (cached != null) {
                meta.setPlayerProfile(cached);
            } else {
                meta.setOwningPlayer(player);
            }
            meta.displayName(CC.parseMixed(name));
            List<Component> loreList = new ArrayList<>();
            for (String line : lore) loreList.add(CC.parseMixed(line));
            meta.lore(loreList);
            meta.getPersistentDataContainer().set(ACTION_KEY, PersistentDataType.STRING, action);
            if (data != null) meta.getPersistentDataContainer().set(DATA_KEY, PersistentDataType.STRING, data);
            item.setItemMeta(meta);
        }
        return item;
    }
    // ── SeaTeams Ported GUIs ───────────────────────────────────────────────

    public static void openMailbox(Player viewer, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockMailbox(viewer, team);
            return;
        }

        List<com.sryel.bharatcore.manager.TeamManager.MailboxItem> items = BharatCore.getInstance().getTeamManager().getMailbox(team);
        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("mailbox"), 54, CC.parseMixed("<#00fbff>Team Mailbox"));
        
        for (int i = 0; i < items.size(); i++) {
            if (i >= 54) break;
            com.sryel.bharatcore.manager.TeamManager.MailboxItem mbItem = items.get(i);
            ItemStack displayItem = mbItem.item.clone();
            ItemMeta meta = displayItem.getItemMeta();
            if (meta != null) {
                List<String> lore = meta.hasLore() ? meta.getLore() : new ArrayList<>();
                lore.add("&8&m------------------------");
                lore.add("&7Sent by: &e" + mbItem.senderName);
                lore.add("&aLeft-Click to claim this item!");
                meta.setLore(lore);
                meta.getPersistentDataContainer().set(ACTION_KEY, PersistentDataType.STRING, "take_mailbox");
                meta.getPersistentDataContainer().set(DATA_KEY, PersistentDataType.STRING, team.getName() + ":" + mbItem.id);
                displayItem.setItemMeta(meta);
            }
            inv.setItem(i, displayItem);
        }
        viewer.openInventory(inv);
    }

    public static void openMemberStats(Player viewer, Team team, UUID memberId) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockMemberStats(viewer, team, memberId);
            return;
        }

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("stats"), 27, CC.parseMixed("<#00fbff>Member Stats"));
        OfflinePlayer member = Bukkit.getOfflinePlayer(memberId);
        Team.MemberStats stats = team.getMemberStats(memberId);
        if (stats == null) stats = new Team.MemberStats();
        
        inv.setItem(13, createPlayerHead(member, "&a" + member.getName(), "none", null,
                "&7Role: &f" + team.getRole(memberId).name(),
                "",
                "&e&lSTATISTICS:",
                "&8» &7Mobs Killed: &f" + stats.mobsKilled,
                "&8» &7Blocks Broken: &f" + stats.blocksBroken,
                "&8» &7Blocks Placed: &f" + stats.blocksPlaced,
                "&8» &7Playtime: &f" + (stats.playtimeSeconds / 3600) + "h " + ((stats.playtimeSeconds % 3600) / 60) + "m"
        ));
        
        for (int i = 0; i < 27; i++) {
            if (inv.getItem(i) == null) {
                inv.setItem(i, createItem(Material.BLACK_STAINED_GLASS_PANE, " ", "none", null));
            }
        }
        viewer.openInventory(inv);
    }

    public static void openAdminInspect(Player admin, Team team) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(admin.getUniqueId())) {
            openBedrockAdminInspect(admin, team);
            return;
        }

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("inspect"), 27, CC.parseMixed("<#ff5555>Admin Inspect: " + team.getName()));
        
        inv.setItem(11, createItem(Material.BOOK, "&cView Main GUI", "view_team", team.getName(), "&7Open the team's main interface."));
        inv.setItem(13, createItem(Material.CHEST_MINECART, "&6View Mailbox", "open_mailbox", team.getName(), "&7Open the team's mailbox."));
        inv.setItem(15, createItem(Material.ENDER_CHEST, "&5View Enderchest", "open_ec", team.getName(), "&7Peek into the team enderchest."));
        
        for (int i = 0; i < 27; i++) {
            if (inv.getItem(i) == null) {
                inv.setItem(i, createItem(Material.GRAY_STAINED_GLASS_PANE, " ", "none", null));
            }
        }
        admin.openInventory(inv);
    }

    public static void openMemberManager(Player viewer, Team team, UUID targetId) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockMemberManager(viewer, team, targetId);
            return;
        }

        OfflinePlayer member = Bukkit.getOfflinePlayer(targetId);
        String memberName = member.getName() != null ? member.getName() : "Unknown";
        com.sryel.bharatcore.model.TeamRole tRole = team.getRole(targetId);

        Inventory inv = Bukkit.createInventory(new TeamMenuHolder("manager"), 36, CC.parseMixed("<#00fbff>Manage " + memberName));

        // Background
        ItemStack bg = createItem(Material.BLACK_STAINED_GLASS_PANE, " ", "none", null);
        for (int i = 0; i < 36; i++) inv.setItem(i, bg);

        // [4] Target Head
        inv.setItem(4, createPlayerHead(member, "&a" + memberName, "none", null,
                "&7Role: &f" + tRole.name(),
                "&7Status: " + (member.isOnline() ? "&a● Online" : "&c○ Offline")));

        // [10] Promote
        inv.setItem(10, createItem(Material.EMERALD, "&a&lPromote", "promote_member", targetId.toString(),
                "&7Increase this member's rank."));

        // [12] Demote
        inv.setItem(12, createItem(Material.REDSTONE, "&c&lDemote", "demote_member", targetId.toString(),
                "&7Decrease this member's rank."));

        // [14] Stats
        inv.setItem(14, createItem(Material.BOOK, "&b&lView Stats", "view_stats", targetId.toString(),
                "&7View this member's activity."));

        // [16] Kick
        inv.setItem(16, createItem(Material.BARRIER, "&c&lKick Member", "kick_member", targetId.toString(),
                "&7Remove this member from the team."));

        // [22] Transfer Leadership
        if (team.getLeader().equals(viewer.getUniqueId())) {
            inv.setItem(22, createItem(Material.NETHER_STAR, "&6&lTransfer Leadership", "transfer_leader", targetId.toString(),
                    "&7Make this member the new leader.",
                    "&c&lWARNING: &cYou will be demoted!"));
        }

        // [31] Back
        inv.setItem(31, createItem(Material.ARROW, "&cBack", "view_team", team.getName(),
                "&7Return to Team Info."));

        viewer.openInventory(inv);
    }

    private static void openBedrockTeamList(Player viewer, BharatCore plugin, int page) {
        List<Team> allTeams = new ArrayList<>(plugin.getTeamManager().getAllTeams());
        int totalTeams = allTeams.size();
        int pages = (int) Math.ceil(totalTeams / 18.0);
        if (pages == 0) pages = 1;
        int finalPage = Math.min(pages, Math.max(1, page));

        int start = (finalPage - 1) * 18;
        int end = Math.min(start + 18, totalTeams);

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Team List (" + finalPage + "/" + pages + ")")
            .content("Select a team to view their info:");

        List<Runnable> actions = new ArrayList<>();

        if (finalPage > 1) {
            form.button("§e[<] Previous Page");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockTeamList(viewer, plugin, finalPage - 1)));
        }

        for (int i = start; i < end; i++) {
            Team t = allTeams.get(i);
            form.button("§b" + t.getName() + "\n§8Lvl: " + t.getLevel() + " | Members: " + t.getAllMembers().size());
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, t)));
        }

        if (finalPage < pages) {
            form.button("§eNext Page [>]");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockTeamList(viewer, plugin, finalPage + 1)));
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockTeamTop(Player viewer, BharatCore plugin) {
        List<Team> topTeams = plugin.getTeamManager().getTopTeams();

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Top Teams")
            .content("The best teams on the server:");

        List<Runnable> actions = new ArrayList<>();

        int rank = 1;
        for (Team t : topTeams) {
            form.button("§6#" + rank + " §b" + t.getName() + "\n§8Lvl: " + t.getLevel() + " | Kills: " + t.getKills());
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> viewer.performCommand("team info " + t.getName())));
            rank++;
            if (rank > 10) break;
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockTeamProgression(Player viewer, Team team) {
        boolean isLeader = team.getLeader().equals(viewer.getUniqueId());
        com.sryel.bharatcore.model.TeamLevel nextLevel = com.sryel.bharatcore.BharatCore.getInstance().getConfigManager().teamLevels.get(team.getLevel() + 1);

        int maxExtraMembers = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.upgrade-max-members", 5);
        int maxExtraWarps   = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.upgrade-max-warps", 4);
        int maxExtraHomes   = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.upgrade-max-homes", 2);

        int memberPrice = (team.getExtraSlots() + 1) * 100;
        int allyPrice   = (team.getExtraAllies() + 1) * 250;
        int warpPrice   = (team.getExtraWarps() + 1) * 200;
        int homePrice   = (team.getExtraHomes() + 1) * 150;

        // Build content header
        StringBuilder content = new StringBuilder();
        content.append("§bTeam Level: §f").append(team.getLevel()).append("\n");
        content.append("§7Team Bank: §f").append((int) team.getBalance()).append(" Shards\n\n");

        if (nextLevel != null) {
            boolean reqPKills = team.getKills() >= nextLevel.getReqPlayerKills();
            boolean reqMobs   = team.getTotalMobsKilled() >= nextLevel.getReqMobsKilled();
            boolean reqBlocks = team.getTotalBlocksBroken() >= nextLevel.getReqBlocksBroken();

            content.append("§e── Level Up Requirements ──\n");
            content.append(reqPKills ? "§a✔" : "§c✘").append(" Player Kills: §f").append(team.getKills()).append(" / ").append(nextLevel.getReqPlayerKills()).append("\n");
            content.append(reqMobs   ? "§a✔" : "§c✘").append(" Mob Kills:    §f").append(team.getTotalMobsKilled()).append(" / ").append(nextLevel.getReqMobsKilled()).append("\n");
            content.append(reqBlocks ? "§a✔" : "§c✘").append(" Blocks:       §f").append(team.getTotalBlocksBroken()).append(" / ").append(nextLevel.getReqBlocksBroken()).append("\n\n");

            content.append("§e── Level ").append(nextLevel.getLevel()).append(" Rewards ──\n");
            content.append("§7+").append(nextLevel.getMaxMembersBonus()).append(" Members  ");
            content.append("§7+").append(nextLevel.getMaxAlliesBonus()).append(" Allies\n");
            content.append("§7+").append(nextLevel.getMaxWarpsBonus()).append(" Warps  ");
            content.append("§7+").append(nextLevel.getMaxHomesBonus()).append(" Homes\n");
            content.append("§7Eco Boost: ").append((int)(nextLevel.getEcoBoostMultiplier() * 100)).append("%\n");
            if (nextLevel.isUnlockColors()) content.append("§aUnlocks Team Colors!\n");
            content.append("\n§eCost: §f").append(nextLevel.getCostShards()).append(" Shards + $").append(nextLevel.getCostEco());
        } else {
            content.append("§a§lMAXIMUM LEVEL REACHED!\n§r§7Your team is fully leveled up.");
        }

        content.append("\n\n§e── Slot Shop (Team Bank) ──\n");
        content.append("§7Members: §f").append(team.getMaxMembers()).append("  Extra: ").append(team.getExtraSlots()).append("/").append(maxExtraMembers).append("\n");
        content.append("§7Allies:  §f").append(team.getMaxAllies()).append("  Extra: ").append(team.getExtraAllies()).append("\n");
        content.append("§7Warps:   §f").append(team.getMaxWarps()).append("  Extra: ").append(team.getExtraWarps()).append("/").append(maxExtraWarps).append("\n");
        content.append("§7Homes:   §f").append(team.getMaxHomes()).append("  Extra: ").append(team.getExtraHomes()).append("/").append(maxExtraHomes);

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Team Progression")
            .content(content.toString());

        List<Runnable> actions = new ArrayList<>();

        // Back
        form.button("\u00a7c[<] BACK TO TEAM");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, team)));

        // Level Up (leader only, if not max)
        if (nextLevel != null && isLeader) {
            form.button("\u00a7a\u00a7lLEVEL UP\n\u00a7r\u00a78Cost: " + nextLevel.getCostShards() + " Shards + $" + nextLevel.getCostEco());
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () ->
                openBedrockConfirmPurchase(viewer, team, "LEVEL UP", nextLevel.getCostShards() + " Shards + $" + nextLevel.getCostEco(), () -> {
                    viewer.performCommand("team levelup");
                    openTeamProgression(viewer, team);
                })
            ));
        }

        // Only leader can buy slots
        if (isLeader) {
            // +1 Member Slot
            if (team.getExtraSlots() >= maxExtraMembers) {
                form.button("\u00a78+1 Member Slot\n\u00a7cMAX REACHED");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () ->
                    CC.send(viewer, "<red>Your team has reached the max extra member slots.")));
            } else {
                form.button("\u00a7a+1 Member Slot\n\u00a7r\u00a78Cost: " + memberPrice + " Shards");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () ->
                    openBedrockConfirmPurchase(viewer, team, "+1 Member Slot", memberPrice + " Shards from Team Bank", () -> {
                        if (team.withdraw(memberPrice)) {
                            team.setExtraSlots(team.getExtraSlots() + 1);
                            BharatCore.getInstance().getTeamManager().addLog(team, "[Upgrades] " + viewer.getName() + " purchased an extra slot for " + memberPrice + " Shards.");
                            CC.send(viewer, "<green>Successfully purchased an extra member slot!");
                        } else {
                            CC.send(viewer, "<red>Not enough Shards in Team Bank! (" + memberPrice + " required)");
                        }
                        openTeamProgression(viewer, team);
                    })
                ));
            }

            // +1 Ally Slot
            form.button("\u00a7a+1 Ally Slot\n\u00a7r\u00a78Cost: " + allyPrice + " Shards");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () ->
                openBedrockConfirmPurchase(viewer, team, "+1 Ally Slot", allyPrice + " Shards from Team Bank", () -> {
                    if (team.withdraw(allyPrice)) {
                        team.setExtraAllies(team.getExtraAllies() + 1);
                        BharatCore.getInstance().getTeamManager().addLog(team, "[Upgrades] " + viewer.getName() + " purchased +1 Ally limit for " + allyPrice + " Shards.");
                        CC.send(viewer, "<green>Successfully purchased an extra ally slot!");
                    } else {
                        CC.send(viewer, "<red>Not enough Shards in Team Bank! (" + allyPrice + " required)");
                    }
                    openTeamProgression(viewer, team);
                })
            ));

            // +1 Warp Slot
            if (team.getExtraWarps() >= maxExtraWarps) {
                form.button("\u00a78+1 Warp Slot\n\u00a7cMAX REACHED");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () ->
                    CC.send(viewer, "<red>Your team has reached the max extra warps.")));
            } else {
                form.button("\u00a7a+1 Warp Slot\n\u00a7r\u00a78Cost: " + warpPrice + " Shards");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () ->
                    openBedrockConfirmPurchase(viewer, team, "+1 Warp Slot", warpPrice + " Shards from Team Bank", () -> {
                        if (team.withdraw(warpPrice)) {
                            team.setExtraWarps(team.getExtraWarps() + 1);
                            BharatCore.getInstance().getTeamManager().addLog(team, "[Upgrades] " + viewer.getName() + " purchased +1 Warp limit for " + warpPrice + " Shards.");
                            CC.send(viewer, "<green>Successfully purchased an extra warp slot!");
                        } else {
                            CC.send(viewer, "<red>Not enough Shards in Team Bank! (" + warpPrice + " required)");
                        }
                        openTeamProgression(viewer, team);
                    })
                ));
            }

            // +1 Home Slot
            if (team.getExtraHomes() >= maxExtraHomes) {
                form.button("\u00a78+1 Home Slot\n\u00a7cMAX REACHED");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () ->
                    CC.send(viewer, "<red>Your team has reached the max extra homes.")));
            } else {
                form.button("\u00a7a+1 Home Slot\n\u00a7r\u00a78Cost: " + homePrice + " Shards");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () ->
                    openBedrockConfirmPurchase(viewer, team, "+1 Home Slot", homePrice + " Shards from Team Bank", () -> {
                        if (team.withdraw(homePrice)) {
                            team.setExtraHomes(team.getExtraHomes() + 1);
                            BharatCore.getInstance().getTeamManager().addLog(team, "[Upgrades] " + viewer.getName() + " purchased +1 Home limit for " + homePrice + " Shards.");
                            CC.send(viewer, "<green>Successfully purchased an extra home slot!");
                        } else {
                            CC.send(viewer, "<red>Not enough Shards in Team Bank! (" + homePrice + " required)");
                        }
                        openTeamProgression(viewer, team);
                    })
                ));
            }
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    /** Generic buy confirmation modal for Bedrock players. */
    private static void openBedrockConfirmPurchase(Player viewer, Team team, String itemName, String costDisplay, Runnable onConfirm) {
        org.geysermc.cumulus.form.ModalForm.Builder modal = org.geysermc.cumulus.form.ModalForm.builder()
            .title("Confirm Purchase")
            .content("Purchase: §f" + itemName + "\n\nCost: §e" + costDisplay + "\n\n§7Proceed?")
            .button1("§aBuy Now")
            .button2("§cCancel");

        modal.validResultHandler((f, response) -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                if (response.clickedFirst()) {
                    onConfirm.run();
                } else {
                    openTeamProgression(viewer, team);
                }
            });
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, modal.build());
    }

    private static void openBedrockTeamWarps(Player viewer, Team team) {
        boolean isLeaderOrCoLeader = team.getLeader().equals(viewer.getUniqueId()) || team.getRole(viewer.getUniqueId()) == com.sryel.bharatcore.model.TeamRole.ADMIN;
        boolean isEmpty = team.getWarps().isEmpty();

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Team Warps")
            .content(isEmpty ? "No warps set yet!\nAs a leader you can set one here." : "Select a warp:");

        List<Runnable> actions = new ArrayList<>();
        form.button("§c[<] BACK TO TEAM");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, team)));

        // If empty and leader/admin, show a quick "Set Warp Here" button
        if (isEmpty && isLeaderOrCoLeader) {
            form.button("§a➕ Set Warp Here");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockSetWarpName(viewer, team)));
        }

        for (String warpName : team.getWarps().keySet()) {
            form.button("§b" + warpName);
            final String finalWarpName = warpName;
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                if (isLeaderOrCoLeader) {
                    openBedrockManageWarp(viewer, team, finalWarpName);
                } else {
                    viewer.performCommand("team warp " + finalWarpName);
                }
            }));
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockSetWarpName(Player viewer, Team team) {
        org.geysermc.cumulus.form.ModalForm.Builder modal = org.geysermc.cumulus.form.ModalForm.builder()
            .title("Set Team Warp")
            .content("Enter a name for the warp at your current location:")
            .button1("§aSet Warp")
            .button2("§cCancel");

        // ModalForm doesn't have text input; use CustomForm for text input
        org.geysermc.cumulus.form.CustomForm.Builder inputForm = org.geysermc.cumulus.form.CustomForm.builder()
            .title("Set Team Warp")
            .input("Warp Name", "e.g. base, mine, farm", "");

        inputForm.validResultHandler((f, response) -> {
            String name = response.asInput(0);
            if (name != null && !name.isBlank()) {
                com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> viewer.performCommand("team setwarp " + name.trim()));
            }
        });
        inputForm.invalidResultHandler((f, response) ->
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockTeamWarps(viewer, team)));

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, inputForm.build());
    }

    private static void openBedrockManageWarp(Player viewer, Team team, String warpName) {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Manage Warp")
            .content("Warp: " + warpName);

        form.button("Teleport");
        form.button("§cDelete Warp");
        form.button("§8Back");

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                if (index == 0) {
                    viewer.performCommand("team warp " + warpName);
                } else if (index == 1) {
                    viewer.performCommand("team delwarp " + warpName);
                } else if (index == 2) {
                    openBedrockTeamWarps(viewer, team);
                }
            });
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockTeamHomes(Player viewer, Team team) {
        boolean isLeaderOrCoLeader = team.getLeader().equals(viewer.getUniqueId()) || team.getRole(viewer.getUniqueId()) == com.sryel.bharatcore.model.TeamRole.ADMIN;
        boolean isEmpty = team.getHomes().isEmpty();

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Team Homes")
            .content(isEmpty ? "No homes set yet!\nAs a leader you can set one here." : "Select a home:");

        List<Runnable> actions = new ArrayList<>();
        form.button("§c[<] BACK TO TEAM");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, team)));

        // If empty and leader/admin, show a quick "Set Home Here" button
        if (isEmpty && isLeaderOrCoLeader) {
            form.button("§a➕ Set Home Here");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockSetHomeName(viewer, team)));
        }

        for (String homeName : team.getHomes().keySet()) {
            form.button("§b" + homeName);
            final String finalHomeName = homeName;
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                if (isLeaderOrCoLeader) {
                    openBedrockManageHome(viewer, team, finalHomeName);
                } else {
                    viewer.performCommand("team home " + finalHomeName);
                }
            }));
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockSetHomeName(Player viewer, Team team) {
        org.geysermc.cumulus.form.CustomForm.Builder inputForm = org.geysermc.cumulus.form.CustomForm.builder()
            .title("Set Team Home")
            .input("Home Name", "e.g. main, farm, mine", "");

        inputForm.validResultHandler((f, response) -> {
            String name = response.asInput(0);
            if (name != null && !name.isBlank()) {
                com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> viewer.performCommand("team sethome " + name.trim()));
            }
        });
        inputForm.invalidResultHandler((f, response) ->
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockTeamHomes(viewer, team)));

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, inputForm.build());
    }

    private static void openBedrockManageHome(Player viewer, Team team, String homeName) {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Manage Home")
            .content("Home: " + homeName);

        form.button("Teleport");
        form.button("§cDelete Home");
        form.button("§8Back");

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                if (index == 0) {
                    viewer.performCommand("team home " + homeName);
                } else if (index == 1) {
                    viewer.performCommand("team delhome " + homeName);
                } else if (index == 2) {
                    openBedrockTeamHomes(viewer, team);
                }
            });
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockTeamLogs(Player viewer, Team team) {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Team History")
            .content("Recent activity:\n");

        List<String> logs = team.getLogs();
        int max = Math.min(20, logs.size());
        StringBuilder sb = new StringBuilder("Recent activity:\n\n");
        for (int i = logs.size() - 1; i >= logs.size() - max; i--) {
            sb.append(logs.get(i)).append("\n");
        }
        form.content(sb.toString());

        form.button("§c[<] BACK TO TEAM");

        form.validResultHandler((f, response) -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, team));
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockTeamColor(Player viewer, Team team) {
        String[]   colors = {"#ff0000","#ffaa00","#ffff00","#00ff00","#00fbff","#0000ff","#aa00ff","#ff00ff","#ffffff"};
        String[]   names  = {"Red","Orange","Yellow","Lime","Cyan","Blue","Purple","Magenta","White"};

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Team Color")
            .content("Select a chat color for your team:");

        List<Runnable> actions = new ArrayList<>();
        form.button("§c[<] BACK TO TEAM");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, team)));

        for (int i = 0; i < colors.length; i++) {
            String hex = colors[i];
            form.button(names[i] + "\n" + hex);
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                viewer.performCommand("team setcolor " + hex);
                openTeamInfo(viewer, team);
            }));
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockMailbox(Player viewer, Team team) {
        List<com.sryel.bharatcore.manager.TeamManager.MailboxItem> items = BharatCore.getInstance().getTeamManager().getMailbox(team);
        
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Team Mailbox")
            .content(items.isEmpty() ? "Your team mailbox is empty." : "Items in mailbox:");

        List<Runnable> actions = new ArrayList<>();
        form.button("§c[<] BACK TO TEAM");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, team)));

        for (int i = 0; i < items.size(); i++) {
            com.sryel.bharatcore.manager.TeamManager.MailboxItem item = items.get(i);
            String name = item.item != null && item.item.hasItemMeta() && item.item.getItemMeta().hasDisplayName() ? item.item.getItemMeta().getDisplayName() : (item.item != null ? item.item.getType().name() : "Item");
            form.button(CC.stripAll(name) + " x" + (item.item != null ? item.item.getAmount() : 1) + "\n§8From: " + item.senderName);
            
            final int index = i;
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                // To collect, we just use a command or handle it here. The chest GUI handles it in listener.
                // It's easier to give the player the item and remove it from mailbox here.
                if (viewer.getInventory().firstEmpty() == -1) {
                    CC.send(viewer, "<red>Your inventory is full!");
                    return;
                }
                viewer.getInventory().addItem(item.item);
                BharatCore.getInstance().getTeamManager().getMailbox(team).remove(index);
                CC.send(viewer, "<green>Claimed item from mailbox.");
                openBedrockMailbox(viewer, team); // Refresh
            }));
            
            if (i >= 50) break; // Limit buttons
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockMemberStats(Player viewer, Team team, UUID memberId) {
        OfflinePlayer member = Bukkit.getOfflinePlayer(memberId);
        Team.MemberStats stats = team.getMemberStats(memberId);
        if (stats == null) stats = new Team.MemberStats();

        String memberName = member.getName() != null ? member.getName() : "Unknown";

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(memberName + "'s Stats")
            .content("§b" + memberName + "'s Statistics:\n\n" +
                     "§7Mobs Killed: §f" + stats.mobsKilled + "\n" +
                     "§7Blocks Broken: §f" + stats.blocksBroken + "\n" +
                     "§7Blocks Placed: §f" + stats.blocksPlaced + "\n" +
                     "§7Playtime: §f" + (stats.playtimeSeconds / 3600) + "h " + ((stats.playtimeSeconds % 3600) / 60) + "m");

        form.button("§c[<] BACK");
        
        form.validResultHandler((f, response) -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openTeamInfo(viewer, team));
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockAdminInspect(Player admin, Team team) {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Admin Inspect")
            .content("Inspecting Team: " + team.getName());

        List<Runnable> actions = new ArrayList<>();
        
        form.button("§cView Main GUI");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(admin, () -> openTeamInfo(admin, team)));
        
        form.button("§6View Mailbox");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(admin, () -> openMailbox(admin, team)));
        
        form.button("§5View Enderchest");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(admin, () -> admin.performCommand("team admin ec " + team.getName())));
        
        form.button("§4Force Disband");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(admin, () -> {
            admin.performCommand("team admin disband " + team.getName());
            admin.closeInventory();
        }));

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(admin, form.build());
    }

    private static void openBedrockMemberManager(Player viewer, Team team, UUID targetId) {
        OfflinePlayer member = Bukkit.getOfflinePlayer(targetId);
        String memberName = member.getName() != null ? member.getName() : "Unknown";
        com.sryel.bharatcore.model.TeamRole tRole = team.getRole(targetId);
        boolean isViewerLeader = team.getLeader().equals(viewer.getUniqueId());
        boolean isViewerMod = team.isModerator(viewer.getUniqueId());
        boolean online = member.isOnline();

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Manage " + memberName)
            .content(
                "Player: " + memberName + "\n" +
                "Role: " + tRole.name() + "\n" +
                "Status: " + (online ? "Online" : "Offline") + "\n\n" +
                "Choose an action:");

        List<Runnable> actions = new ArrayList<>();

        // View stats
        form.button("§b📊 View Stats");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openMemberStats(viewer, team, targetId)));

        if (tRole != com.sryel.bharatcore.model.TeamRole.LEADER) {
            // Promote
            form.button("§a⬆ Promote");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                viewer.performCommand("team promote " + memberName);
                openBedrockMemberList(viewer, team);
            }));

            // Demote
            form.button("§c⬇ Demote");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                viewer.performCommand("team demote " + memberName);
                openBedrockMemberList(viewer, team);
            }));

            // Kick
            form.button("§4🚫 Kick Member");
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                viewer.performCommand("team kick " + memberName);
                openBedrockMemberList(viewer, team);
            }));

            // Transfer Leadership (leader only)
            if (isViewerLeader) {
                form.button("§6👑 Transfer Leadership");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockTransferConfirm(viewer, team, targetId, memberName)));
            }
        }

        // Back
        form.button("§8[<] Back to Members");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockMemberList(viewer, team)));

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }

    private static void openBedrockTransferConfirm(Player viewer, Team team, UUID targetId, String targetName) {
        org.geysermc.cumulus.form.ModalForm.Builder modal = org.geysermc.cumulus.form.ModalForm.builder()
            .title("Transfer Leadership")
            .content("§cAre you sure you want to transfer leadership to §f" + targetName + "§c?\n\n§7You will be demoted to Admin. This cannot be easily undone!")
            .button1("§aYES, Transfer")
            .button2("§cCancel");

        modal.validResultHandler((f, response) -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                if (response.clickedFirst()) {
                    viewer.performCommand("team transfer " + targetName);
                } else {
                    openBedrockMemberManager(viewer, team, targetId);
                }
            });
        });
        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, modal.build());
    }
}
