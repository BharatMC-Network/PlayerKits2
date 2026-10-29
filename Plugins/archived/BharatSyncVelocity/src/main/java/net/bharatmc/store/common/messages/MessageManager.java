package net.bharatmc.store.common.messages;

import java.util.*;
import java.util.function.Consumer;

/**
 * Message Manager for handling localized messages
 * Manages message keys and their translations
 */
public class MessageManager {
    
    private final Consumer<String> logger;
    private final Map<String, List<String>> messages;
    private final Object plugin;
    
    public MessageManager(Consumer<String> logger) {
        this.logger = logger;
        this.messages = new HashMap<>();
        this.plugin = null;
        initializeDefaultMessages();
    }
    
    public MessageManager(Consumer<String> logger, Object plugin) {
        this.logger = logger;
        this.messages = new HashMap<>();
        this.plugin = plugin;
        initializeDefaultMessages();
    }
    
    /**
     * Initialize default messages
     */
    private void initializeDefaultMessages() {
        // Purchase messages
        messages.put("purchase.success", Arrays.asList(
            "§a[Store] §fYour purchase has been processed successfully!",
            "§a[Store] §fThank you for your purchase!"
        ));
        
        messages.put("purchase.failed", Arrays.asList(
            "§c[Store] §fYour purchase could not be processed at this time.",
            "§c[Store] §fPlease contact support if this issue persists."
        ));
        
        // Command messages
        messages.put("command.wrong_server", Arrays.asList(
            "§e[Store] §fYou need to be on the correct server to receive your items.",
            "§e[Store] §fPlease switch to the appropriate server."
        ));
        
        messages.put("command.processing", Arrays.asList(
            "§a[Store] §fProcessing your queued commands...",
            "§a[Store] §fPlease wait a moment."
        ));
        
        // Player messages
        messages.put("player.welcome_back", Arrays.asList(
            "§a[Store] §fWelcome back! You have queued items waiting.",
            "§a[Store] §fYour items are being processed now."
        ));
        
        // Error messages
        messages.put("error.generic", Arrays.asList(
            "§c[Store] §fAn error occurred. Please try again later."
        ));
        
        messages.put("error.player_not_found", Arrays.asList(
            "§c[Store] §fPlayer not found or offline."
        ));
        
        messages.put("error.server_not_found", Arrays.asList(
            "§c[Store] §fTarget server not found."
        ));
    }
    
    /**
     * Get messages for a key with placeholders
     */
    public List<String> getMessages(String key, Map<String, String> placeholders) {
        List<String> messageList = messages.get(key);
        if (messageList == null) {
            logger.accept("⚠️ Message key not found: " + key);
            return Arrays.asList("§c[Store] §fMessage not found: " + key);
        }
        
        if (placeholders == null || placeholders.isEmpty()) {
            return new ArrayList<>(messageList);
        }
        
        // Replace placeholders
        List<String> result = new ArrayList<>();
        for (String message : messageList) {
            String processedMessage = message;
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                processedMessage = processedMessage.replace("{" + entry.getKey() + "}", entry.getValue());
            }
            result.add(processedMessage);
        }
        
        return result;
    }
    
    /**
     * Get single message for a key
     */
    public String getMessage(String key, Map<String, String> placeholders) {
        List<String> messages = getMessages(key, placeholders);
        return messages.isEmpty() ? "§c[Store] §fMessage not found: " + key : messages.get(0);
    }
    
    /**
     * Get single message for a key without placeholders
     */
    public String getMessage(String key) {
        return getMessage(key, null);
    }
    
    /**
     * Add or update a message
     */
    public void addMessage(String key, List<String> messages) {
        this.messages.put(key, new ArrayList<>(messages));
    }
    
    /**
     * Add or update a single message
     */
    public void addMessage(String key, String message) {
        this.messages.put(key, Arrays.asList(message));
    }
    
    /**
     * Check if a message key exists
     */
    public boolean hasMessage(String key) {
        return messages.containsKey(key);
    }
    
    /**
     * Get all available message keys
     */
    public Set<String> getAvailableKeys() {
        return new HashSet<>(messages.keySet());
    }
    
    /**
     * Clear all messages
     */
    public void clearMessages() {
        messages.clear();
        initializeDefaultMessages();
    }
}
