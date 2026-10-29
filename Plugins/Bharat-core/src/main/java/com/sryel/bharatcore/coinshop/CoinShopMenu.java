package com.sryel.bharatcore.coinshop;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.gui.BaseMenu;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import com.sryel.bharatcore.utils.SchedulerUtil;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.NamespacedKey;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Paginated coinshop GUI for one cosmetic category.
 *
 * <p>Items are read directly from the existing BharatCore cosmetic menu configs.
 * Each item carries its own {@code price:} field and optional {@code commands:} list
 * — no duplication in coinshop.yml needed.</p>
 *
 * <h3>Layout (54-slot)</h3>
 * <pre>
 *  Row 0  : glass border (9 slots)
 *  Rows 1-4: border cols 0,8 + content cols 1-7 (28 items per page)
 *  Row 5  : controls — PREV@47, RETURN@49, NEXT@51
 * </pre>
 */
public class CoinShopMenu implements BaseMenu {

    // ── Layout ────────────────────────────────────────────────────────────────
    private static final int[] CONTENT_SLOTS = {
        10, 11, 12, 13, 14, 15, 16,
        19, 20, 21, 22, 23, 24, 25,
        28, 29, 30, 31, 32, 33, 34,
        37, 38, 39, 40, 41, 42, 43
    };
    private static final int ITEMS_PER_PAGE = CONTENT_SLOTS.length; // 28
    private static final int SLOT_PREV   = 47;
    private static final int SLOT_RETURN = 49;
    private static final int SLOT_NEXT   = 51;

    // ── PDC keys ──────────────────────────────────────────────────────────────
    private final NamespacedKey KEY_ITEM_INDEX; // index into this.items
    private final NamespacedKey KEY_IS_OWNED;

    // ── State ─────────────────────────────────────────────────────────────────
    private final Player player;
    private final CoinShopCategory category;
    private int page;
    private final List<CoinShopItem> items;
    private Inventory inventory;

    public CoinShopMenu(Player player, CoinShopCategory category, int page) {
        this.player   = player;
        this.category = category;
        this.page     = page;
        KEY_ITEM_INDEX = new NamespacedKey(BharatCore.getInstance(), "cs_item_index");
        KEY_IS_OWNED   = new NamespacedKey(BharatCore.getInstance(), "cs_is_owned");
        this.items = loadItemsForCategory(category);
    }

    // ── Item loading ──────────────────────────────────────────────────────────

    private List<CoinShopItem> loadItemsForCategory(CoinShopCategory cat) {
        List<CoinShopItem> out = switch (cat.id()) {
            case "tags"      -> loadTags();
            case "chatcolor" -> loadChatColors();
            case "namecolor" -> loadNameColors();
            case "glow"      -> loadGlowColors();
            case "perks"     -> loadPerks();
            case "flyshop"   -> loadFlyPerks();
            case "godshop"   -> loadGodPerks();
            default          -> new ArrayList<>();
        };

        // Always append items added dynamically to coinshop.yml for this category
        out.addAll(loadCustomItems(cat));
        return out;
    }

    /** Reads perks from coinshop/perks.yml → perks.* */
    private List<CoinShopItem> loadPerks() {
        List<CoinShopItem> out = new ArrayList<>();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().perksMenuConfig;
        ConfigurationSection sec = cfg.getConfigurationSection("perks");
        if (sec == null) return out;

        for (String id : sec.getKeys(false)) {
            ConfigurationSection node = sec.getConfigurationSection(id);
            if (node == null || !node.contains("price")) continue; // skip if no price

            String name  = node.getString("name", id);
            String mat   = node.getString("material", "CHEST");
            String perm  = node.getString("permission", "bharatcore.perks." + id);
            int    price = node.getInt("price");
            List<String> desc = node.getStringList("lore");
            List<String> cmds = node.getStringList("commands"); // optional

            out.add(new CoinShopItem(id, name, mat, perm, price, desc, cmds, null));
        }
        return out;
    }

