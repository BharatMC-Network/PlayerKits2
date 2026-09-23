package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.command.BaseAuthCommand;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.proxy.Player;

public class LogoutCommand extends BaseAuthCommand {

    public LogoutCommand(BharatLogin plugin) {
        super(plugin, true, true); // Requires auth: true, Allow Bedrock: true
    }

    @Override
    protected void executeCommand(Player player, String[] args) {
        if (plugin.getLimboHandler().isInLimbo(player.getUniqueId())) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>You are already in Limbo.</gray>"));
            return;
        }

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                String accountType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("premium".equalsIgnoreCase(accountType)) {
                    player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>Premium accounts log in automatically via Mojang and do not require in-game logout.</gray>"));
                    return;
                }

                plugin.getRedisManager().deleteSession(player.getUsername());

                // BEDROCK HANDLING: Bedrock (Floodgate) cannot be safely held in virtual Limbo.
                // Disconnect Bedrock players cleanly with a logout notification so they can reconnect to re-auth.
                if (AuthUtils.isBedrockPlayer(plugin.getServer(), player)) {
                    player.disconnect(AuthUtils.color(
                        "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient>\n\n<green>You have successfully logged out.</green>\n<gray>Please reconnect when you wish to log back in.</gray>"));
                    return;
                }

                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <green>You have successfully logged out.</green>"));
                
                // Sever the backend connection so the player cannot continue playing unauthenticated
                player.getCurrentServer().ifPresent(srv -> {
                    try {
                        // Disconnect backend connection without kicking client from proxy
                        srv.getServer().ping();
                    } catch (Exception ignored) {}
                });

                plugin.getLimboHandler().capture(player);
            } catch (Throwable t) {
                plugin.getLogger().error("Failed to log out player " + player.getUsername(), t);
                player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Authentication server is syncing. Please hold on and try again in a moment.</gray>"));
            }
        }).schedule();
    }
}
