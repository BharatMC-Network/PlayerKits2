package net.bharatmc.sync.velocity.messages;

import java.util.List;

/**
 * Interface for platforms capable of sending messages
 */
public interface MessageSender {

    /**
     * Send a message to a specific player
     * 
     * @param playerName Player name
     * @param message    Message content or key
     */
    void sendMessage(String playerName, String message);

    /**
     * Send multiple messages to a specific player
     * 
     * @param playerName Player name
     * @param messages   List of messages
     */
    void sendMessages(String playerName, List<String> messages);

    /**
     * Broadcast a message to all players
     * 
     * @param message Message content
     */
    void broadcastMessage(String message);

    /**
     * Broadcast multiple messages to all players
     * 
     * @param messages List of messages
     */
    void broadcastMessages(List<String> messages);

    /**
     * Send a message to a specific server
     * 
     * @param serverName Server name
     * @param message    Message content
     */
    void sendToServer(String serverName, String message);

    /**
     * Send multiple messages to a specific server
     * 
     * @param serverName Server name
     * @param messages   List of messages
     */
    void sendToServer(String serverName, List<String> messages);

    /**
     * Send a delayed message to a player
     * 
     * @param playerName Player name
     * @param message    Message content
     * @param delayMs    Delay in milliseconds
     */
    void sendDelayedMessage(String playerName, String message, long delayMs);

    /**
     * Send multiple delayed messages to a player
     * 
     * @param playerName Player name
     * @param messages   List of messages
     * @param delayMs    Delay in milliseconds (between each message)
     */
    void sendDelayedMessages(String playerName, List<String> messages, long delayMs);

    /**
     * Send an action bar message to a player
     * 
     * @param playerName Player name
     * @param message    Message content
     */
    void sendActionBar(String playerName, String message);

    /**
     * Send a title to a player
     * 
     * @param playerName Player name
     * @param title      Title text
     * @param subtitle   Subtitle text
     * @param fadeIn     Fade in ticks
     * @param stay       Stay ticks
     * @param fadeOut    Fade out ticks
     */
    void sendTitle(String playerName, String title, String subtitle, int fadeIn, int stay, int fadeOut);

    /**
     * Check if a player is online
     * 
     * @param playerName Player name
     * @return true if online
     */
    boolean isPlayerOnline(String playerName);

    /**
     * Get the name of this server/proxy
     * 
     * @return Server name
     */
    String getServerName();
}
