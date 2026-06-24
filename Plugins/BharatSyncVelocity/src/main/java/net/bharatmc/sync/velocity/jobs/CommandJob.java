package net.bharatmc.sync.velocity.jobs;

/**
 * Command Job Model for Velocity Plugin
 * Represents a command job from the backend
 */
public class CommandJob {
    
    private final String id;
    private final String minecraftUsername;
    private final String server;
    private final String command;
    private final String status;
    private String packageName;
    private final String metadata;
    private String playerUuid;
    
    public CommandJob(String id, String minecraftUsername, String server, String command, String status) {
        this.id = id;
        this.minecraftUsername = minecraftUsername;
        this.server = server;
        this.command = command;
        this.status = status;
        this.packageName = null; // Will be set from order data
        this.metadata = null;
    }
    
    public CommandJob(String id, String minecraftUsername, String server, String command, String status, String packageName) {
        this.id = id;
        this.minecraftUsername = minecraftUsername;
        this.server = server;
        this.command = command;
        this.status = status;
        this.packageName = packageName;
        this.metadata = null;
    }
    
    public CommandJob(String id, String minecraftUsername, String server, String command, String status, String packageName, String metadata) {
        this.id = id;
        this.minecraftUsername = minecraftUsername;
        this.server = server;
        this.command = command;
        this.status = status;
        this.packageName = packageName;
        this.metadata = metadata;
        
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
    }
    
    // Getters
    public String getId() {
        return id;
    }
    
    public String getMinecraftUsername() {
        return minecraftUsername;
    }

    public String getPlayer() {
        return minecraftUsername;
    }
    
    public String getServer() {
        return server;
    }

    public String getCommand() {
        return command;
    }
    
    public String getExecuteCommand() {
        return command;
    }
    
    public String getStatus() {
        return status;
    }
    
    public String getPackageName() {
        return packageName;
    }
    
    public String getMetadata() {
        return metadata;
    }
    
    public String getPlayerUuid() {
        return playerUuid;
    }
    
    public void setPlayerUuid(String playerUuid) {
        this.playerUuid = playerUuid;
    }
    
    @Override
    public String toString() {
        return "CommandJob{" +
                "id='" + id + '\'' +
                ", minecraftUsername='" + minecraftUsername + '\'' +
                ", server='" + server + '\'' +
                ", command='" + command + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
