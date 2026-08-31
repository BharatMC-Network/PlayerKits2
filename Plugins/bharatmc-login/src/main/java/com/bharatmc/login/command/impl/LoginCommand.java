package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.BaseAuthCommand;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.proxy.Player;
import com.warrenstrange.googleauth.GoogleAuthenticator;

public class LoginCommand extends BaseAuthCommand {

    public LoginCommand(BharatLogin plugin) {
        super(plugin, false, false); // Requires auth: false, Allow Bedrock: false
    }

    @Override
    protected void executeCommand(Player player, String[] args) {
        if (args.length < 1) {
            player.sendMessage(AuthUtils.color("§eUsage: /login <password>"));
            return;
        }
        if (args[0].length() > 64) {
            player.sendMessage(AuthUtils.color("§cPassword is too long!"));
            return;
        }

        final String passwordInput = args[0];
        final String codeInput = args.length >= 2 ? args[1] : null;
        final String ip = player.getRemoteAddress().getAddress().getHostAddress();

        boolean started = com.bharatmc.login.util.CancellableTask.runAsync(plugin, player.getUniqueId(), () -> {
            try {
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
                        // Replay protection: reject if this exact code was already consumed
                        if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                            player.sendMessage(AuthUtils.color("§c[2FA] This code was already used. Wait for the next code."));
                            return;
                        }
                        if (!new GoogleAuthenticator().authorize(secret, code)) {
                            if (plugin.getRedisManager().incrementLoginAttempts(ip)) {
                                player.disconnect(AuthUtils.color("§cToo many failed 2FA attempts. Your IP is temporarily blocked."));
                            } else {
                                player.sendMessage(AuthUtils.color("§c[2FA] Invalid code! Use: /login <password> <2fa-code>"));
                            }
                            return;
                        }
                        // Mark this code as used to prevent replay within the 30s window
                        plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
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
                plugin.getRedisManager().clear2FAPending(player.getUniqueId());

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
                com.bharatmc.login.util.RedirectUtil.releaseAndRedirect(player, plugin);
            } catch (RuntimeException e) {
                player.sendMessage(AuthUtils.color("§cAuthentication servers are currently down for maintenance. Please try again later."));
            }
        });
        
        if (!started) {
            player.sendMessage(AuthUtils.color("§cPlease wait for your previous request to process..."));
        }
    }
}