    /** Reads fly perks from coinshop/flyperks.yml → items.* */
    private List<CoinShopItem> loadFlyPerks() {
        List<CoinShopItem> out = new ArrayList<>();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().flyPerksMenuConfig;
        ConfigurationSection sec = cfg.getConfigurationSection("items");
        if (sec == null) return out;

        for (String id : sec.getKeys(false)) {
            ConfigurationSection node = sec.getConfigurationSection(id);
            if (node == null || !node.contains("price")) continue;

            String name  = node.getString("name", id);
            String mat   = node.getString("material", "FEATHER");
            String perm  = node.getString("permission", "tempfly.use");
            int    price = node.getInt("price");
            List<String> desc = node.getStringList("lore");
            List<String> cmds = node.getStringList("commands");

            out.add(new CoinShopItem(id, name, mat, perm, price, desc, cmds, null));
        }
        return out;
    }

    /** Reads god perks from coinshop/godperks.yml → items.* */
    private List<CoinShopItem> loadGodPerks() {
        List<CoinShopItem> out = new ArrayList<>();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().godPerksMenuConfig;
        ConfigurationSection sec = cfg.getConfigurationSection("items");
        if (sec == null) return out;

        for (String id : sec.getKeys(false)) {
            ConfigurationSection node = sec.getConfigurationSection(id);
            if (node == null || !node.contains("price")) continue;

            String name  = node.getString("name", id);
            String mat   = node.getString("material", "ENCHANTED_GOLDEN_APPLE");
            String perm  = node.getString("permission", "bharatcore.perks.god");
            int    price = node.getInt("price");
            List<String> desc = node.getStringList("lore");
            List<String> cmds = node.getStringList("commands");

            out.add(new CoinShopItem(id, name, mat, perm, price, desc, cmds, null));
        }
        return out;
    }

    /** Reads tags from menus/tagsmenu.yml → tags.* */
    private List<CoinShopItem> loadTags() {
        List<CoinShopItem> out = new ArrayList<>();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().tagsMenuConfig;
        ConfigurationSection sec = cfg.getConfigurationSection("tags");
        if (sec == null) return out;

        for (String id : sec.getKeys(false)) {
            ConfigurationSection node = sec.getConfigurationSection(id);
            if (node == null || !node.contains("price")) continue; // skip if no price

            String name  = node.getString("name", id);
            String mat   = node.getString("display-material", "NAME_TAG");
            // Custom permission in tag node OR default bharatcore.tag.<id>
            String perm  = node.getString("permission", "bharatcore.tag." + id);
            int    price = node.getInt("price");
            List<String> desc = node.getStringList("lore");
            List<String> cmds = node.getStringList("commands"); // optional

            out.add(new CoinShopItem(id, name, mat, perm, price, desc, cmds, null));
        }
        return out;
    }

    /** Reads from menus/chatcolormenu.yml → solid-colors.* and gradients.* */
    private List<CoinShopItem> loadChatColors() {
        List<CoinShopItem> out = new ArrayList<>();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().chatColorMenuConfig;
        readColorSection(out, cfg, "solid-colors",  "bharatcore.chatcolor.solid.");
        readColorSection(out, cfg, "gradients",      "bharatcore.chatcolor.gradient.");
        return out;
    }

    private void readColorSection(List<CoinShopItem> out, YamlConfiguration cfg,
                                   String sectionKey, String permPrefix) {
        ConfigurationSection sec = cfg.getConfigurationSection(sectionKey);
        if (sec == null) return;

        for (String id : sec.getKeys(false)) {
            ConfigurationSection node = sec.getConfigurationSection(id);
            if (node == null || !node.contains("price")) continue;

            String name  = node.getString("name", id);
            String mat   = node.getString("material", "PAPER");
            String perm  = permPrefix + id;
            int    price = node.getInt("price");
            List<String> desc = node.getStringList("lore");
            List<String> cmds = node.getStringList("commands");

            out.add(new CoinShopItem(id, name, mat, perm, price, desc, cmds, null));
        }
    }

