package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.BaseAuthCommand;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.proxy.Player;

public class CrackedCommand extends BaseAuthCommand {

    public CrackedCommand(BharatLogin plugin) {
        super(plugin, true, false); // Requires auth: true, Allow Bedrock: false
    }

    @Override
    protected void executeCommand(Player player, String[] args) {
        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                boolean has2FA = plugin.getDatabaseManager().has2FA(player.getUsername());
                String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());
                boolean hasNoPassword = (hash == null);

                int requiredArgs = 2; // newPass, newPass2
                if (!hasNoPassword) requiredArgs++; // currentPass
                if (has2FA) requiredArgs++; // 2fa-code

                if (args.length < requiredArgs) {
                    StringBuilder usage = new StringBuilder("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/cracked");
                    if (!hasNoPassword) usage.append(" <current-password>");
                    usage.append(" <new-password> <new-password>");
                    if (has2FA) usage.append(" <2fa-code>");
                    usage.append("</gradient>");
                    player.sendMessage(AuthUtils.color(usage.toString()));
                    return;
                }

                int argIndex = 0;
                String currentPass = hasNoPassword ? null : args[argIndex++];
                String newPass = args[argIndex++];
                String newPassConfirm = args[argIndex++];
                String twoFaCode = has2FA ? args[argIndex++] : null;

                if (newPass.length() < 6) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>New password must be at least 6 characters long.</gray>"));
                    return;
                }
                if ((currentPass != null && currentPass.length() > 64) || newPass.length() > 64) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Passwords must not exceed 64 characters.</gray>"));
                    return;
                }
                if (!newPass.equals(newPassConfirm)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>New passwords do not match! Please check your typing.</gray>"));
                    return;
                }

                String currentType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("cracked".equalsIgnoreCase(currentType) || "java".equalsIgnoreCase(currentType)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Your account is already set to Cracked mode.</gray>"));
                    return;
                }

                if (!plugin.getRedisManager().canSwitchMode(player.getUsername())) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>You have changed your login mode too many times recently. Please wait 12 hours.</gray>"));
                    return;
                }

                if (!hasNoPassword) {
                    if (!AuthUtils.verifyPassword(hash, currentPass)) {
                        player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Incorrect current password.</gray>"));
                        return;
                    }
                }

                if (has2FA) {
                    String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                    try {
                        int code = Integer.parseInt(twoFaCode);
                        if (plugin.getRedisManager().isTotpCodeUsed(player.getUsername(), code)) {
                            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ 2FA</gradient> <dark_gray>»</dark_gray> <gray>This 2FA code was already used. Wait for the next code.</gray>"));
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
                plugin.getDatabaseManager().setAccountType(player.getUniqueId(), "cracked");
                
                plugin.getRedisManager().pipeline(cmd -> {
                    cmd.del("auth:session:" + player.getUsername().toLowerCase());
                    cmd.del("auth:premium:" + player.getUsername().toLowerCase());
                    cmd.del("auth:uuid:" + player.getUsername().toLowerCase());
                });

                player.disconnect(AuthUtils.color("<gradient:#00C9FF:#92FE9D><b>✦ CRACKED MODE ENABLED</b></gradient>\n\n<white>Your account has been switched to offline mode.</white>\n\n<gray>You can now join using an offline launcher with your newly created password.</gray>"));
            } catch (Throwable t) {
                plugin.getLogger().error("Failed to switch mode to cracked for " + player.getUsername(), t);
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Authentication server is syncing. Please hold on and try again in a moment.</gray>"));
            }
        }).schedule();
    }
}
