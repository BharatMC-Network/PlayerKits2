package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextReplacementConfig;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;

import java.time.Duration;
import java.util.regex.Pattern;

public class ChatListener implements Listener {

    private final BharatCore plugin;
    private final java.util.Map<java.util.UUID, Long> lastChatTimes = new java.util.concurrent.ConcurrentHashMap<>();

    public ChatListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onAsyncChat(AsyncChatEvent event) {
        Player sender = event.getPlayer();
        
        // --- Chat Lock Check ---
        if (plugin.isChatLocked() && !sender.hasPermission("bharatcore.chat.bypass")) {
            event.setCancelled(true);
            CC.send(sender, "<error>The chat is currently locked by a staff member.");
            return;
        }

        org.bukkit.configuration.file.FileConfiguration config = plugin.getConfig();

        // --- Chat Delay Check ---
        if (config.getBoolean("chat-settings.delay.enabled", true) && !sender.hasPermission("bharatcore.chat.bypassdelay")) {
            long delayMillis = config.getLong("chat-settings.delay.seconds", 3) * 1000L;
            long lastChat = lastChatTimes.getOrDefault(sender.getUniqueId(), 0L);
            long now = System.currentTimeMillis();
            
            if (now - lastChat < delayMillis) {
                long timeLeft = (delayMillis - (now - lastChat)) / 1000L;
                if (timeLeft < 1) timeLeft = 1;
                
                String delayMsg = config.getString("chat-settings.delay.message", "<error>Please wait {time}s before typing again.")
                                        .replace("{time}", String.valueOf(timeLeft));
                CC.send(sender, delayMsg);
                event.setCancelled(true);
                return;
            }
            lastChatTimes.put(sender.getUniqueId(), now);
        }

        String rawMessage = PlainTextComponentSerializer.plainText().serialize(event.message());

        // --- Respect Public Chat Visibility ---
        event.viewers().removeIf(audience -> {
            if (audience instanceof Player viewer) {
                PlayerProfile profile = plugin.getProfileManager().getProfile(viewer.getUniqueId());
                return profile != null && !profile.isPublicChatVisible();
            }
            return false;
        });

        // --- Team Chat Toggle Support ---
        PlayerProfile senderProfile = plugin.getProfileManager().getProfile(sender.getUniqueId());
        if (senderProfile != null && senderProfile.isTeamChatEnabled()) {
            com.sryel.bharatcore.model.Team team = plugin.getTeamManager().getTeam(sender.getUniqueId());
            if (team != null) {
                event.setCancelled(true);
                team.broadcast("<#7AFB00>[Team Chat] <white>" + sender.getName() + ": <gray>" + rawMessage);
                return;
            } else {
                senderProfile.setTeamChatEnabled(false);
                CC.send(sender, "<error>You are no longer in a team. Team chat disabled.");
            }
        }

        // --- Force ChatColor Menu: Strip manual colors and tags FIRST ---
        rawMessage = net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().escapeTags(rawMessage);
        rawMessage = rawMessage.replaceAll("(?i)&[0-9a-fk-or]", "");
        rawMessage = rawMessage.replaceAll("(?i)&#[0-9a-f]{6}", "");

        // --- Emojis (Process AFTER escaping so they can use their own tags) ---
        rawMessage = applyEmojisToString(rawMessage, sender, config);

        // --- Chat Moderation (Caps, Swears, etc.) ---
        if (config.getBoolean("modules.chat-filters", true)) {
            String filteredMsg = plugin.getModerationManager().handleCaps(sender, rawMessage);
            if (filteredMsg == null) {
                event.setCancelled(true);
                return;
            }
            rawMessage = filteredMsg;

            filteredMsg = plugin.getModerationManager().handleFlood(sender, rawMessage);
            if (filteredMsg == null) {
                event.setCancelled(true);
                return;
            }
            rawMessage = filteredMsg;

            if (!plugin.getModerationManager().handleSpam(sender, rawMessage)) {
                event.setCancelled(true);
                return;
            }

            filteredMsg = plugin.getModerationManager().handleSwear(sender, rawMessage);
            if (filteredMsg == null) {
                event.setCancelled(true);
                return;
            }
            rawMessage = filteredMsg;

            filteredMsg = plugin.getModerationManager().handleAds(sender, rawMessage);
            if (filteredMsg == null) {
                event.setCancelled(true);
                return;
            }
            rawMessage = filteredMsg;
        }

        // --- Mentions Module ---
        boolean mentionsModuleEnabled = config.getBoolean("modules.mentions", true);
        Component finalMessageComp;

        if (mentionsModuleEnabled) {
            finalMessageComp = applyMentions(sender, rawMessage, config);
        } else {
            finalMessageComp = CC.parseMixed(getChatColor(sender) + rawMessage);
        }

        // --- Item Linking ---
        finalMessageComp = applyItemLink(sender, finalMessageComp, rawMessage);

        // --- Chat Formatting ---
        if (!config.getBoolean("modules.chat-format", true)) {
            event.message(finalMessageComp);
            return;
        }

        final Component processedMessage = finalMessageComp;
        String formatTemplate = config.getString("chat-settings.format",
                "%luckperms_prefix%{player_name} %bharatcore_equipped_tag% <neutral>&l➠ <reset>{message}");

        boolean isNicked = plugin.getNickManager().isNicked(sender.getUniqueId());
        String displayName = isNicked ? plugin.getNickManager().getNick(sender.getUniqueId()) : sender.getName();

        // 1. Resolve source-specific placeholders ONCE before the renderer
        String sourceResolvedTemplate = formatTemplate;
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            sourceResolvedTemplate = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(sender,
                    sourceResolvedTemplate);
        }

