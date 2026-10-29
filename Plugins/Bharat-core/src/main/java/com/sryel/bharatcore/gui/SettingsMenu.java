package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.hooks.PAPIHook;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class SettingsMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player owner;

    public SettingsMenu(Player owner) {
        this.owner = owner;
        
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().settingsMenuConfig;
        String title = cfg.getString("menu-title", "Settings");
        int rows = cfg.getInt("rows", 3) * 9;
        
        this.inventory = Bukkit.createInventory(this, rows, CC.parseMixed(title));
        populate();
    }

    private void populate() {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().settingsMenuConfig;

        // Filler
        Material fillerMat = Material.matchMaterial(cfg.getString("filler.material", "GRAY_STAINED_GLASS_PANE"));
        ItemStack filler = new ItemBuilder(fillerMat != null ? fillerMat : Material.GRAY_STAINED_GLASS_PANE)
                .name(cfg.getString("filler.name", " ")).build();
        
        for (Integer slot : cfg.getIntegerList("filler.slots")) {
            if (slot < inventory.getSize()) inventory.setItem(slot, filler);
        }

        // Close Button
        Material closeMat = Material.matchMaterial(cfg.getString("close-button.material", "BARRIER"));
        inventory.setItem(cfg.getInt("close-button.slot", 22), 
             new ItemBuilder(closeMat != null ? closeMat : Material.BARRIER)
             .name(cfg.getString("close-button.name", "<error><bold>CLOSE")).build());

        // Mentions Setting
        if (BharatCore.getInstance().isModuleEnabled("mentions")) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            if (profile != null) {
                String mentionPath = "settings.mentions";
                Material mentionMat = Material.matchMaterial(cfg.getString(mentionPath + ".material", "BELL"));
                String name = cfg.getString(mentionPath + ".name", "<#7AFB00><bold>Mention Notifications");
                List<String> lore = cfg.getStringList(mentionPath + ".lore");
                
                String status = profile.isMentionsEnabled() 
                    ? cfg.getString(mentionPath + ".status-enabled", "<success>ENABLED")
                    : cfg.getString(mentionPath + ".status-disabled", "<error>DISABLED");
                
                List<String> finalLore = new ArrayList<>();
                for (String line : lore) {
                    finalLore.add(line.replace("{status}", status));
                }
                
                inventory.setItem(cfg.getInt(mentionPath + ".slot", 11), 
                    new ItemBuilder(mentionMat != null ? mentionMat : Material.BELL)
                    .name(name)
                    .lore(finalLore.toArray(new String[0]))
                    .glow(profile.isMentionsEnabled())
                    .build());
            }
        }

        // TPA Setting
        if (BharatCore.getInstance().isModuleEnabled("tpa")) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            if (profile != null) {
                String tpaPath = "settings.tpa";
                Material tpaMat = Material.matchMaterial(cfg.getString(tpaPath + ".material", "ENDER_PEARL"));
                String name = cfg.getString(tpaPath + ".name", "<#0C7FEC><bold>Teleport Requests");
                List<String> lore = cfg.getStringList(tpaPath + ".lore");
                
                String status = profile.isTpaEnabled() 
                    ? cfg.getString(tpaPath + ".status-enabled", "<success>ENABLED")
                    : cfg.getString(tpaPath + ".status-disabled", "<error>DISABLED");
                
                List<String> finalLore = new ArrayList<>();
                for (String line : lore) {
                    finalLore.add(line.replace("{status}", status));
                }
                
                inventory.setItem(cfg.getInt(tpaPath + ".slot", 13), 
                    new ItemBuilder(tpaMat != null ? tpaMat : Material.ENDER_PEARL)
                    .name(name)
                    .lore(finalLore.toArray(new String[0]))
                    .glow(profile.isTpaEnabled())
                    .build());
            }
        }

        // Public Chat Setting
        PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
        if (profile != null) {
            String chatPath = "settings.chat";
            Material chatMat = Material.matchMaterial(cfg.getString(chatPath + ".material", "PAPER"));
            String name = cfg.getString(chatPath + ".name", "<#7AFB00><bold>Public Chat Visibility");
            List<String> lore = cfg.getStringList(chatPath + ".lore");
            
            String status = profile.isPublicChatVisible() 
                ? cfg.getString(chatPath + ".status-enabled", "<success>VISIBLE")
                : cfg.getString(chatPath + ".status-disabled", "<error>HIDDEN");
            
            List<String> finalLore = new ArrayList<>();
            for (String line : lore) {
                finalLore.add(line.replace("{status}", status));
            }
            
            inventory.setItem(cfg.getInt(chatPath + ".slot", 14), 
                new ItemBuilder(chatMat != null ? chatMat : Material.PAPER)
                .name(name)
                .lore(finalLore.toArray(new String[0]))
                .glow(profile.isPublicChatVisible())
                .build());
        }

        // DMs Setting
        if (profile != null) {
            String dmPath = "settings.dms";
            Material dmMat = Material.matchMaterial(cfg.getString(dmPath + ".material", "WRITABLE_BOOK"));
            String name = cfg.getString(dmPath + ".name", "<#FFE474><bold>Private Messages");
            List<String> lore = cfg.getStringList(dmPath + ".lore");
            
            String status = profile.isDmsEnabled() 
                ? cfg.getString(dmPath + ".status-enabled", "<success>ENABLED")
                : cfg.getString(dmPath + ".status-disabled", "<error>DISABLED");
            
            List<String> finalLore = new ArrayList<>();
            for (String line : lore) {
                finalLore.add(line.replace("{status}", status));
            }
            
            inventory.setItem(cfg.getInt(dmPath + ".slot", 15), 
                new ItemBuilder(dmMat != null ? dmMat : Material.WRITABLE_BOOK)
                .name(name)
                .lore(finalLore.toArray(new String[0]))
                .glow(profile.isDmsEnabled())
                .build());
        }

        // Ignore List (Module-dependent)
        if (BharatCore.getInstance().isModuleEnabled("social")) {
            String ignorePath = "settings.ignore-list";
            Material ignoreMat = Material.matchMaterial(cfg.getString(ignorePath + ".material", "BARRIER"));
            String name = cfg.getString(ignorePath + ".name", "<#FF4B4B><bold>Manage Ignored Players");
            List<String> lore = cfg.getStringList(ignorePath + ".lore");
            
            inventory.setItem(cfg.getInt(ignorePath + ".slot", 16), 
                new ItemBuilder(ignoreMat != null ? ignoreMat : Material.BARRIER)
                .name(name)
                .lore(lore.toArray(new String[0]))
                .build());
        }

        // Death Messages Setting
        if (profile != null) {
            String deathPath = "settings.death-messages";
            Material deathMat = Material.matchMaterial(cfg.getString(deathPath + ".material", "SKELETON_SKULL"));
            String name = cfg.getString(deathPath + ".name", "<#FF4B4B><bold>Death Messages");
            List<String> lore = cfg.getStringList(deathPath + ".lore");
            
            String status = profile.isDeathMessagesEnabled() 
                ? cfg.getString(deathPath + ".status-enabled", "<success>ENABLED")
                : cfg.getString(deathPath + ".status-disabled", "<error>DISABLED");
            
            List<String> finalLore = new ArrayList<>();
            for (String line : lore) {
                finalLore.add(line.replace("{status}", status));
            }
            
                inventory.setItem(cfg.getInt(deathPath + ".slot", 12), 
                new ItemBuilder(deathMat != null ? deathMat : Material.SKELETON_SKULL)
                .name(name)
                .lore(finalLore.toArray(new String[0]))
                .glow(profile.isDeathMessagesEnabled())
                .build());
        }

        // Payments Setting
        if (profile != null) {
            String payPath = "settings.payments";
            Material payMat = Material.matchMaterial(cfg.getString(payPath + ".material", "GOLD_INGOT"));
            String name = cfg.getString(payPath + ".name", "<#7AFB00><bold>Incoming Payments");
            List<String> lore = cfg.getStringList(payPath + ".lore");
            
            String status = profile.isPaymentsEnabled() 
                ? cfg.getString(payPath + ".status-enabled", "<success>ENABLED")
                : cfg.getString(payPath + ".status-disabled", "<error>DISABLED");
            
            List<String> finalLore = new ArrayList<>();
            for (String line : lore) {
                finalLore.add(line.replace("{status}", status));
            }
            
            inventory.setItem(cfg.getInt(payPath + ".slot", 9), 
                new ItemBuilder(payMat != null ? payMat : Material.GOLD_INGOT)
                .name(name)
                .lore(finalLore.toArray(new String[0]))
                .glow(profile.isPaymentsEnabled())
                .build());
        }

        // Night Vision Setting
        if (profile != null && BharatCore.getInstance().isModuleEnabled("nightvision")) {
            String nvPath = "settings.nightvision";
            Material nvMat = Material.matchMaterial(cfg.getString(nvPath + ".material", "GOLDEN_CARROT"));
            String name = cfg.getString(nvPath + ".name", "<#FFE474><bold>Night Vision");
            List<String> lore = cfg.getStringList(nvPath + ".lore");
            
            String status = profile.isNightVisionEnabled() 
                ? cfg.getString(nvPath + ".status-enabled", "<success>ENABLED")
                : cfg.getString(nvPath + ".status-disabled", "<error>DISABLED");
            
            List<String> finalLore = new ArrayList<>();
            for (String line : lore) {
                finalLore.add(line.replace("{status}", status));
            }
            
            inventory.setItem(cfg.getInt(nvPath + ".slot", 17), 
                new ItemBuilder(nvMat != null ? nvMat : Material.GOLDEN_CARROT)
                .name(name)
                .lore(finalLore.toArray(new String[0]))
                .glow(profile.isNightVisionEnabled())
                .build());
        }

        // Fast Mechanics Setting
        if (profile != null) {
            String fmPath = "settings.fastmechanics";
            Material fmMat = Material.matchMaterial(cfg.getString(fmPath + ".material", "END_CRYSTAL"));
            String name = cfg.getString(fmPath + ".name", "<#BAA7FF><bold>Fast Mechanics");
            List<String> lore = cfg.getStringList(fmPath + ".lore");
            
            boolean fmEnabled = !"false".equals(profile.getMetadata("fastmechanics"));
            
            String status = fmEnabled 
                ? cfg.getString(fmPath + ".status-enabled", "<success>ENABLED")
                : cfg.getString(fmPath + ".status-disabled", "<error>DISABLED");
            
            List<String> finalLore = new ArrayList<>();
            for (String line : lore) {
                finalLore.add(line.replace("{status}", status));
            }
            
            inventory.setItem(cfg.getInt(fmPath + ".slot", 26), 
                new ItemBuilder(fmMat != null ? fmMat : Material.END_CRYSTAL)
                .name(name)
                .lore(finalLore.toArray(new String[0]))
                .glow(fmEnabled)
                .build());
        }

        // Auto-Vanish Setting (Staff Only)
        if (owner.hasPermission("bharatcore.staff.vanish") && cfg.contains("settings.autovanish")) {
            String avPath = "settings.autovanish";
            Material avMat = Material.matchMaterial(cfg.getString(avPath + ".material", "ENDER_EYE"));
            String name = cfg.getString(avPath + ".name", "<#22DEFF><bold>Auto-Vanish on Join");
            List<String> lore = cfg.getStringList(avPath + ".lore");

            boolean avEnabled = BharatCore.getInstance().getStaffManager().isAutoVanishEnabled(owner);
            String status = avEnabled
                ? cfg.getString(avPath + ".status-enabled", "<success>ENABLED")
                : cfg.getString(avPath + ".status-disabled", "<error>DISABLED");

            List<String> finalLore = new ArrayList<>();
            for (String line : lore) {
                finalLore.add(line.replace("{status}", status));
            }

            inventory.setItem(cfg.getInt(avPath + ".slot", 18),
                new ItemBuilder(avMat != null ? avMat : Material.ENDER_EYE)
                .name(name)
                .lore(finalLore.toArray(new String[0]))
                .glow(avEnabled)
                .build());
        }

        // --- Dynamic settings with condition.plugin ---
        org.bukkit.configuration.ConfigurationSection settingsSection = cfg.getConfigurationSection("settings");
        if (settingsSection != null) {
            PlayerProfile p = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            for (String key : settingsSection.getKeys(false)) {
                org.bukkit.configuration.ConfigurationSection sec = settingsSection.getConfigurationSection(key);
                if (sec == null) continue;
                String requiredPlugin = sec.getString("condition.plugin");
                if (requiredPlugin == null) continue; // handled by dedicated blocks above
                if (!org.bukkit.Bukkit.getPluginManager().isPluginEnabled(requiredPlugin)) continue;

                if (p == null) continue;
                String metaKey = sec.getString("condition.meta-key", "ah_" + key);
                boolean enabled = Boolean.parseBoolean(p.getMetadata(metaKey));
                Material mat = Material.matchMaterial(sec.getString("material", "PAPER"));
                String name = sec.getString("name", key);
                List<String> lore = sec.getStringList("lore");
                String status = enabled
                    ? sec.getString("status-enabled", "<success>ENABLED")
                    : sec.getString("status-disabled", "<error>DISABLED");
                List<String> finalLore = new ArrayList<>();
                for (String line : lore) finalLore.add(line.replace("{status}", status));
                int slot = sec.getInt("slot", -1);
                if (slot < 0 || slot >= inventory.getSize()) continue;
                inventory.setItem(slot, new ItemBuilder(mat != null ? mat : Material.PAPER)
                    .name(name).lore(finalLore.toArray(new String[0])).glow(enabled).build());
            }
        }

        processCustomItems();
    }

    private void processCustomItems() {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().settingsMenuConfig;
        org.bukkit.configuration.ConfigurationSection section = cfg.getConfigurationSection("custom-items");
        if (section == null) return;

        java.util.Map<Integer, List<org.bukkit.configuration.ConfigurationSection>> slotToItems = new java.util.HashMap<>();
        for (String key : section.getKeys(false)) {
            org.bukkit.configuration.ConfigurationSection itemSec = section.getConfigurationSection(key);
            if (itemSec == null) continue;
            
            int slot = itemSec.getInt("slot", -1);
            if (slot < 0 || slot >= inventory.getSize()) continue;
            
            slotToItems.computeIfAbsent(slot, k -> new java.util.ArrayList<>()).add(itemSec);
        }

        for (java.util.Map.Entry<Integer, List<org.bukkit.configuration.ConfigurationSection>> entry : slotToItems.entrySet()) {
            int slot = entry.getKey();
            List<org.bukkit.configuration.ConfigurationSection> items = entry.getValue();
            
            // Sort by priority descending
            items.sort((a, b) -> Integer.compare(b.getInt("priority", 0), a.getInt("priority", 0)));
            
            for (org.bukkit.configuration.ConfigurationSection itemSec : items) {
                String requirement = itemSec.getString("view-requirement");
                if (requirement != null && !requirement.isEmpty()) {
                    String parsed = PAPIHook.parse(owner, requirement);
                    if (!parsed.equalsIgnoreCase("true")) continue;
                }
                
                // If we reach here, this is the item to show for this slot
                Material mat = Material.matchMaterial(itemSec.getString("material", "STONE"));
                ItemBuilder ib = new ItemBuilder(mat != null ? mat : Material.STONE)
                        .name(itemSec.getString("display_name", " "))
                        .lore(itemSec.getStringList("lore").toArray(new String[0]));
                
                if (itemSec.getBoolean("glow", false)) ib.glow(true);
                
                inventory.setItem(slot, ib.build());
                break; // Found the highest priority item that meets requirement
            }
        }
    }

    private void executeClickCommands(List<String> commands) {
        for (String cmd : commands) {
            String processed = PAPIHook.parse(owner, cmd);
            
            if (processed.startsWith("[player] ")) {
                owner.performCommand(processed.substring(9));
            } else if (processed.startsWith("[console] ")) {
                com.sryel.bharatcore.utils.CommandUtil.dispatchConsole("Settings Menu Click (" + owner.getName() + ")", processed.substring(10));
            } else if (processed.startsWith("[refresh]")) {
                populate();
            } else if (processed.startsWith("[meta] ")) {
                // [meta] set sb STRING no
                String metaData = processed.substring(7);
                String[] parts = metaData.split(" ", 4);
                if (parts.length >= 3 && parts[0].equalsIgnoreCase("set")) {
                    String key = parts[1];
                    String value = parts[3]; // Skip parts[2] (STRING/INT/etc, we treat everything as String)
                    PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
                    if (profile != null) {
                        profile.setMetadata(key, value);
                    }
                }
            }
        }
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().settingsMenuConfig;
        int slot = event.getSlot();

        if (slot == cfg.getInt("close-button.slot", 22)) {
            owner.closeInventory();
            return;
        }

        if (slot == cfg.getInt("settings.mentions.slot", 11) && BharatCore.getInstance().isModuleEnabled("mentions")) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            if (profile != null) {
                boolean newState = !profile.isMentionsEnabled();
                profile.setMentionsEnabled(newState);
                
                CC.send(owner, "<gray>Mention notifications are now " + (newState ? "<success>ENABLED" : "<error>DISABLED") + "<gray>.");
                populate();
            }
        }

        if (slot == cfg.getInt("settings.tpa.slot", 13) && BharatCore.getInstance().isModuleEnabled("tpa")) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            if (profile != null) {
                boolean newState = !profile.isTpaEnabled();
                profile.setTpaEnabled(newState);
                
                CC.send(owner, "<gray>Teleport requests are now " + (newState ? "<success>ENABLED" : "<error>DISABLED") + "<gray>.");
                populate();
            }
        }

        if (slot == cfg.getInt("settings.chat.slot", 14)) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            if (profile != null) {
                boolean newState = !profile.isPublicChatVisible();
                profile.setPublicChatVisible(newState);
                
                CC.send(owner, "<gray>Public chat visibility is now " + (newState ? "<success>VISIBLE" : "<error>HIDDEN") + "<gray>.");
                populate();
            }
        }

        if (slot == cfg.getInt("settings.dms.slot", 15)) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            if (profile != null) {
                boolean newState = !profile.isDmsEnabled();
                profile.setDmsEnabled(newState);
                
                CC.send(owner, "<gray>Private messages are now " + (newState ? "<success>ENABLED" : "<error>DISABLED") + "<gray>.");
                populate();
            }
        }

        if (slot == cfg.getInt("settings.ignore-list.slot", 16) && BharatCore.getInstance().isModuleEnabled("social")) {
            new IgnoreListMenu(owner).open();
        }

        if (slot == cfg.getInt("settings.death-messages.slot", 12)) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            if (profile != null) {
                boolean newState = !profile.isDeathMessagesEnabled();
                profile.setDeathMessagesEnabled(newState);
                
                CC.send(owner, "<gray>Death messages are now " + (newState ? "<success>ENABLED" : "<error>DISABLED") + "<gray>.");
                populate();
            }
        }

        if (slot == cfg.getInt("settings.payments.slot", 9)) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            if (profile != null) {
                boolean newState = !profile.isPaymentsEnabled();
                profile.setPaymentsEnabled(newState);
                
                CC.send(owner, "<gray>Incoming payments are now " + (newState ? "<success>ENABLED" : "<error>DISABLED") + "<gray>.");
                populate();
            }
        }

        if (slot == cfg.getInt("settings.nightvision.slot", 17) && BharatCore.getInstance().isModuleEnabled("nightvision")) {
            BharatCore.getInstance().getNightVisionManager().toggleNightVision(owner);
            populate();
        }

        if (slot == cfg.getInt("settings.fastmechanics.slot", 26)) {
            PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
            if (profile != null) {
                boolean fmEnabled = !"false".equals(profile.getMetadata("fastmechanics"));
                boolean newState = !fmEnabled;
                profile.setMetadata("fastmechanics", String.valueOf(newState));
                
                CC.send(owner, "<gray>Fast mechanics are now " + (newState ? "<success>ENABLED" : "<error>DISABLED") + "<gray>.");
                populate();
            }
        }

        if (slot == cfg.getInt("settings.autovanish.slot", 18) && owner.hasPermission("bharatcore.staff.vanish")) {
            BharatCore.getInstance().getStaffManager().toggleAutoVanishPreference(owner);
            populate();
        }

        // --- Dynamic condition.plugin settings click handler ---
        org.bukkit.configuration.ConfigurationSection dynSection = cfg.getConfigurationSection("settings");
        if (dynSection != null) {
            for (String key : dynSection.getKeys(false)) {
                org.bukkit.configuration.ConfigurationSection sec = dynSection.getConfigurationSection(key);
                if (sec == null) continue;
                String requiredPlugin = sec.getString("condition.plugin");
                if (requiredPlugin == null) continue;
                if (!org.bukkit.Bukkit.getPluginManager().isPluginEnabled(requiredPlugin)) continue;
                if (slot != sec.getInt("slot", -1)) continue;

                PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());
                if (profile == null) continue;
                String metaKey = sec.getString("condition.meta-key", "ah_" + key);
                boolean current = Boolean.parseBoolean(profile.getMetadata(metaKey));
                profile.setMetadata(metaKey, String.valueOf(!current));
                String settingName = CC.stripAll(sec.getString("name", key));
                CC.send(owner, "<gray>" + settingName + " is now " + (!current ? "<success>ENABLED" : "<error>DISABLED") + "<gray>.");
                populate();
                break;
            }
        }

        // Handle Custom Items
        org.bukkit.configuration.ConfigurationSection section = cfg.getConfigurationSection("custom-items");
        if (section != null) {
            java.util.Map<Integer, List<org.bukkit.configuration.ConfigurationSection>> slotToItems = new java.util.HashMap<>();
            for (String key : section.getKeys(false)) {
                org.bukkit.configuration.ConfigurationSection itemSec = section.getConfigurationSection(key);
                if (itemSec != null && itemSec.getInt("slot") == slot) {
                    slotToItems.computeIfAbsent(slot, k -> new java.util.ArrayList<>()).add(itemSec);
                }
            }
            
            if (slotToItems.containsKey(slot)) {
                List<org.bukkit.configuration.ConfigurationSection> items = slotToItems.get(slot);
                items.sort((a, b) -> Integer.compare(b.getInt("priority", 0), a.getInt("priority", 0)));
                
                for (org.bukkit.configuration.ConfigurationSection itemSec : items) {
                    String requirement = itemSec.getString("view-requirement");
                    if (requirement != null && !requirement.isEmpty()) {
                        String parsed = PAPIHook.parse(owner, requirement);
                        if (!parsed.equalsIgnoreCase("true")) continue;
                    }
                    
                    // Found the clicked item
                    List<String> commands = itemSec.getStringList("click_commands");
                    if (event.isLeftClick()) {
                        List<String> left = itemSec.getStringList("left_click_commands");
                        if (!left.isEmpty()) commands = left;
                    } else if (event.isRightClick()) {
                        List<String> right = itemSec.getStringList("right_click_commands");
                        if (!right.isEmpty()) commands = right;
                    }

                    if (!commands.isEmpty()) {
                        executeClickCommands(commands);
                    }
                    break;
                }
            }
        }
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(owner.getUniqueId())) {
            openBedrockForm();
            return;
        }
        owner.openInventory(inventory);
    }

    private void openBedrockForm() {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(CC.toBedrock("Settings"))
            .content(CC.toBedrock("Manage your personal settings:"));

        java.util.List<Runnable> actions = new ArrayList<>();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().settingsMenuConfig;
        PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(owner.getUniqueId());

        if (profile != null) {
            if (BharatCore.getInstance().isModuleEnabled("mentions")) {
                form.button(CC.toBedrock("Mentions: " + (profile.isMentionsEnabled() ? "<success>ENABLED" : "<error>DISABLED")));
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    profile.setMentionsEnabled(!profile.isMentionsEnabled());
                    new SettingsMenu(owner).open();
                }));
            }

            if (BharatCore.getInstance().isModuleEnabled("tpa")) {
                form.button(CC.toBedrock("Teleport Requests: " + (profile.isTpaEnabled() ? "<success>ENABLED" : "<error>DISABLED")));
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    profile.setTpaEnabled(!profile.isTpaEnabled());
                    new SettingsMenu(owner).open();
                }));
            }

            form.button(CC.toBedrock("Public Chat Visibility: " + (profile.isPublicChatVisible() ? "<success>VISIBLE" : "<error>HIDDEN")));
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                profile.setPublicChatVisible(!profile.isPublicChatVisible());
                new SettingsMenu(owner).open();
            }));

            form.button(CC.toBedrock("Private Messages: " + (profile.isDmsEnabled() ? "<success>ENABLED" : "<error>DISABLED")));
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                profile.setDmsEnabled(!profile.isDmsEnabled());
                new SettingsMenu(owner).open();
            }));

            if (BharatCore.getInstance().isModuleEnabled("social")) {
                form.button(CC.toBedrock("Manage Ignored Players"));
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    new IgnoreListMenu(owner).open();
                }));
            }

            form.button(CC.toBedrock("Death Messages: " + (profile.isDeathMessagesEnabled() ? "<success>ENABLED" : "<error>DISABLED")));
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                profile.setDeathMessagesEnabled(!profile.isDeathMessagesEnabled());
                new SettingsMenu(owner).open();
            }));

            form.button(CC.toBedrock("Incoming Payments: " + (profile.isPaymentsEnabled() ? "<success>ENABLED" : "<error>DISABLED")));
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                profile.setPaymentsEnabled(!profile.isPaymentsEnabled());
                new SettingsMenu(owner).open();
            }));

            if (BharatCore.getInstance().isModuleEnabled("nightvision")) {
                form.button(CC.toBedrock("Night Vision: " + (profile.isNightVisionEnabled() ? "<success>ENABLED" : "<error>DISABLED")));
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    BharatCore.getInstance().getNightVisionManager().toggleNightVision(owner);
                    new SettingsMenu(owner).open();
                }));
            }

            boolean fmEnabled = !"false".equals(profile.getMetadata("fastmechanics"));
            form.button(CC.toBedrock("Fast Mechanics: " + (fmEnabled ? "<success>ENABLED" : "<error>DISABLED")));
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                profile.setMetadata("fastmechanics", String.valueOf(!fmEnabled));
                new SettingsMenu(owner).open();
            }));

            // --- Dynamic condition.plugin settings ---
            org.bukkit.configuration.ConfigurationSection dynSection = cfg.getConfigurationSection("settings");
            if (dynSection != null) {
                for (String key : dynSection.getKeys(false)) {
                    org.bukkit.configuration.ConfigurationSection sec = dynSection.getConfigurationSection(key);
                    if (sec == null) continue;
                    String requiredPlugin = sec.getString("condition.plugin");
                    if (requiredPlugin == null) continue;
                    if (!org.bukkit.Bukkit.getPluginManager().isPluginEnabled(requiredPlugin)) continue;

                    String metaKey = sec.getString("condition.meta-key", "ah_" + key);
                    boolean current = Boolean.parseBoolean(profile.getMetadata(metaKey));
                    String settingName = CC.stripAll(sec.getString("name", key));

                    form.button(CC.toBedrock(settingName + ": " + (current ? "<success>ENABLED" : "<error>DISABLED")));
                    actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                        profile.setMetadata(metaKey, String.valueOf(!current));
                        new SettingsMenu(owner).open();
                    }));
                }
            }
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(owner, form.build());
    }
}
