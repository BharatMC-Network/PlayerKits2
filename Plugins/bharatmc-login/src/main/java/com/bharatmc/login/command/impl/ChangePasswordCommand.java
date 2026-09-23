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
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/changepassword <old-pass> <new-pass> <new-pass> <2fa-code></gradient>"));
            } else {
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/changepassword <old-pass> <new-pass> <new-pass></gradient>"));
            }
            return;
        }

        if (args[1].length() < 6) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>New password must be at least 6 characters long.</gray>"));
            return;
        }
        if (args[0].length() > 64 || args[1].length() > 64) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Passwords must not exceed 64 characters.</gray>"));
            return;
        }
        if (!args[1].equals(args[2])) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>New passwords do not match! Please check your typing.</gray>"));
            return;
        }
        if (args[1].contains(" ")) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>New password must not contain spaces.</gray>"));
            return;
        }

        final String oldPass = args[0];
        final String newPass = args[1];

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                String accountType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("premium".equalsIgnoreCase(accountType)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Premium accounts authenticate directly via Mojang and do not use in-game passwords.</gray>"));
                    return;
                }

                String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());
                if (hash == null) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>You are not registered.</gray>"));
                    return;
                }
                if (!AuthUtils.verifyPassword(hash, oldPass)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Incorrect current password. Please try again.</gray>"));
                    return;
                }

                if (has2FA) {
                    String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                    try {
                        int code = Integer.parseInt(args[3]);
                        if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>This 2FA code was already used. Wait for the next code on your authenticator app.</gray>"));
                            return;
                        }
                        if (!new com.warrenstrange.googleauth.GoogleAuthenticator().authorize(secret, code)) {
                            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>Invalid 2FA code.</gray>"));
                            return;
                        }
                        plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
                    } catch (NumberFormatException e) {
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>2FA Code must be digits.</gray>"));
                        return;
                    }
                }

                plugin.getDatabaseManager().setPassword(player.getUniqueId(), AuthUtils.hashPassword(newPass));
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <green>Password changed successfully!</green>"));

                // Invalidate any existing/stale session tokens and issue fresh session bound to current player
                plugin.getRedisManager().deleteSession(player.getUsername());
                if (player.isActive() && player.getRemoteAddress() != null && player.getRemoteAddress().getAddress() != null) {
                    String currentIp = player.getRemoteAddress().getAddress().getHostAddress();
                    plugin.getRedisManager().setSession(player.getUsername(), currentIp, player.getUniqueId());
                }

                plugin.getRedisManager().execute(cmd -> {
                    cmd.publish("bharatmc:auth:events", "{\"type\":\"PASSWORD_CHANGED\",\"username\":\"" + player.getUsername() + "\"}");
                });
            } catch (Throwable t) {
                plugin.getLogger().error("Failed to change password for " + player.getUsername(), t);
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Authentication server is syncing. Please hold on and try again in a moment.</gray>"));
            }
        }).schedule();
    }
}
