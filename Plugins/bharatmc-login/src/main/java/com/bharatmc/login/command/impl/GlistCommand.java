package com.bharatmc.login.command.impl;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Custom /glist and /alist command that displays players connected to backend servers
 * AND players currently in Limbo (Authenticating or waiting for lobby routing).
 */
public class GlistCommand implements SimpleCommand {

    private final BharatLogin plugin;

    public GlistCommand(BharatLogin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return true;
    }

    @Override
    public void execute(Invocation invocation) {
        var source = invocation.source();
        var proxyServer = plugin.getServer();

        // 1. Group players by registered backend server
        Collection<? extends RegisteredServer> allServers = proxyServer.getAllServers();
        Set<UUID> countedUuids = new HashSet<>();

        // Output lines
        List<String> outputLines = new ArrayList<>();

        for (RegisteredServer server : allServers) {
            Collection<? extends Player> playersOnServer = server.getPlayersConnected();
            if (playersOnServer.isEmpty()) {
                continue;
            }

            for (Player p : playersOnServer) {
                countedUuids.add(p.getUniqueId());
            }

            String playerNames = playersOnServer.stream()
                    .map(Player::getUsername)
                    .sorted(String.CASE_INSENSITIVE_ORDER)
                    .collect(Collectors.joining(", "));

            outputLines.add(String.format("§b[%s] §7(%d): §f%s",
                    server.getServerInfo().getName(),
                    playersOnServer.size(),
                    playerNames));
        }

        // 2. Identify players in Limbo / Authenticating
        List<Player> limboPlayers = new ArrayList<>();
        if (plugin.getLimboHandler() != null) {
            for (Player p : plugin.getLimboHandler().getLimboPlayers()) {
                if (!countedUuids.contains(p.getUniqueId())) {
                    limboPlayers.add(p);
                    countedUuids.add(p.getUniqueId());
                }
            }
        }

        // Also check any proxy player who is not on any backend server
        for (Player p : proxyServer.getAllPlayers()) {
            if (!countedUuids.contains(p.getUniqueId())) {
                limboPlayers.add(p);
                countedUuids.add(p.getUniqueId());
            }
        }

        if (!limboPlayers.isEmpty()) {
            String limboNames = limboPlayers.stream()
                    .map(Player::getUsername)
                    .sorted(String.CASE_INSENSITIVE_ORDER)
                    .collect(Collectors.joining(", "));

            outputLines.add(String.format("§e[Authenticating] §7(%d): §f%s",
                    limboPlayers.size(),
                    limboNames));
        }

        // Print header & server lines
        for (String line : outputLines) {
            source.sendMessage(AuthUtils.color(line));
        }

        // Total count line
        int totalPlayers = proxyServer.getPlayerCount();
        String totalMsg = String.format("§6Total players online: §a%d", totalPlayers);
        if (!limboPlayers.isEmpty()) {
            totalMsg += String.format(" §7(§e%d in Limbo/Auth§7)", limboPlayers.size());
        }
        source.sendMessage(AuthUtils.color(totalMsg));
    }
}
