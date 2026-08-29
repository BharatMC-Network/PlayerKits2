package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.BaseAuthCommand;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.proxy.Player;

public class ChangePasswordCommand extends BaseAuthCommand {

    public ChangePasswordCommand(BharatLogin plugin) {
        super(plugin, true, false); // Requires auth: true, Allow Bedrock: false
    }

    @Override
    protected void executeCommand(Player player, String[] args) {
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
            try {
                String accountType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("premium".equalsIgnoreCase(accountType)) {
                    player.sendMessage(AuthUtils.color("§cPremium accounts authenticate via Mojang and do not use in-game passwords."));
                    return;
                }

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
                        int code = Integer.parseInt(args[3]);
                        if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                            player.sendMessage(AuthUtils.color("§c[2FA] This code was already used. Wait for the next code."));
                            return;
                        }
                        if (!new com.warrenstrange.googleauth.GoogleAuthenticator().authorize(secret, code)) {
                            player.sendMessage(AuthUtils.color("§cInvalid 2FA code."));
                            return;
                        }
                        plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
                    } catch (NumberFormatException e) {
                        player.sendMessage(AuthUtils.color("§c2FA Code must be digits."));
                        return;
                    }
                }

                plugin.getDatabaseManager().setPassword(player.getUniqueId(), AuthUtils.hashPassword(newPass));
                player.sendMessage(AuthUtils.color("§aPassword changed successfully!"));

                plugin.getRedisManager().execute(cmd -> {
                    cmd.publish("bharatmc:auth:events", "{\"type\":\"PASSWORD_CHANGED\",\"username\":\"" + player.getUsername() + "\"}");
                });
            } catch (RuntimeException e) {
                player.sendMessage(AuthUtils.color("§cAuthentication servers are currently down for maintenance. Please try again later."));
            }
        }).schedule();
    }
}
