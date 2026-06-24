package net.bharatmc.sync.messages;

import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Simple MessageManager for backend plugin
 */
public class MessageManager {
    
    private final Consumer<String> logger;
    
    public MessageManager(Consumer<String> logger) {
        this.logger = logger;
    }
    
    public MessageManager(Consumer<String> logger, Object plugin) {
        this.logger = logger;
    }
    
    public List<String> getMessages(String messageKey, Map<String, Object> placeholders) {
        // Simple implementation - return the message key as a single message
        return List.of(messageKey);
    }
    
    public String formatMessageWithPlaceholderAPI(String message, Map<String, Object> placeholders, String playerName) {
        // Simple implementation - just return the message
        return message;
    }
}
