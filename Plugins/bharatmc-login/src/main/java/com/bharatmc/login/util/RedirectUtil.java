package com.bharatmc.login.util;

import com.bharatmc.login.BharatLogin;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import java.util.List;
import java.util.Map;

public class RedirectUtil {
    @SuppressWarnings("unchecked")
    public static void releaseAndRedirect(Player player, BharatLogin plugin) {
        plugin.debug("[LimboFlow] RedirectUtil.releaseAndRedirect called for {}", player.getUsername());
        // Check grace period first
        String graceServer = plugin.getRedisManager().getGracePeriodServer(player.getUsername());
        if (graceServer != null) {
            Map<String, Object> graceCfg = (Map<String, Object>) plugin.getConfig().get("grace-period");
            boolean graceEnabled = graceCfg != null && (boolean) graceCfg.getOrDefault("enabled", true);
            if (graceEnabled) {
                List<String> excluded = (List<String>) graceCfg.getOrDefault("excluded-servers", List.of());
                List<String> allowed = (List<String>) graceCfg.getOrDefault("servers", List.of());
                
                boolean isExcluded = excluded.stream().anyMatch(ex -> graceServer.toLowerCase().startsWith(ex.toLowerCase()));
                boolean isAllowed = allowed.isEmpty() || allowed.stream().anyMatch(al -> graceServer.toLowerCase().startsWith(al.toLowerCase()));

                if (!isExcluded && isAllowed) {
                    plugin.getServer().getServer(graceServer).ifPresent(target -> {
                        plugin.getRedisManager().clearGracePeriod(player.getUsername());
                        plugin.getLimboHandler().releaseAndRedirect(player, target);
                    });
                    return;
                }
            }
        }

        // Follow the 'try' connection order pipeline defined in velocity.toml
        List<String> pipeline = plugin.getServer().getConfiguration().getAttemptConnectionOrder();
        
        for (String alias : pipeline) {
            // 1. Check for dynamic nodes matching this alias (e.g. 'lobby-8cfd')
            for (RegisteredServer target : plugin.getServer().getAllServers()) {
                if (target.getServerInfo().getName().startsWith(alias + "-")) {
                    plugin.getLimboHandler().releaseAndRedirect(player, target);
                    return;
                }
            }
            
            // 2. Check for the exact literal server
            java.util.Optional<?> exactTarget = plugin.getServer().getServer(alias);
            if (exactTarget.isPresent()) {
                plugin.getLimboHandler().releaseAndRedirect(player, (RegisteredServer) exactTarget.get());
                return;
            }
        }
        
        // 3. Last resort fallback to Global Queue Limbo
        // We directly fire a FallbackPlayerEvent so that the Limbo Queue Integration can catch it
        // and transition the player into the queue without attempting a real connection.
        plugin.getServer().getEventManager().fire(
            new com.velocitypowered.api.event.player.FallbackPlayerEvent(player, 
                AuthUtils.color("§cAll servers offline. Placing you in the queue...")))
        .thenAcceptAsync(event -> {
            if (event.getResult().isAllowed()) {
                // If it was allowed, the Limbo Queue Integration has already transitioned them!
                plugin.debug("[LimboFlow] Player {} successfully routed to Fallback Limbo from RedirectUtil.", player.getUsername());
                // We must release them from our internal Auth Limbo map without disconnecting them from the proxy
                plugin.getLimboHandler().releaseWithoutDisconnect(player);
            } else {
                player.disconnect(AuthUtils.color("§cNo fallback server available! (Pipeline exhausted)"));
            }
        });
    }
}

