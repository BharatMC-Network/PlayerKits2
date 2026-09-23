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
    private volatile boolean enabled;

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

        String serverName = plugin.getConfig().getString("server-name", "survival");
        java.util.List<String> channelsToSubscribe = new java.util.ArrayList<>();
        channelsToSubscribe.add(channel);
        channelsToSubscribe.add("bharatsync:commands:" + serverName);
        // Fix: was equalsIgnoreCase which is always true — must use equals() to detect uppercase
        if (!serverName.equals(serverName.toLowerCase())) {
            channelsToSubscribe.add("bharatsync:commands:" + serverName.toLowerCase());
        }
        channelsToSubscribe.add("bharatsync:commands:global");
        channelsToSubscribe.add("bharatsync:commands:all");
        channelsToSubscribe.add("bharatsync:broadcasts");
        channelsToSubscribe.add("bharatmc:global:broadcast");
        // Personal messages from backend to specific players across servers
        channelsToSubscribe.add("bharatmc:global:personal");
        // Login events from bharatmc-login so we can notify backend to push pending rewards
        channelsToSubscribe.add("bharatsync:login:events");
        channelsToSubscribe.add("bharatmc:login:events");

        // Notify backend this server is online (asks backend to re-push any queued commands)
        publishEventSyncRequest(serverName);

        // Start async subscriber with exponential-backoff reconnection loop
        this.subscribeThread = new Thread(() -> {
            long reconnectDelay = 5_000L;
            final long maxDelay = 60_000L;
            boolean lastAttemptFailed = false;

            while (enabled && !jedisPool.isClosed()) {
                try (Jedis jedis = jedisPool.getResource()) {
                    if (lastAttemptFailed) {
                        plugin.getLogger().info("✅ [Redis] Subscriber reconnected successfully.");
                        lastAttemptFailed = false;
                        reconnectDelay = 5_000L;
                    }
                    jedis.subscribe(new JedisPubSub() {
                        @Override
                        public void onMessage(String chan, String message) {
                            if (chan.startsWith("bharatsync:commands:")) {
                                // Route VOTE_STATUS_RESPONSE before handing off to StoreCommandManager
                                try {
                                    com.google.gson.JsonObject d = com.google.gson.JsonParser.parseString(message).getAsJsonObject();
                                    if (d.has("type") && "VOTE_STATUS_RESPONSE".equalsIgnoreCase(d.get("type").getAsString())) {
                                        String pName = d.has("player") ? d.get("player").getAsString() : null;
                                        if (pName != null && plugin.getVoteModule() != null && d.has("data")) {
                                            plugin.getVoteModule().handleVoteStatusResponse(pName, d.getAsJsonObject("data"));
                                        }
                                        return;
                                    }
                                } catch (Exception ignored) {}
                                if (plugin.getStoreCommandManager() != null) {
                                    plugin.getStoreCommandManager().handleCommandPayload(chan, message);
                                }
                                return;
                            }
                            if (chan.equals("bharatsync:broadcasts") || chan.equals("bharatmc:global:broadcast")) {
                                handleGlobalBroadcastMessage(message);
                                return;
                            }
                            if (chan.equals("bharatmc:global:personal")) {
                                handlePersonalMessage(message);
                                return;
                            }
                            if (chan.equals("bharatsync:login:events") || chan.equals("bharatmc:login:events")) {
                                handleLoginEvent(message);
                                return;
                            }
                            handleMessage(message);
                        }
                    }, channelsToSubscribe.toArray(new String[0]));
                } catch (Exception e) {
                    if (!enabled || !plugin.isEnabled()) return;
                    if (!lastAttemptFailed) {
                        plugin.getLogger().warning("🔄 [Redis] Subscriber lost connection: " + e.getMessage()
                                + ". Retrying with backoff (" + (reconnectDelay / 1000) + "s, max 60s).");
                    }
                    lastAttemptFailed = true;
                    try { Thread.sleep(reconnectDelay); } catch (InterruptedException ie) { break; }
                    reconnectDelay = Math.min(reconnectDelay * 2, maxDelay);
                }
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

    public void publishRaw(String targetChannel, String payload) {
        if (!enabled || jedisPool == null) return;

        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Jedis jedis = jedisPool.getResource()) {
                jedis.publish(targetChannel, payload);
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to publish raw Redis message to " + targetChannel + ": " + e.getMessage());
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

    private void handleGlobalBroadcastMessage(String message) {
        try {
            com.google.gson.JsonObject data = com.google.gson.JsonParser.parseString(message).getAsJsonObject();
            String type = data.has("type") && !data.get("type").isJsonNull() ? data.get("type").getAsString() : "";
            
            // 1. Handle Vote Party Rewards Dispatch
            if ("VOTE_PARTY_REWARDS".equalsIgnoreCase(type)) {
                if (!plugin.isModuleEnabled("vote") || !plugin.getConfig().getBoolean("modules.vote.submodules.party", true)) {
                    return;
                }

                String currentServer = plugin.getConfig().getString("server-name", "survival");
                boolean targetMatches = true;
                if (data.has("target_servers") && !data.get("target_servers").isJsonNull()) {
                    targetMatches = false;
                    com.google.gson.JsonArray targets = data.getAsJsonArray("target_servers");
                    for (com.google.gson.JsonElement el : targets) {
                        if (currentServer.equalsIgnoreCase(el.getAsString())) {
                            targetMatches = true;
                            break;
                        }
                    }
                }

                if (targetMatches) {
                    com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                        // Broadcast milestone reached
                        if (plugin.getStoreMessageManager() != null) {
                            java.util.Map<String, String> ph = new java.util.HashMap<>();
                            String target = data.has("target") ? data.get("target").getAsString() : "50";
                            ph.put("%voteparty_target%", target);
                            plugin.getStoreMessageManager().send(org.bukkit.Bukkit.getConsoleSender(), "vote.voteparty.reached.broadcast", ph);
                            for (org.bukkit.entity.Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                                plugin.getStoreMessageManager().send(p, "vote.voteparty.reached.broadcast", ph);
                            }
                        }

                        // Execute commands
                        if (data.has("commands") && !data.get("commands").isJsonNull()) {
                            com.google.gson.JsonArray cmds = data.getAsJsonArray("commands");
                            for (com.google.gson.JsonElement cmdEl : cmds) {
                                String cmdStr = cmdEl.getAsString();
                                if (cmdStr.contains("{player}") || cmdStr.contains("%player%")) {
                                    for (org.bukkit.entity.Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                                        String pCmd = cmdStr.replace("{player}", p.getName()).replace("%player%", p.getName());
                                        org.bukkit.Bukkit.dispatchCommand(org.bukkit.Bukkit.getConsoleSender(), pCmd.startsWith("/") ? pCmd.substring(1) : pCmd);
                                    }
                                } else {
                                    org.bukkit.Bukkit.dispatchCommand(org.bukkit.Bukkit.getConsoleSender(), cmdStr.startsWith("/") ? cmdStr.substring(1) : cmdStr);
                                }
                            }
                        }
                    });
                }
                return;
            }

            // 2. Handle Donation Webhook Broadcasts
            if ("DONATION".equalsIgnoreCase(type) || data.has("packageName") || data.has("package")) {
                if (plugin.getDonationManager() != null) {
                    com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                        plugin.getDonationManager().processDonationFromJson(message);
                    });
                }
                return;
            }

            // 3. General Server-wide Text Broadcast
            if (data.has("message") && !data.get("message").isJsonNull()) {
                String chatMsg = data.get("message").getAsString();
                com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                    com.sryel.bharatcore.utils.CC.broadcast(chatMsg);
                });
            }
        } catch (Exception e) {
            plugin.getLogger().warning("Error processing global broadcast: " + e.getMessage());
        }
    }

    /**
     * Handles cross-server personal messages sent by the backend to a specific player.
     * Channel: bharatmc:global:personal
     */
    private void handlePersonalMessage(String message) {
        try {
            com.google.gson.JsonObject data = com.google.gson.JsonParser.parseString(message).getAsJsonObject();
            String chatMsg = data.has("message") && !data.get("message").isJsonNull() ? data.get("message").getAsString() : null;
            String targetName = data.has("targetPlayer") && !data.get("targetPlayer").isJsonNull() ? data.get("targetPlayer").getAsString() : null;
            if (chatMsg == null || targetName == null) return;
            final String finalMsg = chatMsg;
            final String finalTarget = targetName;
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                org.bukkit.entity.Player p = org.bukkit.Bukkit.getPlayerExact(finalTarget);
                if (p != null && p.isOnline()) {
                    com.sryel.bharatcore.utils.CC.send(p, finalMsg);
                }
            });
        } catch (Exception e) {
            plugin.getLogger().warning("[Redis] Error processing personal message: " + e.getMessage());
        }
    }

    /**
     * Handles login events from bharatmc-login. When a player joins/switches to THIS server,
     * we notify the backend so it can push any pending store commands for that player.
     * Channel: bharatsync:login:events / bharatmc:login:events
     */
    private void handleLoginEvent(String message) {
        try {
            com.google.gson.JsonObject data = com.google.gson.JsonParser.parseString(message).getAsJsonObject();
            if (!data.has("server") || !data.has("username")) return;
            String eventServer = data.get("server").getAsString();
            String currentServer = plugin.getConfig().getString("server-name", "survival");
            if (!currentServer.equalsIgnoreCase(eventServer)) return;
            String action = data.has("action") ? data.get("action").getAsString().toLowerCase() : "";
            if (action.equals("login") || action.equals("auth_join") || action.equals("server_switch") || action.equals("player_server_changed")) {
                String username = data.get("username").getAsString();
                plugin.getLogger().info("👤 [Redis Login] " + username + " joined " + currentServer + " — notifying backend to push pending rewards.");
                com.google.gson.JsonObject req = new com.google.gson.JsonObject();
                req.addProperty("type", "PLAYER_JOIN_REQUEST");
                req.addProperty("player", username);
                req.addProperty("server", currentServer);
                publishRaw("bharatmc:global:commands", req.toString());
            }
        } catch (Exception e) {
            plugin.getLogger().warning("[Redis] Error processing login event: " + e.getMessage());
        }
    }

    /**
     * Publishes an EVENT_SYNC_REQUEST to the backend on startup.
     * This tells the backend this server is online and ready to receive queued commands.
     */
    private void publishEventSyncRequest(String serverName) {
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Jedis jedis = jedisPool.getResource()) {
                com.google.gson.JsonObject obj = new com.google.gson.JsonObject();
                obj.addProperty("type", "EVENT_SYNC_REQUEST");
                obj.addProperty("server", serverName);
                jedis.publish("bharatmc:global:commands", obj.toString());
                plugin.getLogger().info("📡 [Redis] Sent EVENT_SYNC_REQUEST to backend for server '" + serverName + "'.");
            } catch (Exception e) {
                plugin.getLogger().warning("[Redis] Failed to send EVENT_SYNC_REQUEST: " + e.getMessage());
            }
        });
    }

    /**
     * Validates that an active proxy session exists for username and matches the expected UUID.
     * Fails closed if session is missing or bound to a different UUID.
     */
    public boolean validateSession(String username, java.util.UUID uuid) {
        if (!enabled || jedisPool == null || jedisPool.isClosed() || username == null || uuid == null) {
            return false;
        }
        try (Jedis jedis = jedisPool.getResource()) {
            String val = jedis.get("auth:session:" + username.toLowerCase());
            if (val == null || val.isEmpty()) return false;
            int colon = val.indexOf(':');
            if (colon != -1) {
                String sessionUuidStr = val.substring(colon + 1);
                try {
                    return uuid.equals(java.util.UUID.fromString(sessionUuidStr));
                } catch (IllegalArgumentException e) {
                    return false;
                }
            }
            return false;
        } catch (Exception e) {
            plugin.getLogger().warning("[Redis] Error checking auth session for " + username + ": " + e.getMessage());
            return false;
        }
    }

    public JedisPool getJedisPool() {
        return jedisPool;
    }

    public boolean isEnabled() {
        return enabled;
    }

    /**
     * Gets a raw value from Redis by key.
     *
     * @param key the Redis key
     * @return the value, or null if key does not exist or Redis is unavailable
     */
    public String get(String key) {
        if (!enabled || jedisPool == null || jedisPool.isClosed() || key == null) {
            return null;
        }
        try (Jedis jedis = jedisPool.getResource()) {
            return jedis.get(key);
        } catch (Throwable e) {
            return null;
        }
    }

    public void shutdown() {
        this.enabled = false; // Stop the reconnection loop
        if (jedisPool != null && !jedisPool.isClosed()) {
            jedisPool.close();
        }
    }
}
