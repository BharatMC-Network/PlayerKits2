package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.JedisPubSub;

public class RedisManager {

    private final BharatCore plugin;
    private JedisPool jedisPool;
    private final String channel = "BharatCore:Network";
    private Thread subscribeThread;
    private boolean enabled;

    public RedisManager(BharatCore plugin) {
        this.plugin = plugin;
        this.enabled = plugin.getConfig().getBoolean("redis.enabled", false);
        
        if (enabled) {
            setupRedis();
        }
    }

    private void setupRedis() {
        String host = plugin.getConfig().getString("redis.host", "localhost");
        int port = plugin.getConfig().getInt("redis.port", 6379);
        String password = plugin.getConfig().getString("redis.password", "");

        JedisPoolConfig poolConfig = new JedisPoolConfig();
        poolConfig.setMaxTotal(8);
        poolConfig.setMaxIdle(8);
        poolConfig.setMinIdle(1);
        poolConfig.setTestOnBorrow(true);

        if (password != null && !password.isEmpty()) {
            this.jedisPool = new JedisPool(poolConfig, host, port, 2000, password);
        } else {
            this.jedisPool = new JedisPool(poolConfig, host, port, 2000);
        }

        plugin.getLogger().info("Redis connection pool established!");

        // Start async subscriber
        this.subscribeThread = new Thread(() -> {
            try (Jedis jedis = jedisPool.getResource()) {
                jedis.subscribe(new JedisPubSub() {
                    @Override
                    public void onMessage(String channel, String message) {
                        handleMessage(message);
                    }
                }, channel);
            } catch (Exception e) {
                if (!plugin.isEnabled()) return;
                plugin.getLogger().warning("Redis subscription error: " + e.getMessage());
            }
        }, "BharatCore-Redis-Subscriber");
        
        this.subscribeThread.setDaemon(true);
        this.subscribeThread.start();
    }

