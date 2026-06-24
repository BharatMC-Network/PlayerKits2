package net.bharatmc.sync.messages;

// MessageSender is now local, no import needed
import net.bharatmc.sync.util.MessageManager;
import net.bharatmc.sync.util.MiniMessageUtil;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Backend (Spigot/Paper) specific implementation of MessageSender
 * Handles sending messages to players on the backend server
 */
public class BackendMessageSender implements MessageSender {

    private final Plugin plugin;
    private final String serverName;
    private final Consumer<String> logger;
    private final MessageManager messageManager;

    public BackendMessageSender(Plugin plugin, String serverName, Consumer<String> logger) {
        this.plugin = plugin;
        this.serverName = serverName;
        this.logger = logger;
        this.messageManager = new MessageManager((net.bharatmc.sync.BharatSync) plugin);
    }

    @Override
    public void sendMessage(String playerName, String messageKey) {
        sendMessage(playerName, messageKey, null);
    }

    public void sendMessage(String playerName, String messageKey, Map<String, String> placeholders) {
        Player player = Bukkit.getPlayer(playerName);
        if (player != null && player.isOnline()) {
            // Use MessageManager.sendMessageList which properly handles:
            // - PlaceholderAPI placeholders
            // - Custom placeholders
            // - Color parsing (hex, legacy, MiniMessage)
            // - Universal prefix
            messageManager.sendMessageList(player, messageKey, placeholders);
        } else {
            logger.accept("⚠️ Player " + playerName + " not found for message: " + messageKey);
        }
    }

    @Override
    public void sendMessages(String playerName, List<String> messages) {
        Player player = Bukkit.getPlayer(playerName);
        if (player != null && player.isOnline()) {
            for (String message : messages) {
                // Use Adventure API via MiniMessageUtil for full hex/gradient support
                MiniMessageUtil.sendMessage(player, message);
            }
        } else {
            logger.accept("⚠️ Player " + playerName + " not found for messages");
        }
    }

    @Override
    public void broadcastMessage(String message) {
        // Use Adventure API for broadcasting - preserves hex colors and gradients
        for (Player player : Bukkit.getOnlinePlayers()) {
            MiniMessageUtil.sendMessage(player, message);
        }
    }

    @Override
    public void broadcastMessages(List<String> messages) {
        for (String message : messages) {
            broadcastMessage(message);
        }
    }

    @Override
    public void sendToServer(String serverName, String message) {
        // Backend servers don't handle cross-server communication
        // This would typically be handled by the Velocity plugin
        logger.accept("⚠️ Cross-server messaging not supported from backend server");
    }

    @Override
    public void sendToServer(String serverName, List<String> messages) {
        // Backend servers don't handle cross-server communication
        logger.accept("⚠️ Cross-server messaging not supported from backend server");
    }

    @Override
    public void sendDelayedMessage(String playerName, String message, long delayMs) {
        new BukkitRunnable() {
            @Override
            public void run() {
                sendMessage(playerName, message);
            }
        }.runTaskLater(plugin, delayMs / 50); // Convert ms to ticks (20 ticks = 1 second)
    }

    @Override
    public void sendDelayedMessages(String playerName, List<String> messages, long delayMs) {
        for (int i = 0; i < messages.size(); i++) {
            final int index = i;
            new BukkitRunnable() {
                @Override
                public void run() {
                    sendMessage(playerName, messages.get(index));
                }
            }.runTaskLater(plugin, (delayMs * (index + 1)) / 50);
        }
    }

    @Override
    public void sendActionBar(String playerName, String message) {
        Player player = Bukkit.getPlayer(playerName);
        if (player != null && player.isOnline()) {
            // Use Adventure API via MiniMessageUtil for action bar
            MiniMessageUtil.sendActionBar(player, message);
        } else {
            logger.accept("⚠️ Player " + playerName + " not found for action bar: " + message);
        }
    }

