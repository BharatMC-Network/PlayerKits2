package com.bharatmc.node;

import com.google.gson.Gson;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class BharatNode extends JavaPlugin {

    private JedisPool jedisPool;
    private String serverName;
    private String serverGroup;
    private String serverIp;
    private int serverPort;
    private int serverCapacity;
    private String redisChannel = "velocity:v1:channel";
    private String nodeStatus = "OPEN";

    @Override
    public void onLoad() {
        saveDefaultConfig();
        getConfig().options().copyDefaults(true);
        saveConfig();
        autoConfigureServer();
    }

    @Override
    public void onEnable() {
        loadPluginConfig();

        Bukkit.getScheduler().runTaskTimerAsynchronously(this, this::sendHeartbeat, 0L, 200L); // Every 10 seconds
    }

    private void autoConfigureServer() {
        boolean requiresRestart = false;

        // 1. Edit server.properties
        java.io.File serverPropertiesFile = new java.io.File(getDataFolder().getParentFile().getParentFile(), "server.properties");
        if (serverPropertiesFile.exists()) {
            try {
                java.util.Properties props = new java.util.Properties();
                try (java.io.FileInputStream in = new java.io.FileInputStream(serverPropertiesFile)) {
                    props.load(in);
                }
                boolean changed = false;
                if (!"false".equals(props.getProperty("online-mode"))) {
                    props.setProperty("online-mode", "false");
                    changed = true;
                }

                if (changed) {
                    try (java.io.FileOutputStream out = new java.io.FileOutputStream(serverPropertiesFile)) {
                        props.store(out, "Modified by BharatNode");
                    }
                    getLogger().info("Updated server.properties successfully.");
                    requiresRestart = true;
                }
            } catch (Exception e) {
                getLogger().warning("Failed to edit server.properties: " + e.getMessage());
            }
        }

        // 2. Edit bukkit.yml
        java.io.File bukkitYmlFile = new java.io.File(getDataFolder().getParentFile().getParentFile(), "bukkit.yml");
        if (bukkitYmlFile.exists()) {
            org.bukkit.configuration.file.YamlConfiguration bukkitYml = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(bukkitYmlFile);
            if (bukkitYml.getInt("settings.connection-throttle") != -1) {
                bukkitYml.set("settings.connection-throttle", -1);
                try {
                    bukkitYml.save(bukkitYmlFile);
                    getLogger().info("Updated bukkit.yml: set settings.connection-throttle=-1");
                    requiresRestart = true;
                } catch (Exception e) {
                    getLogger().warning("Failed to edit bukkit.yml: " + e.getMessage());
                }
            }
        }

        // 3. Edit spigot.yml
        java.io.File spigotYmlFile = new java.io.File(getDataFolder().getParentFile().getParentFile(), "spigot.yml");
        if (spigotYmlFile.exists()) {
            org.bukkit.configuration.file.YamlConfiguration spigotYml = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(spigotYmlFile);
            if (spigotYml.getBoolean("settings.bungeecord")) {
                spigotYml.set("settings.bungeecord", false);
                try {
                    spigotYml.save(spigotYmlFile);
                    getLogger().info("Updated spigot.yml: set settings.bungeecord=false");
                    requiresRestart = true;
                } catch (Exception e) {
                    getLogger().warning("Failed to edit spigot.yml: " + e.getMessage());
                }
            }
        }

        // 4. Edit paper-global.yml
        String velocitySecret = getConfig().getString("server.velocity-secret", "");
        if (velocitySecret != null && !velocitySecret.isEmpty()) {
            java.io.File configDir = new java.io.File(getDataFolder().getParentFile().getParentFile(), "config");
            if (!configDir.exists()) configDir.mkdirs();
            java.io.File paperGlobalFile = new java.io.File(configDir, "paper-global.yml");
            if (paperGlobalFile.exists() || configDir.exists()) {
                org.bukkit.configuration.file.YamlConfiguration paperYml = org.bukkit.configuration.file.YamlConfiguration.loadConfiguration(paperGlobalFile);
                boolean paperChanged = false;
                
                if (!paperYml.getBoolean("proxies.velocity.enabled")) {
                    paperYml.set("proxies.velocity.enabled", true);
                    paperChanged = true;
                }
                if (paperYml.getBoolean("proxies.velocity.online-mode")) {
                    paperYml.set("proxies.velocity.online-mode", false);
                    paperChanged = true;
                }
                if (!velocitySecret.equals(paperYml.getString("proxies.velocity.secret"))) {
                    paperYml.set("proxies.velocity.secret", velocitySecret);
                    paperChanged = true;
                }
                
                if (paperChanged) {
                    try {
                        paperYml.save(paperGlobalFile);
                        getLogger().info("Updated paper-global.yml: configured velocity proxy settings");
                        requiresRestart = true;
                    } catch (Exception e) {
                        getLogger().warning("Failed to edit paper-global.yml: " + e.getMessage());
                    }
                }
            }
        } else {
            getLogger().warning("=========================================");
            getLogger().warning("ACTION REQUIRED: Velocity Secret Missing!");
            getLogger().warning("Please open plugins/BharatNode/config.yml, paste your");
            getLogger().warning("Velocity proxy's forwarding-secret into 'velocity-secret',");
            getLogger().warning("and RESTART the server to finalize the setup!");
            getLogger().warning("=========================================");
        }

        if (requiresRestart) {
            getLogger().warning("=========================================");
            getLogger().warning("BharatNode has applied new server settings!");
            getLogger().warning("Please RESTART the server for them to take effect.");
            getLogger().warning("=========================================");
        }
    }

    private void loadPluginConfig() {
        reloadConfig();
        FileConfiguration config = getConfig();

        String host = config.getString("redis.host", "localhost");
        int port = config.getInt("redis.port", 6379);
        String password = config.getString("redis.password", "");
        
        if (this.jedisPool != null) {
            this.jedisPool.close();
        }

        redis.clients.jedis.JedisPoolConfig poolConfig = new redis.clients.jedis.JedisPoolConfig();
        poolConfig.setTestOnBorrow(true);
        poolConfig.setTestWhileIdle(true);
        poolConfig.setMinEvictableIdleTimeMillis(60000);
        poolConfig.setTimeBetweenEvictionRunsMillis(30000);
        poolConfig.setNumTestsPerEvictionRun(3);

        if (password == null || password.isEmpty()) {
            this.jedisPool = new JedisPool(poolConfig, host, port, 2000);
        } else {
            this.jedisPool = new JedisPool(poolConfig, host, port, 2000, password);
        }

        this.serverGroup = config.getString("server.group", "lobby");
        this.serverName = config.getString("server.name", this.serverGroup + "-" + UUID.randomUUID().toString().substring(0, 4));
        
        String publishedAddress = config.getString("server.published-address", "");
        if (publishedAddress != null && !publishedAddress.isEmpty()) {
            this.serverIp = publishedAddress;
        } else {
            String publicIp = fetchPublicIp();
            if (publicIp != null) {
                this.serverIp = publicIp;
                getLogger().info("Automatically resolved Public VPS IP: " + this.serverIp);
            } else {
                this.serverIp = Bukkit.getIp().isEmpty() ? "127.0.0.1" : Bukkit.getIp();
                if (this.serverIp.equals("0.0.0.0")) {
                    try {
                        this.serverIp = java.net.InetAddress.getLocalHost().getHostAddress();
                    } catch (Exception e) {
                        this.serverIp = "127.0.0.1";
                    }
                }
                getLogger().warning("Failed to fetch Public IP. Falling back to bound IP: " + this.serverIp);
            }
        }
        this.serverPort = Bukkit.getPort();
        this.serverCapacity = Bukkit.getMaxPlayers();

        getLogger().info("=========================================");
        getLogger().info("             BharatNode Status           ");
        getLogger().info("=========================================");
        getLogger().info("Registered Group: " + this.serverGroup);
        getLogger().info("Server Name: " + this.serverName);
        getLogger().info("Public IP: " + this.serverIp + ":" + this.serverPort);
        getLogger().info("Ready for players: YES (Capacity: " + this.serverCapacity + ")");
        getLogger().info("=========================================");
    }

    private String fetchPublicIp() {
        try {
            java.net.URL url = new java.net.URL("https://checkip.amazonaws.com");
            java.io.BufferedReader in = new java.io.BufferedReader(new java.io.InputStreamReader(url.openStream()));
            String ip = in.readLine();
            in.close();
            return ip != null && !ip.isEmpty() ? ip.trim() : null;
        } catch (Exception e) {
            return null;
        }
    }

    private void sendHeartbeat() {
        try (Jedis jedis = jedisPool.getResource()) {
            Map<String, Object> hb = new HashMap<>();
            hb.put("name", serverName);
            hb.put("group", serverGroup);
            hb.put("address", serverIp);
            hb.put("port", serverPort);
            hb.put("online", Bukkit.getOnlinePlayers().size());
            hb.put("capacity", serverCapacity);
            
            String finalStatus = nodeStatus;
            if (Bukkit.hasWhitelist()) {
                finalStatus = "MAINTENANCE";
            } else if (Bukkit.getOnlinePlayers().size() >= serverCapacity) {
                finalStatus = "FULL";
            }
            hb.put("status", finalStatus);

            // We wrap it in a DataPacket format to match Velocity-CTD's Redis system
            Map<String, Object> packet = new HashMap<>();
            packet.put("packetId", UUID.randomUUID().toString());
            packet.put("payload", new Gson().toJson(hb));
            packet.put("payloadType", "com.velocitypowered.proxy.bharatmc.redis.packet.NodeHeartbeat");
            
            jedis.publish(redisChannel, new Gson().toJson(packet));
        } catch (Exception e) {
            getLogger().warning("Failed to send heartbeat to Redis: " + e.getMessage());
        }
    }

    @Override
    public void onDisable() {
        if (jedisPool != null) jedisPool.close();
    }

    @Override
    public boolean onCommand(org.bukkit.command.CommandSender sender, org.bukkit.command.Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("bharatnode")) {
            if (args.length > 0) {
                if (args[0].equalsIgnoreCase("reload")) {
                    if (!sender.hasPermission("bharatnode.admin")) {
                        sender.sendMessage(org.bukkit.ChatColor.RED + "You don't have permission to do this.");
                        return true;
                    }
                    loadPluginConfig();
                    sender.sendMessage(org.bukkit.ChatColor.GREEN + "BharatNode configuration reloaded.");
                    return true;
                } else if (args[0].equalsIgnoreCase("status") && args.length == 2) {
                    if (!sender.hasPermission("bharatnode.admin")) {
                        sender.sendMessage(org.bukkit.ChatColor.RED + "You don't have permission to do this.");
                        return true;
                    }
                    String newStatus = args[1].toUpperCase();
                    if (newStatus.equals("OPEN") || newStatus.equals("IN_GAME") || newStatus.equals("MAINTENANCE") || newStatus.equals("FULL")) {
                        this.nodeStatus = newStatus;
                        sender.sendMessage(org.bukkit.ChatColor.GREEN + "Server status set to " + newStatus);
                    } else {
                        sender.sendMessage(org.bukkit.ChatColor.RED + "Invalid status! Use: OPEN, IN_GAME, MAINTENANCE, FULL");
                    }
                    return true;
                }
            }
            sender.sendMessage(org.bukkit.ChatColor.RED + "Usage: /bharatnode <reload|status <status>>");
            return true;
        }
        return false;
    }
}
