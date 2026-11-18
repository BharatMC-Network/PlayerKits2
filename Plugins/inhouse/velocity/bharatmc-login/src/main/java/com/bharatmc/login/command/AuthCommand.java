package com.bharatmc.login.command;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import net.kyori.adventure.text.Component;

import java.util.Optional;
import java.util.UUID;

public class AuthCommand implements SimpleCommand {

    private final BharatLogin plugin;

    public AuthCommand(BharatLogin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.admin.auth");
    }

    @Override
    public java.util.List<String> suggest(Invocation invocation) {
        String cmd = invocation.alias().toLowerCase();
        String[] args = invocation.arguments();

        if (cmd.equals("bharatlogin") || cmd.equals("bharatmc-login") || cmd.equals("bl") || cmd.equals("bharatmclogin")) {
            if (args.length <= 1) {
                java.util.List<String> subs = java.util.Arrays.asList("help", "debug", "reload");
                String current = args.length == 1 ? args[0].toLowerCase() : "";
                java.util.List<String> suggestions = new java.util.ArrayList<>();
                for (String sub : subs) {
                    if (sub.startsWith(current)) {
                        suggestions.add(sub);
                    }
                }
                return suggestions;
            } else if (args.length == 2 && args[0].equalsIgnoreCase("debug")) {
                java.util.List<String> debugSubs = java.util.Arrays.asList("on", "off", "toggle", "status");
                String current = args[1].toLowerCase();
                java.util.List<String> suggestions = new java.util.ArrayList<>();
                for (String sub : debugSubs) {
                    if (sub.startsWith(current)) {
                        suggestions.add(sub);
                    }
                }
                return suggestions;
            }
        }

        if (cmd.equals("forcedebug") && args.length <= 1) {
            java.util.List<String> debugSubs = java.util.Arrays.asList("on", "off", "toggle", "status");
            String current = args.length == 1 ? args[0].toLowerCase() : "";
            java.util.List<String> suggestions = new java.util.ArrayList<>();
            for (String sub : debugSubs) {
                if (sub.startsWith(current)) {
                    suggestions.add(sub);
                }
            }
            return suggestions;
        }
        
        if (cmd.startsWith("force") && args.length <= 1) {
            String current = args.length == 1 ? args[0].toLowerCase() : "";
            java.util.List<String> suggestions = new java.util.ArrayList<>();
            for (com.velocitypowered.api.proxy.Player p : plugin.getServer().getAllPlayers()) {
                if (p.getUsername().toLowerCase().startsWith(current)) {
                    suggestions.add(p.getUsername());
                }
            }
            return suggestions;
        }

        return java.util.Collections.emptyList();
    }

