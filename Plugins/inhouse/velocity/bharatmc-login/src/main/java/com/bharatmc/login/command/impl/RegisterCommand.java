package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.BaseAuthCommand;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.proxy.Player;
import java.util.List;
import java.util.Map;

public class RegisterCommand extends BaseAuthCommand {

    public RegisterCommand(BharatLogin plugin) {
        super(plugin, false, false); // Requires auth: false, Allow Bedrock: false
    }

    @Override
    @SuppressWarnings("unchecked")
    protected void executeCommand(Player player, String[] args) {
        if (args.length < 2) {
            player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/register <password> <password></gradient>"));
            return;
        }
        if (args[0].length() < 6) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Password must be at least 6 characters long.</gray>"));
            return;
        }
        if (args[0].length() > 64) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Password must not exceed 64 characters.</gray>"));
            return;
        }
        if (!args[0].equals(args[1])) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Passwords do not match! Please type the exact same password twice.</gray>"));
            return;
        }
        if (args[0].contains(" ")) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Password must not contain spaces.</gray>"));
            return;
        }

        final String password = args[0];
        final String ip = player.getRemoteAddress().getAddress().getHostAddress();

        if (com.bharatmc.login.util.ForbiddenPasswords.isForbidden(password)) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SECURITY</gradient> <dark_gray>»</dark_gray> <gray>This password is too common or easily guessed. Please choose a stronger password.</gray>"));
            return;
        }

        boolean started = com.bharatmc.login.util.CancellableTask.runAsync(plugin, player.getUniqueId(), () -> {
            try {
                if (plugin.getDatabaseManager().isRegistered(player.getUsername())) {
                    com.bharatmc.login.embedded.EmbeddedAuthSession session = plugin.getEmbeddedAuthServer() != null
                            ? plugin.getEmbeddedAuthServer().getSession(player.getUniqueId()) : null;
                    if (session != null) {
                        session.updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState.LOGIN);
                    }
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>You are already registered! Use</gray> <gradient:#00C9FF:#92FE9D>/login <password></gradient>"));
                    return;
                }

                // Check if account was created on web dashboard awaiting initial login
                com.bharatmc.login.database.DatabaseManager.WebAccountRecord webAcc =
                        plugin.getDatabaseManager().getWebAccountForInitialization(player.getUsername());
                if (webAcc != null) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>This account was created on the website. Please use</gray> <gradient:#00C9FF:#92FE9D>/login <web-password></gradient>"));
                    return;
                }

                String accType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("premium".equalsIgnoreCase(accType)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SECURITY</gradient> <dark_gray>»</dark_gray> <gray>This account is registered as a Premium Minecraft account. Registration with password is not permitted.</gray>"));
                    return;
                }

                if (!player.isOnlineMode() && !AuthUtils.isBedrockPlayer(plugin.getServer(), player)) {
                    // Anti-VPN check on registration to block infinite alt account creation
                    if (plugin.getAntiVpnManager() != null && plugin.getAntiVpnManager().isRegistrationVpnBlocked(player.getUsername(), ip)) {
                        plugin.getLogger().warn("[RegisterCommand] Blocked registration for {} from {} (VPN/Proxy detected)", player.getUsername(), ip);
                        player.sendMessage(AuthUtils.color(plugin.getAntiVpnManager().getRegistrationKickMessage()));
                        return;
                    }

                    Map<String, Object> security = (Map<String, Object>) plugin.getConfig().get("security");
                    boolean blockRegistrations = security != null && (boolean) security.getOrDefault("block-registrations-over-ip-limit", true);
                    int maxAccounts = security != null ? (int) security.getOrDefault("max-accounts-per-ip", 3) : 3;
                    List<String> existing = plugin.getDatabaseManager().getActiveCrackedPlayersByIP(ip);
                    boolean isWhitelisted = plugin.getDatabaseManager().getIpWhitelistInfo(player.getUsername()) != null;
                    if (blockRegistrations && existing.size() >= maxAccounts && !isWhitelisted) {
                        if (plugin.getRedisManager() != null) {
                            plugin.getRedisManager().execute(cmd -> cmd.hincrby("analytics:security_events", "alt_limit_blocks", 1));
                        }
                        String usernames = String.join(", ", existing);
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ ACCOUNT LIMIT</gradient> <dark_gray>»</dark_gray> <gray>You have already registered an account on this connection (Max: " + maxAccounts + ").</gray>\n<gray>Please log in with your existing account:</gray> <yellow>" + usernames + "</yellow>"));
                        return;
                    }
                }

                String hash = AuthUtils.hashPassword(password);
                if (!player.isActive()) {
                    return;
                }
                plugin.getDatabaseManager().register(player.getUniqueId(), player.getUsername(), hash, ip, "cracked");
                plugin.getDatabaseManager().setAccountType(player.getUniqueId(), "cracked");
                BharatLogin.ConnectionContext ctx = plugin.getConnectionContext(player.getUniqueId());
                if (ctx == null) {
                    plugin.getLogger().warn("[RegisterCommand] Missing ConnectionContext for {}. Aborting redirection and failing closed.", player.getUsername());
                    player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SESSION ERROR</gradient>\n\n<gray>Connection context lost. Please reconnect.</gray>"));
                    return;
                }

                // Verify and extend ownership lease before creating session and redirecting
                com.bharatmc.login.database.RedisManager.OwnershipClaimResult claimRes =
                        plugin.getRedisManager().claimOwnership(player.getUsername(), plugin.getProxyId(), ctx.connId(), player.getUniqueId(), ctx.generation(), 60L);
                plugin.debug("[DEBUG][SESSION][conn={}] SESSION_OWNER_CLAIM username={} uuid={} proxy={} generation={} result={}",
                        ctx.connId(), player.getUsername(), player.getUniqueId(), plugin.getProxyId(), ctx.generation(), claimRes);
                if (claimRes != com.bharatmc.login.database.RedisManager.OwnershipClaimResult.SUCCESS) {
                    plugin.getLogger().warn("[RegisterCommand] Ownership claim failed ({}) for {} (conn={}). Aborting redirection.",
                            claimRes, player.getUsername(), ctx.connId());
                    plugin.stopOwnerHeartbeat(player.getUniqueId(), ctx.connId(), ctx.generation());
                    player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SESSION CONFLICT</gradient>\n\n<gray>Session ownership could not be verified. Please reconnect.</gray>"));
                    return;
                }

                plugin.getRedisManager().setSession(player.getUsername(), ip, player.getUniqueId());

                if (plugin.getRedisManager() != null) {
                    plugin.getRedisManager().execute(cmd -> cmd.hincrby("analytics:auth_funnel", "successful_registers", 1));
                }

                int loggedAccounts = plugin.getDatabaseManager().getAccountsLoggedFromIpInLast12Hours(ip);
                if (loggedAccounts > 5) {
                    for (Player p : plugin.getServer().getAllPlayers()) {
                        if (p.hasPermission("bharatmc.admin.auth")) {
                            p.sendMessage(AuthUtils.color("§8[§c!§8] §c§lSuspicious Registration: §e" + player.getUsername() + " §7just registered from IP §f" + ip + " §7which has §c" + loggedAccounts + " distinct accounts §7in the last 12h."));
                        }
                    }
                }

                com.bharatmc.login.embedded.EmbeddedAuthSession session = plugin.getEmbeddedAuthServer() != null
                        ? plugin.getEmbeddedAuthServer().getSession(player.getUniqueId()) : null;
                if (session != null) {
                    session.updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState.SUCCESS);
                }

                plugin.cancelExternalLimboTimeout(player.getUniqueId());

                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <green>Successfully registered! Sending you to the lobby...</green>"));
                com.bharatmc.login.util.RedirectUtil.releaseAndRedirect(player, plugin);
            } catch (Throwable t) {
                plugin.getLogger().error("Authentication database/backend sync error during registration for " + player.getUsername(), t);
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Authentication server is syncing. Please hold on and try registering again in a moment.</gray>"));
                player.sendActionBar(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <yellow>Network syncing... please retry /register.</yellow>"));
            }
        });

        if (!started) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Please wait for your previous request to process...</gray>"));
        }
    }
}
