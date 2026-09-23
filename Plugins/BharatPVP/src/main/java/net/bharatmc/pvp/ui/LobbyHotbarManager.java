package net.bharatmc.pvp.ui;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class LobbyHotbarManager implements Listener {

    private final BharatPVP plugin;
    public LobbyHotbarManager(BharatPVP plugin) {
        this.plugin = plugin;
    }


    @EventHandler(priority = org.bukkit.event.EventPriority.HIGHEST)
    public void onLobbyJoin(PlayerJoinEvent e) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;
        
        Player player = e.getPlayer();
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String session = null;
            try {
                session = plugin.getRedisManager().syncConnection().sync().get("auth:session:" + player.getName().toLowerCase());
            } catch (Exception ignored) {}
            
            if (session != null) {
                int colonIndex = session.indexOf(':');
                if (colonIndex != -1) {
                    String boundUuid = session.substring(colonIndex + 1);
                    if (!boundUuid.equalsIgnoreCase(player.getUniqueId().toString())) {
                        return; // UUID mismatch, do not initialize hotbar
                    }
                }
                plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
                    if (player.isOnline()) {
                        handleAuthenticatedJoin(player);
                    }
                });
            }
        });
    }

    @EventHandler
    public void onPlayerAuthenticated(net.bharatmc.pvp.events.PlayerAuthenticatedEvent event) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;
        handleAuthenticatedJoin(event.getPlayer());
    }

    public void handleAuthenticatedJoin(Player player) {
        // 1. Force Disable Build Mode (RAM-only, non-persistent)
        player.removeMetadata("build_mode", plugin);
        player.removeMetadata("EDITING_KIT", plugin);
        
        // 2. Force Clear & Load Lobby Items (1-tick delay to ensure other plugins finish)
        player.getScheduler().runDelayed(plugin, task -> {
            if (player.isOnline()) {
                refreshHotbar(player);
            }
        }, null, 1L);
    }

    public void refreshHotbar(Player player) {
        if (plugin.getQueueManager() != null && plugin.getQueueManager().isQueuing(player)) {
             plugin.getLogger().info("[DEBUG] " + player.getName() + " is in queue, skipping hotbar refresh.");
             return;
        }

        player.getInventory().clear();
        
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            String playAgainData = null;
            try {
                playAgainData = plugin.getRedisManager().syncConnection().sync().get("pvp:playagain:" + player.getName());
                if (playAgainData != null) {
                    plugin.getRedisManager().syncConnection().async().del("pvp:playagain:" + player.getName());
                }
            } catch(Exception ignored) {}
            
            final String finalPlayAgainData = playAgainData;

            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement("SELECT * FROM lobby_items ORDER BY slot ASC")) {
                java.sql.ResultSet rs = ps.executeQuery();
                boolean hasCustomItems = false;
                while (rs.next()) {
                    int slot = rs.getInt("slot");
                    String matStr = rs.getString("material");
                    String name = rs.getString("name");
                    String lore = rs.getString("lore");
                    
                    Material mat = Material.valueOf(matStr);
                    if (lore == null) lore = "";
                    
                    ItemStack item = new ItemStack(mat);
                    ItemMeta meta = item.getItemMeta();
                    meta.displayName(parseColor(name));
                    if (!lore.isEmpty()) {
                        meta.lore(java.util.List.of(parseColor(lore)));
                    }
                    meta.addItemFlags(org.bukkit.inventory.ItemFlag.HIDE_ATTRIBUTES);
                    item.setItemMeta(meta);
                    
                    plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
                        if (slot == 0 && finalPlayAgainData != null) {
                            ItemStack pa = new ItemStack(Material.PAPER);
                            ItemMeta paMeta = pa.getItemMeta();
                            paMeta.displayName(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize("<green><bold>Play Again <gray>(Right-Click)").decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
                            pa.setItemMeta(paMeta);
                            player.getInventory().setItem(0, pa);
                            player.setMetadata("PLAY_AGAIN_DATA", new org.bukkit.metadata.FixedMetadataValue(plugin, finalPlayAgainData));
                        } else {
                            player.getInventory().setItem(slot, item);
                        }
                    });
                    hasCustomItems = true;
                }

                if (!hasCustomItems) {
                    // Fallback to defaults if DB is empty
                    plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> loadDefaultHotbar(player, finalPlayAgainData));
                }
            } catch (Exception e) {
                e.printStackTrace();
                plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> loadDefaultHotbar(player, finalPlayAgainData));
            }
        });
    }

    private void loadDefaultHotbar(Player player, String playAgainData) {
        // SLOT 0: Unranked or Play Again
        if (playAgainData != null) {
            ItemStack pa = new ItemStack(Material.PAPER);
            ItemMeta paMeta = pa.getItemMeta();
            paMeta.displayName(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize("<green><bold>Play Again <gray>(Right-Click)").decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
            pa.setItemMeta(paMeta);
            player.getInventory().setItem(0, pa);
            player.setMetadata("PLAY_AGAIN_DATA", new org.bukkit.metadata.FixedMetadataValue(plugin, playAgainData));
        } else {
            ItemStack unranked = new ItemStack(Material.STONE_SWORD);
            ItemMeta unrankedMeta = unranked.getItemMeta();
            unrankedMeta.displayName(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize("<green><bold>Unranked Queue").decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
            unrankedMeta.lore(java.util.List.of(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize("<gray>Right-click to play casually.").decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false)));
            unrankedMeta.addItemFlags(org.bukkit.inventory.ItemFlag.HIDE_ATTRIBUTES);
            unranked.setItemMeta(unrankedMeta);
            player.getInventory().setItem(0, unranked);
        }

        // SLOT 1: Ranked
        ItemStack ranked = new ItemStack(Material.DIAMOND_SWORD);
        ItemMeta rankedMeta = ranked.getItemMeta();
        rankedMeta.displayName(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize("<aqua><bold>Ranked Queue").decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
        rankedMeta.lore(java.util.List.of(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize("<gray>Right-click to play competitively.").decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false)));
        rankedMeta.addItemFlags(org.bukkit.inventory.ItemFlag.HIDE_ATTRIBUTES);
        ranked.setItemMeta(rankedMeta);
        player.getInventory().setItem(1, ranked);

        // SLOT 4: Cosmetics
        ItemStack cosmetics = new ItemStack(Material.EMERALD);
        ItemMeta cosMeta = cosmetics.getItemMeta();
        cosMeta.displayName(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize("<gold><bold>Cosmetics").decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
        cosmetics.setItemMeta(cosMeta);
        player.getInventory().setItem(4, cosmetics);

        // SLOT 8: Kit Editor
        ItemStack kitEditor = new ItemStack(Material.BOOK);
        ItemMeta kitMeta = kitEditor.getItemMeta();
        kitMeta.displayName(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize("<yellow><bold>Kit Editor").decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
        kitEditor.setItemMeta(kitMeta);
        player.getInventory().setItem(8, kitEditor);
    }


    private net.kyori.adventure.text.Component parseColor(String text) {
        if (text == null) return net.kyori.adventure.text.Component.empty();
        
        // 1. Handle Hex colors: &#FFFFFF -> <color:#FFFFFF>
        java.util.regex.Pattern hexPattern = java.util.regex.Pattern.compile("&#([A-Fa-f0-9]{6})");
        java.util.regex.Matcher matcher = hexPattern.matcher(text);
        StringBuilder sb = new StringBuilder();
        while (matcher.find()) {
            matcher.appendReplacement(sb, "<color:#" + matcher.group(1) + ">");
        }
        matcher.appendTail(sb);
        
        // 2. Safe mapping of standard & codes to MiniMessage tags
        String miniMessageSafe = sb.toString()
                .replace("&0", "<black>")
                .replace("&1", "<dark_blue>")
                .replace("&2", "<dark_green>")
                .replace("&3", "<dark_aqua>")
                .replace("&4", "<dark_red>")
                .replace("&5", "<dark_purple>")
                .replace("&6", "<gold>")
                .replace("&7", "<gray>")
                .replace("&8", "<dark_gray>")
                .replace("&9", "<blue>")
                .replace("&a", "<green>")
                .replace("&b", "<aqua>")
                .replace("&c", "<red>")
                .replace("&d", "<light_purple>")
                .replace("&e", "<yellow>")
                .replace("&f", "<white>")
                .replace("&l", "<bold>")
                .replace("&n", "<underlined>")
                .replace("&o", "<italic>")
                .replace("&m", "<strikethrough>")
                .replace("&r", "<reset>")
                .replace("§", "&"); // Purge any stray legacy section symbols!
                
        // 3. Deserialize safely
        try {
            return net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize(miniMessageSafe).decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false);
        } catch (Exception e) {
            plugin.getLogger().warning("[LobbyHotbar] Failed to parse color code in string: " + text);
            return net.kyori.adventure.text.Component.text(text);
        }
    }


    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;
        if (e.getPlayer().hasMetadata("EDITING_KIT")) return;
        
        if (e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK) {
            ItemStack item = e.getItem();
            if (item == null || item.getItemMeta() == null) return;

            Player player = e.getPlayer();
            
            // --- Custom Queue Leave Item ---
            if (item.getType() == Material.RED_DYE && plugin.getQueueManager().isQueuing(player)) {
                plugin.getQueueManager().removePlayerFromQueue(player);
                player.sendActionBar(net.kyori.adventure.text.Component.text("You have left the matchmaking queue.", net.kyori.adventure.text.format.NamedTextColor.RED));
                e.setCancelled(true);
                return;
            }

            int slot = player.getInventory().getHeldItemSlot();

            if (slot == 0) {
                if (player.hasMetadata("PLAY_AGAIN_DATA")) {
                    String[] parts = player.getMetadata("PLAY_AGAIN_DATA").get(0).asString().split(":");
                    if (parts.length == 2) {
                        String mode = parts[0];
                        boolean ranked = Boolean.parseBoolean(parts[1]);
                        net.bharatmc.pvp.ranking.PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
                        
                        if (ranked && profile != null) {
                            if (profile.getUnrankedMatches() < 10) {
                                int needed = 10 - profile.getUnrankedMatches();
                                player.sendMessage(net.kyori.adventure.text.Component.text("LOCKED! ", net.kyori.adventure.text.format.NamedTextColor.RED, net.kyori.adventure.text.format.TextDecoration.BOLD)
                                        .append(net.kyori.adventure.text.Component.text("You must play " + needed + " more Unranked matches before unlocking Ranked!", net.kyori.adventure.text.format.NamedTextColor.GRAY)));
                                plugin.getRankingManager().playSound(player, org.bukkit.Sound.ENTITY_VILLAGER_NO, 1.0f);
                                e.setCancelled(true);
                                return;
                            }
                            if (profile.getPlacementMatchesPlayed() == 0 && !player.hasMetadata("SEEN_RANKED_TUTORIAL")) {
                                net.bharatmc.pvp.ui.TutorialGui.open(player);
                                e.setCancelled(true);
                                return;
                            }
                        }
                        
                        int elo = profile != null ? profile.getElo() : 800;
                        int tier = profile != null ? profile.getTier() : 0;
                        plugin.getQueueManager().addPlayerToQueue(player, mode, ranked, elo, tier);
                        player.removeMetadata("PLAY_AGAIN_DATA", plugin);
                        // Instantly refresh hotbar so the paper item is removed and replaced with standard queue items
                        refreshHotbar(player);
                    }
                } else {
                    player.performCommand("unranked");
                }
                e.setCancelled(true);
            } else if (slot == 1) {
                player.performCommand("ranked");
                e.setCancelled(true);
            } else if (slot == 4) {
                player.performCommand("cosmetics");
                e.setCancelled(true);
            } else if (slot == 8) {
                player.performCommand("kiteditor");
                e.setCancelled(true);
            }
        }

    }

    // --- Lobby Protection ---

    @EventHandler
    public void onBreak(org.bukkit.event.block.BlockBreakEvent e) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;
        if (e.getPlayer().hasMetadata("build_mode")) return;
        e.setCancelled(true);
    }

    @EventHandler
    public void onPlace(org.bukkit.event.block.BlockPlaceEvent e) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;
        if (e.getPlayer().hasMetadata("build_mode")) return;
        e.setCancelled(true);
    }

    @EventHandler
    public void onDrop(org.bukkit.event.player.PlayerDropItemEvent e) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;
        if (e.getPlayer().hasMetadata("build_mode")) return;
        e.setCancelled(true);
    }

    @EventHandler
    public void onSwap(org.bukkit.event.player.PlayerSwapHandItemsEvent e) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;
        if (e.getPlayer().hasMetadata("build_mode") || e.getPlayer().hasMetadata("EDITING_KIT")) return;
        e.setCancelled(true);
    }

    @EventHandler
    public void onInventoryClick(org.bukkit.event.inventory.InventoryClickEvent e) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;
        
        Player player = (Player) e.getWhoClicked();
        if (player.hasMetadata("build_mode") || player.hasMetadata("EDITING_KIT")) return;
        
        // --- FIXED: Only cancel if clicking the bottom (player) inventory ---
        // If they are clicking a GUI (top inventory), allow it so menus work!
        if (e.getClickedInventory() == e.getView().getBottomInventory()) {
             e.setCancelled(true);
        } else if (e.getView().getTopInventory().getType() == org.bukkit.event.inventory.InventoryType.CRAFTING) {
             // In player inventory screen, block everything
             e.setCancelled(true);
        }
    }
}