    @Override
    public void execute(Invocation invocation) {
        if (!invocation.source().hasPermission("bharatmc.admin.auth")) {
            invocation.source().sendMessage(AuthUtils.color("§cNo permission."));
            return;
        }

        if (invocation.source() instanceof Player) {
            Player player = (Player) invocation.source();
            if (plugin.isPlayerInLimbo(player.getUniqueId())) {
                player.sendMessage(AuthUtils.color("§cYou must authenticate before using admin commands!"));
                return;
            }
        }

        String[] args = invocation.arguments();
        String alias = invocation.alias().toLowerCase();

        if (alias.equals("forceauthhelp") || alias.equals("bharatmclogin") || alias.equals("bharatmc-login") || alias.equals("bl")) {
            if (!alias.equals("forceauthhelp") && args.length > 0) {
                if (args[0].equalsIgnoreCase("reload")) {
                    plugin.reloadConfig();
                    invocation.source().sendMessage(AuthUtils.color("§a[BharatLogin] Configuration reloaded successfully from config.yml. (Debug mode: " + (plugin.isDebugEnabled() ? "§aENABLED" : "§cDISABLED") + "§a)"));
                    return;
                } else if (args[0].equalsIgnoreCase("debug")) {
                    handleDebugToggle(invocation, args);
                    return;
                } else if (!args[0].equalsIgnoreCase("help")) {
                    invocation.source().sendMessage(AuthUtils.color("§cUsage: §e/" + alias + " <help|debug|reload>"));
                    return;
                }
            } else if (!alias.equals("forceauthhelp") && args.length == 0) {
                invocation.source().sendMessage(AuthUtils.color("§cUsage: §e/" + alias + " <help|debug|reload>"));
                return;
            }

            // ─── HEADER ───────────────────────────────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§f"));
            invocation.source().sendMessage(AuthUtils.color("§8§m══════════════════════════════════════════════════"));
            invocation.source().sendMessage(AuthUtils.color("     §b§lBharatMC Login §8— §7Complete Command Reference"));
            invocation.source().sendMessage(AuthUtils.color("§8§m══════════════════════════════════════════════════"));
            invocation.source().sendMessage(AuthUtils.color("§8  Aliases: §7/bharatmclogin help §8· §7/bharatmc-login help §8· §7/bl help"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── PLAYER (USER) COMMANDS ───────────────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§a§l▌ §7PLAYER COMMANDS"));
            invocation.source().sendMessage(AuthUtils.color("§e  /login §8[alias: /l] §7<password>          §8— §7Log in with your password"));
            invocation.source().sendMessage(AuthUtils.color("§e  /register §8[alias: /reg] §7<pass> <pass> §8— §7Register a new account"));
            invocation.source().sendMessage(AuthUtils.color("§e  /changepassword §8[alias: /changepass]    §8— §7Change your password"));
            invocation.source().sendMessage(AuthUtils.color("§e  /logout §8[alias: /destroysession]       §8— §7Destroy your current session"));
            invocation.source().sendMessage(AuthUtils.color("§e  /premium                                 §8— §7Switch your account to Premium"));
            invocation.source().sendMessage(AuthUtils.color("§e  /cracked                                 §8— §7Switch your account to Cracked"));
            invocation.source().sendMessage(AuthUtils.color("§e  /unregister §7<password>                 §8— §7Delete your account"));
            invocation.source().sendMessage(AuthUtils.color("§e  /2fa §7<enable|disable|code>             §8— §7Manage two-factor authentication"));
            invocation.source().sendMessage(AuthUtils.color("§e  /glist §8[alias: /alist, /findlist]       §8— §7List all online players across network"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── SYSTEM & CONFIG MANAGEMENT ───────────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§3§l▌ §7SYSTEM & CONFIG §8(requires §7bharatmc.admin.auth§8)"));
            invocation.source().sendMessage(AuthUtils.color("§e  /bl debug §8[on|off|toggle|status]       §8— §7Toggle debug logging & sync to config.yml"));
            invocation.source().sendMessage(AuthUtils.color("§e  /bl reload                               §8— §7Reload config.yml settings into memory"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── ADMIN — ACCOUNT MANAGEMENT ──────────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§c§l▌ §7ADMIN — ACCOUNT MANAGEMENT §8(requires §7bharatmc.admin.auth§8)"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forceinfo §7<player>                    §8— §7View full account details"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcehistory §7<player>                 §8— §7View player lifecycle history"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forceregister §7<player> <pass>         §8— §7Register an account for a player"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forceunregister §7<player>              §8— §7Soft-delete a player's account"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcepurge §7<player>                   §8— §7Hard-delete an account (permanent)"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcechangepassword §7<player> <pass>   §8— §7Change a player's password"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forceemail §7<player> <email>           §8— §7Set or update a player's email"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── ADMIN — AUTH & SESSION ───────────────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§6§l▌ §7ADMIN — AUTH & SESSION"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcelogin §7<player>                   §8— §7Bypass login/2FA for a player"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcestartsession §7<player>            §8— §7Force-create a session"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcedestroysession §7<player>          §8— §7Destroy a player's session"));
            invocation.source().sendMessage(AuthUtils.color("§e  /force2faoff §7<player>                  §8— §7Disable 2FA for a player"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcekick §7<player> [reason]           §8— §7Instantly kick a player from proxy"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── ADMIN — ACCOUNT TYPE ─────────────────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§d§l▌ §7ADMIN — ACCOUNT TYPE"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcepremium §7<player>                 §8— §7Set account to Premium (Mojang auth)"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcecracked §7<player>                 §8— §7Set account to Cracked (password auth)"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── ADMIN — IP & ALT DETECTION ──────────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§b§l▌ §7ADMIN — IP & ALT DETECTION"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forceviewip §7<ip>                      §8— §7List accounts registered from an IP"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcealts §7<player>                    §8— §7Show alt account network (recursive)"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── ADMIN — BLACKLIST ────────────────────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§4§l▌ §7ADMIN — BLACKLIST"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forceblacklist §7<player|ip> [reason]   §8— §7Permanently blacklist a player or IP"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forceunblacklist §7<player|ip>          §8— §7Remove from blacklist"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── ADMIN — IP WHITELIST (FAMILY EXEMPTIONS) ─────────────────────
            invocation.source().sendMessage(AuthUtils.color("§2§l▌ §7ADMIN — IP WHITELIST §8(family/shared-router exemptions)"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcewhitelist §7<player> [linked:<other>] [reason]"));
            invocation.source().sendMessage(AuthUtils.color("§8      └ §7Exempt a player from the IP account limit. Alts still detected."));
            invocation.source().sendMessage(AuthUtils.color("§8         Optional §elinked:<username> §8to record who they share a router with."));
            invocation.source().sendMessage(AuthUtils.color("§e  /forceunwhitelist §7<player>             §8— §7Remove IP limit exemption"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcewhitelistinfo §7<player>           §8— §7View whitelist audit (who, when, why, linked)"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcewhitelistlist                     §8— §7List all whitelisted players + audit data"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── ADMIN — ANTI-VPN & PROXY SYSTEM ──────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§5§l▌ §7ADMIN — ANTI-VPN & PROXY §8(antivpn.yml)"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forceantivpn §8[on|off|toggle|reload|status]  §8— §7Manage Anti-VPN module"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcevpnwhitelist add §7<player> [reason]    §8— §7Bypass VPN checks for player (cracked/premium)"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcevpnwhitelist remove §7<player>          §8— §7Remove player VPN bypass"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcevpnwhitelist list                       §8— §7List all VPN-bypassed players"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcevpnwhitelist info §7<player>             §8— §7View VPN bypass audit details"));
            invocation.source().sendMessage(AuthUtils.color("§f"));

            // ─── FOOTER ───────────────────────────────────────────────────────
            invocation.source().sendMessage(AuthUtils.color("§8§m══════════════════════════════════════════════════"));
            invocation.source().sendMessage(AuthUtils.color("§8  Plugin: §7BharatMC-Login v5.0.0 §8· §7by §bbrdshado"));
            invocation.source().sendMessage(AuthUtils.color("§8§m══════════════════════════════════════════════════"));
            invocation.source().sendMessage(AuthUtils.color("§f"));
            return;
        }

        // Handle commands that don't require a player name argument
        if (alias.equals("forceviewip")) {
            if (args.length < 1) {
                invocation.source().sendMessage(AuthUtils.color("§cUsage: /forceviewip <ip>"));
                return;
            }
            handleViewIP(invocation, args[0]);
            return;
        }

        if (alias.equals("forcedebug")) {
            handleDebugToggle(invocation, args);
            return;
        }

        if (alias.equals("forcewhitelistlist")) {
            handleForceWhitelistList(invocation);
            return;
        }

        if (alias.equals("forceantivpn")) {
            handleForceAntiVpn(invocation, args);
            return;
        }

        if (alias.equals("forcevpnwhitelist")) {
            handleForceVpnWhitelist(invocation, args);
            return;
        }

        if (args.length < 1) {
            invocation.source().sendMessage(AuthUtils.color("§cUsage: /" + alias + " <player> [args]"));
            return;
        }

        String targetName = args[0];

        switch (alias) {
            case "forceinfo":
                handleInfo(invocation, targetName);
                break;
            case "force2faoff":
                handle2FAOff(invocation, targetName);
                break;
            case "forcelogin":
                handleForceLogin(invocation, targetName);
                break;
            case "forceunregister":
                handleUnregister(invocation, targetName);
                break;
            case "forcechangepassword":
                handleForceChangePassword(invocation, targetName, args);
                break;
            case "fp":
            case "forcepremium":
                handleForceAccountType(invocation, targetName, "premium");
                break;
            case "fc":
            case "forcecracked":
                handleForceAccountType(invocation, targetName, "cracked");
                break;
            case "forceregister":
                handleForceRegister(invocation, targetName, args);
                break;
            case "fcm":
            case "forceemail":
            case "forcechangemail":
                handleForceChangeEmail(invocation, targetName, args);
                break;
            case "fs":
            case "forcestartsession":
                handleForceStartSession(invocation, targetName);
                break;
            case "ds":
            case "forcedestroysession":
                handleForceDestroySession(invocation, targetName);
                break;
            case "forcepurge":
                handleForcePurge(invocation, targetName);
                break;
            case "forcealts":
                handleAlts(invocation, targetName);
                break;
            case "forcehistory":
            case "iphistory":
            case "seenips":
                handleForceHistory(invocation, targetName, args);
                break;
            case "forcekick":
                handleForceKick(invocation, targetName, args);
                break;
            case "forceblacklist":
                handleForceBlacklist(invocation, targetName, args);
                break;
            case "forceunblacklist":
                handleForceUnblacklist(invocation, targetName);
                break;
            case "forcewhitelist":
                handleForceWhitelist(invocation, targetName, args);
                break;
            case "forceunwhitelist":
                handleForceUnwhitelist(invocation, targetName);
                break;
            case "forcewhitelistinfo":
                handleForceWhitelistInfo(invocation, targetName);
                break;
            default:
                invocation.source().sendMessage(AuthUtils.color("§cUnknown subcommand."));
                break;
        }
    }

    private void handleInfo(Invocation invocation, String targetName) {
        java.util.Optional<Player> onlineTarget = (Optional<Player>) (Object) plugin.getPlayer(targetName);
        UUID uuid;
        if (onlineTarget.isPresent()) {
            uuid = onlineTarget.get().getUniqueId();
        } else {
            uuid = plugin.getDatabaseManager().getUUIDByUsername(targetName);
            if (uuid == null) {
                invocation.source().sendMessage(AuthUtils.color("§cPlayer not found in database."));
                return;
            }
        }

        java.util.Map<String, Object> profile = plugin.getDatabaseManager().getProfile(uuid);
        if (profile != null) {
            String username   = (String) profile.get("username");
            String sessionIp  = plugin.getRedisManager().getSessionIp(username);
            String lastGroup  = plugin.getRedisManager().withCommands(cmd -> cmd.get("player:last_group:" + uuid));
            Long sessionTtl   = plugin.getRedisManager().withCommands(cmd -> cmd.ttl("auth:session:" + username.toLowerCase()));
            String lastIp     = (String) profile.get("ip_address"); // last recorded IP
            String accountType = (String) profile.get("account_type");
            String premiumUuidStr = (String) profile.get("premium_uuid");
            String premiumIdDisplay = premiumUuidStr != null ? "§f" + premiumUuidStr : "§c[null]";
            String typeColor = "premium".equalsIgnoreCase(accountType) ? "§6" : ("bedrock".equalsIgnoreCase(accountType) ? "§a" : "§c");

            invocation.source().sendMessage(AuthUtils.color("§f"));
            invocation.source().sendMessage(AuthUtils.color("§8[§a§l»§8] §m══════════════════════════════ §8[§a§l«§8]"));
            invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Nickname §a§l» §f" + username + " §8[" + typeColor + accountType.toUpperCase() + "§8]"));
            invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Unique ID §a§l» §7" + uuid));
            invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Premium ID §a§l» " + premiumIdDisplay));
            invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Email §a§l» §f" + (profile.get("email") != null ? profile.get("email") : "§c[not set]")));
            invocation.source().sendMessage(AuthUtils.color("§f  §8§m---------------------------------"));
            invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Session §a§l» " + (sessionIp != null ? "§aActive §7(" + (sessionTtl / 3600) + "h remaining)" : "§cInactive")));
            invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Last Server §a§l» §e" + (lastGroup != null ? lastGroup : "§c[unknown]")));
            invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Last IP §a§l» §7" + (lastIp != null ? lastIp : "§c[unknown]")));
            invocation.source().sendMessage(AuthUtils.color("§f  §8§m---------------------------------"));
            invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Registered §a§l» §7" + profile.get("registration_date")));
            invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Last Login §a§l» §7" + profile.get("last_login")));

            // Passive Intelligence Data
            String profileDataStr = plugin.getDatabaseManager().getProfileData(uuid);
            if (profileDataStr != null && !profileDataStr.isEmpty()) {
                try {
                    com.google.gson.JsonObject profileJson = com.google.gson.JsonParser.parseString(profileDataStr).getAsJsonObject();
                    invocation.source().sendMessage(AuthUtils.color("§f  §8§m---------------------------------"));
                    if (profileJson.has("bedrock_device_id")) {
                        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Device ID §a§l» §e" + profileJson.get("bedrock_device_id").getAsString()));
                    }
                    if (profileJson.has("client_brand")) {
                        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Client §a§l» §e" + profileJson.get("client_brand").getAsString() + " §7(v" + profileJson.get("protocol").getAsInt() + ")"));
                    }
                    if (profileJson.has("geoip")) {
                        com.google.gson.JsonObject geo = profileJson.getAsJsonObject("geoip");
                        String city = geo.has("city") ? geo.get("city").getAsString() : "Unknown City";
                        String country = geo.has("country") ? geo.get("country").getAsString() : "Unknown Country";
                        String isp = geo.has("isp") ? geo.get("isp").getAsString() : "Unknown ISP";
                        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Location §a§l» §e" + city + ", " + country + " §7(" + isp + ")"));
                    }
                } catch (Exception ignored) {}
            }

            invocation.source().sendMessage(AuthUtils.color("§8[§a§l»§8] §m══════════════════════════════ §8[§a§l«§8]"));
            invocation.source().sendMessage(AuthUtils.color("§f"));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer not found in database."));
        }
    }

    private void handleForceLogin(Invocation invocation, String targetName) {
        Optional<Player> target = (Optional<Player>) (Object) plugin.getPlayer(targetName);
        if (target.isPresent()) {
            Player player = target.get();
            plugin.getRedisManager().setSession(player.getUsername(), player.getRemoteAddress().getAddress().getHostAddress(), player.getUniqueId());
            plugin.getRedisManager().execute(cmd -> cmd.del("auth:2fa_pending:" + player.getUniqueId()));
            
            releaseAndRedirect(player);
            invocation.source().sendMessage(AuthUtils.color("§aForce-logged in " + targetName));
            player.sendMessage(AuthUtils.color("§aAn administrator has manually authenticated your session."));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer must be online to force-login."));
        }
    }

    private void handleUnregister(Invocation invocation, String targetName) {
        UUID targetUUID = resolveUUID(targetName);
        if (targetUUID == null || !plugin.getDatabaseManager().isRegistered(targetName)) {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer not found in database."));
            return;
        }
        
        // Soft delete the auth account
        plugin.getDatabaseManager().unregisterByUsername(targetName);
        plugin.getRedisManager().deleteSession(targetName);
        plugin.getRedisManager().execute(cmd -> {
            cmd.del("auth:premium:" + targetName.toLowerCase());
            cmd.del("auth:uuid:" + targetName.toLowerCase());
        });
        
        // But hard wipe their social data
        plugin.getDatabaseManager().wipeSocialData(targetUUID);
        
        // Wipe LuckPerms permissions
        try {
            net.luckperms.api.LuckPerms luckPerms = net.luckperms.api.LuckPermsProvider.get();
            luckPerms.getUserManager().loadUser(targetUUID).thenAcceptAsync(user -> {
                if (user != null) {
                    user.data().clear();
                    luckPerms.getUserManager().saveUser(user);
                }
            });
        } catch (Exception e) {
            plugin.getLogger().error("Failed to wipe LuckPerms data for " + targetName, e);
        }

        invocation.source().sendMessage(AuthUtils.color("§aUnregistered " + targetName + " and wiped social/permissions."));
        // Kick if online
        plugin.getPlayer(targetName).ifPresent(p ->
            p.disconnect(AuthUtils.color("§cYour account has been unregistered by an administrator.")));
    }

    private void handleForceRegister(Invocation invocation, String targetName, String[] args) {
        if (args.length < 2) {
            invocation.source().sendMessage(AuthUtils.color("§cUsage: /forceregister <player> <password>"));
            return;
        }
        if (args[1].contains(" ")) {
            invocation.source().sendMessage(AuthUtils.color("§cPassword must not contain spaces!"));
            return;
        }
        Optional<Player> target = (Optional<Player>) (Object) plugin.getPlayer(targetName);
        if (target.isPresent()) {
            Player player = target.get();
            String ip = player.getRemoteAddress().getAddress().getHostAddress();
            String hash = AuthUtils.hashPassword(args[1]);
            
            plugin.getDatabaseManager().register(player.getUniqueId(), player.getUsername(), hash, ip, "cracked");
            plugin.getDatabaseManager().setAccountType(player.getUniqueId(), "cracked");
            plugin.getRedisManager().setSession(player.getUsername(), ip, player.getUniqueId());
            plugin.getRedisManager().execute(cmd -> {
                cmd.del("auth:premium:" + player.getUsername().toLowerCase());
                cmd.del("auth:uuid:" + player.getUsername().toLowerCase());
            });
            
            invocation.source().sendMessage(AuthUtils.color("§aForce-registered " + targetName));
            releaseAndRedirect(player);
        } else {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer must be online."));
        }
    }

    private void handle2FAOff(Invocation invocation, String targetName) {
        UUID targetUUID = resolveUUID(targetName);
        if (targetUUID == null) {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer not found in database."));
            return;
        }
        plugin.getDatabaseManager().set2FASecret(targetUUID, null);
        plugin.getRedisManager().execute(cmd -> cmd.del("auth:2fa_pending:" + targetUUID));
        invocation.source().sendMessage(AuthUtils.color("§a[2FA] Forcefully disabled for " + targetName));
        plugin.getPlayer(targetName).ifPresent(p ->
            p.sendMessage(AuthUtils.color("§6[2FA] §eAn admin has disabled your 2FA.")));
    }

    private void handleForceChangePassword(Invocation invocation, String targetName, String[] args) {
        if (args.length < 2) {
            invocation.source().sendMessage(AuthUtils.color("§cUsage: /forcechangepassword <player> <new_password>"));
            return;
        }
        if (args[1].contains(" ")) {
            invocation.source().sendMessage(AuthUtils.color("§cNew password must not contain spaces!"));
            return;
        }
        UUID targetUUID = resolveUUID(targetName);
        if (targetUUID == null) {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer not found in database."));
            return;
        }
        String hash = AuthUtils.hashPassword(args[1]);
        plugin.getDatabaseManager().setPassword(targetUUID, hash);
        
        // Invalidate any active session so the user or any unauthorized holder must authenticate again
        plugin.getRedisManager().deleteSession(targetName);

        invocation.source().sendMessage(AuthUtils.color("§aSuccessfully changed password for " + targetName));
        plugin.getPlayer(targetName).ifPresent(p -> {
            p.sendMessage(AuthUtils.color("§6[Auth] §eYour password has been changed by an administrator. Please re-authenticate."));
            if (!plugin.isPlayerInLimbo(p.getUniqueId())) {
                plugin.captureToLimbo(p);
            }
        });
    }

    private void handleForceAccountType(Invocation invocation, String targetName, String type) {
        // ── For "premium": immediately resolve Mojang UUID and permanently embed it ──
        // This ensures doPreLogin always finds a premium_uuid on record and never
        // has to guess — the player is treated as premium forever, even after restarts.
        if ("premium".equals(type)) {
            invocation.source().sendMessage(AuthUtils.color("§7[Auth] §eLooking up Mojang profile for §f" + targetName + "§e..."));

            // Run async so we don't block the command thread with an HTTP call
            plugin.getServer().getScheduler().buildTask(plugin, () -> {
                UUID mojangUuid = null;
                try {
                    mojangUuid = plugin.fetchPremiumUUID(targetName);
                } catch (Exception e) {
                    plugin.getLogger().warn("[BharatLogin] Mojang API failed during /forcepremium for {}: {}", targetName, e.getMessage());
                }

                if (mojangUuid == null) {
                    // No Mojang account — forcing premium would disconnect the player every time
                    invocation.source().sendMessage(AuthUtils.color(
                        "§c[Auth] §f" + targetName + " §chas no Mojang account.\n" +
                        "§7Forcing premium mode would disconnect them on every join.\n" +
                        "§7If you want auto-login without password, use §e/forcestartsession §7instead."));
                    return;
                }

                final UUID finalMojangUuid = mojangUuid;

                // Resolve or create the DB row
                UUID targetUUID = resolveUUID(targetName);
                boolean inDb = false;
                if (targetUUID != null) {
                    java.util.Map<String, Object> profile = plugin.getDatabaseManager().getProfile(targetUUID);
                    inDb = (profile != null);
                }
                if (!inDb) {
                    // Not registered yet — create a placeholder row with the real Mojang UUID
                    plugin.getDatabaseManager().register(finalMojangUuid, targetName, null, "127.0.0.1", "premium");
                    targetUUID = finalMojangUuid;
                }

                // Update the DB row's uuid to the real Mojang UUID and set premium fields
                // updateLogin also migrates the uuid column so future lookups by UUID work correctly
                plugin.getDatabaseManager().updateLogin(targetName, finalMojangUuid, "127.0.0.1");
                plugin.getDatabaseManager().setAccountType(finalMojangUuid, "premium");
                plugin.getDatabaseManager().updatePremiumUUID(targetName, finalMojangUuid);

                // ── KEY FIX: purge any stale row for the same username with a different UUID ──
                // If the player previously joined cracked (offline UUID), a second row may exist.
                // Leaving it causes getAccountType() to randomly return "cracked" after restarts.
                plugin.getDatabaseManager().deleteStaleUsernameRows(targetName, finalMojangUuid);

                // Cache the premium status + UUID in Redis so the next join is instant
                plugin.getRedisManager().execute(cmd -> {
                    cmd.setex("auth:premium:" + targetName.toLowerCase(), 86400, "true");
                    cmd.setex("auth:uuid:" + targetName.toLowerCase(), 86400, finalMojangUuid.toString());
                });

                invocation.source().sendMessage(AuthUtils.color(
                    "§a[Auth] Successfully set §f" + targetName + " §ato §6PREMIUM§a.\n" +
                    "§7Mojang UUID: §f" + finalMojangUuid + "\n" +
                    "§7This is permanent — they will always auto-login via Mojang on every join."));

                Optional<Player> target = (Optional<Player>) (Object) plugin.getPlayer(targetName);
                if (target.isPresent()) {
                    invocation.source().sendMessage(AuthUtils.color("§7Note: Takes effect on next join. Kicking them now..."));
                    target.get().disconnect(AuthUtils.color("§6[Auth] §eYour account has been upgraded to Premium mode.\n§fPlease rejoin to apply changes."));
                }
            }).schedule();
            return;
        }


        // ── For "cracked" / other types: simple DB update ──
        UUID targetUUID = resolveUUID(targetName);
        boolean inDb = false;
        if (targetUUID != null) {
            java.util.Map<String, Object> profile = plugin.getDatabaseManager().getProfile(targetUUID);
            inDb = (profile != null);
        }
        if (!inDb) {
            UUID offlineUuid = java.util.UUID.nameUUIDFromBytes(("OfflinePlayer:" + targetName).getBytes(java.nio.charset.StandardCharsets.UTF_8));
            plugin.getDatabaseManager().register(offlineUuid, targetName, null, "127.0.0.1", type);
            targetUUID = offlineUuid;
        }

        plugin.getDatabaseManager().setAccountType(targetUUID, type);
        // Clear Redis premium cache so the cracked path is picked up immediately
        plugin.getRedisManager().execute(cmd -> {
            cmd.del("auth:premium:" + targetName.toLowerCase());
            cmd.del("auth:uuid:" + targetName.toLowerCase());
        });

        invocation.source().sendMessage(AuthUtils.color("§a[Auth] Set §f" + targetName + " §ato §c" + type.toUpperCase() + "§a mode."));

        Optional<Player> target = (Optional<Player>) (Object) plugin.getPlayer(targetName);
        if (target.isPresent()) {
            invocation.source().sendMessage(AuthUtils.color("§7Note: Takes effect on next join. Kicking them now..."));
            target.get().disconnect(AuthUtils.color("§6[Auth] §eYour account security mode has been updated.\n§fPlease join again to apply changes."));
        }
    }

    private void handleForceChangeEmail(Invocation invocation, String targetName, String[] args) {
        if (args.length < 2) {
            invocation.source().sendMessage(AuthUtils.color("§cUsage: /forceemail <player> <email>"));
            return;
        }
        Optional<Player> target = (Optional<Player>) (Object) plugin.getPlayer(targetName);
        if (target.isPresent()) {
            plugin.getDatabaseManager().setEmail(target.get().getUniqueId(), args[1]);
            invocation.source().sendMessage(AuthUtils.color("§aSet email for " + targetName + " to " + args[1]));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer must be online."));
        }
    }

    private void handleViewIP(Invocation invocation, String ip) {
        java.util.List<String> players = plugin.getDatabaseManager().getAllPlayersByIP(ip);
        if (players.isEmpty()) {
            invocation.source().sendMessage(AuthUtils.color("§cNo accounts found on IP: " + ip));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§6Accounts on " + ip + ": §f" + String.join(", ", players)));
        }
    }

    private void handleAlts(Invocation invocation, String targetName) {
        UUID uuid = resolveUUID(targetName);
        if (uuid == null) {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer not found in database."));
            return;
        }

        java.util.Map<String, java.util.List<String>> network = plugin.getDatabaseManager().getAltNetworkBreakdown(uuid);
        
        java.util.Set<String> allNames = new java.util.TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        for (java.util.List<String> list : network.values()) {
            allNames.addAll(list);
        }
        allNames.remove(targetName);
        
        if (allNames.isEmpty()) {
            invocation.source().sendMessage(AuthUtils.color("§a" + targetName + " has no known alternate accounts."));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§8[§c!§8] §c§lHistorical Alternate Accounts for §f" + targetName));
            invocation.source().sendMessage(AuthUtils.color("§7Matches: §e" + String.join(", ", allNames)));
            invocation.source().sendMessage(AuthUtils.color("§7Network breakdown by shared IPs:"));
            
            for (java.util.Map.Entry<String, java.util.List<String>> entry : network.entrySet()) {
                String ip = entry.getKey();
                java.util.List<String> accounts = entry.getValue();
                
                // Only show IPs that actually link multiple accounts
                if (accounts.size() > 1) {
                    invocation.source().sendMessage(AuthUtils.color("  §8└─ §b" + ip));
                    for (int i = 0; i < accounts.size(); i++) {
                        String prefix = (i == accounts.size() - 1) ? "      §8└─ §f" : "      §8├─ §f";
                        invocation.source().sendMessage(AuthUtils.color(prefix + accounts.get(i)));
                    }
                }
            }
        }
    }

    private void handleForcePurge(Invocation invocation, String targetName) {
        UUID targetUUID = resolveUUID(targetName);
        if (targetUUID == null) {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer not found in database."));
            return;
        }

        // Wipe Database records (Login + Social data)
        plugin.getDatabaseManager().purge(targetUUID);
        plugin.getRedisManager().deleteSession(targetName);
        plugin.getRedisManager().execute(cmd -> {
            cmd.del("auth:premium:" + targetName.toLowerCase());
            cmd.del("auth:uuid:" + targetName.toLowerCase());
        });
        
        // Wipe LuckPerms permissions
        try {
            net.luckperms.api.LuckPerms luckPerms = net.luckperms.api.LuckPermsProvider.get();
            luckPerms.getUserManager().loadUser(targetUUID).thenAcceptAsync(user -> {
                if (user != null) {
                    user.data().clear();
                    luckPerms.getUserManager().saveUser(user);
                }
            });
        } catch (Exception e) {
            plugin.getLogger().error("Failed to wipe LuckPerms data for " + targetName, e);
        }
        
        Optional<Player> target = (Optional<Player>) (Object) plugin.getPlayer(targetName);
        if (target.isPresent()) {
            target.get().disconnect(AuthUtils.color("§cYour profile has been completely purged from the server by an administrator."));
        }
        
        invocation.source().sendMessage(AuthUtils.color("§aCompletely purged all data for " + targetName + " from the database and LuckPerms."));
    }

    private void handleForceStartSession(Invocation invocation, String targetName) {
        Optional<Player> target = (Optional<Player>) (Object) plugin.getPlayer(targetName);
        if (target.isPresent()) {
            Player p = target.get();
            plugin.getRedisManager().setSession(targetName, p.getRemoteAddress().getAddress().getHostAddress(), p.getUniqueId());
            invocation.source().sendMessage(AuthUtils.color("§aForcefully started session for " + targetName));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer must be online to start an IP session."));
        }
    }

    private void handleForceDestroySession(Invocation invocation, String targetName) {
        plugin.getRedisManager().deleteSession(targetName);
        invocation.source().sendMessage(AuthUtils.color("§aForcefully destroyed session for " + targetName));
        
        plugin.getPlayer(targetName).ifPresent(p -> {
            p.sendMessage(AuthUtils.color("§6[Auth] §eYour session has been terminated by an administrator."));
            // Force capture back into limbo if not already there
            if (!plugin.isPlayerInLimbo(p.getUniqueId())) {
                plugin.captureToLimbo(p);
            }
        });
    }

    private void handleForceHistory(Invocation invocation, String targetName, String[] args) {
        int page = 1;
        if (args.length > 1) {
            try {
                page = Math.max(1, Integer.parseInt(args[1]));
            } catch (NumberFormatException ignored) {}
        }
        final int targetPage = page;
        final int pageSize = 8;
        final int offset = (targetPage - 1) * pageSize;

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            int totalRecords = plugin.getDatabaseManager().getIpHistoryCount(targetName);
            if (totalRecords == 0) {
                invocation.source().sendMessage(AuthUtils.color("&cNo IP history found for player: " + targetName));
                return;
            }

            int totalPages = (int) Math.ceil((double) totalRecords / pageSize);
            int safePage = Math.min(targetPage, totalPages);
            int safeOffset = (safePage - 1) * pageSize;

            java.util.List<java.util.Map<String, Object>> ipHistory = plugin.getDatabaseManager().getIpHistoryPaginated(targetName, pageSize, safeOffset);

            invocation.source().sendMessage(AuthUtils.color("&8&m────────────────────────────────────────────────────"));
            invocation.source().sendMessage(AuthUtils.color("&b&l  BHARATMC IP INTELLIGENCE &8| &f" + targetName));
            invocation.source().sendMessage(AuthUtils.color("&7  Page &e" + safePage + "&7 of &e" + totalPages + " &8(&f" + totalRecords + " total records&8)"));
            invocation.source().sendMessage(AuthUtils.color("&8&m────────────────────────────────────────────────────"));

            boolean canViewFullIp = invocation.source().hasPermission("bharatmc.admin.ip.view");

            for (java.util.Map<String, Object> rec : ipHistory) {
                String ip = (String) rec.get("ip_address");
                String masked = (String) rec.get("masked_ip");
                String displayIp = canViewFullIp ? ip : (masked != null ? masked : AuthUtils.getMaskedIP(ip));
                String lastSeen = rec.get("last_seen") != null ? rec.get("last_seen").toString() : "Unknown";
                String firstSeen = rec.get("first_seen") != null ? rec.get("first_seen").toString() : "Unknown";

                invocation.source().sendMessage(AuthUtils.color(" &8• &b" + displayIp + " &8| &7Last: &e" + lastSeen + " &8(First: " + firstSeen + ")"));
            }

            invocation.source().sendMessage(AuthUtils.color("&8&m────────────────────────────────────────────────────"));
            StringBuilder footer = new StringBuilder();
            if (safePage > 1) {
                footer.append("&a[/forcehistory ").append(targetName).append(" ").append(safePage - 1).append("] ");
            }
            footer.append("&ePage ").append(safePage).append("/").append(totalPages);
            if (safePage < totalPages) {
                footer.append(" &a[/forcehistory ").append(targetName).append(" ").append(safePage + 1).append("]");
            }
            invocation.source().sendMessage(AuthUtils.color(footer.toString()));
            invocation.source().sendMessage(AuthUtils.color("&8&m────────────────────────────────────────────────────"));
        }).schedule();
    }

    private void handleForceKick(Invocation invocation, String targetName, String[] args) {
        Optional<Player> target = (Optional<Player>) (Object) plugin.getPlayer(targetName);
        if (target.isPresent()) {
            StringBuilder reason = new StringBuilder("§cYou were kicked by an administrator.");
            if (args.length > 1) {
                reason = new StringBuilder();
                for (int i = 1; i < args.length; i++) {
                    reason.append(args[i]).append(" ");
                }
            }
            target.get().disconnect(AuthUtils.color(reason.toString().trim()));
            invocation.source().sendMessage(AuthUtils.color("§aForcefully kicked " + targetName + " from the network."));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§cPlayer " + targetName + " is not currently online."));
        }
    }

    private void handleForceWhitelist(Invocation invocation, String targetName, String[] args) {
        // Parse optional linked:<player> token and remaining words as reason
        // Example: /forcewhitelist exterminator000 linked:master074200 Cousins sharing same router
        String linkedWith = null;
        java.util.List<String> reasonParts = new java.util.ArrayList<>();
        for (int i = 1; i < args.length; i++) {
            if (args[i].toLowerCase().startsWith("linked:") && linkedWith == null) {
                String val = args[i].substring(7).trim();
                if (!val.isEmpty()) linkedWith = val;
            } else {
                reasonParts.add(args[i]);
            }
        }
        String reason = reasonParts.isEmpty() ? null : String.join(" ", reasonParts);

        // Determine admin name — player or CONSOLE
        String adminName = invocation.source() instanceof Player
            ? ((Player) invocation.source()).getUsername()
            : "CONSOLE";

        plugin.getDatabaseManager().addIpWhitelist(targetName, adminName, linkedWith, reason);

        invocation.source().sendMessage(AuthUtils.color("§f"));
        invocation.source().sendMessage(AuthUtils.color("§8[§a§l»§8] §m══════════════════════════════ §8[§a§l«§8]"));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7IP Whitelist §a§l» §aADDED"));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Player       §a§l» §f" + targetName));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Linked With  §a§l» " + (linkedWith != null ? "§b" + linkedWith : "§8§o[not specified]")));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7By           §a§l» §e" + adminName));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Reason       §a§l» §f" + (reason != null ? reason : "§7No reason provided")));
        invocation.source().sendMessage(AuthUtils.color("§8[§a§l»§8] §m══════════════════════════════ §8[§a§l«§8]"));
        invocation.source().sendMessage(AuthUtils.color("§7§o" + targetName + " can now join even if the IP account limit is reached."));
        invocation.source().sendMessage(AuthUtils.color("§7§oAlt detection is unchanged — they will still appear in /forcealts."));
    }

    private void handleForceUnwhitelist(Invocation invocation, String targetName) {
        boolean removed = plugin.getDatabaseManager().removeIpWhitelist(targetName);
        if (removed) {
            invocation.source().sendMessage(AuthUtils.color("§a[Whitelist] Removed IP limit exemption for §f" + targetName + "§a."));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§c[Whitelist] §f" + targetName + "§c is not in the IP whitelist."));
        }
    }

    private void handleForceWhitelistInfo(Invocation invocation, String targetName) {
        java.util.Map<String, Object> info = plugin.getDatabaseManager().getIpWhitelistInfo(targetName);
        if (info == null) {
            invocation.source().sendMessage(AuthUtils.color("§c[Whitelist] §f" + targetName + "§c is not on the IP whitelist."));
            return;
        }
        String linkedWith = (String) info.get("linked_with");
        invocation.source().sendMessage(AuthUtils.color("§f"));
        invocation.source().sendMessage(AuthUtils.color("§8[§a§l»§8] §m══════════════════════════════ §8[§a§l«§8]"));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7IP Whitelist Record"));
        invocation.source().sendMessage(AuthUtils.color("§f  §8§m---------------------------------"));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Player          §a§l» §f" + targetName));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Linked With     §a§l» " + (linkedWith != null ? "§b" + linkedWith : "§8§o[not specified]")));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Whitelisted By  §a§l» §e" + info.get("whitelisted_by")));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Reason          §a§l» §f" + info.get("reason")));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7Date            §a§l» §7" + info.get("whitelisted_at")));
        invocation.source().sendMessage(AuthUtils.color("§8[§a§l»§8] §m══════════════════════════════ §8[§a§l«§8]"));
        invocation.source().sendMessage(AuthUtils.color("§f"));
    }

    private void handleForceWhitelistList(Invocation invocation) {
        java.util.List<java.util.Map<String, Object>> all = plugin.getDatabaseManager().getAllIpWhitelisted();
        if (all.isEmpty()) {
            invocation.source().sendMessage(AuthUtils.color("§7[Whitelist] No players are currently on the IP whitelist."));
            return;
        }
        invocation.source().sendMessage(AuthUtils.color("§f"));
        invocation.source().sendMessage(AuthUtils.color("§8[§a§l»§8] §m══════════════════════════════ §8[§a§l«§8]"));
        invocation.source().sendMessage(AuthUtils.color("§f  §a§l» §7IP Whitelist — §e" + all.size() + " §7player(s)"));
        invocation.source().sendMessage(AuthUtils.color("§f  §8§m---------------------------------"));
        for (java.util.Map<String, Object> entry : all) {
            String linked = (String) entry.get("linked_with");
            invocation.source().sendMessage(AuthUtils.color(
                "§f  §a" + entry.get("username") +
                (linked != null ? "§7 ↔ §b" + linked : "") +
                "§7 — by §e" + entry.get("whitelisted_by") +
                "§7 on §7" + entry.get("whitelisted_at") +
                (entry.get("reason") != null ? "§7 [§f" + entry.get("reason") + "§7]" : "")
            ));
        }
        invocation.source().sendMessage(AuthUtils.color("§8[§a§l»§8] §m══════════════════════════════ §8[§a§l«§8]"));
        invocation.source().sendMessage(AuthUtils.color("§f"));
    }

    // ──────────────────────────────────────────────────────────────────────────
    //  Anti-VPN & Proxy Handlers
    // ──────────────────────────────────────────────────────────────────────────

    private void handleForceAntiVpn(Invocation invocation, String[] args) {
        if (plugin.getAntiVpnManager() == null) {
            invocation.source().sendMessage(AuthUtils.color("§c[Anti-VPN] Anti-VPN subsystem is not loaded."));
            return;
        }

        if (args.length == 0 || args[0].equalsIgnoreCase("status")) {
            boolean enabled = plugin.getAntiVpnManager().isEnabled();
            invocation.source().sendMessage(AuthUtils.color("§f"));
            invocation.source().sendMessage(AuthUtils.color("§8[§d§l»§8] §m══════════════════════════════ §8[§d§l«§8]"));
            invocation.source().sendMessage(AuthUtils.color("§f  §d§l» §7Anti-VPN System §8(antivpn.yml)"));
            invocation.source().sendMessage(AuthUtils.color("§f  §8§m---------------------------------"));
            invocation.source().sendMessage(AuthUtils.color("§f  §d§l» §7Status: " + (enabled ? "§aENABLED" : "§cDISABLED")));
            invocation.source().sendMessage(AuthUtils.color("§f  §d§l» §7Manage: §e/forceantivpn <on|off|toggle|reload>"));
            invocation.source().sendMessage(AuthUtils.color("§f  §d§l» §7Whitelist: §e/forcevpnwhitelist <add|remove|list|info>"));
            invocation.source().sendMessage(AuthUtils.color("§8[§d§l»§8] §m══════════════════════════════ §8[§d§l«§8]"));
            invocation.source().sendMessage(AuthUtils.color("§f"));
            return;
        }

        String sub = args[0].toLowerCase();
        if (sub.equals("reload")) {
            plugin.getAntiVpnManager().reload();
            invocation.source().sendMessage(AuthUtils.color("§a[Anti-VPN] Reloaded configuration from antivpn.yml. Status: " + (plugin.getAntiVpnManager().isEnabled() ? "§aENABLED" : "§cDISABLED")));
        } else if (sub.equals("on") || sub.equals("enable") || sub.equals("true")) {
            plugin.getAntiVpnManager().setEnabled(true);
            invocation.source().sendMessage(AuthUtils.color("§a[Anti-VPN] System is now §a§lENABLED§a and saved to antivpn.yml."));
        } else if (sub.equals("off") || sub.equals("disable") || sub.equals("false")) {
            plugin.getAntiVpnManager().setEnabled(false);
            invocation.source().sendMessage(AuthUtils.color("§c[Anti-VPN] System is now §c§lDISABLED§c and saved to antivpn.yml."));
        } else if (sub.equals("toggle")) {
            boolean nextState = !plugin.getAntiVpnManager().isEnabled();
            plugin.getAntiVpnManager().setEnabled(nextState);
            invocation.source().sendMessage(AuthUtils.color("§e[Anti-VPN] System toggled to: " + (nextState ? "§a§lENABLED" : "§c§lDISABLED")));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§cUsage: /forceantivpn <on|off|toggle|reload|status>"));
        }
    }

    private void handleForceVpnWhitelist(Invocation invocation, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            invocation.source().sendMessage(AuthUtils.color("§f"));
            invocation.source().sendMessage(AuthUtils.color("§8[§b§l»§8] §m══════════════════════════════ §8[§b§l«§8]"));
            invocation.source().sendMessage(AuthUtils.color("§f  §b§l» §7Anti-VPN Player Bypass Whitelist"));
            invocation.source().sendMessage(AuthUtils.color("§f  §8§m---------------------------------"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcevpnwhitelist add <player> [reason]"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcevpnwhitelist remove <player>"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcevpnwhitelist info <player>"));
            invocation.source().sendMessage(AuthUtils.color("§e  /forcevpnwhitelist list"));
            invocation.source().sendMessage(AuthUtils.color("§8[§b§l»§8] §m══════════════════════════════ §8[§b§l«§8]"));
            invocation.source().sendMessage(AuthUtils.color("§f"));
            return;
        }

        String sub = args[0].toLowerCase();
        switch (sub) {
            case "list": {
                java.util.List<java.util.Map<String, Object>> all = plugin.getDatabaseManager().getAllVpnWhitelisted();
                if (all.isEmpty()) {
                    invocation.source().sendMessage(AuthUtils.color("§7[Anti-VPN] No players are currently on the VPN bypass whitelist."));
                    return;
                }
                invocation.source().sendMessage(AuthUtils.color("§f"));
                invocation.source().sendMessage(AuthUtils.color("§8[§b§l»§8] §m══════════════════════════════ §8[§b§l«§8]"));
                invocation.source().sendMessage(AuthUtils.color("§f  §b§l» §7VPN Whitelist — §e" + all.size() + " §7bypassed player(s)"));
                invocation.source().sendMessage(AuthUtils.color("§f  §8§m---------------------------------"));
                for (java.util.Map<String, Object> entry : all) {
                    invocation.source().sendMessage(AuthUtils.color(
                        "§f  §a" + entry.get("username") +
                        "§7 — by §e" + entry.get("whitelisted_by") +
                        "§7 on §7" + entry.get("whitelisted_at") +
                        (entry.get("reason") != null ? "§7 [§f" + entry.get("reason") + "§7]" : "")
                    ));
                }
                invocation.source().sendMessage(AuthUtils.color("§8[§b§l»§8] §m══════════════════════════════ §8[§b§l«§8]"));
                invocation.source().sendMessage(AuthUtils.color("§f"));
                break;
            }
            case "add": {
                if (args.length < 2) {
                    invocation.source().sendMessage(AuthUtils.color("§cUsage: /forcevpnwhitelist add <player> [reason]"));
                    return;
                }
                String target = args[1];
                java.util.List<String> reasonParts = new java.util.ArrayList<>();
                for (int i = 2; i < args.length; i++) {
                    reasonParts.add(args[i]);
                }
                String reason = reasonParts.isEmpty() ? "Bypassed by admin" : String.join(" ", reasonParts);
                String admin = invocation.source() instanceof Player
                    ? ((Player) invocation.source()).getUsername()
                    : "CONSOLE";

                plugin.getDatabaseManager().addVpnWhitelist(target, admin, reason);
                invocation.source().sendMessage(AuthUtils.color("§a[Anti-VPN] §f" + target + " §ais now whitelisted to bypass ALL VPN/Proxy checks (cracked or premium)."));
                break;
            }
            case "remove":
            case "delete": {
                if (args.length < 2) {
                    invocation.source().sendMessage(AuthUtils.color("§cUsage: /forcevpnwhitelist remove <player>"));
                    return;
                }
                String target = args[1];
                boolean removed = plugin.getDatabaseManager().removeVpnWhitelist(target);
                if (removed) {
                    invocation.source().sendMessage(AuthUtils.color("§a[Anti-VPN] Removed §f" + target + " §afrom VPN bypass whitelist."));
                } else {
                    invocation.source().sendMessage(AuthUtils.color("§c[Anti-VPN] §f" + target + " §cwas not found on the VPN bypass whitelist."));
                }
                break;
            }
            case "info": {
                if (args.length < 2) {
                    invocation.source().sendMessage(AuthUtils.color("§cUsage: /forcevpnwhitelist info <player>"));
                    return;
                }
                String target = args[1];
                java.util.Map<String, Object> info = plugin.getDatabaseManager().getVpnWhitelistInfo(target);
                if (info == null) {
                    invocation.source().sendMessage(AuthUtils.color("§c[Anti-VPN] §f" + target + " §cis not on the VPN bypass whitelist."));
                    return;
                }
                invocation.source().sendMessage(AuthUtils.color("§f"));
                invocation.source().sendMessage(AuthUtils.color("§8[§b§l»§8] §m══════════════════════════════ §8[§b§l«§8]"));
                invocation.source().sendMessage(AuthUtils.color("§f  §b§l» §7VPN Whitelist Record"));
                invocation.source().sendMessage(AuthUtils.color("§f  §8§m---------------------------------"));
                invocation.source().sendMessage(AuthUtils.color("§f  §b§l» §7Player          §b§l» §f" + target));
                invocation.source().sendMessage(AuthUtils.color("§f  §b§l» §7Whitelisted By  §b§l» §e" + info.get("whitelisted_by")));
                invocation.source().sendMessage(AuthUtils.color("§f  §b§l» §7Reason          §b§l» §f" + info.get("reason")));
                invocation.source().sendMessage(AuthUtils.color("§f  §b§l» §7Date            §b§l» §7" + info.get("whitelisted_at")));
                invocation.source().sendMessage(AuthUtils.color("§8[§b§l»§8] §m══════════════════════════════ §8[§b§l«§8]"));
                invocation.source().sendMessage(AuthUtils.color("§f"));
                break;
            }
            default:
                invocation.source().sendMessage(AuthUtils.color("§cUnknown subcommand. Usage: /forcevpnwhitelist <add|remove|list|info>"));
                break;
        }
    }

    private void releaseAndRedirect(Player player) {
        com.bharatmc.login.util.RedirectUtil.releaseAndRedirect(player, plugin);
    }

    private RegisteredServer findServer(String groupName) {
        // 1. Try Velocity-CTD's ServerGroupManager for dynamic routing and load balancing
        try {
            Object velocityServer = plugin.getServer();
            Object groupManager = velocityServer.getClass().getMethod("getServerGroupManager").invoke(velocityServer);
            if (groupManager != null) {
                java.util.Optional<?> opt = (java.util.Optional<?>) groupManager.getClass()
                        .getMethod("selectBestServer", String.class).invoke(groupManager, groupName);
                if (opt.isPresent()) {
                    return (com.velocitypowered.api.proxy.server.RegisteredServer) opt.get();
                }
            }
        } catch (Exception ignored) {}

        // 2. Fall back: name-prefix match (for static servers in velocity.toml)
        return plugin.getServer().getAllServers().stream()
                .filter(s -> s.getServerInfo().getName().startsWith(groupName))
                .findFirst().orElse(null);
    }

    private void handleForceBlacklist(Invocation invocation, String targetName, String[] args) {
        String reason = args.length > 1 ? String.join(" ", java.util.Arrays.copyOfRange(args, 1, args.length)) : "Banned by administrator";
        
        // Target can be an IP or a Username
        // Try resolving as a username to get IP and Hardware ID
        UUID uuid = resolveUUID(targetName);
        if (uuid != null) {
            plugin.getDatabaseManager().addBlacklist(targetName, "username", reason);
            
            // Blacklist their known IPs
            java.util.List<String> ips = plugin.getDatabaseManager().getAltNetworkBreakdown(uuid).keySet().stream().toList();
            for (String ip : ips) {
                String masked = com.bharatmc.login.util.AuthUtils.getMaskedIP(ip);
                plugin.getDatabaseManager().addBlacklist(masked, "ip", reason);
            }
            
            invocation.source().sendMessage(AuthUtils.color("§aBlacklisted player " + targetName + " and " + ips.size() + " associated IPs."));
        } else {
            // Assume it's an IP or custom ID
            String target = com.bharatmc.login.util.AuthUtils.getMaskedIP(targetName);
            plugin.getDatabaseManager().addBlacklist(target, "custom", reason);
            invocation.source().sendMessage(AuthUtils.color("§aBlacklisted target " + target));
        }

        // Kick if online
        plugin.getServer().getPlayer(targetName).ifPresent(p -> p.disconnect(AuthUtils.color("§c§lBLACKLISTED\n\n§7Your connection has been permanently blocked.\n§cReason: §f" + reason)));
    }

    private void handleForceUnblacklist(Invocation invocation, String targetName) {
        UUID uuid = resolveUUID(targetName);
        if (uuid != null) {
            plugin.getDatabaseManager().removeBlacklist(targetName);
            java.util.List<String> ips = plugin.getDatabaseManager().getAltNetworkBreakdown(uuid).keySet().stream().toList();
            for (String ip : ips) {
                String masked = com.bharatmc.login.util.AuthUtils.getMaskedIP(ip);
                plugin.getDatabaseManager().removeBlacklist(masked);
            }
            invocation.source().sendMessage(AuthUtils.color("§aUnblacklisted player " + targetName + " and associated IPs."));
        } else {
            String target = com.bharatmc.login.util.AuthUtils.getMaskedIP(targetName);
            plugin.getDatabaseManager().removeBlacklist(target);
            invocation.source().sendMessage(AuthUtils.color("§aUnblacklisted target " + target));
        }
    }

    private void handleDebugToggle(Invocation invocation, String[] args) {
        // args might be:
        // /forcedebug [on|off|toggle|status]
        // /bl debug [on|off|toggle|status]
        String sub = null;
        if (invocation.alias().equalsIgnoreCase("forcedebug")) {
            if (args.length > 0) sub = args[0].toLowerCase();
        } else {
            // alias is /bl, /bharatlogin, etc. where args[0] is "debug"
            if (args.length > 1) sub = args[1].toLowerCase();
        }

        boolean current = plugin.isDebugEnabled();
        boolean target;

        if (sub == null || sub.equals("toggle")) {
            target = !current;
        } else if (sub.equals("on") || sub.equals("true") || sub.equals("enable") || sub.equals("1")) {
            target = true;
        } else if (sub.equals("off") || sub.equals("false") || sub.equals("disable") || sub.equals("0")) {
            target = false;
        } else if (sub.equals("status") || sub.equals("check")) {
            invocation.source().sendMessage(AuthUtils.color("§b[BharatLogin] Debug mode is currently " + (current ? "§aENABLED" : "§cDISABLED") + "§b."));
            return;
        } else {
            invocation.source().sendMessage(AuthUtils.color("§cUsage: §e/" + invocation.alias() + " " + (invocation.alias().equalsIgnoreCase("forcedebug") ? "" : "debug ") + "[on|off|toggle|status]"));
            return;
        }

        boolean saved = plugin.setDebugMode(target);
        if (saved) {
            invocation.source().sendMessage(AuthUtils.color("§a[BharatLogin] Debug mode has been " + (target ? "§2§lENABLED" : "§c§lDISABLED") + " §aand updated in §econfig.yml§a."));
        } else {
            invocation.source().sendMessage(AuthUtils.color("§6[BharatLogin] Debug mode set to " + (target ? "§aENABLED" : "§cDISABLED") + " §6in memory, but failed to write to §econfig.yml§6!"));
        }
    }

    /** Resolves UUID from online player first, then database lookup by username. */
    private UUID resolveUUID(String username) {
        java.util.Optional<Player> online = (Optional<Player>) (Object) plugin.getPlayer(username);
        if (online.isPresent()) return online.get().getUniqueId();
        return plugin.getDatabaseManager().getUUIDByUsername(username);
    }
}
