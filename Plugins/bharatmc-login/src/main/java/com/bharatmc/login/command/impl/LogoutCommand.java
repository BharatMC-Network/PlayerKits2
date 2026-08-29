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
            player.sendMessage(AuthUtils.color("§cYou are already in Limbo/logged out."));
            return;
        }

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                String accountType = plugin.getDatabaseManager().getAccountType(player.getUsername());
                if ("premium".equalsIgnoreCase(accountType)) {
                    player.sendMessage(AuthUtils.color("§cPremium accounts cannot use the /logout command. You authenticate automatically via Mojang."));
                    return;
                }

                plugin.getRedisManager().deleteSession(player.getUsername());
                player.sendMessage(AuthUtils.color("§aYou have successfully logged out."));
                
                plugin.getLimboHandler().capture(player);
            } catch (RuntimeException e) {
                player.sendMessage(AuthUtils.color("§cAuthentication servers are currently down for maintenance. Please try again later."));
            }
        }).schedule();
    }
}
