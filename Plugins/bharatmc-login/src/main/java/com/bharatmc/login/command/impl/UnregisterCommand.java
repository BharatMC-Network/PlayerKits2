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
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Premium accounts cannot be unregistered in-game. Please contact an administrator on Discord.</gray>"));
                    return;
                }

                if (!plugin.getDatabaseManager().isRegistered(player.getUsername())) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>You are not registered.</gray>"));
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
                    StringBuilder usage = new StringBuilder("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/unregister");
                    if (!hasNoPassword) usage.append(" <ingame-password>");
                    if (hasWeb) usage.append(" <web-password>");
                    if (has2FA) usage.append(" <2fa-code>");
                    usage.append("</gradient>");
                    player.sendMessage(AuthUtils.color(usage.toString()));
                    return;
                }

                int argIndex = 0;
                if (!hasNoPassword) {
                    if (args[argIndex].length() > 64) {
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Passwords must not exceed 64 characters!</gray>"));
                        return;
                    }
                    if (!AuthUtils.verifyPassword(hash, args[argIndex])) {
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Incorrect in-game password.</gray>"));
                        return;
                    }
                    argIndex++;
                }

                if (hasWeb) {
                    if (args[argIndex].length() > 64) {
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Passwords must not exceed 64 characters!</gray>"));
                        return;
                    }
                    String webHash = plugin.getDatabaseManager().getWebPasswordHash(player.getUsername());
                    if (webHash == null || !AuthUtils.verifyPassword(webHash, args[argIndex])) {
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Incorrect web password.</gray>"));
                        return;
                    }
                    argIndex++;
                }

                if (has2FA) {
                    String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                    try {
                        int code = Integer.parseInt(args[argIndex]);
                        if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>This 2FA code was already used. Wait for the next code.</gray>"));
                            return;
                        }
                        if (!new GoogleAuthenticator().authorize(secret, code)) {
                            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>Invalid 2FA code.</gray>"));
                            return;
                        }
                        plugin.getRedisManager().markTotpCodeUsed(player.getUsername(), code);
                    } catch (NumberFormatException e) {
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>2FA Code must be digits.</gray>"));
                        return;
                    }
                }

                plugin.getDatabaseManager().unregisterByUsername(player.getUsername());

                plugin.getRedisManager().pipeline(cmd -> {
                    cmd.del("auth:session:" + player.getUsername().toLowerCase());
                    cmd.del("auth:premium:" + player.getUsername().toLowerCase());
                    cmd.del("auth:uuid:" + player.getUsername().toLowerCase());
                });

                player.disconnect(AuthUtils.color("<gradient:#00C9FF:#92FE9D><b>✦ ACCOUNT UNREGISTERED</b></gradient>\n\n<white>Your account has been unregistered successfully.</white>\n\n<gray>You may now rejoin and register anew.</gray>"));
            } catch (Throwable t) {
                plugin.getLogger().error("Failed to unregister player " + player.getUsername(), t);
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Authentication server is syncing. Please hold on and try again in a moment.</gray>"));
            }
        }).schedule();
    }
}