    private void handleMessage(String message) {
        // Expected format: action:data
        // For CHAT_MSG, TPA_REQ, ECO_PAY the format gets a bit more complex, we split by :
        String[] parts = message.split(":", 2);
        if (parts.length < 2) return;
        
        String action = parts[0];
        String data = parts[1];
        
        if (action.equals("TEAM_SYNC")) {
            String teamId = data;
            // TODO: Notify TeamManager to reload this team from DB
            // plugin.getTeamManager().loadTeamFromDatabase(teamId);
        }
        else if (action.equals("ECO_SYNC")) {
            String[] subParts = data.split(":", 2);
            if (subParts.length < 2) return;
            String uuidStr = subParts[0];
            double balance = Double.parseDouble(subParts[1]);
            java.util.UUID uuid = java.util.UUID.fromString(uuidStr);
            com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
            if (profile != null) {
                profile.setBalance(balance);
            }
        }
        else if (action.equals("CHAT_MSG")) {
            String[] subParts = data.split(":", 4);
            if (subParts.length < 4) return;
            String senderUuidStr = subParts[0];
            String senderName = subParts[1];
            String targetUuidStr = subParts[2];
            String msg = subParts[3];
            
            java.util.UUID targetUuid = java.util.UUID.fromString(targetUuidStr);
            java.util.UUID senderUuid = java.util.UUID.fromString(senderUuidStr);
            org.bukkit.entity.Player target = org.bukkit.Bukkit.getPlayer(targetUuid);
            
            if (target != null && target.isOnline()) {
                if (plugin.getSocialManager().isIgnored(targetUuid, senderUuid)) return;
                
                plugin.getSocialManager().setReplyTarget(targetUuid, senderUuid);
                com.sryel.bharatcore.utils.CC.send(target, "<dark_gray>[<gray>" + senderName + " <dark_gray>-> <gray>me<dark_gray>] <white>" + msg);
                target.playSound(target.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
            }
        }
        else if (action.equals("VANISH_SYNC")) {
            String[] subParts = data.split(":", 2);
            if (subParts.length < 2) return;
            java.util.UUID uuid = java.util.UUID.fromString(subParts[0]);
            boolean vanish = Boolean.parseBoolean(subParts[1]);
            plugin.getStaffManager().setVanishState(uuid, vanish);
        }
        else if (action.equals("PROFILE_UPDATE")) {
            java.util.UUID uuid = java.util.UUID.fromString(data);
            if (org.bukkit.Bukkit.getPlayer(uuid) != null) {
                // Instantly fetch latest profile data from DB since player is online here
                plugin.getProfileManager().loadProfile(uuid, org.bukkit.Bukkit.getPlayer(uuid).getName());
            }
        }
        else if (action.equals("BROADCAST")) {
            // BROADCAST:type:server_name:message
            String[] subParts = data.split(":", 3);
            if (subParts.length < 3) return;
            String type = subParts[0];
            String senderServerName = subParts[1];
            String msg = subParts[2];
            
            String localServerName = plugin.getConfig().getString("server-name", "unknown");
            if (senderServerName.equals(localServerName)) {
                // Ignore, we already broadcasted locally!
                return;
            }
            
            handleBroadcastLocally(type, msg);
        }
        else if (action.equals("ECO_PAY")) {
            // ECO_PAY:sender_name:target_uuid:amount
            String[] subParts = data.split(":", 3);
            if (subParts.length < 3) return;
            String senderName = subParts[0];
            java.util.UUID targetUuid = java.util.UUID.fromString(subParts[1]);
            double amount = Double.parseDouble(subParts[2]);

            org.bukkit.entity.Player target = org.bukkit.Bukkit.getPlayer(targetUuid);
            if (target != null && target.isOnline()) {
                com.sryel.bharatcore.utils.CC.send(target, "<success>" + senderName + " has sent you " + plugin.getEconomyManager().format(amount) + "!");
                target.playSound(target.getLocation(), org.bukkit.Sound.ENTITY_PLAYER_LEVELUP, 1f, 1f);
            }
        }
        else if (action.equals("TPA_REQ")) {
            // TPA_REQ:sender_name:sender_uuid:target_uuid:type:server_name
            String[] subParts = data.split(":", 5);
            if (subParts.length < 5) return;
            String senderName = subParts[0];
            java.util.UUID senderUuid = java.util.UUID.fromString(subParts[1]);
            java.util.UUID targetUuid = java.util.UUID.fromString(subParts[2]);
            TpaManager.Type type = TpaManager.Type.valueOf(subParts[3]);
            String serverName = subParts[4];

            org.bukkit.entity.Player target = org.bukkit.Bukkit.getPlayer(targetUuid);
            if (target != null && target.isOnline()) {
                // Ensure target doesn't have TPA toggled off or ignored the sender
                if (plugin.getTpaManager().isToggledOff(targetUuid) || plugin.getTpaManager().isIgnored(targetUuid, senderUuid)) {
                    return; // Ignore the request
                }
                
                plugin.getTpaManager().addRequest(senderUuid, target, type, serverName);
                
                if (type == TpaManager.Type.NORMAL) {
                    com.sryel.bharatcore.utils.CC.send(target, "<#ffe474>" + senderName + " <white>has requested to teleport to you.");
                } else {
                    com.sryel.bharatcore.utils.CC.send(target, "<#ffe474>" + senderName + " <white>has requested that you teleport to them.");
                }
                
                com.sryel.bharatcore.utils.CC.send(target, "<gray>Type <success>/tpaccept <gray>to accept or <error>/tpdeny <gray>to deny.");
                
                // Clickable Text
                net.kyori.adventure.text.Component accept = net.kyori.adventure.text.Component.text("[ACCEPT]")
                        .color(net.kyori.adventure.text.format.NamedTextColor.GREEN)
                        .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand("/tpaccept"))
                        .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(net.kyori.adventure.text.Component.text("Click to accept")));
                
                net.kyori.adventure.text.Component deny = net.kyori.adventure.text.Component.text("[DENY]")
                        .color(net.kyori.adventure.text.format.NamedTextColor.RED)
                        .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand("/tpdeny"))
                        .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(net.kyori.adventure.text.Component.text("Click to deny")));
                
