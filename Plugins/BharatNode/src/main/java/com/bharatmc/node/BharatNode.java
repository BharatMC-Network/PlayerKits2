package com.bharatmc.node;

import com.google.gson.Gson;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerLoadEvent;
import org.bukkit.plugin.java.JavaPlugin;
import redis.clients.jedis.DefaultJedisClientConfig;
import redis.clients.jedis.HostAndPort;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class BharatNode extends JavaPlugin implements Listener {

    private JedisPool jedisPool;
    private String serverName;
    private String serverGroup;
    private String serverIp;
    private int serverPort;
    private int serverCapacity;
    private final String redisChannel = "velocity:v1:channel";
    private String nodeStatus = "OPEN";
    private volatile boolean isServerReady = false;

    /** Cached public IP — resolved once async, reused every heartbeat */
    private volatile String cachedPublicIp = null;

    /** Timestamp of last successful heartbeat */
    private final AtomicLong lastSuccessfulHeartbeat = new AtomicLong(0);

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getConfig().options().copyDefaults(true);
        saveConfig();

        loadPluginConfig();

        // Auto-configure backend files (moved from onLoad — server is fully ready here)
        autoConfigureServer();

        // Register listener for ServerLoadEvent
        getServer().getPluginManager().registerEvents(this, this);

        // Heartbeat every 10 seconds (200 ticks)
        Bukkit.getScheduler().runTaskTimerAsynchronously(this, this::sendHeartbeat, 0L, 200L);

        // Update capacity every 60s in case it changes
        Bukkit.getScheduler().runTaskTimerAsynchronously(this, () -> {
            this.serverCapacity = Bukkit.getMaxPlayers();
        }, 1200L, 1200L);
    }

    private void autoConfigureServer() {
        boolean requiresRestart = false;

        // 1. Edit server.properties (ensure online-mode=false and enforce-secure-profile=false)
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
                // Mandatory for modern Velocity hybrid online/offline & Paper 1.20.5+
                if (!"false".equals(props.getProperty("enforce-secure-profile"))) {
                    props.setProperty("enforce-secure-profile", "false");
                    changed = true;
                }
                if (changed) {
                    try (java.io.FileOutputStream out = new java.io.FileOutputStream(serverPropertiesFile)) {
                        props.store(out, "Modified by BharatNode");
                    }
                    getLogger().info("Updated server.properties successfully (online-mode=false, enforce-secure-profile=false).");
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
        // If not in config, attempt to retrieve from Redis
        if ((velocitySecret == null || velocitySecret.isEmpty()) && jedisPool != null && !jedisPool.isClosed()) {
            try (Jedis jedis = jedisPool.getResource()) {
                String redisSecret = jedis.get("velocity:forwarding_secret");
                if (redisSecret != null && !redisSecret.isEmpty()) {
                    velocitySecret = redisSecret.trim();
                    getConfig().set("server.velocity-secret", velocitySecret);
                    saveConfig();
                    getLogger().info("Automatically retrieved Velocity Forwarding Secret from Redis.");
                }
            } catch (Exception ignored) {}
        }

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

        if (this.jedisPool != null && !this.jedisPool.isClosed()) {
            this.jedisPool.close();
        }

        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setTestOnBorrow(true);
        poolConfig.setTestWhileIdle(true);
        poolConfig.setMinEvictableIdleTimeMillis(60000);
        poolConfig.setTimeBetweenEvictionRunsMillis(30000);
        poolConfig.setNumTestsPerEvictionRun(3);
        poolConfig.setMaxTotal(8);
        poolConfig.setMaxIdle(4);

        // connection timeout=3s, socket read/write timeout=5s — prevents Read timed out
        int connTimeout = 3000;
        int soTimeout = 5000;

        DefaultJedisClientConfig.Builder clientConfigBuilder = DefaultJedisClientConfig.builder()
                .connectionTimeoutMillis(connTimeout)
                .socketTimeoutMillis(soTimeout);
        if (password != null && !password.isEmpty()) {
            clientConfigBuilder.password(password);
        }

        this.jedisPool = new JedisPool(poolConfig,
                new HostAndPort(host, port),
                clientConfigBuilder.build());

        this.serverGroup = config.getString("server.group", "lobby");
        this.serverName = config.getString("server.name", this.serverGroup + "-" + UUID.randomUUID().toString().substring(0, 4));

        String publishedAddress = config.getString("server.published-address", "");
        if (publishedAddress != null && !publishedAddress.isEmpty()) {
            this.serverIp = publishedAddress;
            this.cachedPublicIp = publishedAddress;
        } else if (this.cachedPublicIp != null) {
            // Reuse cached IP on reload
            this.serverIp = this.cachedPublicIp;
        } else {
            // Fetch async so we don't block main thread
            this.serverIp = "0.0.0.0"; // placeholder until async resolves
            Bukkit.getScheduler().runTaskAsynchronously(this, () -> {
                String publicIp = fetchPublicIp();
                if (publicIp != null) {
                    this.cachedPublicIp = publicIp;
                    this.serverIp = publicIp;
                    getLogger().info("Automatically resolved Public VPS IP: " + this.serverIp);
                } else {
                    String bound = Bukkit.getIp().isEmpty() ? "127.0.0.1" : Bukkit.getIp();
                    if (bound.equals("0.0.0.0")) {
                        try { bound = java.net.InetAddress.getLocalHost().getHostAddress(); }
                        catch (Exception e) { bound = "127.0.0.1"; }
                    }
                    this.serverIp = bound;
                    getLogger().warning("Failed to fetch Public IP. Falling back to: " + this.serverIp);
                }
            });
        }

        this.serverPort = Bukkit.getPort();
        this.serverCapacity = Bukkit.getMaxPlayers();

        getLogger().info("=========================================");
        getLogger().info("             BharatNode Status           ");
        getLogger().info("=========================================");
        getLogger().info("Registered Group: " + this.serverGroup);
        getLogger().info("Server Name: " + this.serverName);
        getLogger().info("Port: " + this.serverPort);
        getLogger().info("Ready for players: YES (Capacity: " + this.serverCapacity + ")");
        getLogger().info("=========================================");
    }

    private String fetchPublicIp() {
        try {
            java.net.URL url = new java.net.URL("https://checkip.amazonaws.com");
            java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);
            java.io.BufferedReader in = new java.io.BufferedReader(new java.io.InputStreamReader(conn.getInputStream()));
            String ip = in.readLine();
            in.close();
            return ip != null && !ip.isEmpty() ? ip.trim() : null;
        } catch (Exception e) {
            return null;
        }
    }

    @EventHandler
    public void onServerLoad(ServerLoadEvent event) {
        getLogger().info("[BharatNode] Server fully loaded. Now accepting proxy connections.");
        isServerReady = true;
        // Send initial heartbeat immediately instead of waiting for the next tick
        Bukkit.getScheduler().runTaskAsynchronously(this, this::sendHeartbeat);
    }

    private void sendHeartbeat() {
        sendHeartbeatWithStatus(nodeStatus);
    }

    private void sendHeartbeatWithStatus(String status) {
        if (jedisPool == null || jedisPool.isClosed()) {
            return;
        }

        if (!isServerReady && !status.equals("OFFLINE")) {
            return;
        }

        try (Jedis jedis = jedisPool.getResource()) {
            Map<String, Object> hb = new HashMap<>();
            hb.put("name", serverName);
            hb.put("group", serverGroup);
            hb.put("address", serverIp);
            hb.put("port", serverPort);
            hb.put("online", Bukkit.getOnlinePlayers().size());
            hb.put("capacity", serverCapacity);

            String finalStatus = status;
            if (!status.equals("OFFLINE")) {
                if (Bukkit.hasWhitelist()) {
                    finalStatus = "MAINTENANCE";
                } else if (Bukkit.getOnlinePlayers().size() >= serverCapacity) {
                    finalStatus = "FULL";
                }
            }
            hb.put("status", finalStatus);

            Map<String, Object> packet = new HashMap<>();
            packet.put("packetId", UUID.randomUUID().toString());
            packet.put("payload", new Gson().toJson(hb));
            packet.put("payloadType", "com.velocitypowered.proxy.bharatmc.redis.packet.NodeHeartbeat");

            jedis.publish(redisChannel, new Gson().toJson(packet));
            lastSuccessfulHeartbeat.set(System.currentTimeMillis());
        } catch (Exception e) {
            getLogger().warning("Failed to send heartbeat to Redis: " + e.getMessage());
        }
    }

    @Override
    public void onDisable() {
        // ✅ Critical fix: send OFFLINE signal so Velocity removes us immediately
        // instead of waiting 45s for the stale timeout
        try {
            if (jedisPool != null && !jedisPool.isClosed()) {
                sendHeartbeatWithStatus("OFFLINE");
                getLogger().info("[BharatNode] Sent OFFLINE heartbeat to Velocity.");
            }
        } catch (Exception e) {
            getLogger().warning("[BharatNode] Failed to send OFFLINE heartbeat: " + e.getMessage());
        } finally {
            if (jedisPool != null && !jedisPool.isClosed()) {
                jedisPool.close();
            }
        }
    }

    @Override
    public boolean onCommand(org.bukkit.command.CommandSender sender, org.bukkit.command.Command command, String label, String[] args) {
        if (!command.getName().equalsIgnoreCase("bharatnode")) return false;

        if (args.length == 0) {
            sender.sendMessage(org.bukkit.ChatColor.RED + "Usage: /bharatnode <reload|status <status>|info>");
            return true;
        }

        if (!sender.hasPermission("bharatnode.admin")) {
            sender.sendMessage(org.bukkit.ChatColor.RED + "You don't have permission to do this.");
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "reload" -> {
                loadPluginConfig();
                sender.sendMessage(org.bukkit.ChatColor.GREEN + "BharatNode configuration reloaded.");
            }
            case "status" -> {
                if (args.length < 2) {
                    sender.sendMessage(org.bukkit.ChatColor.RED + "Usage: /bharatnode status <OPEN|IN_GAME|MAINTENANCE|FULL>");
                    return true;
                }
                String newStatus = args[1].toUpperCase();
                if (newStatus.equals("OPEN") || newStatus.equals("IN_GAME") || newStatus.equals("MAINTENANCE") || newStatus.equals("FULL")) {
                    this.nodeStatus = newStatus;
                    sender.sendMessage(org.bukkit.ChatColor.GREEN + "Server status set to " + newStatus);
                    // ✅ Immediately send heartbeat so Velocity knows right away
                    Bukkit.getScheduler().runTaskAsynchronously(this, this::sendHeartbeat);
                } else {
                    sender.sendMessage(org.bukkit.ChatColor.RED + "Invalid status! Use: OPEN, IN_GAME, MAINTENANCE, FULL");
                }
            }
            case "info" -> {
                long lastHb = lastSuccessfulHeartbeat.get();
                String lastHbStr = lastHb == 0 ? "Never" : ((System.currentTimeMillis() - lastHb) / 1000) + "s ago";
                boolean redisOk = jedisPool != null && !jedisPool.isClosed();
                sender.sendMessage(org.bukkit.ChatColor.GOLD + "=== BharatNode Info ===");
                sender.sendMessage(org.bukkit.ChatColor.YELLOW + "Name: " + org.bukkit.ChatColor.WHITE + serverName);
                sender.sendMessage(org.bukkit.ChatColor.YELLOW + "Group: " + org.bukkit.ChatColor.WHITE + serverGroup);
                sender.sendMessage(org.bukkit.ChatColor.YELLOW + "Address: " + org.bukkit.ChatColor.WHITE + serverIp + ":" + serverPort);
                sender.sendMessage(org.bukkit.ChatColor.YELLOW + "Status: " + org.bukkit.ChatColor.WHITE + nodeStatus);
                sender.sendMessage(org.bukkit.ChatColor.YELLOW + "Players: " + org.bukkit.ChatColor.WHITE + Bukkit.getOnlinePlayers().size() + "/" + serverCapacity);
                sender.sendMessage(org.bukkit.ChatColor.YELLOW + "Redis: " + (redisOk ? org.bukkit.ChatColor.GREEN + "Connected" : org.bukkit.ChatColor.RED + "DISCONNECTED"));
                sender.sendMessage(org.bukkit.ChatColor.YELLOW + "Last Heartbeat: " + org.bukkit.ChatColor.WHITE + lastHbStr);
            }
            default -> sender.sendMessage(org.bukkit.ChatColor.RED + "Usage: /bharatnode <reload|status <status>|info>");
        }
        return true;
    }
}