    /** Reads from menus/namecolormenu.yml → name-colors.* */
    private List<CoinShopItem> loadNameColors() {
        List<CoinShopItem> out = new ArrayList<>();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().nameColorMenuConfig;
        ConfigurationSection sec = cfg.getConfigurationSection("name-colors");
        if (sec == null) return out;

        for (String id : sec.getKeys(false)) {
            ConfigurationSection node = sec.getConfigurationSection(id);
            if (node == null || !node.contains("price")) continue;

            String name  = node.getString("name", id);
            String mat   = node.getString("material", "PAPER");
            String perm  = "bharatcore.namecolor." + id;
            int    price = node.getInt("price");
            List<String> desc = node.getStringList("lore");
            List<String> cmds = node.getStringList("commands");

            out.add(new CoinShopItem(id, name, mat, perm, price, desc, cmds, null));
        }
        return out;
    }

    /** Reads from menus/glowmenu.yml → colors.* */
    private List<CoinShopItem> loadGlowColors() {
        List<CoinShopItem> out = new ArrayList<>();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().glowMenuConfig;
        ConfigurationSection sec = cfg.getConfigurationSection("colors");
        if (sec == null) return out;

        for (String id : sec.getKeys(false)) {
            ConfigurationSection node = sec.getConfigurationSection(id);
            if (node == null || !node.contains("price")) continue;

            String name  = node.getString("display-name", node.getString("name", id));
            String mat   = node.getString("material", "GLOWSTONE_DUST");
            String perm  = "bharatcore.glow.color." + id;
            int    price = node.getInt("price");
            List<String> desc = node.getStringList("lore");
            List<String> cmds = node.getStringList("commands");

            out.add(new CoinShopItem(id, name, mat, perm, price, desc, cmds, null));
        }
        return out;
    }

    /**
     * Fallback for custom category IDs — reads items directly from coinshop.yml
     * under {@code categories.<id>.items.*}.
     */
    private List<CoinShopItem> loadCustomItems(CoinShopCategory cat) {
        List<CoinShopItem> out = new ArrayList<>();
        YamlConfiguration shopCfg = BharatCore.getInstance().getConfigManager().coinShopMenuConfig;
        ConfigurationSection sec  = shopCfg.getConfigurationSection("categories." + cat.id() + ".items");
        if (sec == null) return out;

        for (String id : sec.getKeys(false)) {
            ConfigurationSection node = sec.getConfigurationSection(id);
            if (node == null) continue;

            String name  = node.getString("name", id);
            String mat   = node.getString("material", "CHEST");
            String perm  = node.getString("permission", "coinshop." + cat.id() + "." + id);
            int    price = node.getInt("price", 1000);
            List<String> desc = node.getStringList("lore");
            List<String> cmds = node.getStringList("commands");
            ItemStack itemStack = null;
            if (node.contains("item-data-base64")) {
                itemStack = com.sryel.bharatcore.utils.ItemSerializer.base64ToItem(node.getString("item-data-base64"));
                if (itemStack != null && itemStack.getType() != org.bukkit.Material.AIR) {
                    org.bukkit.inventory.meta.ItemMeta im = itemStack.getItemMeta();
                    if (im != null) {
                        im.displayName(com.sryel.bharatcore.utils.CC.parseMixed(name).decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
                        im.lore(desc.stream().map(line -> com.sryel.bharatcore.utils.CC.parseMixed(line).decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false)).toList());
                        itemStack.setItemMeta(im);
                    }
                }
            } else if (node.contains("itemStack")) {
                itemStack = node.getItemStack("itemStack");
            }

            out.add(new CoinShopItem(id, name, mat, perm, price, desc, cmds, itemStack));
        }
        return out;
    }

