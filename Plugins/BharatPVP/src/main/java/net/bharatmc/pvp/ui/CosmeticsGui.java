package net.bharatmc.pvp.ui;

import dev.triumphteam.gui.builder.item.ItemBuilder;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class CosmeticsGui {

    public static void openMain(Player player) {
        Gui gui = Gui.gui()
                .title(net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacySection().deserialize("§8Cosmetic Selection"))
                .rows(3)
                .disableAllInteractions()
                .create();

        gui.getFiller().fill(net.bharatmc.pvp.utils.GuiUtils.GRAY_GLASS);

        gui.setItem(11, ItemBuilder.from(Material.BLAZE_POWDER)
                .name(Component.text("§e§lKill Effects"))
                .lore(Component.text("§7Customize particle effects"), Component.text("§7when you kill an opponent."), Component.text(""), Component.text("§eClick to open!"))
                .asGuiItem(e -> openKillEffects(player)));

        gui.setItem(13, ItemBuilder.from(Material.IRON_BARS)
                .name(Component.text("§a§lMatch Intros"))
                .lore(Component.text("§7Customize your entrance"), Component.text("§7animation before the duel."), Component.text(""), Component.text("§eClick to open!"))
                .asGuiItem(e -> openMatchIntros(player)));

        gui.setItem(15, ItemBuilder.from(Material.PAPER)
                .name(Component.text("§b§lKill Messages"))
                .lore(Component.text("§7Customize messages sent"), Component.text("§7to players when killed."), Component.text(""), Component.text("§eClick to open!"))
                .asGuiItem(e -> openKillMessages(player)));

        gui.open(player);
    }

    public static void openMatchIntros(Player player) {
        Gui gui = Gui.gui()
                .title(Component.text("§8Select Match Intro"))
                .rows(4)
                .disableAllInteractions()
                .create();

        gui.getFiller().fill(ItemBuilder.from(Material.GRAY_STAINED_GLASS_PANE).name(Component.empty()).asGuiItem());

        PlayerProfile profile = BharatPVP.getInstance().getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        boolean hasRank = player.hasPermission("bharatpvp.rank.mvpplus");
        String current = profile.getCosmetic("MATCH_INTRO");
        if (current == null || current.isEmpty() || current.equals("NONE")) current = "DEFAULT";

        int[] slots = {11, 12, 13, 14, 15};
        Object[][] data = {
                {Material.CLOCK, "§7§lStandard Countdown", "DEFAULT"},
                {Material.IRON_BARS, "§8§lGladiator Cage", "CAGE"},
                {Material.SCULK_SENSOR, "§3§lWarden Heartbeat", "HEARTBEAT"},
                {Material.LIGHTNING_ROD, "§e§lLightning Strike", "LIGHTNING"},
                {Material.FEATHER, "§f§lSlow Fall Drop", "SLOW_FALL"}
        };

        for (int i = 0; i < slots.length; i++) {
            String val = (String) data[i][2];
            // DEFAULT is always unlocked
            boolean isUnlocked = val.equals("DEFAULT") || hasRank;
            gui.setItem(slots[i], createCosmeticItem((Material) data[i][0], (String) data[i][1], "MATCH_INTRO", val, current, isUnlocked, player));
        }

        gui.setItem(31, ItemBuilder.from(Material.BARRIER).name(Component.text("§cBack to Categories")).asGuiItem(e -> openMain(player)));
        gui.open(player);
    }

    public static void openKillEffects(Player player) {
        Gui gui = Gui.gui()
                .title(Component.text("§8Select Kill Effect"))
                .rows(4)
                .disableAllInteractions()
                .create();

        gui.getFiller().fill(ItemBuilder.from(Material.GRAY_STAINED_GLASS_PANE).name(Component.empty()).asGuiItem());

        PlayerProfile profile = BharatPVP.getInstance().getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        boolean hasRank = player.hasPermission("bharatpvp.rank.mvpplus");
        String current = profile.getCosmetic("KILL_EFFECT");

        int[] slots = {11, 12, 13, 14, 15, 20, 21, 22, 23, 24};
        Object[][] data = {
                {Material.BLAZE_POWDER, "§e§lLightning Bolt", "LIGHTNING"},
                {Material.TNT, "§c§lTNT Blast", "EXPLOSION"},
                {Material.REDSTONE, "§4§lBlood Helix", "BLOOD"},
                {Material.APPLE, "§d§lHeart Burst", "HEARTS"},
                {Material.SNOWBALL, "§b§lFrost Breath", "FROST"},
                {Material.FIREWORK_ROCKET, "§f§lVictory Firework", "FIREWORK"},
                {Material.FEATHER, "§7§lCloud Puff", "CLOUD"},
                {Material.PUFFERFISH, "§3§lBubble Pop", "BUBBLES"},
                {Material.ENDER_PEARL, "§5§lVoid Portal", "VOID"},
                {Material.MAGMA_CREAM, "§6§lFlame Ring", "FLAME"}
        };

        for (int i = 0; i < slots.length; i++) {
            String val = (String) data[i][2];
            gui.setItem(slots[i], createCosmeticItem((Material) data[i][0], (String) data[i][1], "KILL_EFFECT", val, current, hasRank, player));
        }

        gui.setItem(31, ItemBuilder.from(Material.BARRIER).name(Component.text("§cBack to Categories")).asGuiItem(e -> openMain(player)));
        gui.open(player);
    }

    public static void openKillMessages(Player player) {
        Gui gui = Gui.gui()
                .title(Component.text("§8Select Kill Message"))
                .rows(4)
                .disableAllInteractions()
                .create();

        gui.getFiller().fill(ItemBuilder.from(Material.GRAY_STAINED_GLASS_PANE).name(Component.empty()).asGuiItem());

        PlayerProfile profile = BharatPVP.getInstance().getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        boolean hasRank = player.hasPermission("bharatpvp.rank.mvpplus");
        String current = profile.getCosmetic("KILL_MESSAGE");

        int[] slots = {11, 12, 13, 14, 15, 20, 21, 22, 23, 24};
        Object[][] data = {
                {Material.PAPER, "§c§lGrumpy Message", "GRUMPY"},
                {Material.WRITABLE_BOOK, "§2§lToxic Message", "TOXIC"},
                {Material.GOLDEN_SWORD, "§e§lWestern Outdraw", "WESTERN"},
                {Material.SKELETON_SKULL, "§f§lMeme Taunt", "MEME"},
                {Material.ENCHANTED_BOOK, "§d§lMagic Vanish", "MAGIC"},
                {Material.DIAMOND, "§a§lMet Their Match", "MATCH"},
                {Material.GHAST_TEAR, "§f§lThin Air", "THIN_AIR"},
                {Material.POISONOUS_POTATO, "§2§lBubble Burst", "BUBBLE_BURST"},
                {Material.ENDER_EYE, "§5§lWorld Fall", "WORLD_FALL"},
                {Material.FLINT_AND_STEEL, "§6§lCooked Alive", "COOKED"}
        };

        for (int i = 0; i < slots.length; i++) {
            String val = (String) data[i][2];
            gui.setItem(slots[i], createCosmeticItem((Material) data[i][0], (String) data[i][1], "KILL_MESSAGE", val, current, hasRank, player));
        }

        gui.setItem(31, ItemBuilder.from(Material.BARRIER).name(Component.text("§cBack to Categories")).asGuiItem(e -> openMain(player)));
        gui.open(player);
    }

    private static GuiItem createCosmeticItem(Material m, String name, String type, String value, String current, boolean hasRank, Player player) {
        Material icon = m;
        List<Component> lore = new ArrayList<>();
        lore.add(Component.empty());

        if (!hasRank) {
            lore.add(Component.text("§c§l▶ LOCKED"));
            lore.add(Component.text("§7Requires §b§l[MVP+] §7rank to use!"));
            lore.add(Component.empty());
            lore.add(Component.text("§e§nstore.bharatmc.com"));
        } else {
            if (value.equalsIgnoreCase(current)) {
                lore.add(Component.text("§a§l▶ SELECTED"));
                lore.add(Component.text("§7This effect is currently active."));
                icon = Material.ENCHANTED_BOOK;
            } else {
                lore.add(Component.text("§e§l▶ UNLOCKED"));
                lore.add(Component.text("§7You own this effect."));
                lore.add(Component.empty());
                lore.add(Component.text("§aClick to select!"));
            }
        }

        return ItemBuilder.from(icon)
                .name(Component.text(name))
                .lore(lore)
                .asGuiItem(e -> {
                    if (!hasRank) {
                        player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                        player.sendMessage("§cYou need §b§l[MVP+] §crank or higher for this!");
                        player.sendMessage("§7Get yours at: §e§nstore.bharatmc.com");
                        return;
                    }

                    PlayerProfile profile = BharatPVP.getInstance().getRankingManager().getProfile(player.getUniqueId());
                    if (profile != null) {
                        profile.setCosmetic(type, value);
                        player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
                        BharatPVP.getInstance().getRankingManager().saveProfile(player.getUniqueId());
                        
                        // Refresh UI
                        if (type.equals("KILL_EFFECT")) openKillEffects(player);
                        else if (type.equals("MATCH_INTRO")) openMatchIntros(player);
                        else openKillMessages(player);

                        // Network Sync
                        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
                        json.addProperty("type", "profile");
                        json.addProperty("uuid", player.getUniqueId().toString());
                        BharatPVP.getInstance().getRedisManager().publish("bharatpvp:meta_sync", json);
                    }
                });
    }
}
