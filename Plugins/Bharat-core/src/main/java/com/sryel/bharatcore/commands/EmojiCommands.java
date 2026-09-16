package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import java.util.ArrayList;
import java.util.List;

public class EmojiCommands {

    private final BharatCore plugin;

    public EmojiCommands(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("emojis")
    @CommandPermission("bharatcore.emojis")
    @Description("List all available emojis you can use in chat")
    public void listEmojis(Player player) {
        ConfigurationSection emojiSection = plugin.getConfig().getConfigurationSection("chat-settings.emojis");
        if (emojiSection == null) {
            CC.send(player, "<error>No emojis are currently configured.");
            return;
        }

        List<String> available = new ArrayList<>();
        List<String> locked = new ArrayList<>();

        for (String key : emojiSection.getKeys(false)) {
            String stripped = key.replaceAll("[<>:]", "").toLowerCase();
            String emojiChar = emojiSection.getString(key, key);
            
            if (player.hasPermission("bharatcore.emoji.*") || player.hasPermission("bharatcore.emoji." + stripped)) {
                available.add("<warning>" + key + " <gray>→ <white>" + emojiChar);
            } else {
                locked.add("<gray><st>" + key + " (" + emojiChar + ")</st> <error>✘");
            }
        }

        CC.send(player, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(player, "  <#7AFB00><bold>Chat Emojis</bold> <gray>(" + (available.size() + locked.size()) + ")");
        CC.send(player, "");
        
        if (available.isEmpty() && locked.isEmpty()) {
            CC.send(player, "  <gray>No emojis found.");
        } else {
            if (!available.isEmpty()) {
                CC.send(player, "  <success><bold>AVAILABLE:");
                for (String s : available) CC.send(player, "  <dark_gray>• " + s);
            }
            
            if (!locked.isEmpty()) {
                if (!available.isEmpty()) CC.send(player, "");
                CC.send(player, "  <error><bold>LOCKED <gray>(Requires rank):");
                for (String s : locked) CC.send(player, "  <dark_gray>• " + s);
            }
        }
        
        CC.send(player, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    @Command("emoji")
    @CommandPermission("bharatcore.emojis")
    @Description("Show counts of available and total emojis")
    public void showEmojiInfo(Player player) {
        ConfigurationSection emojiSection = plugin.getConfig().getConfigurationSection("chat-settings.emojis");
        if (emojiSection == null) {
            CC.send(player, "<error>No emojis are currently configured.");
            return;
        }

        int total = emojiSection.getKeys(false).size();
        int availableCount = 0;
        for (String key : emojiSection.getKeys(false)) {
            String stripped = key.replaceAll("[<>:]", "").toLowerCase();
            if (player.hasPermission("bharatcore.emoji.*") || player.hasPermission("bharatcore.emoji." + stripped)) {
                availableCount++;
            }
        }

        CC.send(player, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(player, "  <#7AFB00><bold>Emoji Status:");
        CC.send(player, "  <gray>• Your Access: <success>" + availableCount + " <gray>/ <white>" + total);
        CC.send(player, "");
        CC.send(player, "  <gray>Use <warning>/emojis <gray>to see the full list.");
        CC.send(player, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
}
