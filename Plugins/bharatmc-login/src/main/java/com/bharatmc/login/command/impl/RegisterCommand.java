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

        if (com.bharatmc.login.util.ForbiddenPasswords.isForbidden(password)) {
            player.sendMessage(AuthUtils.color("§cThis password is too common and weak. Please choose a more secure password."));
            return;
        }

        boolean started = com.bharatmc.login.util.CancellableTask.runAsync(plugin, player.getUniqueId(), () -> {
            try {
                if (plugin.getDatabaseManager().isRegistered(player.getUsername())) {
                    player.sendMessage(AuthUtils.color("§cYou are already registered. Use /login <password>"));
                    return;
                }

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
