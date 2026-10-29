package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.BaseAuthCommand;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.proxy.Player;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.UUID;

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
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/premium <password> <2fa-code></gradient>"));
            } else {
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Usage:</gray> <gradient:#00C9FF:#92FE9D>/premium <password></gradient>"));
            }
            return;
        }

        if (args[0].length() > 64) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Password must not exceed 64 characters!</gray>"));
            return;
        }

        final String verifyPass = args[0];

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                String currentType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("premium".equalsIgnoreCase(currentType)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Your account is already set to Premium automatic login.</gray>"));
                    return;
                }

                if (!plugin.getRedisManager().canSwitchMode(player.getUsername())) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>You have changed your login mode too many times recently. Please wait 12 hours.</gray>"));
                    return;
                }

                String hash = plugin.getDatabaseManager().getPasswordHash(player.getUsername());
                if (hash == null || !AuthUtils.verifyPassword(hash, verifyPass)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>Incorrect password! You must verify your identity to enable Premium mode.</gray>"));
                    return;
                }

                if (has2FA) {
                    String secret = plugin.getDatabaseManager().get2FASecret(player.getUsername());
                    try {
                        int code = Integer.parseInt(args[1]);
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

                UUID mojangUuid = null;
                try {
                    mojangUuid = plugin.fetchPremiumUUID(player.getUsername());
                } catch (Exception e) {
                    plugin.getLogger().warn("[PremiumCommand] Mojang lookup error for {}: {}", player.getUsername(), e.getMessage());
                }

                if (mojangUuid == null) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ MOJANG VERIFICATION</gradient>\n\n<gray>Could not verify your username with Mojang!</gray>\n<dark_gray>Please ensure you own the official Java Minecraft game on this exact username.</dark_gray>"));
                    return;
                }

                final UUID finalMojangUuid = mojangUuid;
                plugin.getDatabaseManager().setPassword(player.getUniqueId(), null);
                plugin.getDatabaseManager().setAccountType(player.getUniqueId(), "premium");
                plugin.getDatabaseManager().updatePremiumUUID(player.getUsername(), finalMojangUuid);
                plugin.getDatabaseManager().updateLogin(player.getUsername(), finalMojangUuid, null);
                plugin.getDatabaseManager().setAccountType(finalMojangUuid, "premium");
                
                // Purge any stale duplicate rows for this username with offline UUIDs
                plugin.getDatabaseManager().deleteStaleUsernameRows(player.getUsername(), finalMojangUuid);

                plugin.getRedisManager().pipeline(cmd -> {
                    cmd.del("auth:session:" + player.getUsername().toLowerCase());
                    cmd.setex("auth:premium:" + player.getUsername().toLowerCase(), 86400, "true");
                    cmd.setex("auth:uuid:" + player.getUsername().toLowerCase(), 86400, finalMojangUuid.toString());
                });
                player.disconnect(AuthUtils.color("<gradient:#00C9FF:#92FE9D><b>✦ PREMIUM MODE ENABLED</b></gradient>\n\n<white>Your account is now linked to official Mojang authentication.</white>\n\n<gray>Please restart your game using an official Minecraft launcher and rejoin.</gray>\n<dark_gray>You will log in seamlessly without passwords from now on!</dark_gray>"));
            } catch (Throwable t) {
                plugin.getLogger().error("Failed to enable premium mode for " + player.getUsername(), t);
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Authentication server is syncing. Please hold on and try again in a moment.</gray>"));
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