        if (isNicked) {
            sourceResolvedTemplate = sourceResolvedTemplate.replace("%luckperms_prefix%", "")
                    .replace("%vault_prefix%", "")
                    .replace("%bharatcore_equipped_tag%", "")
                    .replace("%bc_equipped_tag%", "");
        }

        // 2. Pre-resolve Hover Text (since it uses source placeholders)
        Component hoverComp = null;
        ConfigurationSection interactive = config.getConfigurationSection("chat-settings.interactive-player-name");
        if (interactive != null && interactive.getBoolean("enabled", true)) {
            java.util.List<String> hoverLines = interactive.getStringList("hover-text");
            if (!hoverLines.isEmpty()) {
                String hoverJoined = String.join("\n", hoverLines).replace("{player_name}", displayName);
                if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI") && !isNicked) {
                    hoverJoined = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(sender, hoverJoined);
                } else if (isNicked) {
                    hoverJoined = "<#7AFB00><bold>" + displayName + "</bold>\n<gray>A mysterious traveler...";
                }
                hoverComp = CC.parseMixed(hoverJoined);
            }
        }

        final String finalTemplate = sourceResolvedTemplate;
        final Component finalHover = hoverComp;
        final String finalClickCmd = interactive != null
                ? interactive.getString("click-command", "/msg {player_name} ").replace("{player_name}", displayName)
                : null;
        final String finalClickAction = interactive != null ? interactive.getString("click-action", "SUGGEST_COMMAND")
                : null;
        // Capture sender identity for per-viewer rendering inside the lambda
        final String senderRealName = sender.getName();
        final java.util.UUID senderUuid = sender.getUniqueId();

        event.renderer((source, sourceDisplayName, sourceMessage, viewer) -> {
            // 3. Name Color & Interactive Features
            String nameColorTag = "";
            if (!isNicked && plugin.getNameColorManager() != null) {
                String ncId = plugin.getNameColorManager().getEquipped(source.getUniqueId());
                if (ncId != null) {
                    nameColorTag = plugin.getConfigManager().nameColorMenuConfig
                            .getString("name-colors." + ncId + ".tag-string", "");
                }
            }

            // --- Staff-aware name component ---
            // Staff viewers see: Shadow (RealName)  — with hover details & /whois click
            // Normal viewers see: Shadow             — no identity leak
            Component nameComp;
            boolean viewerIsStaff = (viewer instanceof Player viewerPlayer)
                    && (viewerPlayer.hasPermission("bharatcore.staff")
                        || viewerPlayer.hasPermission("bharatcore.admin")
                        || viewerPlayer.hasPermission("bharatcore.staff.whois"));

            if (isNicked && viewerIsStaff) {
                // Build  Shadow <dark_gray>(<white>RealName<dark_gray>)
                Component staffNameComp = CC.parseMixed(
                        "<gray>" + displayName
                        + " <dark_gray>(<white>" + senderRealName + "<dark_gray>)");
                // Staff hover: real name, UUID, rank hint, click suggestion
                Component staffHover = CC.parseMixed(
                        "<gray>Real account: <white>" + senderRealName
                        + "\n<gray>UUID: <white>" + senderUuid
                        + "\n<gray>Nickname: <white>" + displayName
                        + "\n\n<yellow>Click to suggest /whois");
                nameComp = staffNameComp
                        .hoverEvent(net.kyori.adventure.text.event.HoverEvent.showText(staffHover))
                        .clickEvent(net.kyori.adventure.text.event.ClickEvent.suggestCommand("/whois " + senderRealName));
            } else {
                nameComp = nameColorTag.isEmpty()
                        ? Component.text(displayName, net.kyori.adventure.text.format.NamedTextColor.WHITE)
                        : CC.parseMixed("<!bold>" + nameColorTag + displayName);
            }

            // 4. Final Template Render
            Component finalComp = CC.parseMixed(finalTemplate)
                    .replaceText(net.kyori.adventure.text.TextReplacementConfig.builder()
                            .matchLiteral("{player_name}")
                            .replacement(nameComp)
                            .build())
                    .replaceText(net.kyori.adventure.text.TextReplacementConfig.builder()
                            .matchLiteral("{message}")
                            .replacement(processedMessage)
                            .build());

            // 5. Apply non-staff interactive features (not applied when staff override is active)
            if (!isNicked || !viewerIsStaff) {
                if (finalClickCmd != null) {
                    try {
                        net.kyori.adventure.text.event.ClickEvent.Action action =
                                net.kyori.adventure.text.event.ClickEvent.Action.valueOf(finalClickAction);
                        finalComp = finalComp
                                .clickEvent(net.kyori.adventure.text.event.ClickEvent.clickEvent(action, finalClickCmd));
                    } catch (Exception ignored) {
                    }
                }
                if (finalHover != null) {
                    finalComp = finalComp.hoverEvent(
                            net.kyori.adventure.text.event.HoverEvent.showText(finalHover));
                }
            }

            return finalComp;
        });
    }

    private Component applyItemLink(Player sender, Component msg, String raw) {
        if (!raw.contains("[item]")) return msg;
        if (!sender.hasPermission("bharatcore.chat.itemlink")) return msg;

        org.bukkit.inventory.ItemStack item = sender.getInventory().getItemInMainHand();
        if (item == null || item.getType() == org.bukkit.Material.AIR) return msg;

        String itemName = "Item";
        if (item.hasItemMeta() && item.getItemMeta().hasDisplayName()) {
            itemName = net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(item.getItemMeta().displayName());
        } else {
            String name = item.getType().name().replace("_", " ").toLowerCase();
            if (name.length() > 0) {
                itemName = java.util.Arrays.stream(name.split(" "))
                    .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1))
                    .collect(java.util.stream.Collectors.joining(" "));
            }
        }

        Component itemComp = CC.parseMixed("<#00a4fc>[" + itemName + "]").hoverEvent(item.asHoverEvent());

        return msg.replaceText(net.kyori.adventure.text.TextReplacementConfig.builder()
                .matchLiteral("[item]")
                .replacement(itemComp)
                .build());
    }

    private Component applyMentions(Player sender, String raw, org.bukkit.configuration.file.FileConfiguration config) {
        String colorTag = getChatColor(sender);
        String mentionHighlight = config.getString("chat-settings.mentions.highlight-color", "<#7AFB00>");
        String soundName = config.getString("chat-settings.mentions.sound", "entity.experience_orb.pickup")
                .toLowerCase();

        // Start with the basic sender-colored message
        Component msg = CC.parseMixed(colorTag + raw);

        java.util.Set<Player> mentionedPlayers = new java.util.HashSet<>();
        java.util.Set<String> lowerNames = new java.util.HashSet<>();
        java.util.Map<String, Player> nameToPlayer = new java.util.HashMap<>();
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (p.equals(sender)) continue;
            // Prevent normal players from mentioning vanished staff members
            if (plugin.getStaffManager() != null && plugin.getStaffManager().isVanished(p.getUniqueId())
                    && !sender.hasPermission("bharatcore.staff.seevanish")) {
                continue;
            }
            String name = p.getName();
            lowerNames.add(name.toLowerCase());
            nameToPlayer.put(name.toLowerCase(), p);
        }

        if (lowerNames.isEmpty())
            return msg;

        // Limit mentions to prevent lag/spam (Max 5 per message)
        int mentionLimit = config.getInt("chat-settings.mentions.limit", 5);
        int mentionCount = 0;

        // Split message by whitespace to find mentions quickly
        String[] words = raw.split("\\s+");
        for (String word : words) {
            if (mentionCount >= mentionLimit) break;
            
            // Clean up the word (remove common trailing/leading punctuation)
            String clean = word.replaceAll("^[^a-zA-Z0-9_@]+|[^a-zA-Z0-9_]+$", "");
            if (clean.startsWith("@") && clean.length() > 1) {
                clean = clean.substring(1);
            }
            
            Player target = nameToPlayer.get(clean.toLowerCase());
            if (target != null) {
                if (mentionedPlayers.add(target)) {
                    mentionCount++;
                }
            }
        }

        if (!mentionedPlayers.isEmpty()) {
            for (Player target : mentionedPlayers) {
                String name = target.getName();
                // Compile a small targeted regex pattern for just this player: (?i)(@)?\bname\b
                Pattern pName = Pattern.compile("(?i)(@)?\\b" + Pattern.quote(name) + "\\b");
                msg = msg.replaceText(TextReplacementConfig.builder()
                        .match(pName)
                        .replacement((matchResult, builder) -> {
                            String matched = matchResult.group();
                            return CC.parseMixed(mentionHighlight + matched + colorTag);
                        })
                        .build());
            }
        }

        // Process notifications after loop to keep them separate from formatting
        for (Player target : mentionedPlayers) {
            PlayerProfile profile = plugin.getProfileManager().getProfile(target.getUniqueId());
            if (profile != null && profile.isMentionsEnabled()) {
                try {
                    // Use Adventure Sound API for better compatibility
                    target.playSound(net.kyori.adventure.sound.Sound.sound(
                            net.kyori.adventure.key.Key.key(soundName),
                            net.kyori.adventure.sound.Sound.Source.PLAYER,
                            1f, 1f));

                    target.showTitle(Title.title(
                            Component.empty(),
                            CC.parseMixed("<#A8A8A8>You were mentioned by <#7AFB00>" + sender.getName()),
                            Title.Times.times(Duration.ofMillis(500), Duration.ofMillis(2000),
                                     Duration.ofMillis(500))));
                } catch (Exception ignored) {
                    // Ignore sound errors to prevent chat from breaking
                }
            }
        }

        return msg;
    }

    private String getChatColor(Player sender) {
        if (plugin.getNickManager() != null && plugin.getNickManager().isNicked(sender.getUniqueId())) {
            return "<gray>";
        }

        if (plugin.getChatColorManager() != null) {
            String equippedId = plugin.getChatColorManager().getEquipped(sender.getUniqueId());
            if (equippedId != null) {
                org.bukkit.configuration.file.YamlConfiguration colorCfg = plugin
                        .getConfigManager().chatColorMenuConfig;
                if (colorCfg.contains("solid-colors." + equippedId + ".color-tag")) {
                    return colorCfg.getString("solid-colors." + equippedId + ".color-tag");
                } else if (colorCfg.contains("gradients." + equippedId + ".color-tag")) {
                    return colorCfg.getString("gradients." + equippedId + ".color-tag");
                }
            }
        }
        return "<gray>";
    }

    private String applyEmojisToString(String raw, Player sender,
            org.bukkit.configuration.file.FileConfiguration config) {
        org.bukkit.configuration.ConfigurationSection emojiSection = config
                .getConfigurationSection("chat-settings.emojis");
        if (emojiSection == null)
            return raw;

        java.util.List<String> keys = new java.util.ArrayList<>(emojiSection.getKeys(false));
        if (keys.isEmpty())
            return raw;

        // Sort keys by length descending to prevent partial matches (e.g. :heart_eyes:
        // matching :heart:)
        keys.sort((a, b) -> Integer.compare(b.length(), a.length()));

        String result = raw;
        for (String key : keys) {
            if (result.contains(key)) {
                String stripped = key.replaceAll("[<>:]", "").toLowerCase();
                if (sender.hasPermission("bharatcore.emoji.*")
                        || sender.hasPermission("bharatcore.emoji." + stripped)) {
                    result = result.replace(key, emojiSection.getString(key, key));
                }
            }
        }
        return result;
    }

    private String getEquippedTag(Player p) {
        if (plugin.getTagsManager() == null)
            return "";
        String tagId = plugin.getTagsManager().getEquipped(p.getUniqueId());
        if (tagId != null) {
            org.bukkit.configuration.file.YamlConfiguration tCfg = plugin.getConfigManager().tagsMenuConfig;
            return tCfg.getString("tags." + tagId + ".tag-string", "");
        }
        return "";
    }

    @EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        lastChatTimes.remove(event.getPlayer().getUniqueId());
    }
}
