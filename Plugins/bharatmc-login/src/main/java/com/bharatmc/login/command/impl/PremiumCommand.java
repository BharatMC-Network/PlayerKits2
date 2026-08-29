package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.BaseAuthCommand;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.proxy.Player;
import java.net.HttpURLConnection;
import java.net.URL;

public class PremiumCommand extends BaseAuthCommand {

    public PremiumCommand(BharatLogin plugin) {
        super(plugin, true, false); // Requires auth: true, Allow Bedrock: false
    }

    @Override
    protected void executeCommand(Player player, String[] args) {
        boolean has2FA = plugin.getDatabaseManager().has2FA(player.getUsername());
        int requiredArgs = has2FA ? 2 : 1;

        if (args.length < requiredArgs) {
            if (has2FA) {
                player.sendMessage(AuthUtils.color("§eUsage: /premium <password> <2fa-code>"));
            } else {
                player.sendMessage(AuthUtils.color("§eUsage: /premium <password>"));
            }
            return;
        }

        if (args[0].length() > 64) {
            player.sendMessage(AuthUtils.color("§cPassword must not exceed 64 characters!"));
            return;
        }

        final String verifyPass = args[0];

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                String currentType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("premium".equalsIgnoreCase(currentType)) {
                    player.sendMessage(AuthUtils.color("§cYour account is already set to Premium auto-login."));
                    return;
                }

                if (!plugin.getRedisManager().canSwitchMode(player.getUsername())) {
                    player.sendMessage(AuthUtils.color("§cYou have changed your login mode too many times recently. Please wait 12 hours."));
                    return;
                }

                String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());
                if (hash == null || !AuthUtils.verifyPassword(hash, verifyPass)) {
                    player.sendMessage(AuthUtils.color("§cIncorrect password! You must verify your identity to enable Premium mode."));
                    return;
                }

                if (has2FA) {
                    String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                    try {
                        int code = Integer.parseInt(args[1]);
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

                if (!checkMojang(player.getUsername())) {
                    player.sendMessage(AuthUtils.color("§cCould not verify your username with Mojang! Please ensure you have actually purchased the game on this exact username."));
                    return;
                }

                plugin.getDatabaseManager().setPassword(player.getUniqueId(), null);
                plugin.getDatabaseManager().setAccountType(player.getUniqueId(), "premium");
                
                plugin.getRedisManager().pipeline(cmd -> {
                    cmd.del("auth:session:" + player.getUsername().toLowerCase());
                    cmd.del("auth:premium:" + player.getUsername().toLowerCase());
                    cmd.del("auth:uuid:" + player.getUsername().toLowerCase());
                });
                player.disconnect(AuthUtils.color("§a§lPremium Mode Enabled!\n\n§7Please restart your game using your official Minecraft launcher and rejoin.\n§7You will automatically log in from now on."));
            } catch (RuntimeException e) {
                player.sendMessage(AuthUtils.color("§cAuthentication servers are currently down for maintenance. Please try again later."));
            }
        }).schedule();
    }

    private boolean checkMojang(String username) {
        HttpURLConnection conn = null;
        try {
            URL url = new URL("https://api.mojang.com/users/profiles/minecraft/" + username);
            conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(2000);
            return conn.getResponseCode() == 200;
        } catch (Exception e) { 
            return false; 
        } finally {
            if (conn != null) {
                conn.disconnect();
            }
        }
    }
}
