package com.sryel.bharatproxy;

import com.google.inject.Inject;
import com.velocitypowered.api.command.CommandManager;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.command.PlayerAvailableCommandsEvent;
import com.velocitypowered.api.event.player.TabCompleteEvent;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.slf4j.Logger;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Plugin(
        id = "bharatcore-proxy",
        name = "BharatCore-Proxy",
        version = "1.0",
        description = "Proxy-side companion for BharatCore to hide commands from tab-complete.",
        authors = {"Sryel"}
)
public class BharatProxy {

    private final ProxyServer server;
    private final Logger logger;
    private final Path dataDirectory;
    private final Set<String> blockedCommands = new HashSet<>();

    @Inject
    public BharatProxy(ProxyServer server, Logger logger, @DataDirectory Path dataDirectory) {
        this.server = server;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
    }

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        loadConfig();
        
        CommandManager commandManager = server.getCommandManager();
        commandManager.register(commandManager.metaBuilder("bharatproxy").build(), new SimpleCommand() {
            @Override
            public void execute(Invocation invocation) {
                if (invocation.source().hasPermission("bharatcore.admin")) {
                    loadConfig();
                    invocation.source().sendMessage(Component.text("BharatCore-Proxy config reloaded!", NamedTextColor.GREEN));
                } else {
                    invocation.source().sendMessage(Component.text("No permission.", NamedTextColor.RED));
                }
            }
            
            @Override
            public boolean hasPermission(Invocation invocation) {
                return invocation.source().hasPermission("bharatcore.admin");
            }
        });

        logger.info("BharatCore-Proxy loaded successfully!");
    }

    public void loadConfig() {
        blockedCommands.clear();
        try {
            if (!Files.exists(dataDirectory)) {
                Files.createDirectories(dataDirectory);
            }
            File configFile = new File(dataDirectory.toFile(), "blocked-commands.txt");
            if (!configFile.exists()) {
                Files.write(configFile.toPath(), List.of(
                        "# List proxy commands you want to hide from tab-complete here (one per line).",
                        "# Do not include the slash (/).",
                        "aavpn",
                        "advancedantivpn"
                ));
            }
            
            List<String> lines = Files.readAllLines(configFile.toPath());
            for (String line : lines) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                blockedCommands.add(line.toLowerCase());
            }
            logger.info("Loaded " + blockedCommands.size() + " blocked commands for tab-complete.");
        } catch (IOException e) {
            logger.error("Failed to load blocked-commands.txt", e);
        }
    }

    @Subscribe
    public void onPlayerAvailableCommands(PlayerAvailableCommandsEvent event) {
        if (event.getPlayer().hasPermission("bharatcore.admin")) return;

        event.getRootNode().getChildren().removeIf(node -> 
            blockedCommands.contains(node.getName().toLowerCase())
        );
    }

    @Subscribe
    public void onTabComplete(TabCompleteEvent event) {
        if (event.getPlayer().hasPermission("bharatcore.admin")) return;

        String partial = event.getPartialMessage().trim();
        if (partial.startsWith("/")) {
            partial = partial.substring(1);
        }
        
        // TabCompleteEvent fires for arguments or if the command is not natively in the brigadier graph
        event.getSuggestions().removeIf(suggestion -> {
            String clean = suggestion.trim();
            if (clean.startsWith("/")) clean = clean.substring(1);
            return blockedCommands.contains(clean.toLowerCase());
        });
    }
}
