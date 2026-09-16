package com.bharatmc.login.command;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;

import java.util.Collections;
import java.util.List;

public abstract class BaseAuthCommand implements SimpleCommand {

    protected final BharatLogin plugin;
    private final boolean requiresAuth;
    private final boolean allowBedrock;

    public BaseAuthCommand(BharatLogin plugin, boolean requiresAuth, boolean allowBedrock) {
        this.plugin = plugin;
        this.requiresAuth = requiresAuth;
        this.allowBedrock = allowBedrock;
    }

    @Override
    public final void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player player)) {
            invocation.source().sendMessage(AuthUtils.color("§cOnly players can use these commands."));
            return;
        }

        String ip = player.getRemoteAddress().getAddress().getHostAddress();
        if (!com.bharatmc.login.util.RateLimiter.tryConsume(ip, 3)) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>You are typing commands a bit too fast! Please wait a moment.</gray>"));
            return;
        }

        boolean isBedrock = AuthUtils.isBedrockPlayer(plugin.getServer(), player);
        if (isBedrock && !allowBedrock) {
            player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Bedrock players authenticate automatically via Xbox Live and do not need this command.</gray>"));
            return;
        }

        // A player is authenticated if:
        // 1. They are Bedrock (handled by Floodgate/Geyser)
        // 2. OR they are NOT in Limbo AND they have a matching valid IP session in Redis
        boolean inLimbo = plugin.getLimboHandler() != null && plugin.getLimboHandler().isInLimbo(player.getUniqueId());
        String currentIp = player.getRemoteAddress().getAddress().getHostAddress();
        String sessionIp = plugin.getRedisManager().getSessionIp(player.getUsername());
        boolean hasValidSession = !inLimbo && currentIp.equals(sessionIp);

        boolean authenticated = isBedrock || hasValidSession;

        if (requiresAuth && !authenticated) {
            player.sendMessage(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ AUTH</gradient> <dark_gray>»</dark_gray> <gray>You must authenticate first before using this command.</gray>"));
            return;
        }

        if (!requiresAuth && authenticated) {
            player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>You are already logged in!</gray>"));
            return;
        }

        executeCommand(player, invocation.arguments());
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        return Collections.emptyList();
    }

    protected abstract void executeCommand(Player player, String[] args);
}
