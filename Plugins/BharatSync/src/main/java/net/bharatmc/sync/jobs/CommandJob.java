package net.bharatmc.sync.jobs;

import com.google.gson.JsonObject;
import com.google.gson.JsonElement;

/**
 * Simple CommandJob for backend plugin
 */
public class CommandJob {
    private String id;
    private String minecraftUsername;
    private String server;
    private String command;
    private String status;
    private String packageName;
    private String metadata;
    private String orderId; // Track which order this command belongs to
    private String source; // Source of the command (e.g., "vote", "store", etc.)
    private boolean forceExecute; // Bypasses all checks (offline, wrong server, etc.)
    
    public CommandJob(JsonObject jobJson) {
        this.id = (!jobJson.has("id") || jobJson.get("id").isJsonNull()) ? null : jobJson.get("id").getAsString();
        this.server = (!jobJson.has("server") || jobJson.get("server").isJsonNull()) ? null : jobJson.get("server").getAsString();
        this.status = (!jobJson.has("status") || jobJson.get("status").isJsonNull()) ? null : jobJson.get("status").getAsString();
        
        if (jobJson.has("minecraft_username") && !jobJson.get("minecraft_username").isJsonNull()) {
            this.minecraftUsername = jobJson.get("minecraft_username").getAsString();
        } else if (jobJson.has("player") && !jobJson.get("player").isJsonNull()) {
            this.minecraftUsername = jobJson.get("player").getAsString();
        } else if (jobJson.has("playerName") && !jobJson.get("playerName").isJsonNull()) {
            this.minecraftUsername = jobJson.get("playerName").getAsString();
        }

        if (jobJson.has("execute_command") && !jobJson.get("execute_command").isJsonNull()) {
            this.command = jobJson.get("execute_command").getAsString();
        } else if (jobJson.has("command") && !jobJson.get("command").isJsonNull()) {
            this.command = jobJson.get("command").getAsString();
        }

        this.source = (!jobJson.has("source") || jobJson.get("source").isJsonNull()) ? null : jobJson.get("source").getAsString();

        if (jobJson.has("metadata") && !jobJson.get("metadata").isJsonNull()) {
            com.google.gson.JsonElement metaEl = jobJson.get("metadata");
            if (metaEl.isJsonPrimitive()) {
                try { this.metadata = metaEl.getAsString(); } catch (Exception ignored) { this.metadata = metaEl.toString(); }
            } else {
                this.metadata = metaEl.toString();
            }
        }
        
        if (jobJson.has("package_name") && !jobJson.get("package_name").isJsonNull()) {
            this.packageName = jobJson.get("package_name").getAsString();
        } else if (jobJson.has("packageName") && !jobJson.get("packageName").isJsonNull()) {
            this.packageName = jobJson.get("packageName").getAsString();
        }
        
        // Fallback to extracting from metadata JSON if present
        if (this.packageName == null && this.metadata != null && this.metadata.trim().startsWith("{")) {
            try {
                com.google.gson.JsonObject metaObj = new com.google.gson.JsonParser().parse(this.metadata).getAsJsonObject();
                if (metaObj.has("packageName") && !metaObj.get("packageName").isJsonNull()) {
                    this.packageName = metaObj.get("packageName").getAsString();
                } else if (metaObj.has("package_name") && !metaObj.get("package_name").isJsonNull()) {
                    this.packageName = metaObj.get("package_name").getAsString();
                }
            } catch (Exception ignored) {}
        }

        
        String amount = null;
        if (jobJson.has("amount") && !jobJson.get("amount").isJsonNull()) {
            if (jobJson.get("amount").isJsonPrimitive()) {
                amount = jobJson.get("amount").getAsString();
            } else if (jobJson.get("amount").isJsonObject() && jobJson.get("amount").getAsJsonObject().has("value")) {
                amount = jobJson.get("amount").getAsJsonObject().get("value").getAsString();
            }
        }
        if (this.metadata == null && amount != null) {
            this.metadata = "amount:" + amount;
        }
        
        if (jobJson.has("order_id") && !jobJson.get("order_id").isJsonNull()) {
            this.orderId = jobJson.get("order_id").getAsString();
        }
        
        if (jobJson.has("force_execute") && !jobJson.get("force_execute").isJsonNull()) {
            this.forceExecute = jobJson.get("force_execute").getAsBoolean();
        } else {
            this.forceExecute = false;
        }
    }
    
    public CommandJob(String id, String minecraftUsername, String server, String command, String status) {
        this.id = id;
        this.minecraftUsername = minecraftUsername;
        this.server = server;
        this.command = command;
        this.status = status;
        this.packageName = null; // Will be set from order data
        this.metadata = null;
        this.orderId = null;
        this.forceExecute = false;
    }
    
    public CommandJob(String id, String minecraftUsername, String server, String command, String status, String packageName) {
        this.id = id;
        this.minecraftUsername = minecraftUsername;
        this.server = server;
        this.command = command;
        this.status = status;
        this.packageName = packageName;
        this.metadata = null;
        this.orderId = null;
        this.forceExecute = false;
    }
    
    public CommandJob(String id, String minecraftUsername, String server, String command, String status, String packageName, String metadata) {
        this.id = id;
        this.minecraftUsername = minecraftUsername;
        this.server = server;
        this.command = command;
        this.status = status;
        this.packageName = packageName;
        this.metadata = metadata;
        this.orderId = null;
        this.forceExecute = false;
    }
    
    public CommandJob(String id, String minecraftUsername, String server, String command, String status, String packageName, String metadata, String orderId) {
        this.id = id;
        this.minecraftUsername = minecraftUsername;
        this.server = server;
        this.command = command;
        this.status = status;
        this.packageName = packageName;
        this.metadata = metadata;
        this.orderId = orderId;
        this.forceExecute = false;
    }
    
    // Getters
    public String getId() { return id; }
    public String getMinecraftUsername() { return minecraftUsername; }
    public String getPlayer() { return minecraftUsername; }
    public String getServer() { return server; }
    public String getCommand() { return command; }
    public String getExecuteCommand() { return command; }
    public String getStatus() { return status; }
    public String getPackageName() { return packageName; }
    public String getMetadata() { return metadata; }
    public String getOrderId() { return orderId; }
    public String getSource() { return source; }
    public boolean isForceExecute() { return forceExecute; }
    
    // Setters
    public void setPackageName(String packageName) { this.packageName = packageName; }
    public void setMetadata(String metadata) { this.metadata = metadata; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public void setSource(String source) { this.source = source; }
}
