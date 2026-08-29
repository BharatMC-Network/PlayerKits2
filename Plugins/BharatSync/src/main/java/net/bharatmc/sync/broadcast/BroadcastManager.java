package net.bharatmc.sync.broadcast;

import net.bharatmc.sync.BharatSync;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import com.tcoded.folialib.wrapper.task.WrappedTask;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.List;
import net.bharatmc.sync.util.MiniMessageUtil;

public class BroadcastManager {

    private final BharatSync plugin;
    private FileConfiguration config;
    private File configFile;
    
    private boolean autoBroadcastEnabled;
    private int autoBroadcastInterval;
    private List<String> autoBroadcastMessages;
    private int currentMessageIndex = 0;
    private WrappedTask broadcastTask;

    private String eventHoverText;
    private List<String> eventFormat;
    
    private final MiniMessage miniMessage = MiniMessage.miniMessage();
    public static class CachedEvent {
        public String title;
        public String description;
        public String link;
        public String status;
        public CachedEvent(String t, String d, String l, String s) { title=t; description=d; link=l; status=s; }
    }
    
    private final java.util.Map<String, CachedEvent> activeEvents = new java.util.HashMap<>();


    public void syncEvent(String title, String description, String link, String status) {
        if (title == null) return;
        String lowerStatus = status.toLowerCase();
        if (lowerStatus.contains("end") || lowerStatus.contains("stop") || lowerStatus.contains("finish")) {
            activeEvents.remove(title);
        } else {
            activeEvents.put(title, new CachedEvent(title, description, link, status));
        }
        saveEventsToFile();
    }
    
    public void clearEventCache() {
        activeEvents.clear();
        saveEventsToFile();
    }

    public java.util.Collection<CachedEvent> getActiveEvents() {
        return activeEvents.values();
    }

    private void saveEventsToFile() {
        try {
            java.io.File file = new java.io.File(plugin.getDataFolder(), "active_events.json");
            com.google.gson.JsonArray array = new com.google.gson.JsonArray();
            for (CachedEvent ev : activeEvents.values()) {
                com.google.gson.JsonObject obj = new com.google.gson.JsonObject();
                obj.addProperty("title", ev.title);
                obj.addProperty("description", ev.description);
                obj.addProperty("link", ev.link);
                obj.addProperty("status", ev.status);
                array.add(obj);
            }
            java.nio.file.Files.writeString(file.toPath(), array.toString(), java.nio.charset.StandardCharsets.UTF_8);
        } catch (Exception e) {
            plugin.getLogger().warning("Failed to save active events: " + e.getMessage());
        }
    }

    private void loadEventsFromFile() {
        try {
            java.io.File file = new java.io.File(plugin.getDataFolder(), "active_events.json");
            if (!file.exists()) return;
            String json = java.nio.file.Files.readString(file.toPath(), java.nio.charset.StandardCharsets.UTF_8);
            com.google.gson.JsonArray array = com.google.gson.JsonParser.parseString(json).getAsJsonArray();
            for (com.google.gson.JsonElement el : array) {
                com.google.gson.JsonObject obj = el.getAsJsonObject();
                String t = obj.get("title").getAsString();
                activeEvents.put(t, new CachedEvent(
                    t,
                    obj.get("description").getAsString(),
                    obj.get("link").getAsString(),
                    obj.get("status").getAsString()
                ));
            }
        } catch (Exception e) {
            plugin.getLogger().warning("Failed to load active events: " + e.getMessage());
        }
    }


    public BroadcastManager(BharatSync plugin) {
        this.plugin = plugin;
        loadConfig();
        startAutoBroadcast();
    }

    public void shutdown() {

        if (broadcastTask != null && !broadcastTask.isCancelled()) {

            broadcastTask.cancel();

            broadcastTask = null;

        }

    }