    // ── GUI building ──────────────────────────────────────────────────────────

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm();
            return;
        }

        int totalPages = Math.max(1, (int) Math.ceil((double) items.size() / ITEMS_PER_PAGE));
        if (page < 1) page = 1;
        if (page > totalPages) page = totalPages;

        String title = category.title()
            .replace("{page}", String.valueOf(page))
            .replace("{max_page}", String.valueOf(totalPages));

        this.inventory = Bukkit.createInventory(this, 54, CC.parseMixed(title));

        // Border glass
        ItemStack glass = new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ").build();
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 9; c++) {
                int slot = r * 9 + c;
                if (r == 0 || r == 5 || c == 0 || c == 8) inventory.setItem(slot, glass);
            }
        }

        // Controls
        inventory.setItem(SLOT_RETURN, new ItemBuilder(Material.BARRIER)
            .name("<#FF2424><bold>RETURN").lore("<gray>Back to coinshop").build());

        if (page > 1)
            inventory.setItem(SLOT_PREV, new ItemBuilder(Material.ARROW)
                .name("<warning>◀ Previous")
                .lore("<gray>Page " + (page - 1) + " / " + totalPages).build());

        if (page < totalPages)
            inventory.setItem(SLOT_NEXT, new ItemBuilder(Material.ARROW)
                .name("<success>Next ▶")
                .lore("<gray>Page " + (page + 1) + " / " + totalPages).build());

        // Populate items for this page
        int start = (page - 1) * ITEMS_PER_PAGE;
        for (int i = 0; i < ITEMS_PER_PAGE; i++) {
            int idx = start + i;
            if (idx >= items.size()) break;

            CoinShopItem ci = items.get(idx);
            boolean owned = isOwned(ci);
            inventory.setItem(CONTENT_SLOTS[i], buildItem(ci, owned, idx));
        }

        player.openInventory(inventory);
    }

    /** A player owns an item if they have the associated permission node. */
    private boolean isOwned(CoinShopItem ci) {
        if (ci.price() == 0) return true;

        if (category.id().equals("tags")) {
            if (player.hasPermission("bharatcore.tag.*")) return true;
        } else if (category.id().equals("chatcolor")) {
            if (player.hasPermission("bharatcore.chatcolor.*") || player.hasPermission("bharatcore.chatcolor.solid.*") || player.hasPermission("bharatcore.chatcolor.gradient.*")) return true;
            if (BharatCore.getInstance().getChatColorManager().hasUnlocked(player.getUniqueId(), ci.id())) return true;
        } else if (category.id().equals("namecolor")) {
            if (player.hasPermission("bharatcore.namecolor.*")) return true;
        } else if (category.id().equals("glow")) {
            if (player.hasPermission("bharatcore.glow.*") || player.hasPermission("bharatcore.glow.color.*")) return true;
        }

        // Check explicit permission first
        if (!ci.permission().isEmpty() && player.hasPermission(ci.permission())) return true;
        // Check all [givepermission] nodes in the command list
        for (String cmd : ci.commands()) {
            if (cmd.toLowerCase().startsWith("[givepermission] ")) {
                String node = cmd.substring("[givepermission] ".length()).trim();
                if (player.hasPermission(node)) return true;
            }
        }
        return false;
    }

    private ItemStack buildItem(CoinShopItem ci, boolean owned, int dataIndex) {
        Material mat = Material.matchMaterial(ci.material().toUpperCase());
        if (mat == null) mat = Material.PAPER;

        String balStr = Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null
            ? PlaceholderAPI.setPlaceholders(player, "%bmc_coins%") : "?";

        List<String> lore = new ArrayList<>();

        if (ci.itemStack() != null && ci.itemStack().hasItemMeta() && ci.itemStack().getItemMeta().hasLore()) {
            List<String> originalLore = ci.itemStack().getItemMeta().getLore();
            if (originalLore != null) {
                lore.addAll(originalLore);
                lore.add(""); // Empty line separator
            }
        }

        for (String line : ci.description()) {
            lore.add(line.replace("{price}", String.valueOf(ci.price())));
        }
        lore.add("");

        if (owned) {
            lore.add("<success>✔ <white>Already Owned");
            lore.add("<dark_gray>◆ <gray>Coins: <warning>" + balStr);
        } else {
            lore.add("<#FFD300>₹ <white>Price: <#FFD300>" + ci.price() + " Coins");
            lore.add("<dark_gray>◆ <gray>Balance: <warning>" + balStr + " Coins");
            lore.add("");
            lore.add("<warning>‣ Click to Purchase");
        }

        ItemBuilder builder;
        if (ci.itemStack() != null) {
            builder = new ItemBuilder(ci.itemStack());
            builder.name(ci.name() + (owned ? " <success>[✔]" : " <error>[🔒]"));
        } else {
            builder = new ItemBuilder(mat)
                .name(ci.name() + (owned ? " <success>[✔]" : " <error>[🔒]"));
        }
        
        return builder
            .lore(lore)
            .persistentData("cs_item_index", PersistentDataType.INTEGER, dataIndex)
            .persistentData("cs_is_owned",   PersistentDataType.INTEGER, owned ? 1 : 0)
            .build();
    }

    // ── Click handling ────────────────────────────────────────────────────────

    @Override
    public Inventory getInventory() { return inventory; }

    @Override
    public void onClick(InventoryClickEvent event) {
        event.setCancelled(true);
        int slot = event.getSlot();

        if (slot == SLOT_RETURN) {
            SchedulerUtil.runSync(() -> new CoinShopMainMenu(player).open());
            return;
        }
        if (slot == SLOT_PREV && page > 1) {
            SchedulerUtil.runSync(() -> new CoinShopMenu(player, category, page - 1).open());
            return;
        }
        if (slot == SLOT_NEXT) {
            SchedulerUtil.runSync(() -> new CoinShopMenu(player, category, page + 1).open());
            return;
        }

        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || !clicked.hasItemMeta()) return;

        var pdc = clicked.getItemMeta().getPersistentDataContainer();
        Integer rawIndex = pdc.get(KEY_ITEM_INDEX, PersistentDataType.INTEGER);
        Integer rawOwned = pdc.get(KEY_IS_OWNED,   PersistentDataType.INTEGER);
        if (rawIndex == null) return;

        int startOffset = (page - 1) * ITEMS_PER_PAGE;
        int absoluteIndex = rawIndex; // stored as absolute index across all pages
        if (absoluteIndex < 0 || absoluteIndex >= items.size()) return;

        if (rawOwned != null && rawOwned == 1) {
            CC.send(player, "<success>✔ <white>You already own this!");
            player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
            return;
        }

        CoinShopItem item = items.get(absoluteIndex);

        // Double-check ownership in real-time (permission may have been granted meanwhile)
        if (isOwned(item)) {
            CC.send(player, "<success>✔ <white>You already own this!");
            SchedulerUtil.runSync(() -> new CoinShopMenu(player, category, page).open());
            return;
        }

        player.closeInventory();
        BharatCore.getInstance().getCoinShopManager().purchase(
            player, item,
            () -> SchedulerUtil.runSync(() -> new CoinShopMenu(player, category, page).open())
        );
    }

    private void openBedrockForm() {
        String formTitle = category.title()
            .replace(" ({page}/{max_page})", "")
            .replace(" {page}/{max_page}", "")
            .replace("{page}/{max_page}", "");
            
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(CC.toBedrock(formTitle).trim());

        String balStr = Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null
            ? PlaceholderAPI.setPlaceholders(player, "%bmc_coins%") : "?";

        form.content(CC.toBedrock("Balance: <warning>" + balStr + " Coins\n\nSelect an item to purchase:"));
        
        form.button(CC.toBedrock("<error>[<] BACK TO CATEGORIES"));

        for (CoinShopItem ci : items) {
            boolean owned = isOwned(ci);
            String coloredName = CC.toBedrock(ci.name());
            
            if (owned) {
                form.button(CC.toBedrock(coloredName + " <success>[✔]\n<neutral>Owned"));
            } else {
                form.button(CC.toBedrock(coloredName + "\n<primary>Price: " + ci.price() + " Coins"));
            }
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index == 0) {
                SchedulerUtil.runEntityTask(player, () -> new CoinShopMainMenu(player).open());
                return;
            }

            int itemIndex = index - 1;
            if (itemIndex >= items.size()) return;

            CoinShopItem item = items.get(itemIndex);

            if (isOwned(item)) {
                SchedulerUtil.runEntityTask(player, () -> {
                    CC.send(player, "<success>✔ <white>You already own this!");
                    player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
                    new CoinShopMenu(player, category, page).open();
                });
                return;
            }

            SchedulerUtil.runEntityTask(player, () -> {
                player.closeInventory();
                BharatCore.getInstance().getCoinShopManager().purchase(
                    player, item,
                    () -> SchedulerUtil.runEntityTask(player, () -> new CoinShopMenu(player, category, page).open())
                );
            });
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
    }
}
