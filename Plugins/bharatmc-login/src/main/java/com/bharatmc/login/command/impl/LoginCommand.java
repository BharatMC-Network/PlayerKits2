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
            player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/login <password></gradient>"));
            return;
        }
        if (args[0].length() > 64) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Password is too long (maximum 64 characters).</gray>"));
            return;
        }

        final String passwordInput = args[0];
        final String codeInput = args.length >= 2 ? args[1] : null;
        final String ip = player.getRemoteAddress().getAddress().getHostAddress();

        boolean started = com.bharatmc.login.util.CancellableTask.runAsync(plugin, player.getUniqueId(), () -> {
            try {
                String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());
                boolean webAccountJustInitialized = false;

                if (hash == null) {
                    // Check if an existing website account row exists awaiting password initialization
                    com.bharatmc.login.database.DatabaseManager.WebAccountRecord webAcc =
                            plugin.getDatabaseManager().getWebAccountForInitialization(player.getUsername());

                    if (webAcc != null && webAcc.ingamePassword() == null) {
                        String webPass = webAcc.webPassword();
                        if (webPass == null) {
                            // Account exists on website but has no password set anywhere: fail-closed.
                            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Your web account requires password setup on the dashboard. Please contact support.</gray>"));
                            return;
                        }

                        // Verify input password against web_password
                        if (!AuthUtils.verifyPassword(webPass, passwordInput)) {
                            if (plugin.getRedisManager() != null) {
                                plugin.getRedisManager().execute(cmd -> cmd.hincrby("analytics:security_events", "wrong_passwords", 1));
                            }
                            if (plugin.getRedisManager().incrementLoginAttempts(ip)) {
                                player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ LOGIN ATTEMPTS EXCEEDED</gradient>\n\n<gray>Too many incorrect password attempts.</gray>\n<dark_gray>Please wait 5 minutes before trying again.</dark_gray>"));
                            } else {
                                player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Incorrect website password! Please use the password from your web dashboard account.</gray>"));
                            }
                            return;
                        }

                        // Web password verified! Initialize ingame_password to Argon2id
                        String newArgonHash = AuthUtils.hashPassword(passwordInput);
                        boolean initialized = plugin.getDatabaseManager().initializeWebAccountPassword(
                                webAcc.id(), player.getUniqueId(), newArgonHash, ip);
                        if (!initialized) {
                            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH ERROR</gradient> <dark_gray>»</dark_gray> <gray>Failed to initialize account credentials. Please retry in a few moments.</gray>"));
                            return;
                        }
                        hash = newArgonHash;
                        webAccountJustInitialized = true;
                    } else if (plugin.getDatabaseManager().isRegistered(player.getUsername())) {
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Your account is set to Premium/Bedrock automatic login. Please join using your verified account.</gray>"));
                        return;
                    } else {
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>You are not registered yet! Use</gray> <gradient:#00C9FF:#92FE9D>/register <password> <password></gradient>"));
                        return;
                    }
                }

                // Normal password verification if not just initialized
                if (!webAccountJustInitialized && !AuthUtils.verifyPassword(hash, passwordInput)) {
                    if (plugin.getRedisManager() != null) {
                        plugin.getRedisManager().execute(cmd -> cmd.hincrby("analytics:security_events", "wrong_passwords", 1));
                    }
                    com.bharatmc.login.embedded.EmbeddedAuthSession session = plugin.getEmbeddedAuthServer() != null
                            ? plugin.getEmbeddedAuthServer().getSession(player.getUniqueId()) : null;
                    if (plugin.getRedisManager().incrementLoginAttempts(ip)) {
                        if (session != null) session.updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState.LOCKED);
                        player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ LOGIN ATTEMPTS EXCEEDED</gradient>\n\n<gray>Too many incorrect password attempts.</gray>\n<dark_gray>Please wait 5 minutes before trying again or join our Discord for account recovery.</dark_gray>"));
                    } else {
                        if (session != null) session.updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState.WRONG_PASSWORD);
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Incorrect password! Please double-check caps lock and try again.</gray>"));
                    }
                    return;
                }

                // Password OK — check 2FA
                String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                if (secret != null) {
                    com.bharatmc.login.embedded.EmbeddedAuthSession session = plugin.getEmbeddedAuthServer() != null
                            ? plugin.getEmbeddedAuthServer().getSession(player.getUniqueId()) : null;
                    if (codeInput == null) {
                        if (session != null) session.updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState.TWO_FACTOR);
                        player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ 2FA</gradient> <dark_gray>»</dark_gray> <yellow>Two-Factor Authentication is enabled on this account.</yellow>"));
                        player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ 2FA</gradient> <dark_gray>»</dark_gray> <gray>Please use:</gray> <gradient:#00C9FF:#92FE9D>/login <password> <6-digit-code></gradient>"));
                        return;
                    }
                    try {
                        int code = Integer.parseInt(codeInput);
                        // Replay protection: reject if this exact code was already consumed
                        if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>This 2FA code was already used. Please wait for the next code on your authenticator app.</gray>"));
                            return;
                        }
                        if (!new GoogleAuthenticator().authorize(secret, code)) {
                            if (plugin.getRedisManager().incrementLoginAttempts(ip)) {
                                player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA ATTEMPTS EXCEEDED</gradient>\n\n<gray>Too many invalid 2FA attempts.</gray>\n<dark_gray>Please wait 5 minutes and verify the time on your authenticator device.</dark_gray>"));
                            } else {
                                player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>Invalid 2FA code! Use:</gray> <gradient:#00C9FF:#92FE9D>/login <password> <2fa-code></gradient>"));
                            }
                            return;
                        }
                        // Mark this code as used to prevent replay within the 30s window
                        plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
                    } catch (NumberFormatException e) {
                        if (plugin.getRedisManager().incrementLoginAttempts(ip)) {
                            player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA ATTEMPTS EXCEEDED</gradient>\n\n<gray>Too many invalid 2FA attempts.</gray>\n<dark_gray>Please check your authenticator code.</dark_gray>"));
                        } else {
                            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>2FA code must be exactly 6 numbers.</gray>"));
                        }
                        return;
                    }
                }


                // Ensure player did not disconnect while password hash was computing
                if (!player.isActive()) {
                    return;
                }

                BharatLogin.ConnectionContext ctx = plugin.getConnectionContext(player.getUniqueId());
                if (ctx == null) {
                    plugin.getLogger().warn("[LoginCommand] Missing ConnectionContext for {}. Aborting redirection and failing closed.", player.getUsername());
                    player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SESSION ERROR</gradient>\n\n<gray>Connection context lost. Please reconnect.</gray>"));
                    return;
                }

                // Verify and extend ownership lease before creating session and redirecting
                com.bharatmc.login.database.RedisManager.OwnershipClaimResult claimRes =
                        plugin.getRedisManager().claimOwnership(player.getUsername(), plugin.getProxyId(), ctx.connId(), player.getUniqueId(), ctx.generation(), 60L);
                plugin.debug("[DEBUG][SESSION][conn={}] SESSION_OWNER_CLAIM username={} uuid={} proxy={} generation={} result={}",
                        ctx.connId(), player.getUsername(), player.getUniqueId(), plugin.getProxyId(), ctx.generation(), claimRes);
                if (claimRes != com.bharatmc.login.database.RedisManager.OwnershipClaimResult.SUCCESS) {
                    plugin.getLogger().warn("[LoginCommand] Ownership re-claim failed ({}) for {} (conn={}). Aborting redirection.",
                            claimRes, player.getUsername(), ctx.connId());
                    plugin.stopOwnerHeartbeat(player.getUniqueId(), ctx.connId(), ctx.generation());
                    player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SESSION CONFLICT</gradient>\n\n<gray>Session ownership could not be verified. Please reconnect.</gray>"));
                    return;
                }

                // Ownership confirmed — create session & clear 2FA
                plugin.getDatabaseManager().updateLogin(player.getUsername(), player.getUniqueId(), ip);
                plugin.getRedisManager().setSession(player.getUsername(), ip, player.getUniqueId());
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

                com.bharatmc.login.embedded.EmbeddedAuthSession session = plugin.getEmbeddedAuthServer() != null
                        ? plugin.getEmbeddedAuthServer().getSession(player.getUniqueId()) : null;
                if (session != null) {
                    session.updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState.SUCCESS);
                }

                plugin.cancelExternalLimboTimeout(player.getUniqueId());

                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <green>Login successful! Sending you to the lobby...</green>"));
                com.bharatmc.login.util.RedirectUtil.releaseAndRedirect(player, plugin);
            } catch (Throwable t) {
                plugin.getLogger().error("Authentication database/backend sync error for " + player.getUsername(), t);
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Authentication server is syncing. Please hold on and try logging in again in a moment.</gray>"));
                player.sendActionBar(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <yellow>Network syncing... please retry /login.</yellow>"));
            }
        });
        
        if (!started) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Please wait for your previous request to process...</gray>"));
        }
    }
}
