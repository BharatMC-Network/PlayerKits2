package net.bharatmc.sync.velocity.messages;

// MessageSender is now local, no import needed
import net.bharatmc.sync.velocity.util.MessageManager;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import com.velocitypowered.api.proxy.messages.ChannelMessageSource;
import com.velocitypowered.api.proxy.messages.ChannelMessageSink;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.scheduler.ScheduledTask;
import com.velocitypowered.api.scheduler.Scheduler;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.title.Title;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

/**
 * Velocity-specific implementation of MessageSender
 * Handles sending messages to players through Velocity proxy
 */
public class VelocityMessageSender implements MessageSender {

    private final ProxyServer server;
    private final Scheduler scheduler;
    private final String serverName;
    private final Consumer<String> logger;
    private final MessageManager messageManager;

    // Channel for cross-server communication
    private static final MinecraftChannelIdentifier MESSAGE_CHANNEL = MinecraftChannelIdentifier.create("bharatmc",
            "messages");

    public VelocityMessageSender(ProxyServer server, String serverName, Consumer<String> logger,
            MessageManager messageManager) {
        this.server = server;
        this.scheduler = server.getScheduler();
        this.serverName = serverName;
        this.logger = logger;
        this.messageManager = messageManager;
    }

    @Override
    public void sendMessage(String playerName, String messageKey) {
        sendMessage(playerName, messageKey, Map.of());
    }

    public void sendMessage(String playerName, String messageKey, Map<String, String> placeholders) {
        Optional<Player> playerOpt = server.getPlayer(playerName);
        if (playerOpt.isPresent()) {
            Player player = playerOpt.get();
            // Use our MessageManager to get the message
            Object messageObj = messageManager.getMessage(messageKey);
            if (messageObj != null) {
                if (messageObj instanceof String) {
                    String message = (String) messageObj;
                    message = messageManager.replacePlaceholders(message, placeholders);
                    Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(message);
                    player.sendMessage(component);
                } else if (messageObj instanceof List) {
                    List<?> messageList = (List<?>) messageObj;
                    for (Object msg : messageList) {
                        if (msg instanceof String) {
                            String message = (String) msg;
                            message = messageManager.replacePlaceholders(message, placeholders);
                            Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(message);
                            player.sendMessage(component);
                        }
                    }
                }
            } else {
                // Fallback to raw message if key not found
                Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(messageKey);
                player.sendMessage(component);
                logger.accept("⚠️ Message key not found: " + messageKey);
            }
        } else {
            logger.accept("⚠️ Player " + playerName + " not found for message: " + messageKey);
        }
    }

    @Override
    public void sendMessages(String playerName, List<String> messages) {
        Optional<Player> playerOpt = server.getPlayer(playerName);
        if (playerOpt.isPresent()) {
            Player player = playerOpt.get();
            for (String message : messages) {
                // Convert § codes back to & codes for LegacyComponentSerializer
                String convertedMessage = message.replace("§", "&");
                Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(convertedMessage);
                player.sendMessage(component);
            }
        } else {
            logger.accept("⚠️ Player " + playerName + " not found for messages");
        }
    }

    @Override
    public void broadcastMessage(String message) {
        // Convert § codes back to & codes for LegacyComponentSerializer
        String convertedMessage = message.replace("§", "&");
        Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(convertedMessage);
        server.getAllPlayers().forEach(player -> player.sendMessage(component));
    }

    /**
     * Broadcast a message using message key and placeholders
     */
    public void broadcastMessage(String messageKey, Map<String, String> placeholders) {
        // Use our MessageManager to get the message
        Object messageObj = messageManager.getMessage(messageKey);
        if (messageObj != null) {
            if (messageObj instanceof String) {
                String message = (String) messageObj;
                message = replaceDonorPlaceholders(message, placeholders);
                Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(message);
                // Send to all players connected to the proxy
                server.getAllPlayers().forEach(player -> player.sendMessage(component));
            } else if (messageObj instanceof List) {
                List<?> messageList = (List<?>) messageObj;
                for (Object msg : messageList) {
                    if (msg instanceof String) {
                        String message = (String) msg;
                        message = replaceDonorPlaceholders(message, placeholders);
                        Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(message);
                        // Send to all players connected to the proxy
                        server.getAllPlayers().forEach(player -> player.sendMessage(component));
                    }
                }
            }
        } else {
            // Fallback to raw message if key not found
            Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(messageKey);
            // Send to all players connected to the proxy
            server.getAllPlayers().forEach(player -> player.sendMessage(component));
            logger.accept("⚠️ Message key not found: " + messageKey);
        }
    }

    /**
     * Replace donor placeholders with actual data
     */
    private String replaceDonorPlaceholders(String message, Map<String, String> placeholders) {
        if (placeholders != null) {
            message = message.replace("%donor_latest_name%",
                    placeholders.getOrDefault("donor_latest_name", "Unknown Player"));
            message = message.replace("%donor_latest_package%",
                    placeholders.getOrDefault("donor_latest_package", "an item"));
            message = message.replace("%donor_latest_amount%", placeholders.getOrDefault("donor_latest_amount", "0"));
            message = message.replace("%donor_latest_currency%",
                    placeholders.getOrDefault("donor_latest_currency", "USD"));
        }
        return message;
    }

    @Override
    public void broadcastMessages(List<String> messages) {
        for (String message : messages) {
            broadcastMessage(message);
        }
    }

    @Override
    public void sendToServer(String serverName, String message) {
        Optional<RegisteredServer> serverOpt = server.getServer(serverName);
        if (serverOpt.isPresent()) {
            RegisteredServer targetServer = serverOpt.get();
            // Convert § codes back to & codes for LegacyComponentSerializer
            String convertedMessage = message.replace("§", "&");
            Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(convertedMessage);
            targetServer.sendMessage(component);
        } else {
            logger.accept("⚠️ Server " + serverName + " not found for message: " + message);
        }
    }

