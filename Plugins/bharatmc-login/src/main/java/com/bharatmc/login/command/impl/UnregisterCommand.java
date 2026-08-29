package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.BaseAuthCommand;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.proxy.Player;
import com.warrenstrange.googleauth.GoogleAuthenticator;

public class UnregisterCommand extends BaseAuthCommand {

    public UnregisterCommand(BharatLogin plugin) {
        super(plugin, true, false); // Requires auth: true, Allow Bedrock: false
    }

    @Override
    protected void executeCommand(Player player, String[] args) {
        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                String accountType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("premium".equalsIgnoreCase(accountType)) {
                    player.sendMessage(AuthUtils.color("§cPremium accounts cannot be unregistered in-game. Please contact an administrator."));
                    return;
                }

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
                        int code = Integer.parseInt(args[argIndex]);
                        if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                            player.sendMessage(AuthUtils.color("§c[2FA] This code was already used. Wait for the next code."));
                            return;
                        }
                        if (!new GoogleAuthenticator().authorize(secret, code)) {
                            player.sendMessage(AuthUtils.color("§cInvalid 2FA code."));
                            return;
                        }
                        plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
                    } catch (NumberFormatException e) {
                        player.sendMessage(AuthUtils.color("§c2FA Code must be digits."));
                        return;
                    }
                }

                plugin.getDatabaseManager().unregisterByUsername(player.getUsername());

                plugin.getRedisManager().pipeline(cmd -> {
                    cmd.del("auth:session:" + player.getUsername().toLowerCase());
                    cmd.del("auth:premium:" + player.getUsername().toLowerCase());
                    cmd.del("auth:uuid:" + player.getUsername().toLowerCase());
                });

                player.disconnect(AuthUtils.color("§aYour account has been unregistered successfully. Please rejoin."));
            } catch (RuntimeException e) {
                player.sendMessage(AuthUtils.color("§cAuthentication servers are currently down for maintenance. Please try again later."));
            }
        }).schedule();
    }
}
