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
                    StringBuilder usage = new StringBuilder("§eUsage: /cracked");
                    if (!hasNoPassword) usage.append(" <current-password>");
                    usage.append(" <new-password> <new-password>");
                    if (has2FA) usage.append(" <2fa-code>");
                    player.sendMessage(AuthUtils.color(usage.toString()));
                    return;
                }

                int argIndex = 0;
                String currentPass = hasNoPassword ? null : args[argIndex++];
                String newPass = args[argIndex++];
                String newPassConfirm = args[argIndex++];
                String twoFaCode = has2FA ? args[argIndex++] : null;

                if (newPass.length() < 6) {
                    player.sendMessage(AuthUtils.color("§cNew password must be at least 6 characters!"));
                    return;
                }
                if ((currentPass != null && currentPass.length() > 64) || newPass.length() > 64) {
                    player.sendMessage(AuthUtils.color("§cPasswords must not exceed 64 characters!"));
                    return;
                }
                if (!newPass.equals(newPassConfirm)) {
                    player.sendMessage(AuthUtils.color("§cNew passwords do not match!"));
                    return;
                }

                String currentType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("cracked".equalsIgnoreCase(currentType) || "java".equalsIgnoreCase(currentType)) {
                    player.sendMessage(AuthUtils.color("§cYour account is already set to Cracked mode."));
                    return;
                }

                if (!plugin.getRedisManager().canSwitchMode(player.getUsername())) {
                    player.sendMessage(AuthUtils.color("§cYou have changed your login mode too many times recently. Please wait 12 hours."));
                    return;
                }

                if (!hasNoPassword) {
                    if (!AuthUtils.verifyPassword(hash, currentPass)) {
                        player.sendMessage(AuthUtils.color("§cIncorrect current password."));
                        return;
                    }
                }

                if (has2FA) {
                    String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                    try {
                        int code = Integer.parseInt(twoFaCode);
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
                plugin.getDatabaseManager().setAccountType(player.getUniqueId(), "cracked");
                
                plugin.getRedisManager().pipeline(cmd -> {
                    cmd.del("auth:session:" + player.getUsername().toLowerCase());
                    cmd.del("auth:premium:" + player.getUsername().toLowerCase());
                    cmd.del("auth:uuid:" + player.getUsername().toLowerCase());
                });

                player.disconnect(AuthUtils.color("§a§lCracked Mode Enabled!\n\n§7Your account has been downgraded to offline mode.\n§7You can now join using an offline launcher with your new password."));
            } catch (RuntimeException e) {
                player.sendMessage(AuthUtils.color("§cAuthentication servers are currently down for maintenance. Please try again later."));
            }
        }).schedule();
    }
}