    @Override
    public void sendToServer(String serverName, List<String> messages) {
        Optional<RegisteredServer> serverOpt = server.getServer(serverName);
        if (serverOpt.isPresent()) {
            RegisteredServer targetServer = serverOpt.get();
            for (String message : messages) {
                // Convert § codes back to & codes for LegacyComponentSerializer
                String convertedMessage = message.replace("§", "&");
                Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(convertedMessage);
                targetServer.sendMessage(component);
            }
        } else {
            logger.accept("⚠️ Server " + serverName + " not found for messages");
        }
    }

    @Override
    public void sendDelayedMessage(String playerName, String message, long delayMs) {
        scheduler.buildTask(server.getPluginManager().getPlugin("BharatSyncVelocity").orElse(null), () -> {
            sendMessage(playerName, message);
        }).delay(delayMs, TimeUnit.MILLISECONDS).schedule();
    }

    @Override
    public void sendDelayedMessages(String playerName, List<String> messages, long delayMs) {
        for (int i = 0; i < messages.size(); i++) {
            final int index = i;
            scheduler.buildTask(server.getPluginManager().getPlugin("BharatSyncVelocity").orElse(null), () -> {
                sendMessage(playerName, messages.get(index));
            }).delay(delayMs * (index + 1), TimeUnit.MILLISECONDS).schedule();
        }
    }

    @Override
    public void sendActionBar(String playerName, String message) {
        Optional<Player> playerOpt = server.getPlayer(playerName);
        if (playerOpt.isPresent()) {
            Player player = playerOpt.get();
            // Convert § codes back to & codes for LegacyComponentSerializer
            String convertedMessage = message.replace("§", "&");
            Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(convertedMessage);
            player.sendActionBar(component);
        } else {
            logger.accept("⚠️ Player " + playerName + " not found for action bar: " + message);
        }
    }

    @Override
    public void sendTitle(String playerName, String title, String subtitle, int fadeIn, int stay, int fadeOut) {
        Optional<Player> playerOpt = server.getPlayer(playerName);
        if (playerOpt.isPresent()) {
            Player player = playerOpt.get();

            // Convert § codes back to & codes for LegacyComponentSerializer
            String convertedTitle = title.replace("§", "&");
            String convertedSubtitle = subtitle.replace("§", "&");

            Component titleComponent = LegacyComponentSerializer.legacyAmpersand().deserialize(convertedTitle);
            Component subtitleComponent = LegacyComponentSerializer.legacyAmpersand().deserialize(convertedSubtitle);

            Title titleObj = Title.title(
                    titleComponent,
                    subtitleComponent,
                    Title.Times.times(
                            Duration.ofMillis(fadeIn),
                            Duration.ofMillis(stay),
                            Duration.ofMillis(fadeOut)));

            player.showTitle(titleObj);
        } else {
            logger.accept("⚠️ Player " + playerName + " not found for title: " + title);
        }
    }

    @Override
    public boolean isPlayerOnline(String playerName) {
        return server.getPlayer(playerName).isPresent();
    }

    @Override
    public String getServerName() {
        return serverName;
    }

    /**
     * Send a message to a specific player on a specific server
     */
    public void sendMessageToPlayerOnServer(String playerName, String serverName, String message) {
        Optional<Player> playerOpt = server.getPlayer(playerName);
        if (playerOpt.isPresent()) {
            Player player = playerOpt.get();
            Optional<ServerConnection> connectionOpt = player.getCurrentServer();

            if (connectionOpt.isPresent()
                    && connectionOpt.get().getServer().getServerInfo().getName().equals(serverName)) {
                sendMessage(playerName, message);
            } else {
                // Player is not on the target server
                logger.accept("⚠️ Player " + playerName + " is not on server " + serverName);
            }
        } else {
            logger.accept("⚠️ Player " + playerName + " not found");
        }
    }

    /**
     * Send a message to all players on a specific server
     */
    public void sendMessageToAllPlayersOnServer(String serverName, String message) {
        Optional<RegisteredServer> serverOpt = server.getServer(serverName);
        if (serverOpt.isPresent()) {
            RegisteredServer targetServer = serverOpt.get();
            // Convert § codes back to & codes for LegacyComponentSerializer
            String convertedMessage = message.replace("§", "&");
            Component component = LegacyComponentSerializer.legacyAmpersand().deserialize(convertedMessage);
            targetServer.sendMessage(component);
        } else {
            logger.accept("⚠️ Server " + serverName + " not found");
        }
    }

    /**
     * Send a message to all players on a specific server with delay
     */
    public void sendMessageToAllPlayersOnServerDelayed(String serverName, String message, long delayMs) {
        scheduler.buildTask(server.getPluginManager().getPlugin("BharatSyncVelocity").orElse(null), () -> {
            sendMessageToAllPlayersOnServer(serverName, message);
        }).delay(delayMs, TimeUnit.MILLISECONDS).schedule();
    }

    /**
     * Send a message to all players on a specific server with delay between each
     * message
     */
    public void sendMessagesToAllPlayersOnServerDelayed(String serverName, List<String> messages, long delayMs) {
        for (int i = 0; i < messages.size(); i++) {
            final int index = i;
            scheduler.buildTask(server.getPluginManager().getPlugin("BharatSyncVelocity").orElse(null), () -> {
                sendMessageToAllPlayersOnServer(serverName, messages.get(index));
            }).delay(delayMs * (index + 1), TimeUnit.MILLISECONDS).schedule();
        }
    }
}