    public void loadConfig() {
        if (!plugin.getDataFolder().exists()) {
            plugin.getDataFolder().mkdir();
        }

        configFile = new File(plugin.getDataFolder(), "broadcast.yml");
        if (!configFile.exists()) {
            try (InputStream in = plugin.getResource("broadcast.yml")) {
                if (in != null) {
                    Files.copy(in, configFile.toPath());
                } else {
                    configFile.createNewFile();
                }
            } catch (IOException e) {
                plugin.getLogger().severe("Failed to create broadcast.yml!");
                e.printStackTrace();
            }
        }

        config = YamlConfiguration.loadConfiguration(configFile);

        autoBroadcastEnabled = config.getBoolean("auto-broadcast.enabled", true);
        autoBroadcastInterval = config.getInt("auto-broadcast.interval", 300);
        autoBroadcastMessages = config.getStringList("auto-broadcast.messages");

        eventHoverText = config.getString("event-broadcast.hover-text", "<gray>Click to view event details!\\n\\n<gold>{title}\\n<gray>{description}");
        eventFormat = config.getStringList("event-broadcast.format");
        
        // Setup defaults if not present
        if (eventFormat == null || eventFormat.isEmpty()) {
            eventFormat = List.of(
                "",
                "",
                "  <bold><color:#55FFFF>? {title} ?</color></bold>",
                "",
                "  <white>{description}</white>",
                "",
                "  <click:open_url:'{link}'><hover:show_text:'{hover}'><bold><color:#55FFFF>\u2193 VIEW EVENT \u2193</color></bold></hover></click>",
                "",
                ""
            );
        }
    }

    public void startAutoBroadcast() {
        if (broadcastTask != null && !broadcastTask.isCancelled()) {
            broadcastTask.cancel();
            broadcastTask = null;
        }

        if (!autoBroadcastEnabled) {
            return;
        }



        currentMessageIndex = 0;
        broadcastTask = plugin.getFoliaLib().getImpl().runTimer(() -> {
                int autoSize = autoBroadcastMessages.size();
                int eventsSize = activeEvents.size();
                int totalMessages = autoSize + eventsSize;
                
                if (totalMessages == 0) return;
                
                if (currentMessageIndex >= totalMessages) {
                    currentMessageIndex = 0;
                }
                
                if (currentMessageIndex < autoSize) {
                    String message = autoBroadcastMessages.get(currentMessageIndex);
                    net.bharatmc.sync.util.MiniMessageUtil.broadcast(message);
                } else {
                    int eventIndex = currentMessageIndex - autoSize;
                    java.util.List<CachedEvent> eventsList = new java.util.ArrayList<>(activeEvents.values());
                    if (eventIndex < eventsList.size()) {
                        CachedEvent ev = eventsList.get(eventIndex);
                        broadcastCachedEvent(ev);
                    }
                }
                
                currentMessageIndex++;
        }, autoBroadcastInterval * 20L, autoBroadcastInterval * 20L);
    }

    public void reload() {
        loadConfig();
        startAutoBroadcast();
    }

    public void broadcastEvent(String title, String description, String link, String status) {
        
        String lowerStatus = status.toLowerCase();
        if (lowerStatus.contains("end") || lowerStatus.contains("stop") || lowerStatus.contains("finish")) {
            activeEvents.remove(title);
            saveEventsToFile();
        } else {
            activeEvents.put(title, new CachedEvent(title, description, link, status));
            saveEventsToFile();
        }

        String hover = eventHoverText
            .replace("{title}", title.toUpperCase())
            .replace("{description}", description)
            .replace("{link}", link)
            .replace("{status}", status);
            
        for (String line : eventFormat) {
            String formattedLine = line
                .replace("{title}", title.toUpperCase())
                .replace("{description}", description)
                .replace("{link}", link)
                .replace("{status}", status)
                .replace("{hover}", hover);
                
            // Public broadcast -- no players needed online, goes to console too
            net.bharatmc.sync.util.MiniMessageUtil.broadcast(formattedLine);
        }
    }


    public void broadcastCachedEvent(CachedEvent event) {
        String hover = eventHoverText
            .replace("{title}", event.title.toUpperCase())
            .replace("{description}", event.description)
            .replace("{link}", event.link)
            .replace("{status}", event.status);
            
        for (String line : eventFormat) {
            String formattedLine = line
                .replace("{title}", event.title.toUpperCase())
                .replace("{description}", event.description)
                .replace("{link}", event.link)
                .replace("{status}", event.status)
                .replace("{hover}", hover);
                
            net.bharatmc.sync.util.MiniMessageUtil.broadcast(formattedLine);
        }
    }

    public void sendEventToPlayer(org.bukkit.entity.Player player, CachedEvent event) {
        String hover = eventHoverText
            .replace("{title}", event.title.toUpperCase())
            .replace("{description}", event.description)
            .replace("{link}", event.link)
            .replace("{status}", event.status);
            
        for (String line : eventFormat) {
            String formattedLine = line
                .replace("{title}", event.title.toUpperCase())
                .replace("{description}", event.description)
                .replace("{link}", event.link)
                .replace("{status}", event.status)
                .replace("{hover}", hover);
                
            net.bharatmc.sync.util.MiniMessageUtil.sendMessage(player, formattedLine);
        }
    }
}



