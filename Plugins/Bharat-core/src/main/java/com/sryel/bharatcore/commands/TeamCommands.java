package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.TeamManager;
import com.sryel.bharatcore.model.Team;
import com.sryel.bharatcore.model.TeamRole;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.TeamGUI;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.*;
import revxrsal.commands.annotation.Suggest;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Command({ "team", "t", "tm", "teamchat" })
public class TeamCommands {

    private final BharatCore plugin;
    private final TeamManager manager;
    private final Map<UUID, Long> confirmDisband = new ConcurrentHashMap<>();
    private final Map<UUID, Long> sosCooldowns = new ConcurrentHashMap<>();

    public TeamCommands(BharatCore plugin) {
        this.plugin = plugin;
        this.manager = plugin.getTeamManager();
    }

    @Description("Open team info or list")
    public void team(Player p) {
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            TeamGUI.openNoTeamGUI(p, plugin);
        } else {
            TeamGUI.openTeamInfo(p, team);
        }
    }

    @Subcommand("help")
    @Description("Show team commands help")
    public void help(Player p) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        CC.send(p, "&b&lTeam Commands Help");
        CC.send(p, "<highlight>/team <neutral>- Open team info or list");
        CC.send(p, "<highlight>/team info <neutral>- View your team info");
        CC.send(p, "<highlight>/team create <name> <neutral>- Create a team");
        CC.send(p, "<highlight>/team invite <player> <neutral>- Invite someone");
        CC.send(p, "<highlight>/team join <team> <neutral>- Join an open team");
        CC.send(p, "<highlight>/team home <neutral>- Teleport to team home");
        CC.send(p, "<highlight>/team msg <message> <neutral>- Team chat");
        CC.send(p, "<highlight>/team chat <neutral>- Toggle team chat mode");
        CC.send(p, "<highlight>/team leave <neutral>- Leave your team");
        CC.send(p, "<highlight>/team list <neutral>- View all teams");
        CC.send(p, "<highlight>/team promote <player> <neutral>- Promote member");
        CC.send(p, "<highlight>/team demote <player> <neutral>- Demote member");
        CC.send(p, "<highlight>/team safepvp <neutral>- Toggle friendly fire");
        CC.send(p, "<highlight>/team rename <name> <neutral>- Rename the team");
        CC.send(p, "<highlight>/team open/close <neutral>- Toggle team access");
        CC.send(p, "<highlight>/team ec <neutral>- Open team enderchest");
        CC.send(p, "<highlight>/team ally <team> <neutral>- Send an ally request");
        CC.send(p, "<highlight>/team ally accept <team> <neutral>- Accept an ally request");
        CC.send(p, "<highlight>/team ally remove <team> <neutral>- Break an alliance");
        CC.send(p, "<highlight>/team ally list <neutral>- View current allies");
        CC.send(p, "<highlight>/team allychat <msg> <neutral>- Message allied teams");
        CC.send(p, "<highlight>/team sos <neutral>- Request help from your team");
    }

    @Subcommand("msg")
    @Description("Send a message to your team")
    public void msg(Player p, String message) {
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, "<error>You are not in a team.");
            return;
        }
        team.broadcast("<#7AFB00>[Team Chat] <white>" + p.getName() + ": <gray>" + message);
    }

    @Subcommand("allychat")
    @Description("Send a message to your team and allied teams")
    public void allychat(Player p, String message) {
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, "<error>You are not in a team.");
            return;
        }
        
        String formatted = "<#FF00FF>[Ally Chat] <white>" + p.getName() + " <dark_gray>(" + team.getName() + "): <gray>" + message;
        team.broadcast(formatted);
        
        for (UUID allyLeader : team.getAllies()) {
            Team ally = manager.getTeamByLeader(allyLeader);
            if (ally != null) {
                ally.broadcast(formatted);
            }
        }
    }

    @Subcommand({ "sos", "helpme" })
    @Description("Alert your team that you need immediate assistance")
    public void sos(Player p) {
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, "<error>You are not in a team.");
            return;
        }

        long now = System.currentTimeMillis();
        long last = sosCooldowns.getOrDefault(p.getUniqueId(), 0L);
        if (now - last < 60000L) {
            long remaining = (60000L - (now - last)) / 1000L;
            CC.send(p, "<error>You must wait " + remaining + " seconds before sending another SOS.");
            return;
        }

        sosCooldowns.put(p.getUniqueId(), now);
        CC.send(p, "<success>SOS alert sent to your team!");

        Location loc = p.getLocation();
        String world = loc.getWorld() != null ? loc.getWorld().getName() : "Unknown";
        
        net.kyori.adventure.text.Component alert1 = CC.parseMixed("<error><bold>⚠ ALERT ⚠</bold>");
        net.kyori.adventure.text.Component alert2 = CC.parseMixed("<white>" + p.getName() + " <gray>needs immediate assistance!")
            .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand("/tpa " + p.getName()))
            .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(CC.parseMixed("<success>Click to teleport")));
        net.kyori.adventure.text.Component alert3 = CC.parseMixed("<gray>Location: <white>" + world + " (" + loc.getBlockX() + ", " + loc.getBlockY() + ", " + loc.getBlockZ() + ")")
            .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand("/tpa " + p.getName()))
            .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(CC.parseMixed("<success>Click to teleport")));

        for (UUID memberId : team.getAllMembers()) {
            if (memberId.equals(p.getUniqueId())) continue;
            Player member = Bukkit.getPlayer(memberId);
            if (member != null) {
                member.sendMessage(alert1);
                member.sendMessage(alert2);
                member.sendMessage(alert3);
                member.playSound(member.getLocation(), org.bukkit.Sound.BLOCK_NOTE_BLOCK_PLING, 1.0f, 0.5f);
            }
        }
    }

    @Subcommand({ "chat", "toggle" })
    @Description("Toggle team chat mode")
    public void chat(Player p) {
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, "<error>You must be in a team to toggle team chat.");
            return;
        }
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
        if (profile == null) return;

        boolean newState = !profile.isTeamChatEnabled();
        profile.setTeamChatEnabled(newState);

        if (newState) {
            CC.send(p, "<#7AFB00>Team Chat enabled. All your messages will now be sent to your team.");
        } else {
            CC.send(p, "<error>Team Chat disabled. Your messages are now global.");
        }
    }

    @Subcommand("info")
    @Description("View your team info")
    public void info(Player p) {
        team(p);
    }

    @Subcommand("create")
    @Description("Create a new team")
    public void create(Player p, @revxrsal.commands.annotation.Optional String name) {
        if (name == null || name.isEmpty()) {
            com.sryel.bharatcore.utils.DialogManager.showTextInput(p, "CREATE TEAM", "Enter your team name:", "", (input) -> {
                if (input == null || input.isEmpty()) {
                    CC.send(p, plugin.getConfig().getString("team-settings.prefix", "<neutral>» ") + "<error>Team name cannot be empty.");
                    return;
                }
                p.performCommand("team create " + input);
            }, null);
            return;
        }
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        String regex = plugin.getConfig().getString("team-settings.name-regex", "^[a-zA-Z]+$");
        int maxLength = plugin.getConfig().getInt("team-settings.max-name-length", 12);

        if (!name.matches(regex)) {
            CC.send(p, prefix + "<error>Team names must follow the pattern: " + regex);
            return;
        }
        if (name.length() > maxLength) {
            CC.send(p, prefix + "<error>Team names cannot exceed " + maxLength + " characters.");
            return;
        }

        for (String word : plugin.getConfigManager().teamForbiddenWords) {
            if (name.toLowerCase().contains(word.toLowerCase())) {
                CC.send(p, prefix + "<error>That team name contains forbidden words.");
                return;
            }
        }

        if (manager.getTeamByName(name) != null) {
            CC.send(p, prefix + "<error>That team name is already taken.");
            return;
        }
        if (manager.getTeam(p.getUniqueId()) != null) {
            CC.send(p, prefix + "<error>You are already in a team.");
            return;
        }

        manager.createTeam(p.getUniqueId(), name);
        CC.send(p, prefix + "<success>Team '<highlight>" + name + "<success>' created! You are the leader.");
    }

    @Subcommand("invite")
    @Description("Invite a player to your team")
    public void invite(Player p, @Suggest("@players") Player target) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isModerator(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only moderators can invite players.");
            return;
        }

        int max = plugin.getTeamManager().getTotalLimit(team);
        if (team.getRoles().size() >= max) {
            CC.send(p, prefix + "<error>Your team is full! (Limit: " + max + ")");
            return;
        }

        if (manager.getTeam(target.getUniqueId()) != null) {
            CC.send(p, prefix + "<error>That player is already in a team.");
            return;
        }

        manager.invitePlayer(team.getLeader(), target.getUniqueId());
        CC.send(p, prefix + "<success>You invited <highlight>" + target.getName() + " <success>to join your team.");
        CC.send(target,
                prefix + "<warning>" + p.getName() + " <gray>invited you to join <white>" + team.getName() + "<gray>.");
        CC.send(target, "  <click:run_command:/team accept " + p.getName()
                + "><hover:show_text:'<success>Accept Invitation'><success><bold><u>ACCEPT</u></bold></green></hover></click>    " +
                "<click:run_command:/team deny " + p.getName()
                + "><hover:show_text:'<error>Decline Invitation'><error><bold><u>DECLINE</u></bold></red></hover></click>    " +
                "<click:run_command:/team deny " + p.getName() // Deny acts as ignore here as it clears the invite
                + "><hover:show_text:'<orange>Click to Ignore (Silently remove request)'><orange><bold><u>IGNORE</u></bold></orange></hover></click>");
    }

    @Subcommand("accept")
    @Description("Accept a team invite")
    public void accept(Player p, @Suggest("@players") OfflinePlayer leader) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        if (!manager.hasInvite(p.getUniqueId(), leader.getUniqueId())) {
            CC.send(p, prefix + "<error>You have no pending invite from that player.");
            return;
        }

        Team team = manager.getTeamByLeader(leader.getUniqueId());
        if (team == null) {
            CC.send(p, prefix + "<error>That team no longer exists.");
            manager.clearInvite(p.getUniqueId(), leader.getUniqueId());
            return;
        }

        if (manager.getTeam(p.getUniqueId()) != null) {
            CC.send(p, prefix + "<error>You are already in a team! Leave it first.");
            return;
        }

        int max = plugin.getTeamManager().getTotalLimit(team);
        if (team.getRoles().size() >= max) {
            CC.send(p, prefix + "<error>That team is currently full.");
            return;
        }

        manager.addMember(team, p.getUniqueId());
        manager.clearInvite(p.getUniqueId(), leader.getUniqueId());
        manager.addLog(team, "[Roster] " + p.getName() + " joined the team.");
        team.broadcast(prefix + "<highlight>" + p.getName() + " <success>has joined the team!");
        CC.send(p, prefix + "<success>You are now a member of <highlight>" + team.getName() + "<success>.");
    }

    @Subcommand("deny")
    @Description("Deny a team invite")
    public void deny(Player p, @Suggest("@players") OfflinePlayer leader) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        if (!manager.hasInvite(p.getUniqueId(), leader.getUniqueId())) {
            CC.send(p, prefix + "<error>No invite found from that player.");
            return;
        }
        manager.clearInvite(p.getUniqueId(), leader.getUniqueId());
        CC.send(p, prefix + "<warning>Invite denied.");
    }

    @Subcommand("join")
    @Description("Join an open team")
    public void join(Player p, String teamName) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeamByName(teamName);
        if (team == null) {
            CC.send(p, prefix + "<error>Team not found.");
            return;
        }
        if (!team.isOpen()) {
            CC.send(p, prefix + "<error>That team is closed. You need an invite.");
            return;
        }
        if (manager.getTeam(p.getUniqueId()) != null) {
            CC.send(p, prefix + "<error>You are already in a team.");
            return;
        }

        long cooldown = manager.getJoinCooldown(p.getUniqueId());
        if (cooldown > 0) {
            long diff = (cooldown - System.currentTimeMillis()) / 60000;
            CC.send(p, prefix + "<error>Join cooldown: " + (diff / 60) + "h " + (diff % 60) + "m remaining.");
            return;
        }

        int max = manager.getTotalLimit(team);
        if (team.getRoles().size() >= max) {
            CC.send(p, prefix + "<error>That team is full.");
            return;
        }

        manager.addMember(team, p.getUniqueId());
        manager.addLog(team, "[Roster] " + p.getName() + " joined the team.");
        team.broadcast(prefix + "<highlight>" + p.getName() + " <success>joined the team (Open Team)!");
        CC.send(p, prefix + "<success>You joined <highlight>" + team.getName() + "<success>.");
    }

    @Subcommand("leave")
    @Description("Leave your current team")
    public void leave(Player p) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, prefix + "<error>You are not in a team.");
            return;
        }
        if (team.getLeader().equals(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Leaders cannot leave. Use <warning>/team disband <error>or promote someone else.");
            return;
        }
        manager.removeMember(team, p.getUniqueId());
        manager.setJoinCooldown(p.getUniqueId());
        manager.addLog(team, "[Roster] " + p.getName() + " left the team.");
        team.broadcast(prefix + "<highlight>" + p.getName() + " <neutral>left the team.");
        CC.send(p, prefix + "<warning>You left the team.");
    }

    @Subcommand("disband")
    @Description("Disband your team")
    public void disband(Player p, @Optional String confirm) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.getLeader().equals(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only the team leader can disband the team.");
            return;
        }

        if (confirm == null || !confirm.equalsIgnoreCase("confirm")) {
            confirmDisband.put(p.getUniqueId(), System.currentTimeMillis() + 10000);
            CC.send(p, prefix + "<error>Are you sure? This will delete the team FOREVER.");
            CC.send(p, prefix + "<error>Type <warning>/team disband confirm <error>within 10 seconds.");
            return;
        }

        Long expiry = confirmDisband.get(p.getUniqueId());
        if (expiry == null || System.currentTimeMillis() > expiry) {
            CC.send(p, prefix + "<error>Confirmation expired. Try again.");
            return;
        }

        confirmDisband.remove(p.getUniqueId());
        manager.disbandTeam(p.getUniqueId());
        CC.send(p, prefix + "<error>Team disbanded.");
    }

    @Subcommand("kick")
    @Description("Kick a member from your team")
    public void kick(Player p, @Suggest("@players") OfflinePlayer target) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isModerator(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only moderators can kick members.");
            return;
        }
        if (!team.isMember(target.getUniqueId())) {
            CC.send(p, prefix + "<error>That player is not in your team.");
            return;
        }

        TeamRole pRole = team.getRole(p.getUniqueId());
        TeamRole tRole = team.getRole(target.getUniqueId());

        if (tRole.getWeight() >= pRole.getWeight()) {
            CC.send(p, prefix + "<error>You cannot kick someone with an equal or higher role!");
            return;
        }
        manager.removeMember(team, target.getUniqueId());
        manager.addLog(team, "[Roster] " + p.getName() + " kicked " + target.getName() + ".");
        team.broadcast(prefix + "<highlight>" + target.getName() + " <neutral>was kicked from the team.");
    }

    @Subcommand("sethome")
    @Description("Set a team home location")
    public void sethome(Player p, @revxrsal.commands.annotation.Optional @Default("home") String name) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isModerator(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only moderators can set a team home.");
            return;
        }

        if (!name.matches("^[a-zA-Z0-9_-]+$") || name.length() > 16) {
            CC.send(p, prefix + "<error>Invalid home name (alphanumeric, max 16 chars).");
            return;
        }

        if (team.getHome(name) == null && team.getHomes().size() >= team.getMaxHomes()) {
            CC.send(p, prefix + "<error>Your team has reached the maximum number of homes (" + team.getMaxHomes() + "). Upgrade your team to get more!");
            return;
        }

        team.setHome(name, p.getLocation());
        CC.send(p, prefix + "<success>Team home '<highlight>" + name + "<success>' set successfully!");
    }

    @Subcommand("home")
    @Description("Teleport to a team home")
    public void home(Player p, @revxrsal.commands.annotation.Optional String name) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, prefix + "<error>You are not in a team.");
            return;
        }
        
        if (name == null) {
            if (team.getHomes().containsKey("home")) {
                name = "home";
            } else {
                com.sryel.bharatcore.utils.TeamGUI.openTeamHomes(p, team);
                return;
            }
        }
        Location loc = team.getHome(name);
        if (loc == null) {
            CC.send(p, prefix + "<error>Team home '<highlight>" + name + "<error>' not found.");
            return;
        }

        int warmup = plugin.getConfig().getInt("team-settings.home-warmup", 3);
        if (p.hasPermission("bharatcore.teleport.bypass")) {
            if (com.sryel.bharatcore.BharatCore.isFolia())
                p.teleportAsync(loc);
            else
                p.teleport(loc);
            CC.send(p, prefix + "<success>Teleported to team home '<highlight>" + name + "<success>'.");
            return;
        }

        CC.send(p, prefix + "<neutral>Teleporting to team home '<highlight>" + name + "<neutral>' in <error>" + warmup + " seconds<neutral>...");
        new com.sryel.bharatcore.utils.SchedulerUtil.TeamHomeTask(p, loc, p.getLocation().clone(), warmup).start();
    }

    @Subcommand("delhome")
    @Description("Delete a team home")
    public void delhome(Player p, String name) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isModerator(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only moderators can delete team homes.");
            return;
        }

        if (team.getHome(name) == null) {
            CC.send(p, prefix + "<error>Team home '<highlight>" + name + "<error>' not found.");
            return;
        }

        team.removeHome(name);
        CC.send(p, prefix + "<error>Team home '<highlight>" + name + "<error>' deleted.");
    }

    @Subcommand("homes")
    @Description("Open the team homes menu")
    public void homes(Player p) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, prefix + "<error>You are not in a team.");
            return;
        }

        com.sryel.bharatcore.utils.TeamGUI.openTeamHomes(p, team);
    }

    @Subcommand("setwarp")
    @Description("Set a team warp location")
    public void setwarp(Player p, @revxrsal.commands.annotation.Suggest("@teamwarps") String name) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isModerator(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only moderators can set a team warp.");
            return;
        }

        if (!name.matches("^[a-zA-Z0-9_-]+$") || name.length() > 16) {
            CC.send(p, prefix + "<error>Invalid warp name (alphanumeric, max 16 chars).");
            return;
        }

        if (team.getWarp(name) == null && team.getWarps().size() >= team.getMaxWarps()) {
            CC.send(p, prefix + "<error>Your team has reached the maximum number of warps (" + team.getMaxWarps() + "). Upgrade your team to get more!");
            return;
        }

        team.setWarp(name, p.getLocation());
        CC.send(p, prefix + "<success>Team warp '<highlight>" + name + "<success>' set successfully!");
    }

    @Subcommand("warp")
    @Description("Teleport to a team warp")
    public void warp(Player p, @revxrsal.commands.annotation.Optional @revxrsal.commands.annotation.Suggest("@teamwarps") String name) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, prefix + "<error>You are not in a team.");
            return;
        }
        
        if (name == null) {
            com.sryel.bharatcore.utils.TeamGUI.openTeamWarps(p, team);
            return;
        }
        Location loc = team.getWarp(name);
        if (loc == null) {
            CC.send(p, prefix + "<error>Team warp '<highlight>" + name + "<error>' not found.");
            return;
        }

        int warmup = plugin.getConfig().getInt("team-settings.home-warmup", 3);
        if (p.hasPermission("bharatcore.teleport.bypass")) {
            if (com.sryel.bharatcore.BharatCore.isFolia())
                p.teleportAsync(loc);
            else
                p.teleport(loc);
            CC.send(p, prefix + "<success>Teleported to team warp '<highlight>" + name + "<success>'.");
            return;
        }

        CC.send(p, prefix + "<neutral>Teleporting to team warp '<highlight>" + name + "<neutral>' in <error>" + warmup + " seconds<neutral>...");
        new com.sryel.bharatcore.utils.SchedulerUtil.TeamHomeTask(p, loc, p.getLocation().clone(), warmup).start();
    }

    @Subcommand("delwarp")
    @Description("Delete a team warp")
    public void delwarp(Player p, @revxrsal.commands.annotation.Suggest("@teamwarps") String name) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isModerator(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only moderators can delete team warps.");
            return;
        }

        if (team.getWarp(name) == null) {
            CC.send(p, prefix + "<error>Team warp '<highlight>" + name + "<error>' not found.");
            return;
        }

        team.removeWarp(name);
        CC.send(p, prefix + "<error>Team warp '<highlight>" + name + "<error>' deleted.");
    }

    @Subcommand("warps")
    @Description("Open the team warps menu")
    public void warps(Player p) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, prefix + "<error>You are not in a team.");
            return;
        }

        com.sryel.bharatcore.utils.TeamGUI.openTeamWarps(p, team);
    }

    @Subcommand("list")
    @Description("View all teams")
    public void list(Player p, @Default("1") int page) {
        TeamGUI.openTeamList(p, plugin, page);
    }

    @Subcommand("open")
    @Description("Open your team for anyone to join")
    public void open(Player p) {
        toggleOpen(p, true);
    }

    @Subcommand("close")
    @Description("Close your team (invites only)")
    public void close(Player p) {
        toggleOpen(p, false);
    }

    private void toggleOpen(Player p, boolean open) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isModerator(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only moderators can toggle access.");
            return;
        }
        team.setOpen(open);
        team.setDirty(true);
        CC.send(p, prefix + "<success>Team is now " + (open ? "&2OPEN" : "&4CLOSED") + "<success>.");
    }

    @Subcommand("promote")
    @Description("Promote a team member")
    public void promote(Player p, @Suggest("@players") OfflinePlayer target) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isAdmin(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only team leaders or admins can promote members.");
            return;
        }
        if (!team.isMember(target.getUniqueId())) {
            CC.send(p, prefix + "<error>That player is not in your team.");
            return;
        }

        TeamRole currentRole = team.getRole(target.getUniqueId());
        if (currentRole == TeamRole.LEADER) {
            CC.send(p, prefix + "<error>You cannot promote the leader!");
            return;
        }
        if (currentRole == TeamRole.ADMIN) {
            CC.send(p, prefix + "<error>That player is already an Admin.");
            return;
        }

        TeamRole newRole = (currentRole == TeamRole.MEMBER) ? TeamRole.MODERATOR : TeamRole.ADMIN;
        team.addMember(target.getUniqueId(), newRole);
        manager.syncMemberRole(team.getLeader(), target.getUniqueId(), newRole);
        team.broadcast(prefix + "<highlight>" + target.getName() + " <neutral>is now a <warning>" + newRole.name() + "<neutral>!");
    }

    @Subcommand("demote")
    @Description("Demote a team member")
    public void demote(Player p, @Suggest("@players") OfflinePlayer target) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isAdmin(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only team leaders or admins can demote members.");
            return;
        }
        if (!team.isMember(target.getUniqueId())) {
            CC.send(p, prefix + "<error>That player is not in your team.");
            return;
        }

        TeamRole currentRole = team.getRole(target.getUniqueId());
        if (currentRole == TeamRole.LEADER) {
            CC.send(p, prefix + "<error>You cannot demote the leader!");
            return;
        }
        if (currentRole == TeamRole.MEMBER) {
            CC.send(p, prefix + "<error>That player is already a Member.");
            return;
        }

        TeamRole newRole = (currentRole == TeamRole.ADMIN) ? TeamRole.MODERATOR : TeamRole.MEMBER;
        team.addMember(target.getUniqueId(), newRole);
        manager.syncMemberRole(team.getLeader(), target.getUniqueId(), newRole);
        team.broadcast(prefix + "<highlight>" + target.getName() + " <neutral>has been demoted to <warning>" + newRole.name() + "<neutral>.");
    }

    @Subcommand({ "desc", "description" })
    @Description("Set your team's description")
    public void description(Player p, String description) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isAdmin(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only admins can set the description.");
            return;
        }
        if (description.length() > 64) {
            CC.send(p, prefix + "<error>Description too long (Max 64).");
            return;
        }
        team.setDescription(description);
        team.setDirty(true);
        CC.send(p, prefix + "<success>Team description updated!");
    }

    @Subcommand({ "rename", "name" })
    @Description("Rename your team")
    public void rename(Player p, String newName) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.getLeader().equals(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only the leader can rename the team.");
            return;
        }

        String regex = plugin.getConfig().getString("team-settings.name-regex", "^[a-zA-Z]+$");
        int maxLength = plugin.getConfig().getInt("team-settings.max-name-length", 12);

        if (!newName.matches(regex)) {
            CC.send(p, prefix + "<error>Invalid name format.");
            return;
        }
        if (newName.length() > maxLength) {
            CC.send(p, prefix + "<error>Team names cannot exceed " + maxLength + " characters.");
            return;
        }
        for (String word : plugin.getConfigManager().teamForbiddenWords) {
            if (newName.toLowerCase().contains(word.toLowerCase())) {
                CC.send(p, prefix + "<error>That name contains a forbidden word.");
                return;
            }
        }
        if (manager.getTeamByName(newName) != null) {
            CC.send(p, prefix + "<error>Name already taken.");
            return;
        }

        String oldName = team.getName();
        team.setName(newName);
        team.setDirty(true);
        team.broadcast(prefix + "<neutral>Team renamed from <highlight>" + oldName + " <neutral>to &b" + newName);
    }

    @Subcommand({ "safepvp", "ff", "friendlyfire" })
    @Description("Toggle friendly fire within your team")
    public void safepvp(Player p) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isModerator(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only mods can toggle Friendly Fire.");
            return;
        }
        team.setFriendlyFire(!team.isFriendlyFire());
        team.setDirty(true);
        team.broadcast(prefix + "<neutral>Friendly Fire is now " + (team.isFriendlyFire() ? "<success>Enabled" : "<error>Disabled"));
    }

    @Subcommand("ec")
    @Description("Open your team's enderchest")
    public void ec(Player p) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, prefix + "<error>You are not in a team.");
            return;
        }
        p.openInventory(team.getEnderchest());
        p.playSound(p.getLocation(), org.bukkit.Sound.BLOCK_ENDER_CHEST_OPEN, 1.0f, 1.0f);
    }

    @Subcommand({ "level", "lvl" })
    @Description("View your team's level and experience")
    public void level(Player p) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, prefix + "<error>You are not in a team.");
            return;
        }
        CC.send(p, "&b&lKills: <highlight>" + team.getKills());
        CC.send(p, "&b&lDeaths: <highlight>" + team.getDeaths());
        CC.send(p, "<neutral>&m----------------------------------------");
    }

    @Subcommand({ "deposit", "dep" })
    @Description("Deposit shards into your team bank")
    public void deposit(Player p, double amount) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, prefix + "<error>You are not in a team.");
            return;
        }
        if (amount <= 0) {
            CC.send(p, "<error>Amount must be positive.");
            return;
        }

        double balance = plugin.getShardsManager().getShards(p.getUniqueId());
        if (balance < amount) {
            CC.send(p, "<error>Insufficient shards.");
            return;
        }

        plugin.getShardsManager().takeShards(p.getUniqueId(), amount);
        team.deposit(amount);
        team.broadcast("<success>" + p.getName() + " <neutral>deposited <warning>" + amount + " <neutral>Shards into the team bank.");
    }

    @Subcommand({ "withdraw", "with" })
    @Description("Withdraw shards from your team bank")
    public void withdraw(Player p, double amount) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.isModerator(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only team moderators can withdraw.");
            return;
        }
        if (amount <= 0) {
            CC.send(p, "<error>Amount must be positive.");
            return;
        }

        if (!team.withdraw(amount)) {
            CC.send(p, "<error>Insufficient team balance.");
            return;
        }

        plugin.getShardsManager().addShards(p.getUniqueId(), amount);
        team.broadcast("<error>" + p.getName() + " <neutral>withdrew <warning>" + amount + " <neutral>Shards from the team bank.");
    }

    @Subcommand("top")
    @Description("View top teams")
    public void top(Player p) {
        TeamGUI.openTeamTop(p, plugin);
    }

    @Subcommand("upgrades")
    @Description("View and purchase team upgrades")
    public void upgrades(Player p) {
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, "<error>You must be in a team to view upgrades.");
            return;
        }
        TeamGUI.openTeamProgression(p, team);
    }

    @Subcommand({ "logs", "history" })
    @Description("View team history")
    public void logs(Player p) {
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null) {
            CC.send(p, "<error>You must be in a team to view logs.");
            return;
        }
        TeamGUI.openTeamLogs(p, team);
    }

    @Subcommand("color")
    @Description("Set team display color")
    public void color(Player p) {
        Team team = manager.getTeam(p.getUniqueId());
        if (team == null || !team.getLeader().equals(p.getUniqueId())) {
            CC.send(p, "<error>Only the leader can change team color.");
            return;
        }
        
        com.sryel.bharatcore.model.TeamLevel tl = plugin.getConfigManager().teamLevels.get(team.getLevel());
        if (tl == null || !tl.isUnlockColors()) {
            CC.send(p, "<error>Your team must reach a higher level to unlock Team Colors!");
            return;
        }
        
        TeamGUI.openTeamColor(p, team);
    }

    private int getMaxMembers(Player p) {
        return manager.getBaseLimit(p.getUniqueId());
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Ally System
    // ──────────────────────────────────────────────────────────────────────────

    @Subcommand("ally")
    @Description("Send an ally request to another team")
    public void ally(Player p, String targetTeamName) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team myTeam = manager.getTeam(p.getUniqueId());
        if (myTeam == null || !myTeam.getLeader().equals(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only the team leader can manage alliances.");
            return;
        }

        Team targetTeam = manager.getTeamByName(targetTeamName);
        if (targetTeam == null) {
            CC.send(p, prefix + "<error>Team '<highlight>" + targetTeamName + "<error>' not found.");
            return;
        }
        if (targetTeam.getLeader().equals(myTeam.getLeader())) {
            CC.send(p, prefix + "<error>You cannot ally with your own team.");
            return;
        }
        if (myTeam.isAlly(targetTeam.getLeader())) {
            CC.send(p, prefix + "<warning>You are already allied with <highlight>" + targetTeam.getName() + "<warning>.");
            return;
        }
        if (myTeam.getAllies().size() >= myTeam.getMaxAllies()) {
            CC.send(p, prefix + "<error>Your team has reached the maximum number of allies (" + myTeam.getMaxAllies() + ").");
            return;
        }
        if (targetTeam.getAllies().size() >= targetTeam.getMaxAllies()) {
            CC.send(p, prefix + "<error>That team has reached their maximum number of allies (" + targetTeam.getMaxAllies() + ").");
            return;
        }
        if (manager.hasAllyRequest(targetTeam.getLeader(), myTeam.getLeader())) {
            CC.send(p, prefix + "<warning>Ally request already pending for <highlight>" + targetTeam.getName() + "<warning>.");
            return;
        }

        manager.requestAlly(myTeam.getLeader(), targetTeam.getLeader());
        CC.send(p, prefix + "<success>Ally request sent to team <highlight>" + targetTeam.getName() + "<success>!");
        manager.addLog(myTeam, "[Diplomacy] " + p.getName() + " sent an ally request to " + targetTeam.getName());

        // Notify the target team leader if online
        org.bukkit.entity.Player targetLeaderPlayer = Bukkit.getPlayer(targetTeam.getLeader());
        if (targetLeaderPlayer != null) {
            CC.send(targetLeaderPlayer, prefix + "<warning>&lALLY REQUEST <neutral>| <highlight>" + myTeam.getName() + " <neutral>wants to ally with you!");
            CC.send(targetLeaderPlayer, "  <click:run_command:/team ally accept " + myTeam.getName()
                    + "><hover:show_text:'<success>Accept Alliance'><success><bold><u>ACCEPT</u></bold></green></hover></click>    "
                    + "<click:run_command:/team ally deny " + myTeam.getName()
                    + "><hover:show_text:'<error>Decline Alliance'><error><bold><u>DECLINE</u></bold></red></hover></click>");
        }
    }

    @Subcommand("ally accept")
    @Description("Accept an ally request")
    public void allyAccept(Player p, String requestingTeamName) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team myTeam = manager.getTeam(p.getUniqueId());
        if (myTeam == null || !myTeam.getLeader().equals(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only the team leader can manage alliances.");
            return;
        }

        Team requestingTeam = manager.getTeamByName(requestingTeamName);
        if (requestingTeam == null) {
            CC.send(p, prefix + "<error>Team '<highlight>" + requestingTeamName + "<error>' not found.");
            return;
        }
        if (!manager.hasAllyRequest(myTeam.getLeader(), requestingTeam.getLeader())) {
            CC.send(p, prefix + "<error>No pending ally request from <highlight>" + requestingTeamName + "<error>.");
            return;
        }
        if (myTeam.isAlly(requestingTeam.getLeader())) {
            CC.send(p, prefix + "<warning>You are already allied with <highlight>" + requestingTeam.getName() + "<warning>.");
            return;
        }
        if (myTeam.getAllies().size() >= myTeam.getMaxAllies()) {
            CC.send(p, prefix + "<error>Your team has reached the maximum number of allies (" + myTeam.getMaxAllies() + ").");
            return;
        }
        if (requestingTeam.getAllies().size() >= requestingTeam.getMaxAllies()) {
            CC.send(p, prefix + "<error>That team has reached their maximum number of allies (" + requestingTeam.getMaxAllies() + ").");
            return;
        }

        manager.acceptAlly(myTeam.getLeader(), requestingTeam.getLeader());
        myTeam.broadcast(prefix + "<success>&lALLY FORMED! <highlight>" + requestingTeam.getName() + " <success>is now your ally!");
        requestingTeam.broadcast(prefix + "<success>&lALLY FORMED! <highlight>" + myTeam.getName() + " <success>accepted your ally request!");
        manager.addLog(myTeam, "[Diplomacy] Formed alliance with " + requestingTeam.getName());
        manager.addLog(requestingTeam, "[Diplomacy] Alliance formed with " + myTeam.getName());
    }

    @Subcommand("ally deny")
    @Description("Deny an ally request")
    public void allyDeny(Player p, String requestingTeamName) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team myTeam = manager.getTeam(p.getUniqueId());
        if (myTeam == null || !myTeam.getLeader().equals(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only the team leader can manage alliances.");
            return;
        }

        Team requestingTeam = manager.getTeamByName(requestingTeamName);
        if (requestingTeam == null || !manager.hasAllyRequest(myTeam.getLeader(), requestingTeam.getLeader())) {
            CC.send(p, prefix + "<error>No pending ally request found.");
            return;
        }

        manager.clearAllyRequest(myTeam.getLeader(), requestingTeam.getLeader());
        CC.send(p, prefix + "<warning>Ally request from <highlight>" + requestingTeamName + "<warning> denied.");
    }

    @Subcommand("ally remove")
    @Description("Break an existing alliance")
    public void allyRemove(Player p, String targetTeamName) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team myTeam = manager.getTeam(p.getUniqueId());
        if (myTeam == null || !myTeam.getLeader().equals(p.getUniqueId())) {
            CC.send(p, prefix + "<error>Only the team leader can manage alliances.");
            return;
        }

        Team targetTeam = manager.getTeamByName(targetTeamName);
        if (targetTeam == null || !myTeam.isAlly(targetTeam.getLeader())) {
            CC.send(p, prefix + "<error>You are not allied with <highlight>" + targetTeamName + "<error>.");
            return;
        }

        manager.removeAlly(myTeam.getLeader(), targetTeam.getLeader());
        myTeam.broadcast(prefix + "<error>Alliance with <highlight>" + targetTeam.getName() + "<error> has been broken.");
        targetTeam.broadcast(prefix + "<error>&lALLIANCE BROKEN! <highlight>" + myTeam.getName() + "<error> removed you as an ally.");
        manager.addLog(myTeam, "[Diplomacy] " + p.getName() + " broke alliance with " + targetTeam.getName());
        manager.addLog(targetTeam, "[Diplomacy] " + myTeam.getName() + " broke the alliance.");
    }

    @Subcommand("ally list")
    @Description("View your team's current allies")
    public void allyList(Player p) {
        String prefix = plugin.getConfig().getString("team-settings.prefix", "<neutral>» ");
        Team myTeam = manager.getTeam(p.getUniqueId());
        if (myTeam == null) {
            CC.send(p, prefix + "<error>You are not in a team.");
            return;
        }

        Set<UUID> alliedLeaders = myTeam.getAllies();
        if (alliedLeaders.isEmpty()) {
            CC.send(p, prefix + "<neutral>Your team has no allies. Use <highlight>/team ally <team> <neutral>to request one.");
            return;
        }

        CC.send(p, "&b&lTeam Allies <neutral>(" + alliedLeaders.size() + ")");
        for (UUID leaderUuid : alliedLeaders) {
            Team allied = manager.getTeamByLeader(leaderUuid);
            if (allied == null) continue;
            String allyName = allied.getName();
            CC.send(p, " <neutral>• <highlight>" + allyName
                    + " <click:run_command:/team ally remove " + allyName
                    + "><hover:show_text:'<error>Break Alliance'> <error>[✕]</red></hover></click>");
        }
    }
    @Subcommand("admin inspect")
    @CommandPermission("bharatcore.admin")
    @Description("Inspect a team's menus")
    public void adminInspect(Player p, String teamName) {
        Team targetTeam = manager.getTeamByName(teamName);
        if (targetTeam == null) {
            CC.send(p, "<error>Team not found.");
            return;
        }
        TeamGUI.openAdminInspect(p, targetTeam);
    }

    @Subcommand("admin sendmail")
    @CommandPermission("bharatcore.admin")
    @Description("Send the item in your hand to a team's mailbox")
    public void adminSendMail(Player p, String teamName) {
        Team targetTeam = manager.getTeamByName(teamName);
        if (targetTeam == null) {
            CC.send(p, "<error>Team not found.");
            return;
        }
        org.bukkit.inventory.ItemStack item = p.getInventory().getItemInMainHand();
        if (item == null || item.getType() == org.bukkit.Material.AIR) {
            CC.send(p, "<error>You must hold an item to send!");
            return;
        }
        manager.addMailboxItem(targetTeam, item.clone(), p.getName());
        p.getInventory().setItemInMainHand(null);
        CC.send(p, "<success>Sent item to team " + targetTeam.getName() + "'s mailbox!");
    }

    @Subcommand("admin forcedisband")
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully disband a team")
    public void adminForceDisband(Player p, String teamName) {
        Team targetTeam = manager.getTeamByName(teamName);
        if (targetTeam == null) {
            CC.send(p, "<error>Team not found.");
            return;
        }
        manager.disbandTeam(targetTeam.getLeader());
        CC.send(p, "<success>Force-disbanded team " + teamName + ".");
    }

    @Subcommand("admin forcejoin")
    @CommandPermission("bharatcore.admin")
    @Description("Force a player to join a team")
    public void adminForceJoin(Player p, String teamName, OfflinePlayer target) {
        Team targetTeam = manager.getTeamByName(teamName);
        if (targetTeam == null) {
            CC.send(p, "<error>Team not found.");
            return;
        }
        Team oldTeam = manager.getTeam(target.getUniqueId());
        if (oldTeam != null) {
            manager.removeMember(oldTeam, target.getUniqueId());
        }
        targetTeam.addMember(target.getUniqueId(), TeamRole.MEMBER);
        manager.syncMemberRole(targetTeam.getLeader(), target.getUniqueId(), TeamRole.MEMBER);
        CC.send(p, "<success>Forced " + target.getName() + " into team " + teamName + ".");
        if (target.isOnline() && target.getPlayer() != null) {
            CC.send(target.getPlayer(), "<success>An admin has placed you into team " + teamName + ".");
        }
        manager.addLog(targetTeam, "[System] Admin " + p.getName() + " forced " + target.getName() + " to join.");
    }

    @Subcommand("admin setleader")
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully set a team's leader")
    public void adminSetLeader(Player p, String teamName, OfflinePlayer target) {
        Team targetTeam = manager.getTeamByName(teamName);
        if (targetTeam == null) {
            CC.send(p, "<error>Team not found.");
            return;
        }
        if (!targetTeam.isMember(target.getUniqueId())) {
            CC.send(p, "<error>Player must be in the team first.");
            return;
        }
        manager.transferLeadership(targetTeam, target.getUniqueId());
        CC.send(p, "<success>Set leader of " + teamName + " to " + target.getName() + ".");
        manager.addLog(targetTeam, "[System] Admin " + p.getName() + " set leader to " + target.getName() + ".");
    }

    @Subcommand("admin setbalance")
    @CommandPermission("bharatcore.admin")
    @Description("Forcefully set a team's balance")
    public void adminSetBalance(Player p, String teamName, double amount) {
        Team targetTeam = manager.getTeamByName(teamName);
        if (targetTeam == null) {
            CC.send(p, "<error>Team not found.");
            return;
        }
        targetTeam.setBalance(amount);
        CC.send(p, "<success>Set balance of " + teamName + " to " + amount + ".");
        manager.addLog(targetTeam, "[Bank] Admin " + p.getName() + " set balance to " + amount);
    }
}

