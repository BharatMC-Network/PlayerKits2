package com.sryel.bharatcore.coinshop;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerQuitEvent;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ChatPromptManager implements Listener {

    private final BharatCore plugin;
    // Map of UUID -> ActivePrompt
    private static final Map<UUID, ActivePrompt> prompts = new ConcurrentHashMap<>();

    public ChatPromptManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    public static void startLoreEdit(Player player, String categoryId, String itemId) {
        prompts.put(player.getUniqueId(), new ActivePrompt("LORE", categoryId, itemId));
        CC.send(player, "");
        CC.send(player, "<warning><bold>✏ LORE EDITOR</bold>");
        CC.send(player, "<gray>Type in chat to add a line to the item's lore.");
        CC.send(player, "<gray>You can use MiniMessage tags (e.g., <error>, <bold>).");
        CC.send(player, "<gray>Type <error>!done<gray> to save and exit, or <error>!clear<gray> to clear all lore.");
        CC.send(player, "");
    }

    public static void startPriceEdit(Player player, String categoryId, String itemId) {
        prompts.put(player.getUniqueId(), new ActivePrompt("PRICE", categoryId, itemId));
        CC.send(player, "");
        CC.send(player, "<warning><bold>✏ PRICE EDITOR</bold>");
        CC.send(player, "<gray>Type a number in chat to set the new price for this item.");
        CC.send(player, "<gray>Type <error>!cancel<gray> to cancel.");
        CC.send(player, "");
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onChat(AsyncPlayerChatEvent event) {
        Player player = event.getPlayer();
        ActivePrompt prompt = prompts.get(player.getUniqueId());
        
        if (prompt == null) return;
        event.setCancelled(true);

        String message = event.getMessage();
        
        SchedulerUtil.runSync(() -> {
            if (message.equalsIgnoreCase("!cancel")) {
                prompts.remove(player.getUniqueId());
                CC.send(player, "<error>Editor closed.");
                return;
            }

            YamlConfiguration cfg = plugin.getConfigManager().coinShopMenuConfig;
            String path = "categories." + prompt.categoryId + ".items." + prompt.itemId;
            
            if (!cfg.contains(path)) {
                CC.send(player, "<error>Error: Item no longer exists in config.");
                prompts.remove(player.getUniqueId());
                return;
            }

            if (prompt.type.equals("LORE")) {
                if (message.equalsIgnoreCase("!done")) {
                    prompts.remove(player.getUniqueId());
                    saveConfig(cfg);
                    plugin.getConfigManager().reload();
                    CC.send(player, "<success>✔ <white>Lore saved!");
                    return;
                }
                
                List<String> lore = cfg.getStringList(path + ".lore");
                if (message.equalsIgnoreCase("!clear")) {
                    lore.clear();
                    CC.send(player, "<warning>Lore cleared. Type new lines or !done.");
                } else {
                    lore.add(message);
                    CC.send(player, "<gray>Added: <white>" + message);
                }
                cfg.set(path + ".lore", lore);
                saveConfig(cfg);

            } else if (prompt.type.equals("PRICE")) {
                try {
                    int price = Integer.parseInt(message);
                    if (price < 0) throw new NumberFormatException();
                    
                    cfg.set(path + ".price", price);
                    saveConfig(cfg);
                    plugin.getConfigManager().reload();
                    prompts.remove(player.getUniqueId());
                    CC.send(player, "<success>✔ <white>Price set to <primary>" + price + " Coins.");
                    
                    // Return to editor GUI if open
                    new CoinShopEditorItemMenu(player, prompt.categoryId, prompt.itemId).open();
                } catch (NumberFormatException e) {
                    CC.send(player, "<error>Invalid number! Please type a positive integer, or !cancel.");
                }
            }
        });
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        prompts.remove(event.getPlayer().getUniqueId());
    }

    private void saveConfig(YamlConfiguration cfg) {
        try {
            cfg.save(new File(plugin.getDataFolder(), "coinshop/coinshop.yml"));
        } catch (IOException e) {
            plugin.getLogger().severe("Failed to save coinshop.yml!");
        }
    }

    private record ActivePrompt(String type, String categoryId, String itemId) {}
}