    @Override
    public void sendTitle(String playerName, String title, String subtitle, int fadeIn, int stay, int fadeOut) {
        Player player = Bukkit.getPlayer(playerName);
        if (player != null && player.isOnline()) {
            // Use Adventure API via MiniMessageUtil for title
            MiniMessageUtil.sendTitle(player, title, subtitle, fadeIn, stay, fadeOut);
        } else {
            logger.accept("⚠️ Player " + playerName + " not found for title: " + title);
        }
    }

    @Override
    public boolean isPlayerOnline(String playerName) {
        Player player = Bukkit.getPlayer(playerName);
        return player != null && player.isOnline();
    }

    @Override
    public String getServerName() {
        return serverName;
    }

    /**
     * Send a message to a player with a specific delay
     */
    public void sendMessageWithDelay(String playerName, String message, long delayTicks) {
        new BukkitRunnable() {
            @Override
            public void run() {
                sendMessage(playerName, message);
            }
        }.runTaskLater(plugin, delayTicks);
    }

    /**
     * Send multiple messages to a player with delay between each
     */
    public void sendMessagesWithDelay(String playerName, List<String> messages, long delayTicks) {
        for (int i = 0; i < messages.size(); i++) {
            final int index = i;
            new BukkitRunnable() {
                @Override
                public void run() {
                    sendMessage(playerName, messages.get(index));
                }
            }.runTaskLater(plugin, delayTicks * (index + 1));
        }
    }

    /**
     * Send a message to all online players
     */
    public void sendMessageToAllOnlinePlayers(String message) {
        // Use Adventure API via MiniMessageUtil for full hex/gradient support
        for (Player player : Bukkit.getOnlinePlayers()) {
            MiniMessageUtil.sendMessage(player, message);
        }
    }

    /**
     * Send multiple messages to all online players
     */
    public void sendMessagesToAllOnlinePlayers(List<String> messages) {
        for (String message : messages) {
            sendMessageToAllOnlinePlayers(message);
        }
    }

    /**
     * Send a message to all online players with delay
     */
    public void sendMessageToAllOnlinePlayersDelayed(String message, long delayTicks) {
        new BukkitRunnable() {
            @Override
            public void run() {
                sendMessageToAllOnlinePlayers(message);
            }
        }.runTaskLater(plugin, delayTicks);
    }

    /**
     * Send multiple messages to all online players with delay between each
     */
    public void sendMessagesToAllOnlinePlayersDelayed(List<String> messages, long delayTicks) {
        for (int i = 0; i < messages.size(); i++) {
            final int index = i;
            new BukkitRunnable() {
                @Override
                public void run() {
                    sendMessageToAllOnlinePlayers(messages.get(index));
                }
            }.runTaskLater(plugin, delayTicks * (index + 1));
        }
    }

    /**
     * Send a message to a player's action bar with delay
     */
    public void sendActionBarDelayed(String playerName, String message, long delayTicks) {
        new BukkitRunnable() {
            @Override
            public void run() {
                sendActionBar(playerName, message);
            }
        }.runTaskLater(plugin, delayTicks);
    }

    /**
     * Send a title to a player with delay
     */
    public void sendTitleDelayed(String playerName, String title, String subtitle, int fadeIn, int stay, int fadeOut,
            long delayTicks) {
        new BukkitRunnable() {
            @Override
            public void run() {
                sendTitle(playerName, title, subtitle, fadeIn, stay, fadeOut);
            }
        }.runTaskLater(plugin, delayTicks);
    }

    /**
     * Get the number of online players
     */
    public int getOnlinePlayerCount() {
        return Bukkit.getOnlinePlayers().size();
    }

    /**
     * Get all online player names
     */
    public List<String> getOnlinePlayerNames() {
        return Bukkit.getOnlinePlayers().stream()
                .map(Player::getName)
                .collect(java.util.stream.Collectors.toList());
    }
}
