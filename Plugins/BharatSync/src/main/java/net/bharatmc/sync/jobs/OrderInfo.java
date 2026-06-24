package net.bharatmc.sync.jobs;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Groups multiple commands from the same order
 */
public class OrderInfo {
    private String orderId;
    private String playerName;
    private String server;
    private List<CommandJob> commands;
    private String amount;
    
    public OrderInfo(String orderId, String playerName, String server, List<CommandJob> commands) {
        this.orderId = orderId;
        this.playerName = playerName;
        this.server = server;
        this.commands = commands;
        this.amount = null;
    }
    
    /**
     * Get display string for all items in this order
     * Example: "3x Diamond Kit, 2x Golden Sword"
     */
    public String getItemsDisplay() {
        Map<String, Integer> itemCounts = new HashMap<>();
        
        for (CommandJob cmd : commands) {
            String name = cmd.getPackageName();
            if (name == null || name.isEmpty() || "None".equals(name)) {
                name = "Item";
            }
            itemCounts.put(name, itemCounts.getOrDefault(name, 0) + 1);
        }
        
        StringBuilder display = new StringBuilder();
        boolean first = true;
        for (Map.Entry<String, Integer> entry : itemCounts.entrySet()) {
            if (!first) display.append(", ");
            if (entry.getValue() > 1) {
                display.append(entry.getValue()).append("x ");
            }
            display.append(entry.getKey());
            first = false;
        }
        
        return display.toString();
    }
    
    public String getOrderId() { return orderId; }
    public String getPlayerName() { return playerName; }
    public String getServer() { return server; }
    public List<CommandJob> getCommands() { return commands; }
    public String getAmount() { return amount; }
    public void setAmount(String amount) { this.amount = amount; }
}
