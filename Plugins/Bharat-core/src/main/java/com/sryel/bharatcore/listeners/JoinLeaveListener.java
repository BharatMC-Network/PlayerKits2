package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerChangedWorldEvent;

import javax.imageio.ImageIO;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class JoinLeaveListener implements Listener {

    private final BharatCore plugin;

    public JoinLeaveListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @org.bukkit.event.EventHandler(priority = org.bukkit.event.EventPriority.HIGHEST)
    public void onAsyncPreLogin(org.bukkit.event.player.AsyncPlayerPreLoginEvent event) {
        // Zero-Trust Authentication check: verify that this player has a valid proxy session in Redis bound to their UUID
        if (plugin.getRedisManager() != null && plugin.getRedisManager().isEnabled()) {
            boolean authenticated = plugin.getRedisManager().validateSession(event.getName(), event.getUniqueId());
            if (!authenticated) {
                event.disallow(org.bukkit.event.player.AsyncPlayerPreLoginEvent.Result.KICK_OTHER,
                        CC.parseMixed("<error>[BharatCore]\n\n<error>Authentication session missing or invalid.\n<neutral>Please connect through the official BharatMC proxy."));
                return;
            }
        }

        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().loadProfile(event.getUniqueId(), event.getName()).join();
        if (profile != null && profile.isFailedLoad()) {
            event.disallow(org.bukkit.event.player.AsyncPlayerPreLoginEvent.Result.KICK_OTHER, CC.parseMixed("<error>[BharatCore]\n\n<error>Failed to load your player profile from the database.\n<neutral>To prevent data loss, please try reconnecting."));
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player p = event.getPlayer();

        // --- Handle Staff Vanish FIRST (must happen before join message) ---
        plugin.getStaffManager().handleJoin(p);

        // --- CACHE SKIN PROFILE ---
        plugin.getCacheManager().cacheProfile(p.getUniqueId(), p.getPlayerProfile());

        // System Join Message (Silence if vanished)
        if (plugin.getStaffManager().isVanished(p.getUniqueId()) || !plugin.isModuleEnabled("announcements")) {
            event.joinMessage(null);
        } else {
            String joinMsg = getGroupMessage(p, "join");
            if (joinMsg == null || joinMsg.isEmpty()) {
                joinMsg = plugin.getConfig().getString("announcement-settings.join-message", "");
            }
            
            if (joinMsg != null && !joinMsg.isEmpty()) {
                joinMsg = joinMsg.replace("{player_name}", p.getName()).replace("{player}", p.getName());
                if (org.bukkit.Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                    joinMsg = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(p, joinMsg);
                }
                event.joinMessage(CC.parseMixed(joinMsg));
            } else {
                event.joinMessage(null);
            }
        }

        // --- PROFILE LOADING (Cached by AsyncPlayerPreLoginEvent) ---
        boolean isFirstJoin = !p.hasPlayedBefore();
        com.sryel.bharatcore.model.PlayerProfile pProfile = plugin.getProfileManager().getProfile(p.getUniqueId());
        
        if (pProfile == null || pProfile.isFailedLoad()) {
            p.kick(CC.parseMixed("<error>[BharatCore]\n\n<error>Failed to load your player profile from the database.\n<neutral>To prevent data loss, please try reconnecting."));
            return;
        }

        if (isFirstJoin && !plugin.getStaffManager().isVanished(p.getUniqueId()) && plugin.isModuleEnabled("announcements")) {
            plugin.getDatabaseManager().getUniqueJoinCount().thenAccept(totalJoins -> {
                // Return to main thread for broadcasting
                SchedulerUtil.runSync(() -> {
                    java.util.List<String> lines = plugin.getConfig().getStringList("announcement-settings.unique-join-message");
                    for (String line : lines) {
                        line = line.replace("{player_name}", p.getName()).replace("{player}", p.getName()).replace("{joins}", String.valueOf(totalJoins));
                        if (org.bukkit.Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                            line = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(p, line);
                        }
                        org.bukkit.Bukkit.broadcast(CC.parseMixed(line));
                    }
                });
            });
        }

        // Restore Teleport History
        if (plugin.isModuleEnabled("teleportation")) {
            plugin.getTeleportManager().loadHistory(p.getUniqueId());
        }

        // Sync cosmetic restoration on the main thread after load
        if (p.isOnline() && pProfile != null) {
            // Validate ChatColor
            String chatColorId = pProfile.getEquippedChatColor();
            if (chatColorId != null && plugin.getConfigManager().chatColorMenuConfig != null) {
                org.bukkit.configuration.file.YamlConfiguration ccCfg = plugin.getConfigManager().chatColorMenuConfig;
                org.bukkit.configuration.ConfigurationSection colorNode = ccCfg.getConfigurationSection("solid-colors." + chatColorId);
                String realType = "colors";
                if (colorNode == null) {
                    colorNode = ccCfg.getConfigurationSection("gradients." + chatColorId);
                    realType = "gradients";
                }
                if (colorNode != null) {
                    boolean isFree = colorNode.getInt("price", -1) == 0;
                    boolean unlocked = pProfile.getUnlockedChatColors().contains(chatColorId);
                    boolean hasPerm = p.hasPermission("bharatcore.chatcolor." + (realType.equals("colors") ? "solid." : "gradient.") + chatColorId);
                    if (!isFree && !unlocked && !hasPerm) pProfile.setEquippedChatColor(null);
                } else {
                    pProfile.setEquippedChatColor(null);
                }
            }                        // Validate Tag
                        String tagId = pProfile.getEquippedTag();
                        if (tagId != null && plugin.getConfigManager().tagsMenuConfig != null) {
                            org.bukkit.configuration.file.YamlConfiguration tagCfg = plugin.getConfigManager().tagsMenuConfig;
                            org.bukkit.configuration.ConfigurationSection tagNode = tagCfg.getConfigurationSection("tags." + tagId);
                            if (tagNode != null) {
                                boolean isFree = tagNode.getInt("price", -1) == 0;
                                String customPerm = tagNode.getString("permission", "");
                                boolean hasPerm = (customPerm != null && !customPerm.isEmpty() && p.hasPermission(customPerm)) 
                                    || p.hasPermission("bharatcore.tag." + tagId) 
                                    || p.hasPermission("bharatcore.tag.*");
                                if (!isFree && !hasPerm) pProfile.setEquippedTag(null);
                            } else {
                                pProfile.setEquippedTag(null);
                            }
                        }

                        // Validate NameColor
                        String ncId = pProfile.getEquippedNameColor();
                        if (ncId != null && plugin.getConfigManager().nameColorMenuConfig != null) {
                            org.bukkit.configuration.file.YamlConfiguration ncCfg = plugin.getConfigManager().nameColorMenuConfig;
                            org.bukkit.configuration.ConfigurationSection ncNode = ncCfg.getConfigurationSection("name-colors." + ncId);
                            if (ncNode != null) {
                                boolean isFree = ncNode.getInt("price", -1) == 0;
                                boolean hasPerm = p.hasPermission("bharatcore.namecolor." + ncId) || p.hasPermission("bharatcore.namecolor.*");
                                if (!isFree && !hasPerm) pProfile.setEquippedNameColor(null);
                            } else {
                                pProfile.setEquippedNameColor(null);
                            }
                        }

                        // Validate Glow
                        String glowId = pProfile.getGlowColor();
                        if (glowId != null && plugin.getConfigManager().glowMenuConfig != null) {
                            org.bukkit.configuration.file.YamlConfiguration glowCfg = plugin.getConfigManager().glowMenuConfig;
                            org.bukkit.configuration.ConfigurationSection glowNode = glowCfg.getConfigurationSection("colors." + glowId);
                            if (glowNode != null) {
                                boolean isFree = glowNode.getInt("price", -1) == 0;
                                boolean hasPerm = p.hasPermission("bharatcore.glow.color." + glowId) || p.hasPermission("bharatcore.glow.color.*");
                                if (!isFree && !hasPerm) pProfile.setGlowColor(null);
                            } else {
                                pProfile.setGlowColor(null);
                            }
                        }

                    // --- RESTORE GLOW ---
                    if (plugin.isModuleEnabled("glow") && plugin.getGlowManager() != null) {
                        plugin.getGlowManager().handleJoin(p);
                    }
                    // --- RESTORE TAG & NAME COLOR ---
                    JoinLeaveListener.updateTabName(p);
                }

        // Load Social Data (Ignores & Mail Notifications)
        if (plugin.isModuleEnabled("social")) {
            plugin.getSocialManager().loadIgnores(p.getUniqueId());
            
            // Check for unread mail
            plugin.getSocialManager().getMailAsync(p.getUniqueId(), mails -> {
                if (!mails.isEmpty()) {
                    SchedulerUtil.runSync(() -> {
                        CC.send(p, "<#FFE474>You have <white>" + mails.size() + " <#FFE474>unread mail messages! Use <white>/mail read <#FFE474>to view them.");
                    });
                }
            });
        }

        // Check Daily Rewards
        if (plugin.isModuleEnabled("shards") && plugin.getDailyRewardManager() != null) {
            SchedulerUtil.runGlobalDelayed(() -> {
                if (p.isOnline() && plugin.getDailyRewardManager().canClaim(p)) {
                    CC.send(p, "\n<#7AFB00><bold>✔ DAILY REWARD</bold>");
                    CC.send(p, "<white>Your daily reward is ready to be claimed!");
                    CC.send(p, "<white>Type <#7AFB00>/dailyreward <white>to claim your Shards!\n");
                    p.playSound(p.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
                }
            }, 60L); // 3 seconds after join
        }



        // Load Home Data cache (Async) - Manager handles its own executor
        if (plugin.isModuleEnabled("homes")) {
            plugin.getHomesManager().loadPlayerHomes(p.getUniqueId());
        }

        // --- Premium Head Welcome Message (Async) ---
        if (plugin.isModuleEnabled("announcements")) {
            // Use a dedicated pool for network I/O to avoid blocking the DB executor
            java.util.concurrent.CompletableFuture.runAsync(() -> sendHeadWelcome(p));
        }

        // Welcome Title Module
        if (plugin.isModuleEnabled("announcements") && plugin.getConfig().getBoolean("announcement-settings.join-title.enabled", true)) {
            int joinDelay = plugin.getConfig().getInt("announcement-settings.join-title.join-delay", 20); // Default 1 second delay

            SchedulerUtil.runGlobalDelayed(() -> {
                if (!p.isOnline()) return;

                String titleText = plugin.getConfig().getString("announcement-settings.join-title.title", "<#7AFB00><bold>SURVIVAL");
                String subText = plugin.getConfig().getString("announcement-settings.join-title.subtitle", "<gray>Minecraft Economy Survival");

                // Replace internal placeholders
                titleText = titleText.replace("{player_name}", p.getName()).replace("{player}", p.getName());
                subText = subText.replace("{player_name}", p.getName()).replace("{player}", p.getName());

                // Support PlaceholderAPI
                if (org.bukkit.Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                    titleText = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(p, titleText);
                    subText = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(p, subText);
                }

                int fadeIn = plugin.getConfig().getInt("announcement-settings.join-title.fade-in", 10);
                int stay = plugin.getConfig().getInt("announcement-settings.join-title.stay", 70);
                int fadeOut = plugin.getConfig().getInt("announcement-settings.join-title.fade-out", 20);

                Title titleComp = Title.title(
                    CC.parseMixed(titleText),
                    CC.parseMixed(subText),
                    Title.Times.times(
                        Duration.ofMillis(fadeIn * 50L),
                        Duration.ofMillis(stay * 50L),
                        Duration.ofMillis(fadeOut * 50L)
                    )
                );
                p.showTitle(titleComp);
            }, joinDelay);
        }

        // Glow is now restored asynchronously inside the loadProfile future callback

        // --- RESET TAB LIST ---
        p.sendPlayerListHeaderAndFooter(Component.empty(), Component.empty());
        p.playerListName(null);

        // --- SAFETY: Check if spectating ---
        if (plugin.getSpectateManager().isSpectating(p.getUniqueId())) {
            SchedulerUtil.runGlobalDelayed(() -> {
                if (p.isOnline()) {
                    plugin.getSpectateManager().stopSpectating(p);
                }
            }, 1L);
        } else {
            // --- Force Survival for non-staff ---
            if (!p.hasPermission("bharatcore.gamemode.keep") && p.getGameMode() != org.bukkit.GameMode.SURVIVAL) {
                p.setGameMode(org.bukkit.GameMode.SURVIVAL);
                // CRITICAL: Clear flight state to prevent floating glitch on rejoin
                p.setFlying(false);
                p.setAllowFlight(false);
                CC.send(p, "<gray>Your gamemode was reset to <success>Survival <gray>on join.");
            } else if (!p.hasPermission("bharatcore.fly") && !p.hasPermission("bharatcore.perks.fly") && p.getAllowFlight()) {
                // Safety: player is in survival but has stale allowFlight=true from a previous session
                if (p.getGameMode() != org.bukkit.GameMode.CREATIVE && p.getGameMode() != org.bukkit.GameMode.SPECTATOR) {
                    p.setFlying(false);
                    p.setAllowFlight(false);
                }
            }
        }

        // --- SYNC DYNAMIC COMMANDS ---
        com.sryel.bharatcore.utils.SchedulerUtil.syncCommands(p);

        // --- Audit Log for OPs ---
        if (p.isOp()) {
            plugin.getAuditManager().log(p, "OP_JOIN", "Operator joined the server.");
        }
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Player p = event.getPlayer();
        BharatCore plugin = BharatCore.getInstance();
        
        if (plugin.getStaffManager().isVanished(p.getUniqueId()) || !plugin.isModuleEnabled("announcements")) {
            event.quitMessage(null);
        } else {
            String quitMsg = getGroupMessage(p, "quit");
            if (quitMsg == null || quitMsg.isEmpty()) {
                quitMsg = plugin.getConfig().getString("announcement-settings.quit-message", "");
            }

            if (quitMsg != null && !quitMsg.isEmpty()) {
                quitMsg = quitMsg.replace("{player_name}", p.getName()).replace("{player}", p.getName());
                if (org.bukkit.Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                    quitMsg = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(p, quitMsg);
                }
                event.quitMessage(CC.parseMixed(quitMsg));
            } else {
                event.quitMessage(null);
            }
        }
        
        // --- ASYNC PROFILE UNLOAD & SAVE ---
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
        if (profile != null) {
            profile.setInventoryData(com.sryel.bharatcore.utils.ItemSerializer.inventoryToBase64(p.getInventory()));
            profile.setEnderchestData(com.sryel.bharatcore.utils.ItemSerializer.inventoryToBase64(p.getEnderChest()));
        }
        plugin.getProfileManager().unloadProfile(p.getUniqueId());

        // Cleanup Memory (Critical for optimization)
        if (plugin.isModuleEnabled("tpa") && plugin.getTpaManager() != null) {
            plugin.getTpaManager().handleQuit(p.getUniqueId());
        }
        if (plugin.isModuleEnabled("social") && plugin.getSocialManager() != null) {
            plugin.getSocialManager().removePlayer(p.getUniqueId());
        }
        if (plugin.getAfkZoneManager() != null) {
            plugin.getAfkZoneManager().handleQuit(p.getUniqueId());
        }
        if (plugin.isModuleEnabled("glow") && plugin.getGlowManager() != null) {
            plugin.getGlowManager().handleQuit(p.getUniqueId());
        }
        if (plugin.isModuleEnabled("teams") && plugin.getTeamManager() != null) {
            plugin.getTeamManager().handleQuit(p.getUniqueId());
        }
        if (plugin.isModuleEnabled("chat-filters")) {
            plugin.getModerationManager().handleQuit(p.getUniqueId());
        }

        // --- STOP SPECTATING ON QUIT ---
        if (plugin.getSpectateManager().isSpectating(p.getUniqueId())) {
            plugin.getSpectateManager().stopSpectating(p);
        }

        // --- CLEAR PERK COOLDOWNS ---
        if (plugin.getPerkCooldownManager() != null) {
            plugin.getPerkCooldownManager().clearPlayer(p.getUniqueId());
        }

        // --- CLEAR PERK STATE (god mode etc.) ---
        if (plugin.isModuleEnabled("perks") && plugin.getPerkCommands() != null) {
            plugin.getPerkCommands().handleQuit(p.getUniqueId());
        }
    }

    private void sendHeadWelcome(Player player) {
        if (!plugin.getConfig().getBoolean("announcement-settings.head-welcome.enabled", true)) return;

        try {
            // 0. Check Cache First
            BufferedImage img = plugin.getCacheManager().getCachedSkinTexture(player.getName());
            
            if (img == null) {
                // 1. Fetch the player head from Minotar with timeout
                URL url = new URL("https://minotar.net/helm/" + player.getName() + "/8.png");
                URLConnection connection = url.openConnection();
                connection.setConnectTimeout(2000);
                connection.setReadTimeout(2000);
                
                img = ImageIO.read(connection.getInputStream());
                if (img != null) {
                    plugin.getCacheManager().cacheSkinTexture(player.getName(), img);
                }
            }

            if (img == null) return;

            // 2. Prepare the background lines
            String serverName = plugin.getConfig().getString("server-name", "BharatMC");
            String lineTemplate = plugin.getConfig().getString("announcement-settings.head-welcome.line", "");
            List<String> rightSideLines = plugin.getConfig().getStringList("announcement-settings.head-welcome.welcome-lines");

            // 3. Construct the head array
            List<Component> welcomeLines = new ArrayList<>();
            if (lineTemplate != null && !lineTemplate.isEmpty()) {
                welcomeLines.add(CC.parseMixed(player, lineTemplate));
            }

            for (int y = 0; y < 8; y++) {
                TextComponent.Builder rowBuilder = Component.text();
                for (int x = 0; x < 8; x++) {
                    int rgb = img.getRGB(x, y);
                    Color c = new Color(rgb, true);
                    rowBuilder.append(Component.text("█").color(TextColor.color(c.getRed(), c.getGreen(), c.getBlue())));
                }
                
                if (y < rightSideLines.size()) {
                    String lineContent = rightSideLines.get(y)
                        .replace("{player_name}", player.getName())
                        .replace("{server_name}", serverName);
                    rowBuilder.append(CC.parseMixed(player, lineContent));
                }
                welcomeLines.add(rowBuilder.build());
            }

            if (lineTemplate != null && !lineTemplate.isEmpty()) {
                welcomeLines.add(CC.parseMixed(player, lineTemplate));
            }

            // Send all lines on the main thread
            SchedulerUtil.runSync(() -> {
                if (player.isOnline()) {
                    for (Component comp : welcomeLines) {
                        player.sendMessage(comp);
                    }
                }
            });

        } catch (Exception e) {
            // Fallback
            SchedulerUtil.runSync(() -> {
                if (player.isOnline()) {
                    String serverName = plugin.getConfig().getString("server-name", "BharatMC");
                    CC.send(player, "<#fdd835><bold>WELCOME <gray>to " + serverName + "!");
                }
            });
        }
    }

    @EventHandler
    public void onWorldChange(PlayerChangedWorldEvent event) {
        Player p = event.getPlayer();
        if (plugin.isModuleEnabled("glow") && plugin.getGlowManager() != null) {
            String color = plugin.getGlowManager().getGlowColor(p.getUniqueId());
            if (color != null) {
                if (plugin.getGlowManager().isWorldEnabled(p.getWorld().getName())) {
                    plugin.getGlowManager().applyGlow(p, color);
                } else {
                    plugin.getGlowManager().stopGlow(p);
                }
            }
        }
    }

    /**
     * Refreshes a player's display name and tab list name based on currently equipped cosmetics.
     */
    public static void updateTabName(Player player) {
        BharatCore plugin = BharatCore.getInstance();
        String tagStr = "";
        if (plugin.getTagsManager() != null) {
            String tagId = plugin.getTagsManager().getEquipped(player.getUniqueId());
            if (tagId != null) {
                tagStr = plugin.getConfigManager().tagsMenuConfig.getString("tags." + tagId + ".tag-string", "");
            }
        }

        String nameColorTag = "";
        if (plugin.getNameColorManager() != null) {
            String ncId = plugin.getNameColorManager().getEquipped(player.getUniqueId());
            if (ncId != null) {
                nameColorTag = plugin.getConfigManager().nameColorMenuConfig.getString("name-colors." + ncId + ".tag-string", "");
            }
        }

        // Apply to name (Chat only)
        Component displayName = CC.parseMixed(tagStr + nameColorTag + player.getName());
        player.displayName(displayName);
        // player.playerListName(displayName); // REMOVED: keep tab list default
    }

    private String getGroupMessage(Player player, String type) {
        if (!plugin.getConfig().getBoolean("announcement-settings.group-messages.enabled", true)) {
            return null;
        }

        org.bukkit.configuration.ConfigurationSection section = plugin.getConfig().getConfigurationSection("announcement-settings.group-messages." + type);
        if (section == null) return null;

        java.util.List<String> keys = new java.util.ArrayList<>(section.getKeys(false));
        keys.sort((k1, k2) -> {
            int p1 = section.getInt(k1 + ".priority", 0);
            int p2 = section.getInt(k2 + ".priority", 0);
            return Integer.compare(p2, p1);
        });

        for (String key : keys) {
            String permission = section.getString(key + ".permission");

            if (permission != null && !permission.isEmpty() && checkPlayerPermissionOrGroup(player, key, permission)) {
                if (section.isList(key + ".message")) {
                    return String.join("\n", section.getStringList(key + ".message"));
                }
                return section.getString(key + ".message");
            }
        }
        return null;
    }

    private boolean checkPlayerPermissionOrGroup(Player player, String groupKey, String permission) {
        // 1. If LuckPerms is enabled, do a deep check of group membership and explicit permissions
        if (org.bukkit.Bukkit.getPluginManager().isPluginEnabled("LuckPerms")) {
            if (com.sryel.bharatcore.hooks.LuckPermsSecurityHook.checkGroupOrPermission(player, groupKey, permission)) {
                return true;
            }
        }

        // 2. Fallback to standard Bukkit check
        return player.hasPermission(permission);
    }
}



