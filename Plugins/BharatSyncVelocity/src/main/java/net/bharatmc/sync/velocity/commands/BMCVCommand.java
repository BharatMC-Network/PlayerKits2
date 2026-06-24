package net.bharatmc.sync.velocity.commands;

import net.bharatmc.sync.velocity.BharatSyncVelocity;
import net.bharatmc.sync.velocity.core.ServiceLocator;
import net.bharatmc.sync.velocity.error.ErrorHandler;
import net.bharatmc.sync.velocity.security.SecurityManager;
import net.bharatmc.sync.velocity.util.MessageManager;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.velocitypowered.api.command.BrigadierCommand;
import com.velocitypowered.api.command.CommandSource;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.HashMap;
import java.util.Map;

/**
 * BMCV Command Handler for Velocity Plugin
 * Handles /bmcv command for plugin management
 */
public class BMCVCommand {
    
    private final BharatSyncVelocity plugin;
    private final MessageManager messageManager;
    
    public BMCVCommand(BharatSyncVelocity plugin) {
        this.plugin = plugin;
        this.messageManager = new MessageManager(plugin);
    }
    
    public BrigadierCommand createCommand() {
        return new BrigadierCommand(
                LiteralArgumentBuilder.<CommandSource>literal("bmcv")
                        .requires(source -> source.hasPermission("bharatmc.store.admin"))
                        .then(LiteralArgumentBuilder.<CommandSource>literal("reload")
                                .executes(context -> handleReload(context.getSource())))
                        .then(LiteralArgumentBuilder.<CommandSource>literal("status")
                                .executes(context -> handleStatus(context.getSource())))
                        .then(LiteralArgumentBuilder.<CommandSource>literal("test")
                                .executes(context -> handleTest(context.getSource())))
                        .then(LiteralArgumentBuilder.<CommandSource>literal("fetch")
                                .executes(context -> handleFetch(context.getSource())))
                        .then(LiteralArgumentBuilder.<CommandSource>literal("cleanup")
                                .executes(context -> handleCleanup(context.getSource())))
                        .then(LiteralArgumentBuilder.<CommandSource>literal("stats")
                                .executes(context -> handleStats(context.getSource())))
                        .then(LiteralArgumentBuilder.<CommandSource>literal("errors")
                                .executes(context -> handleErrors(context.getSource())))
                        .then(LiteralArgumentBuilder.<CommandSource>literal("security")
                                .executes(context -> handleSecurity(context.getSource())))
                        .then(LiteralArgumentBuilder.<CommandSource>literal("services")
                                .executes(context -> handleServices(context.getSource())))
                        .executes(context -> handleHelp(context.getSource()))
        );
    }
    
    /**
     * Handle reload command
     */
    private int handleReload(CommandSource source) {
        try {
            plugin.reloadConfig();
            messageManager.reloadMessages();
            messageManager.sendMessage(source, "velocity.commands.reload.success");
            return Command.SINGLE_SUCCESS;
        } catch (Exception e) {
            Map<String, String> placeholders = new HashMap<>();
            placeholders.put("error", e.getMessage());
            messageManager.sendMessage(source, "velocity.commands.reload.failed", placeholders);
            return 0;
        }
    }
    
    /**
     * Handle status command
     */
    private int handleStatus(CommandSource source) {
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("server", plugin.getConfigManager().getServerName());
        placeholders.put("api_url", plugin.getConfigManager().getApiUrl());
        placeholders.put("poll_interval", String.valueOf(plugin.getConfigManager().getPollInterval()));
        placeholders.put("debug_mode", String.valueOf(plugin.getConfigManager().isDebugMode()));
        
        messageManager.sendMessageList(source, "velocity.commands.status", placeholders);
        return Command.SINGLE_SUCCESS;
    }
    
    /**
     * Handle test command
     */
    private int handleTest(CommandSource source) {
        messageManager.sendMessage(source, "velocity.commands.test.processing");
        
        // Test API connection asynchronously
        plugin.getApiClient().testConnection().thenAccept(success -> {
            if (success) {
                messageManager.sendMessage(source, "velocity.commands.test.success");
            } else {
                messageManager.sendMessage(source, "velocity.commands.test.failed");
            }
        });
        
        return Command.SINGLE_SUCCESS;
    }
    
    /**
     * Handle fetch command
     */
    private int handleFetch(CommandSource source) {
        messageManager.sendMessage(source, "velocity.commands.fetch.processing");
        
        // Fetch commands asynchronously
        plugin.getJobManager().fetchAndProcessJobs();
        messageManager.sendMessage(source, "velocity.commands.fetch.success");
        
        return Command.SINGLE_SUCCESS;
    }
    
    /**
     * Handle cleanup command
     */
    private int handleCleanup(CommandSource source) {
        if (plugin.getJobManager() != null) {
            plugin.getJobManager().forceCleanup();
            messageManager.sendMessage(source, "velocity.commands.cleanup.success");
        } else {
            messageManager.sendMessage(source, "velocity.commands.cleanup.failed");
        }
        return Command.SINGLE_SUCCESS;
    }
    
    /**
     * Handle stats command
     */
    private int handleStats(CommandSource source) {
        if (plugin.getJobManager() != null) {
            String stats = plugin.getJobManager().getMemoryStats();
            Map<String, String> placeholders = new HashMap<>();
            placeholders.put("stats", stats);
            messageManager.sendMessageList(source, "velocity.commands.stats.memory", placeholders);
        } else {
            messageManager.sendMessage(source, "velocity.commands.stats.failed");
        }
        return Command.SINGLE_SUCCESS;
    }
    
    /**
     * Handle errors command
     */
    private int handleErrors(CommandSource source) {
        String errorStats = ErrorHandler.getInstance(plugin.getLogger()::info).getErrorStats();
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("error_stats", errorStats);
        messageManager.sendMessageList(source, "velocity.commands.errors", placeholders);
        return Command.SINGLE_SUCCESS;
    }
    
    /**
     * Handle security command
     */
    private int handleSecurity(CommandSource source) {
        String securityStats = SecurityManager.getInstance(plugin.getLogger()::info).getSecurityStats();
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("security_stats", securityStats);
        messageManager.sendMessageList(source, "velocity.commands.security", placeholders);
        return Command.SINGLE_SUCCESS;
    }
    
    /**
     * Handle services command
     */
    private int handleServices(CommandSource source) {
        String serviceStats = plugin.getServiceLocator().getServiceStats();
        Map<String, String> placeholders = new HashMap<>();
        placeholders.put("service_stats", serviceStats);
        messageManager.sendMessageList(source, "velocity.commands.services", placeholders);
        return Command.SINGLE_SUCCESS;
    }
    
    /**
     * Handle help command
     */
    private int handleHelp(CommandSource source) {
        messageManager.sendMessageList(source, "velocity.commands.help");
        return Command.SINGLE_SUCCESS;
    }
}