                target.sendMessage(net.kyori.adventure.text.Component.text("").append(accept).append(net.kyori.adventure.text.Component.text("  ")).append(deny));
            }
        }
        else if (action.equals("TPA_ACCEPT")) {
            // TPA_ACCEPT:target_uuid:sender_uuid:type:target_server_name
            String[] subParts = data.split(":", 4);
            if (subParts.length < 4) return;
            java.util.UUID targetUuid = java.util.UUID.fromString(subParts[0]);
            java.util.UUID senderUuid = java.util.UUID.fromString(subParts[1]);
            TpaManager.Type type = TpaManager.Type.valueOf(subParts[2]);
            String targetServerName = subParts[3];

            // If we are the sender's server, we need to process this.
            // But if type == HERE, the TARGET is the one who moves to the sender's server.
            // The sender's server just receives the accept and waits for the target to join.
            // Wait, this is getting broadcast to ALL servers.
            
            if (type == TpaManager.Type.NORMAL) {
                // Sender goes to Target
                org.bukkit.entity.Player sender = org.bukkit.Bukkit.getPlayer(senderUuid);
                if (sender != null && sender.isOnline()) {
                    com.sryel.bharatcore.utils.CC.send(sender, "<success>Your teleport request was accepted! Teleporting to " + targetServerName + "...");
                    sender.playSound(sender.getLocation(), org.bukkit.Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
                    plugin.getBungeeChannelListener().connectOther(sender.getName(), targetServerName);
                }
                
                // If this is the Target's server, we need to prepare for the sender to join!
                org.bukkit.entity.Player target = org.bukkit.Bukkit.getPlayer(targetUuid);
                if (target != null && target.isOnline()) {
                    plugin.getBungeeChannelListener().addPendingTeleport(senderUuid, target.getLocation());
                }
            } else {
                // Target goes to Sender
                org.bukkit.entity.Player target = org.bukkit.Bukkit.getPlayer(targetUuid);
                if (target != null && target.isOnline()) {
                    // This should ideally happen right when they accept on their own server, but we do it here too just in case.
                    // Wait, if they are the target, and they accepted, their own server handled it in /tpaccept.
                }
                
                org.bukkit.entity.Player sender = org.bukkit.Bukkit.getPlayer(senderUuid);
                if (sender != null && sender.isOnline()) {
                    com.sryel.bharatcore.utils.CC.send(sender, "<success>Your TPAHere request was accepted! Waiting for player to arrive...");
                    plugin.getBungeeChannelListener().addPendingTeleport(targetUuid, sender.getLocation());
                }
            }
        }
    }

    public void publishMessage(String action, String data) {
        if (!enabled || jedisPool == null) return;
        
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Jedis jedis = jedisPool.getResource()) {
                jedis.publish(channel, action + ":" + data);
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to publish Redis message: " + e.getMessage());
            }
        });
    }

    public void handleBroadcastLocally(String type, String msg) {
        if (type.equals("TITLE")) {
            String path = "chat-settings.broadcast-settings.";
            String format = plugin.getConfig().getString(path + "title-format", "Broadcast|{message}");
            String[] parts = format.split("\\|");
            String titleStr = parts[0].replace("{message}", msg);
            String subtitleStr = (parts.length > 1) ? parts[1].replace("{message}", msg) : "";
            
            net.kyori.adventure.text.Component titleComp = com.sryel.bharatcore.utils.CC.parseMixed(titleStr);
            net.kyori.adventure.text.Component subComp = com.sryel.bharatcore.utils.CC.parseMixed(subtitleStr);
            
            int time = plugin.getConfig().getInt(path + "title-timespan", 4);
            net.kyori.adventure.title.Title title = net.kyori.adventure.title.Title.title(titleComp, subComp, 
                net.kyori.adventure.title.Title.Times.times(java.time.Duration.ofMillis(500), java.time.Duration.ofSeconds(time), java.time.Duration.ofMillis(500)));
            
            org.bukkit.Bukkit.getOnlinePlayers().forEach(p -> p.showTitle(title));
        } else if (type.equals("ACTIONBAR")) {
            String path = "chat-settings.broadcast-settings.";
            String abFormat = plugin.getConfig().getString(path + "actionbar-format", "{message}");
            net.kyori.adventure.text.Component abComp = com.sryel.bharatcore.utils.CC.parseMixed(abFormat.replace("{message}", msg));
            org.bukkit.Bukkit.getOnlinePlayers().forEach(p -> p.sendActionBar(abComp));
        } else {
            String path = "chat-settings.broadcast-settings.";
            String chatFormat = plugin.getConfig().getString(path + "chat-format", "{message}");
            boolean emptyLines = plugin.getConfig().getBoolean(path + "empty-lines-chat", true);
            net.kyori.adventure.text.Component broadcastComp = com.sryel.bharatcore.utils.CC.parseMixed(chatFormat.replace("{message}", msg));
            
            if (emptyLines) org.bukkit.Bukkit.broadcast(net.kyori.adventure.text.Component.empty());
            org.bukkit.Bukkit.broadcast(broadcastComp);
            if (emptyLines) org.bukkit.Bukkit.broadcast(net.kyori.adventure.text.Component.empty());
        }
        
        if (plugin.getConfig().getBoolean("chat-settings.broadcast-settings.enable-sounds", true)) {
            String soundStr = plugin.getConfig().getString("chat-settings.broadcast-settings.sound", "ENTITY_ENDER_DRAGON_GROWL");
            try {
                org.bukkit.Sound sound = com.sryel.bharatcore.utils.CC.getSound(soundStr, null);
                if (sound != null) {
                    org.bukkit.Bukkit.getOnlinePlayers().forEach(p -> p.playSound(p.getLocation(), sound, 1f, 1f));
                }
            } catch (Exception ignored) {}
        }
    }

    public void shutdown() {
        if (jedisPool != null && !jedisPool.isClosed()) {
            jedisPool.close();
        }
    }
}
