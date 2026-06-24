package net.bharatmc.store.common.status;

import java.util.List;
import java.util.Map;

/**
 * Plugin Status Model
 * Represents the status of a plugin for reporting to backend
 */
public class PluginStatus {
    
    private final String serverName;
    private final String pluginType;
    private final String status;
    private final long uptime;
    private final int playerCount;
    private final String serverInfo;
    private final long timestamp;
    private final List<Map<String, String>> onlinePlayers;
    
    public PluginStatus(String serverName, String pluginType, String status, long uptime, 
                       int playerCount, String serverInfo, long timestamp) {
        this.serverName = serverName;
        this.pluginType = pluginType;
        this.status = status;
        this.uptime = uptime;
        this.playerCount = playerCount;
        this.serverInfo = serverInfo;
        this.timestamp = timestamp;
        this.onlinePlayers = null; // Will be set separately
    }
    
    public PluginStatus(String serverName, String pluginType, String status, long uptime, 
                       int playerCount, String serverInfo, long timestamp, List<Map<String, String>> onlinePlayers) {
        this.serverName = serverName;
        this.pluginType = pluginType;
        this.status = status;
        this.uptime = uptime;
        this.playerCount = playerCount;
        this.serverInfo = serverInfo;
        this.timestamp = timestamp;
        this.onlinePlayers = onlinePlayers;
    }
    
    // Getters
    public String getServerName() {
        return serverName;
    }
    
    public String getPluginType() {
        return pluginType;
    }
    
    public String getStatus() {
        return status;
    }
    
    public long getUptime() {
        return uptime;
    }
    
    public int getPlayerCount() {
        return playerCount;
    }
    
    public String getServerInfo() {
        return serverInfo;
    }
    
    public long getTimestamp() {
        return timestamp;
    }
    
    public List<Map<String, String>> getOnlinePlayers() {
        return onlinePlayers;
    }
    
    @Override
    public String toString() {
        return "PluginStatus{" +
                "serverName='" + serverName + '\'' +
                ", pluginType='" + pluginType + '\'' +
                ", status='" + status + '\'' +
                ", uptime=" + uptime +
                ", playerCount=" + playerCount +
                ", serverInfo='" + serverInfo + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
