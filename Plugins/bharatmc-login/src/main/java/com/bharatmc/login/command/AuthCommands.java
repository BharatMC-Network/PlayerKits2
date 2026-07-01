package com.bharatmc.login.command;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.warrenstrange.googleauth.GoogleAuthenticatorQRGenerator;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.format.NamedTextColor;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;

public class AuthCommands implements SimpleCommand {

    private final BharatLogin plugin;

    public AuthCommands(BharatLogin plugin) {
        this.plugin = plugin;
    }

    @Override
    public java.util.List<String> suggest(Invocation invocation) {
        String cmd = invocation.alias().toLowerCase();
        String[] args = invocation.arguments();

        if (cmd.equals("2fa")) {
            if (args.length == 0 || args.length == 1) {
                java.util.List<String> subs = java.util.Arrays.asList("setup", "confirm", "discord", "remove", "disable");
                String current = args.length == 1 ? args[0].toLowerCase() : "";
                java.util.List<String> suggestions = new java.util.ArrayList<>();
                for (String sub : subs) {
                    if (sub.startsWith(current)) {
                        suggestions.add(sub);
                    }
                }
                return suggestions;
            }
        }
        
        return java.util.Collections.emptyList();
    }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player player)) {
            invocation.source().sendMessage(AuthUtils.color("§cOnly players can use these commands."));
            return;
        }

        String alias = invocation.alias().toLowerCase();
        String[] args = invocation.arguments();

        // /login and /register only valid while unauthenticated
        boolean authenticated = AuthUtils.isBedrockPlayer(plugin.getServer(), player) || plugin.getRedisManager().getSessionIp(player.getUsername()) != null;
        
        if ((alias.equals("login") || alias.equals("l") || alias.equals("register") || alias.equals("reg")) && authenticated) {
            player.sendMessage(AuthUtils.color("§cYou are already authenticated."));
            return;
        }

        if ((alias.equals("changepassword") || alias.equals("changepass") || alias.equals("unregister") 
             || alias.equals("2fa") || alias.equals("logout") || alias.equals("destroysession")
             || alias.equals("premium") || alias.equals("cracked")) && !authenticated) {
            player.sendMessage(AuthUtils.color("§cYou must be logged in to use this command."));
            return;
        }

        if (AuthUtils.isBedrockPlayer(plugin.getServer(), player)) {
            if (alias.equals("changepassword") || alias.equals("changepass") || alias.equals("premium") || alias.equals("cracked")
                || alias.equals("unregister") || alias.equals("2fa")) {
                player.sendMessage(AuthUtils.color("§cBedrock players cannot use this command."));
                return;
            }
        }

        switch (alias) {
            case "register":
            case "reg":
                handleRegister(player, args);
                break;
            case "login":
            case "l":
                handleLogin(player, args);
                break;
            case "2fa":
                handle2FA(player, args);
                break;
            case "changepassword":
            case "changepass":
                handleChangePassword(player, args);
                break;
            case "unregister":
                handleUserUnregister(player, args);
                break;
            case "logout":
            case "destroysession":
                handleLogout(player);
                break;
            case "premium":
                handlePremium(player, args);
                break;
            case "cracked":
                handleCracked(player, args);
                break;
        }
    }

    private void handleLogout(Player player) {
        if (plugin.getLimboHandler().isInLimbo(player.getUniqueId())) {
            player.sendMessage(AuthUtils.color("§cYou are already in Limbo/logged out."));
            return;
        }

        plugin.getRedisManager().deleteSession(player.getUsername());
        player.sendMessage(AuthUtils.color("§aYou have successfully logged out."));
        
        // Capture them back into Limbo
        plugin.getLimboHandler().capture(player);
    }

    // ─────────────────────────────────────────────────────────────
    //  /unregister <password>
    // ─────────────────────────────────────────────────────────────
    private void handleUserUnregister(Player player, String[] args) {
        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            if (!plugin.getDatabaseManager().isRegistered(player.getUsername())) {
                player.sendMessage(AuthUtils.color("§cYou are not registered."));
                return;
            }
            String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());

            boolean hasNoPassword = hash == null;
            boolean hasWeb = plugin.getDatabaseManager().hasWebAccount(player.getUsername());
            boolean has2FA = plugin.getDatabaseManager().has2FA(player.getUsername());

            int requiredArgs = 0;
            if (!hasNoPassword) requiredArgs++;
            if (hasWeb) requiredArgs++;
            if (has2FA) requiredArgs++;

            if (args.length < requiredArgs) {
                StringBuilder usage = new StringBuilder("§eUsage: /unregister");
                if (!hasNoPassword) usage.append(" <ingame-password>");
                if (hasWeb) usage.append(" <web-password>");
                if (has2FA) usage.append(" <2fa-code>");
                player.sendMessage(AuthUtils.color(usage.toString()));
                return;
            }

            int argIndex = 0;
            // Verify ingame password
            if (!hasNoPassword) {
                if (args[argIndex].length() > 64) {
                    player.sendMessage(AuthUtils.color("§cPasswords must not exceed 64 characters!"));
                    return;
                }
                if (!AuthUtils.verifyPassword(hash, args[argIndex])) {
                    player.sendMessage(AuthUtils.color("§cIncorrect ingame password."));
                    return;
                }
                argIndex++;
            }

            if (hasWeb) {
                if (args[argIndex].length() > 64) {
                    player.sendMessage(AuthUtils.color("§cPasswords must not exceed 64 characters!"));
                    return;
                }
                String webHash = plugin.getDatabaseManager().getWebPasswordHash(player.getUsername());
                if (webHash == null || !AuthUtils.verifyPassword(webHash, args[argIndex])) {
                    player.sendMessage(AuthUtils.color("§cIncorrect web password."));
                    return;
                }
                argIndex++;
            }

            if (has2FA) {
                String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                try {
                    if (!new GoogleAuthenticator().authorize(secret, Integer.parseInt(args[argIndex]))) {
                        player.sendMessage(AuthUtils.color("§cInvalid 2FA code."));
                        return;
                    }
                } catch (NumberFormatException e) {
                    player.sendMessage(AuthUtils.color("§c2FA Code must be digits."));
                    return;
                }
            }

            // Perform soft delete
            plugin.getDatabaseManager().unregisterByUsername(player.getUsername());

            // Delete session and clear premium/uuid cache
            plugin.getRedisManager().deleteSession(player.getUsername());
            plugin.getRedisManager().execute(cmd -> {
                cmd.del("auth:premium:" + player.getUsername().toLowerCase());
                cmd.del("auth:uuid:" + player.getUsername().toLowerCase());
            });

            // Kick player
            player.disconnect(AuthUtils.color("§aYour account has been unregistered successfully. Please rejoin."));

        }).schedule();
    }

    // ─────────────────────────────────────────────────────────────
    //  /register <pass> <pass>
    // ─────────────────────────────────────────────────────────────
    @SuppressWarnings("unchecked")
    private void handleRegister(Player player, String[] args) {
        if (args.length < 2) {
            player.sendMessage(AuthUtils.color("§eUsage: /register <password> <password>"));
            return;
        }
        if (args[0].length() < 6) {
            player.sendMessage(AuthUtils.color("§cPassword must be at least 6 characters!"));
            return;
        }
        if (args[0].length() > 64) {
            player.sendMessage(AuthUtils.color("§cPassword must not exceed 64 characters!"));
            return;
        }
        if (!args[0].equals(args[1])) {
            player.sendMessage(AuthUtils.color("§cPasswords do not match!"));
            return;
        }
        if (args[0].contains(" ")) {
            player.sendMessage(AuthUtils.color("§cPassword must not contain spaces!"));
            return;
        }

        final String password = args[0];
        final String ip = player.getRemoteAddress().getAddress().getHostAddress();

        // Check 9.7MB Forbidden Password dictionary instantly in O(1) time
        if (com.bharatmc.login.util.ForbiddenPasswords.isForbidden(password)) {
            player.sendMessage(AuthUtils.color("§cThis password is too common and weak. Please choose a more secure password."));
            return;
        }

        com.bharatmc.login.util.CancellableTask.runAsync(plugin, player.getUniqueId(), () -> {
            // Already registered?
            if (plugin.getDatabaseManager().isRegistered(player.getUsername())) {
                player.sendMessage(AuthUtils.color("§cYou are already registered. Use /login <password>"));
                return;
            }

            // Max accounts per IP (limit cracked accounts only)
            if (!player.isOnlineMode() && !AuthUtils.isBedrockPlayer(plugin.getServer(), player)) {
                Map<String, Object> security = (Map<String, Object>) plugin.getConfig().get("security");
                boolean blockRegistrations = security != null && (boolean) security.getOrDefault("block-registrations-over-ip-limit", true);
                int maxAccounts = security != null ? (int) security.getOrDefault("max-accounts-per-ip", 1) : 1;
                List<String> existing = plugin.getDatabaseManager().getActivePlayersByIP(ip);
                if (blockRegistrations && existing.size() >= maxAccounts) {
                    String usernames = String.join(", ", existing);
                    player.sendMessage(AuthUtils.color("§cYou have too many accounts, alts are not allowed in this server! Please use your existing account(s) to login: §f" + usernames));
                    return;
                }
            }

            String hash = AuthUtils.hashPassword(password);
            plugin.getDatabaseManager().register(player.getUniqueId(), player.getUsername(), hash, ip, "cracked");
            plugin.getDatabaseManager().setAccountType(player.getUniqueId(), "cracked");
            plugin.getRedisManager().setSession(player.getUsername(), ip);

            int loggedAccounts = plugin.getDatabaseManager().getAccountsLoggedFromIpInLast12Hours(ip);
            if (loggedAccounts > 5) {
                for (Player p : plugin.getServer().getAllPlayers()) {
                    if (p.hasPermission("bharatmc.admin.auth")) {
                        p.sendMessage(AuthUtils.color("§8[§c!§8] §c§lSuspicious Registration: §e" + player.getUsername() + " §7just registered from IP §f" + ip + " §7which has §c" + loggedAccounts + " distinct accounts §7in the last 12h."));
                    }
                }
            }

            player.sendMessage(AuthUtils.color("§aSuccessfully registered! Sending you to the lobby..."));
            releaseAndRedirect(player);
        });
    }

    // ─────────────────────────────────────────────────────────────
    //  /login <pass> [2fa-code]
    // ─────────────────────────────────────────────────────────────
    private void handleLogin(Player player, String[] args) {
        if (args.length < 1) {
            player.sendMessage(AuthUtils.color("§eUsage: /login <password>"));
            return;
        }
        if (args[0].length() > 64) {
            player.sendMessage(AuthUtils.color("§cPassword is too long!"));
            return;
        }

        final String passwordInput = args[0];
        final String codeInput     = args.length >= 2 ? args[1] : null;
        final String ip            = player.getRemoteAddress().getAddress().getHostAddress();

        com.bharatmc.login.util.CancellableTask.runAsync(plugin, player.getUniqueId(), () -> {
            String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());
            if (hash == null) {
                if (plugin.getDatabaseManager().isRegistered(player.getUsername())) {
                    player.sendMessage(AuthUtils.color("§cYour account is set to Premium/Bedrock auto-login. Please join with a verified account."));
                } else {
                    player.sendMessage(AuthUtils.color("§cYou are not registered. Use /register <password> <password>"));
                }
                return;
            }

            // Wrong password
            if (!AuthUtils.verifyPassword(hash, passwordInput)) {
                if (plugin.getRedisManager().incrementLoginAttempts(ip)) {
                    player.disconnect(AuthUtils.color("§cToo many failed attempts. Your IP is temporarily blocked."));
                } else {
                    player.sendMessage(AuthUtils.color("§cIncorrect password!"));
                }
                return;
            }

            // Password OK — check 2FA
            String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
            if (secret != null) {
                if (codeInput == null) {
                    player.sendMessage(AuthUtils.color("§6[2FA] §eThis account has 2FA enabled."));
                    player.sendMessage(AuthUtils.color("§eUse: §f/login <password> <2fa-code>"));
                    return;
                }
                try {
                    int code = Integer.parseInt(codeInput);
                    if (!new GoogleAuthenticator().authorize(secret, code)) {
                        if (plugin.getRedisManager().incrementLoginAttempts(ip)) {
                            player.disconnect(AuthUtils.color("§cToo many failed 2FA attempts. Your IP is temporarily blocked."));
                        } else {
                            player.sendMessage(AuthUtils.color("§c[2FA] Invalid code! Use: /login <password> <2fa-code>"));
                        }
                        return;
                    }
                } catch (NumberFormatException e) {
                    if (plugin.getRedisManager().incrementLoginAttempts(ip)) {
                        player.disconnect(AuthUtils.color("§cToo many failed 2FA attempts. Your IP is temporarily blocked."));
                    } else {
                        player.sendMessage(AuthUtils.color("§c[2FA] Code must be 6 digits."));
                    }
                    return;
                }
            }

            // All checks passed — create session
            plugin.getDatabaseManager().updateLogin(player.getUsername(), player.getUniqueId(), ip);
            plugin.getRedisManager().setSession(player.getUsername(), ip);
            plugin.getRedisManager().execute(cmd -> cmd.del("auth:2fa_pending:" + player.getUniqueId()));

            // Auto-upgrade legacy JPremium SHA256 password hashes to Argon2id
            if (hash.startsWith("SHA256$")) {
                try {
                    String newArgonHash = AuthUtils.hashPassword(passwordInput);
                    plugin.getDatabaseManager().setPassword(player.getUniqueId(), newArgonHash);
                    plugin.getLogger().info("Successfully auto-upgraded legacy JPremium password hash to Argon2id for player: " + player.getUsername());
                } catch (Exception e) {
                    plugin.getLogger().error("Failed to auto-upgrade legacy JPremium password hash for " + player.getUsername(), e);
                }
            }

            int loggedAccounts = plugin.getDatabaseManager().getAccountsLoggedFromIpInLast12Hours(ip);
            if (loggedAccounts > 5) {
                for (Player p : plugin.getServer().getAllPlayers()) {
                    if (p.hasPermission("bharatmc.admin.auth")) {
                        p.sendMessage(AuthUtils.color("§8[§c!§8] §c§lSuspicious Login: §e" + player.getUsername() + " §7is logging in from IP §f" + ip + " §7which has §c" + loggedAccounts + " distinct accounts §7in the last 12h."));
                    }
                }
            }

            player.sendMessage(AuthUtils.color("§aLogin successful! Redirecting..."));
            releaseAndRedirect(player);
        });
    }

    // ─────────────────────────────────────────────────────────────
    //  /changepassword <old> <new> <new>
    // ─────────────────────────────────────────────────────────────
    private void handleChangePassword(Player player, String[] args) {
        boolean has2FA = plugin.getDatabaseManager().has2FA(player.getUsername());
        int requiredArgs = has2FA ? 4 : 3;

        if (args.length < requiredArgs) {
            if (has2FA) {
                player.sendMessage(AuthUtils.color("§eUsage: /changepassword <old-pass> <new-pass> <new-pass> <2fa-code>"));
            } else {
                player.sendMessage(AuthUtils.color("§eUsage: /changepassword <old-pass> <new-pass> <new-pass>"));
            }
            return;
        }

        if (args[1].length() < 6) {
            player.sendMessage(AuthUtils.color("§cNew password must be at least 6 characters!"));
            return;
        }
        if (args[0].length() > 64 || args[1].length() > 64) {
            player.sendMessage(AuthUtils.color("§cPasswords must not exceed 64 characters!"));
            return;
        }
        if (!args[1].equals(args[2])) {
            player.sendMessage(AuthUtils.color("§cNew passwords do not match!"));
            return;
        }
        if (args[1].contains(" ")) {
            player.sendMessage(AuthUtils.color("§cNew password must not contain spaces!"));
            return;
        }

        final String oldPass = args[0];
        final String newPass = args[1];

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());
            if (hash == null) {
                player.sendMessage(AuthUtils.color("§cYou are not registered."));
                return;
            }
            if (!AuthUtils.verifyPassword(hash, oldPass)) {
                player.sendMessage(AuthUtils.color("§cIncorrect old password."));
                return;
            }

            if (has2FA) {
                String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                try {
                    if (!new com.warrenstrange.googleauth.GoogleAuthenticator().authorize(secret, Integer.parseInt(args[3]))) {
                        player.sendMessage(AuthUtils.color("§cInvalid 2FA code."));
                        return;
                    }
                } catch (NumberFormatException e) {
                    player.sendMessage(AuthUtils.color("§c2FA Code must be digits."));
                    return;
                }
            }

            plugin.getDatabaseManager().setPassword(player.getUniqueId(), AuthUtils.hashPassword(newPass));
            player.sendMessage(AuthUtils.color("§aPassword changed successfully!"));
        }).schedule();
    }

    // ─────────────────────────────────────────────────────────────
    //  /premium <password>
    // ─────────────────────────────────────────────────────────────
    private void handlePremium(Player player, String[] args) {
        boolean has2FA = plugin.getDatabaseManager().has2FA(player.getUsername());
        int requiredArgs = has2FA ? 2 : 1;

        if (args.length < requiredArgs) {
            if (has2FA) {
                player.sendMessage(AuthUtils.color("§eUsage: /premium <password> <2fa-code>"));
            } else {
                player.sendMessage(AuthUtils.color("§eUsage: /premium <password>"));
            }
            return;
        }

        if (args[0].length() > 64) {
            player.sendMessage(AuthUtils.color("§cPassword must not exceed 64 characters!"));
            return;
        }

        final String verifyPass = args[0];

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            String currentType = plugin.getDatabaseManager().getAccountType(player.getUsername());
            if ("premium".equalsIgnoreCase(currentType)) {
                player.sendMessage(AuthUtils.color("§cYour account is already set to Premium auto-login."));
                return;
            }

            if (!plugin.getRedisManager().canSwitchMode(player.getUsername())) {
                player.sendMessage(AuthUtils.color("§cYou have changed your login mode too many times recently. Please wait 12 hours."));
                return;
            }

            String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());
            if (hash == null || !AuthUtils.verifyPassword(hash, verifyPass)) {
                player.sendMessage(AuthUtils.color("§cIncorrect password! You must verify your identity to enable Premium mode."));
                return;
            }

            if (has2FA) {
                String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                try {
                    if (!new com.warrenstrange.googleauth.GoogleAuthenticator().authorize(secret, Integer.parseInt(args[1]))) {
                        player.sendMessage(AuthUtils.color("§cInvalid 2FA code."));
                        return;
                    }
                } catch (NumberFormatException e) {
                    player.sendMessage(AuthUtils.color("§c2FA Code must be digits."));
                    return;
                }
            }

            if (!checkMojang(player.getUsername())) {
                player.sendMessage(AuthUtils.color("§cCould not verify your username with Mojang! Please ensure you have actually purchased the game on this exact username."));
                return;
            }

            plugin.getDatabaseManager().setPassword(player.getUniqueId(), null);
            plugin.getDatabaseManager().setAccountType(player.getUniqueId(), "premium");
            plugin.getRedisManager().deleteSession(player.getUsername());
            plugin.getRedisManager().execute(cmd -> {
                cmd.del("auth:premium:" + player.getUsername().toLowerCase());
                cmd.del("auth:uuid:" + player.getUsername().toLowerCase());
            });
            player.disconnect(AuthUtils.color("§a§lPremium Mode Enabled!\n\n§7Please restart your game using your official Minecraft launcher and rejoin.\n§7You will automatically log in from now on."));
        }).schedule();
    }

    // ─────────────────────────────────────────────────────────────
    //  /cracked <current_pass> <new_pass> <new_pass>
    // ─────────────────────────────────────────────────────────────
    private void handleCracked(Player player, String[] args) {
        boolean has2FA = plugin.getDatabaseManager().has2FA(player.getUsername());
        int requiredArgs = has2FA ? 4 : 3;

        if (args.length < requiredArgs) {
            if (has2FA) {
                player.sendMessage(AuthUtils.color("§eUsage: /cracked <current-password> <new-password> <new-password> <2fa-code>"));
            } else {
                player.sendMessage(AuthUtils.color("§eUsage: /cracked <current-password> <new-password> <new-password>"));
            }
            return;
        }

        if (args[1].length() < 6) {
            player.sendMessage(AuthUtils.color("§cNew password must be at least 6 characters!"));
            return;
        }
        if (args[0].length() > 64 || args[1].length() > 64) {
            player.sendMessage(AuthUtils.color("§cPasswords must not exceed 64 characters!"));
            return;
        }
        if (!args[1].equals(args[2])) {
            player.sendMessage(AuthUtils.color("§cNew passwords do not match!"));
            return;
        }

        final String currentPass = args[0];
        final String newPass = args[1];

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            String currentType = plugin.getDatabaseManager().getAccountType(player.getUsername());
            if ("cracked".equalsIgnoreCase(currentType) || "java".equalsIgnoreCase(currentType)) {
                player.sendMessage(AuthUtils.color("§cYour account is already set to Cracked mode."));
                return;
            }

            if (!plugin.getRedisManager().canSwitchMode(player.getUsername())) {
                player.sendMessage(AuthUtils.color("§cYou have changed your login mode too many times recently. Please wait 12 hours."));
                return;
            }

            String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());
            if (hash == null || !AuthUtils.verifyPassword(hash, currentPass)) {
                player.sendMessage(AuthUtils.color("§cIncorrect current password."));
                return;
            }

            if (has2FA) {
                String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                try {
                    if (!new com.warrenstrange.googleauth.GoogleAuthenticator().authorize(secret, Integer.parseInt(args[3]))) {
                        player.sendMessage(AuthUtils.color("§cInvalid 2FA code."));
                        return;
                    }
                } catch (NumberFormatException e) {
                    player.sendMessage(AuthUtils.color("§c2FA Code must be digits."));
                    return;
                }
            }

            plugin.getDatabaseManager().setPassword(player.getUniqueId(), AuthUtils.hashPassword(newPass));
            plugin.getDatabaseManager().setAccountType(player.getUniqueId(), "cracked");
            plugin.getRedisManager().deleteSession(player.getUsername());
            plugin.getRedisManager().execute(cmd -> {
                cmd.del("auth:premium:" + player.getUsername().toLowerCase());
                cmd.del("auth:uuid:" + player.getUsername().toLowerCase());
            });

            player.disconnect(AuthUtils.color("§a§lCracked Mode Enabled!\n\n§7Your account has been downgraded to offline mode.\n§7You can now join using an offline launcher with your new password."));
        }).schedule();
    }

    private boolean checkMojang(String username) {
        HttpURLConnection conn = null;
        try {
            URL url = new URL("https://api.mojang.com/users/profiles/minecraft/" + username);
            conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(2000);
            return conn.getResponseCode() == 200;
        } catch (Exception e) { 
            return false; 
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }
    // ─────────────────────────────────────────────────────────────
    private void handle2FA(Player player, String[] args) {
        if (args.length < 1) {
            player.sendMessage(AuthUtils.color("§eUsage: /2fa <setup|confirm|discord>"));
            return;
        }

        String sub = args[0].toLowerCase();
        GoogleAuthenticator gAuth = new GoogleAuthenticator();

        if (sub.equals("discord")) {
            handleDiscord2FA(player, args);
            return;
        }

        if (sub.equals("setup")) {
            if (plugin.getDatabaseManager().has2FA(player.getUsername())) {
                player.sendMessage(AuthUtils.color("§c2FA is already enabled! Use /2fa remove <code> to disable it."));
                return;
            }

            GoogleAuthenticatorKey key = gAuth.createCredentials();
            String secret = resolveSecret(key);

            plugin.getRedisManager().execute(cmd -> cmd.setex("auth:2fa_setup:" + player.getUniqueId(), 300, secret));

            sendFallbackQR(player, secret, key);
        } else if (sub.equals("confirm")) {
            String secret = plugin.getRedisManager().withCommands(cmd -> cmd.get("auth:2fa_setup:" + player.getUniqueId()));
            if (secret == null || args.length < 2) {
                player.sendMessage(AuthUtils.color("§cPlease use /2fa setup first."));
                return;
            }
            try {
                if (gAuth.authorize(secret, Integer.parseInt(args[1]))) {
                    plugin.getDatabaseManager().set2FASecret(player.getUniqueId(), secret);
                    plugin.getRedisManager().execute(cmd -> cmd.del("auth:2fa_setup:" + player.getUniqueId()));
                    player.sendMessage(AuthUtils.color("§a[2FA] Successfully enabled! Next login: /login <pass> <code>"));
                } else {
                    player.sendMessage(AuthUtils.color("§c[2FA] Invalid code."));
                }
            } catch (NumberFormatException e) {
                player.sendMessage(AuthUtils.color("§c[2FA] Code must be 6 digits."));
            }
        } else if (sub.equals("remove") || sub.equals("disable")) {
            if (!plugin.getDatabaseManager().has2FA(player.getUsername())) {
                player.sendMessage(AuthUtils.color("§c2FA is not enabled on your account."));
                return;
            }
            if (args.length < 2) {
                player.sendMessage(AuthUtils.color("§cUsage: /2fa remove <code>"));
                return;
            }
            String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
            try {
                if (gAuth.authorize(secret, Integer.parseInt(args[1]))) {
                    plugin.getDatabaseManager().set2FASecret(player.getUniqueId(), null);
                    player.sendMessage(AuthUtils.color("§a[2FA] Successfully disabled 2FA for your account."));
                } else {
                    player.sendMessage(AuthUtils.color("§c[2FA] Invalid code."));
                }
            } catch (NumberFormatException e) {
                player.sendMessage(AuthUtils.color("§c[2FA] Code must be 6 digits."));
            }
        }
    }

    private void sendFallbackQR(Player player, String secret, GoogleAuthenticatorKey key) {
        String otpAuth = "otpauth://totp/BharatMC: " + player.getUsername() + "?secret=" + secret + "&issuer=BharatMC";
        String qrUrl = "https://api.qrserver.com/v1/create-qr-code/?size=200x200&data="
                + java.net.URLEncoder.encode(otpAuth, java.nio.charset.StandardCharsets.UTF_8).replace("+", "%20");

        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("§8§m--------------------------------------------------"));
        player.sendMessage(AuthUtils.color("§6§lTwo-Factor Authentication Setup"));
        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("§eYour secret key: §f" + secret + " ")
                .append(AuthUtils.color("§a§n[CLICK TO COPY]")
                        .clickEvent(ClickEvent.copyToClipboard(secret))
                        .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(
                                AuthUtils.color("§7Click to copy to clipboard")))));
        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("§eOr scan the QR Code:"));
        player.sendMessage(AuthUtils.color("§b§n[CLICK TO VIEW QR CODE]")
                .clickEvent(ClickEvent.openUrl(qrUrl))
                .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(
                        AuthUtils.color("§7Open in browser to scan"))));
        player.sendMessage(Component.empty());
        player.sendMessage(AuthUtils.color("§7Once scanned, type: §f/2fa confirm <code>"));
        player.sendMessage(AuthUtils.color("§8§m--------------------------------------------------"));
        player.sendMessage(Component.empty());
    }

    private void handleDiscord2FA(Player player, String[] args) {
        player.sendMessage(AuthUtils.color("§b[Discord] §eDiscord 2FA integration is coming soon!"));
    }

    // ─────────────────────────────────────────────────────────────
    //  Shared helpers
    // ─────────────────────────────────────────────────────────────

    /**
     * Sends the player to their last known server group after authentication.
     *
     * Priority order:
     *  1. Grace period server (if player reconnected within the configured window)
     *  2. Last known group from before (player:last_group: Redis key)
     *  3. "lobby" fallback
     *  4. Any available server
     */
    @SuppressWarnings("unchecked")
    private void releaseAndRedirect(Player player) {
        // Check grace period first — player may have reconnected within the window
        String graceServer = plugin.getRedisManager().getGracePeriodServer(player.getUsername());
        if (graceServer != null) {
            // Check if it's an eligible server per config
            java.util.Map<String, Object> graceCfg = (java.util.Map<String, Object>)
                    plugin.getConfig().get("grace-period");
            boolean graceEnabled = graceCfg != null && (boolean) graceCfg.getOrDefault("enabled", true);
            if (graceEnabled) {
                java.util.List<String> excluded = (java.util.List<String>)
                        graceCfg.getOrDefault("excluded-servers", java.util.List.of());
                java.util.List<String> allowed = (java.util.List<String>)
                        graceCfg.getOrDefault("servers", java.util.List.of());
                final String gs = graceServer;
                boolean isExcluded = excluded.stream()
                        .anyMatch(ex -> gs.toLowerCase().startsWith(ex.toLowerCase()));
                boolean isAllowed = !isExcluded && (allowed.isEmpty() || allowed.stream()
                        .anyMatch(a -> gs.toLowerCase().startsWith(a.toLowerCase())));
                if (isAllowed) {
                    RegisteredServer graceTarget = findServer(graceServer);
                    if (graceTarget != null) {
                        plugin.getRedisManager().clearGracePeriod(player.getUsername());
                        plugin.getLimboHandler().releaseAndRedirect(player, graceTarget);
                        player.sendMessage(AuthUtils.color(
                                "§a[BharatMC] §fWelcome back! Sending you back to §e"
                                        + graceTarget.getServerInfo().getName() + "§f..."));
                        return;
                    }
                }
            }
            // Grace period existed but wasn't usable — clear it
            plugin.getRedisManager().clearGracePeriod(player.getUsername());
        }

        // Normal routing: last group or lobby
        String group = plugin.getRedisManager().withCommands(cmd -> cmd.get("player:last_group:" + player.getUniqueId()));
        String targetGroup = (group == null) ? "lobby" : group;

        RegisteredServer target = findServer(targetGroup);

        // Fallback 1: if last group isn't "lobby", try lobby anyway
        if (target == null && !targetGroup.equals("lobby")) {
            target = findServer("lobby");
        }

        // Fallback 1.5: if lobby isn't available, try pvp-lobby
        if (target == null && !targetGroup.equals("pvp-lobby")) {
            target = findServer("pvp-lobby");
        }

        // Fallback 2: any available server
        if (target == null) {
            target = plugin.getServer().getAllServers().stream().findFirst().orElse(null);
        }

        if (target != null) {
            plugin.getLimboHandler().releaseAndRedirect(player, target);
        } else {
            // No servers online — keep in Limbo, don't drop the player
            player.sendMessage(Component.text("§c[BharatMC] No servers are online right now. Please wait a moment..."));
            plugin.getLogger().warn("[Login] No target server found for {} — keeping in Limbo.", player.getUsername());
        }
    }

    private RegisteredServer findServer(String groupName) {
        return plugin.findServer(groupName);
    }

    /** Resolves the secret key from a GoogleAuthenticatorKey using reflection (version-safe). */
    private String resolveSecret(GoogleAuthenticatorKey key) {
        for (String method : new String[]{"getSecret", "getSecretKey", "getKey"}) {
            try {
                java.lang.reflect.Method m = key.getClass().getDeclaredMethod(method);
                return (String) m.invoke(key);
            } catch (Exception ignored) {}
        }
        return "UNKNOWN";
    }
}
