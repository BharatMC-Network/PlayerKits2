package com.sryel.bharatcore.bounty.gui;

import com.sryel.bharatcore.bounty.BmcBountyPlugin;
import com.sryel.bharatcore.bounty.model.Bounty;
import com.sryel.bharatcore.bounty.model.ClaimRecord;
import com.sryel.bharatcore.bounty.model.HunterStats;
import com.sryel.bharatcore.bounty.service.BountyService;
import com.sryel.bharatcore.bounty.util.Items;
import com.sryel.bharatcore.bounty.util.Scheduler;
import com.sryel.bharatcore.bounty.util.Text;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import com.sryel.bharatcore.utils.FloodgateUtil;
import org.geysermc.cumulus.form.SimpleForm;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class GuiManager {
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MMM d, HH:mm").withZone(ZoneId.systemDefault());
    private final BmcBountyPlugin plugin;
    private final BountyService bountyService;

    public GuiManager(BmcBountyPlugin plugin, BountyService bountyService) {
        this.plugin = plugin;
        this.bountyService = bountyService;
    }

    public void openMain(Player player) {
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockMain(player);
            return;
        }
        BountyMenuHolder holder = new BountyMenuHolder(MenuType.MAIN, 0);
        Inventory inventory = Bukkit.createInventory(holder, 54, Text.color(plugin.getConfig().getString("gui.title", "&8BMC-Bounty")));
        holder.setInventory(inventory);
        decorate(inventory);
        inventory.setItem(10, Items.item(Material.GOLD_INGOT, "&6&lActive Bounties", List.of("&8Public hunt board", "&7Browse targets by highest reward.", "", "&eClick to open")));
        inventory.setItem(12, Items.item(Material.COMPASS, "&c&lNewest Contracts", List.of("&8Fresh targets", "&7View recently posted bounties.", "", "&eClick to open")));
        inventory.setItem(14, Items.item(Material.DIAMOND_SWORD, "&4&lTop Hunters", List.of("&8Leaderboard", "&7See the most profitable hunters.", "", "&eClick to open")));
        inventory.setItem(16, Items.item(Material.PLAYER_HEAD, "&a&lYour Profile", List.of("&8Stats", "&7Kills, streak, earnings, and best claim.", "", "&eClick to open")));
        inventory.setItem(22, Items.item(Material.NETHER_STAR, "&c&lSelf Bounty", List.of("&8Dare the server!", "&7Place a bounty on yourself.", "&7Your coords will be broadcast publicly!", "", "&eClick to place self bounty")));
        inventory.setItem(30, Items.item(Material.SPYGLASS, "&b&lSearch Player", List.of("&8Fast lookup", "&7Use &f/bounty search <player>&7.", "&7Shows active bounty details.")));
        inventory.setItem(32, Items.item(Material.CLOCK, "&5&lPersonal Contracts", List.of("&8Hitman missions", "&7Secret contracts are assigned automatically.", "&7Complete them before they expire.")));
        inventory.setItem(40, Items.item(Material.BOOK, "&7&lClaim History", List.of("&8Audit trail", "&7Use &f/bounty top &7for current leaders.")));
        player.openInventory(inventory);
        sound(player, Sound.BLOCK_ENDER_CHEST_OPEN);
    }

    public void openBounties(Player player, int page) {
        openBounties(player, page, MenuType.BOUNTIES_HIGHEST);
    }

    public void openNewestBounties(Player player, int page) {
        openBounties(player, page, MenuType.BOUNTIES_NEWEST);
    }

    private void openBounties(Player player, int page, MenuType type) {
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockBounties(player, page, type);
            return;
        }
        var future = type == MenuType.BOUNTIES_NEWEST ? bountyService.newestBounties(500) : bountyService.topBounties(500);
        future.thenAccept(bounties -> Scheduler.runTaskForEntity(plugin, player, () -> {
            BountyMenuHolder holder = new BountyMenuHolder(type, page);
            String label = type == MenuType.BOUNTIES_NEWEST ? "Newest" : "Highest";
            Inventory inventory = Bukkit.createInventory(holder, 54, Text.color("&8Bounties &7| &f" + label + " &7| &f" + (page + 1)));
            holder.setInventory(inventory);
            decorate(inventory);
            int start = page * 28;
            int index = 0;
            for (int slot : contentSlots()) {
                int dataIndex = start + index++;
                if (dataIndex >= bounties.size()) {
                    break;
                }
                Bounty bounty = bounties.get(dataIndex);
                int wanted = bountyService.wantedLevel(bounty.getAmount());
                OfflinePlayer target = Bukkit.getOfflinePlayer(bounty.getTargetId());
                inventory.setItem(slot, Items.head(target, "&c&l" + bounty.getTargetName(),
                        List.of("&8Status: &aActive",
                                "&7Reward: &6&l" + Text.money(bounty.getAmount()),
                                "&7Creator: &f" + value(bounty.getCreatorName()),
                                "&7Target Kills: &c" + bounty.getTargetKills(),
                                "&7Created: &f" + formatTime(bounty.getCreatedAt()),
                                "&7Wanted: &e" + wantedLabel(wanted),
                                "",
                                "&e/bounty track " + bounty.getTargetName())));
            }
            navigation(inventory, page, bounties.size(), type);
            player.openInventory(inventory);
            sound(player, Sound.UI_BUTTON_CLICK);
        }));
    }

    public void openSearch(Player player, OfflinePlayer target) {
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockSearch(player, target);
            return;
        }
        bountyService.bounty(target.getUniqueId()).thenAccept(optional -> Scheduler.runTaskForEntity(plugin, player, () -> {
            BountyMenuHolder holder = new BountyMenuHolder(MenuType.BOUNTIES_HIGHEST, 0);
            Inventory inventory = Bukkit.createInventory(holder, 27, Text.color("&8Bounty Search"));
            holder.setInventory(inventory);
            decorate(inventory);
            if (optional.isEmpty()) {
                inventory.setItem(13, Items.head(target, "&7&l" + BountyService.safeName(target),
                        List.of("&8Status: &cNo Active Bounty", "&7This player is not currently listed.")));
            } else {
                Bounty bounty = optional.get();
                inventory.setItem(13, Items.head(target, "&c&l" + bounty.getTargetName(),
                        List.of("&8Status: &aActive",
                                "&7Reward: &6&l" + Text.money(bounty.getAmount()),
                                "&7Creator: &f" + value(bounty.getCreatorName()),
                                "&7Created: &f" + formatTime(bounty.getCreatedAt()),
                                "&7Wanted: &e" + wantedLabel(bountyService.wantedLevel(bounty.getAmount())),
                                "",
                                "&e/bounty track " + bounty.getTargetName())));
            }
            player.openInventory(inventory);
            sound(player, Sound.UI_BUTTON_CLICK);
        }));
    }

    public void openHunters(Player player, int page) {
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockHunters(player, page);
            return;
        }
        bountyService.topHunters("earned", 500).thenAccept(stats -> Scheduler.runTaskForEntity(plugin, player, () -> {
            BountyMenuHolder holder = new BountyMenuHolder(MenuType.HUNTERS, page);
            Inventory inventory = Bukkit.createInventory(holder, 54, Text.color("&8Top Hunters &7| &6Page " + (page + 1)));
            holder.setInventory(inventory);
            decorate(inventory);
            int start = page * 28;
            int index = 0;
            for (int slot : contentSlots()) {
                int dataIndex = start + index++;
                if (dataIndex >= stats.size()) {
                    break;
                }
                HunterStats hunter = stats.get(dataIndex);
                inventory.setItem(slot, Items.item(Material.DIAMOND_SWORD, "&6#" + (dataIndex + 1) + " &e" + hunter.getPlayerName(),
                        List.of("&7Kills: &c" + hunter.getKills(),
                                "&7Current Streak: &a" + hunter.getStreak(),
                                "&7Best Streak: &b" + hunter.getBestStreak(),
                                "&7Earned: &6" + Text.money(hunter.getEarned()),
                                "&7Biggest Claim: &e" + Text.money(hunter.getBiggestClaim()))));
            }
            navigation(inventory, page, stats.size(), MenuType.HUNTERS);
            player.openInventory(inventory);
            sound(player, Sound.UI_BUTTON_CLICK);
        }));
    }

    public void openHistory(Player player, int page) {
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockHistory(player, page);
            return;
        }
        bountyService.recentClaims(500).thenAccept(claims -> Scheduler.runTaskForEntity(plugin, player, () -> {
            BountyMenuHolder holder = new BountyMenuHolder(MenuType.HISTORY, page);
            Inventory inventory = Bukkit.createInventory(holder, 54, Text.color("&8Claim History &7| &f" + (page + 1)));
            holder.setInventory(inventory);
            decorate(inventory);
            int start = page * 28;
            int index = 0;
            for (int slot : contentSlots()) {
                int dataIndex = start + index++;
                if (dataIndex >= claims.size()) {
                    break;
                }
                ClaimRecord claim = claims.get(dataIndex);
                inventory.setItem(slot, Items.item(Material.PAPER, "&c&l" + claim.targetName(),
                        List.of("&8Status: &7Claimed",
                                "&7Hunter: &f" + claim.killerName(),
                                "&7Reward: &6&l" + Text.money(claim.amount()),
                                "&7Claimed: &f" + formatTime(claim.createdAt()))));
            }
            navigation(inventory, page, claims.size(), MenuType.HISTORY);
            player.openInventory(inventory);
            sound(player, Sound.UI_BUTTON_CLICK);
        }));
    }

    public void openStats(Player player) {
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockStats(player);
            return;
        }
        bountyService.stats(player).thenAccept(stats -> Scheduler.runTaskForEntity(plugin, player, () -> {
            BountyMenuHolder holder = new BountyMenuHolder(MenuType.MAIN, 0);
            Inventory inventory = Bukkit.createInventory(holder, 27, Text.color("&8Your Bounty Stats"));
            holder.setInventory(inventory);
            decorate(inventory);
            inventory.setItem(13, Items.item(Material.PLAYER_HEAD, "&a&l" + player.getName(),
                    List.of("&7Kills: &c" + stats.getKills(),
                            "&7Streak: &a" + stats.getStreak(),
                            "&7Best Streak: &b" + stats.getBestStreak(),
                            "&7Earned: &6" + Text.money(stats.getEarned()),
                            "&7Biggest Claim: &e" + Text.money(stats.getBiggestClaim()))));
            player.openInventory(inventory);
            sound(player, Sound.UI_BUTTON_CLICK);
        }));
    }

    public void openSelfBountyMenu(Player player) {
        BountyMenuHolder holder = new BountyMenuHolder(MenuType.SELF_BOUNTY, 0);
        Inventory inventory = Bukkit.createInventory(holder, 27, Text.color("&c&lSelf Bounty &7| &8Select Amount"));
        holder.setInventory(inventory);
        decorate(inventory);

        inventory.setItem(10, Items.item(Material.GOLD_NUGGET, "&e&l$1,000", List.of("&7Place a $1,000 bounty on yourself.", "", "&eClick to place")));
        inventory.setItem(11, Items.item(Material.GOLD_INGOT, "&6&l$10,000", List.of("&7Place a $10,000 bounty on yourself.", "", "&eClick to place")));
        inventory.setItem(12, Items.item(Material.GOLD_BLOCK, "&6&l$50,000", List.of("&7Place a $50,000 bounty on yourself.", "", "&eClick to place")));
        inventory.setItem(13, Items.item(Material.DIAMOND, "&b&l$100,000", List.of("&7Place a $100,000 bounty on yourself.", "", "&eClick to place")));
        inventory.setItem(14, Items.item(Material.NETHERITE_INGOT, "&5&l$500,000", List.of("&7Place a $500,000 bounty on yourself.", "", "&eClick to place")));
        inventory.setItem(15, Items.item(Material.NETHER_STAR, "&4&l$1,000,000", List.of("&7Place a $1,000,000 bounty on yourself.", "", "&eClick to place")));
        inventory.setItem(16, Items.item(Material.PAPER, "&a&lCustom Amount", List.of("&7Use command: &e/bounty self <amount>", "", "&7Example: &f/bounty self 250k")));

        inventory.setItem(22, Items.item(Material.BARRIER, "&c&lBack to Main Menu", List.of("&7Return to hunt board.")));
        player.openInventory(inventory);
        sound(player, Sound.UI_BUTTON_CLICK);
    }

    public void openAdmin(Player player) {
        BountyMenuHolder holder = new BountyMenuHolder(MenuType.ADMIN, 0);
        Inventory inventory = Bukkit.createInventory(holder, 27, Text.color("&4BMC-Bounty Admin"));
        holder.setInventory(inventory);
        decorate(inventory);
        inventory.setItem(11, Items.item(Material.REDSTONE_BLOCK, "&c&lRemove Bounty", List.of("&7Use &e/bounty remove <player>")));
        inventory.setItem(13, Items.item(Material.EMERALD_BLOCK, "&a&lAdd Bounty", List.of("&7Use &e/bounty add <player> <amount>")));
        inventory.setItem(15, Items.item(Material.BOOK, "&e&lInspect Player", List.of("&7Use &e/bounty inspect <player>")));
        player.openInventory(inventory);
        sound(player, Sound.BLOCK_ENDER_CHEST_OPEN);
    }

    public void handleClick(Player player, BountyMenuHolder holder, int slot) {
        if (holder.type() == MenuType.MAIN) {
            switch (slot) {
                case 10 -> openBounties(player, 0);
                case 12 -> openNewestBounties(player, 0);
                case 14 -> openHunters(player, 0);
                case 16 -> openStats(player);
                case 22 -> openSelfBountyMenu(player);
                case 30 -> player.sendMessage(Text.color("&6&lBMC-Bounty &8» &7Search with &f/bounty search <player>&7."));
                case 32 -> player.sendMessage(Text.color("&6&lBMC-Bounty &8» &eContracts are assigned automatically when targets are available."));
                case 40 -> openHistory(player, 0);
                default -> sound(player, Sound.UI_BUTTON_CLICK);
            }
            return;
        }
        if (holder.type() == MenuType.SELF_BOUNTY) {
            switch (slot) {
                case 10 -> { player.closeInventory(); bountyService.addSelfBounty(player, 1_000.0); }
                case 11 -> { player.closeInventory(); bountyService.addSelfBounty(player, 10_000.0); }
                case 12 -> { player.closeInventory(); bountyService.addSelfBounty(player, 50_000.0); }
                case 13 -> { player.closeInventory(); bountyService.addSelfBounty(player, 100_000.0); }
                case 14 -> { player.closeInventory(); bountyService.addSelfBounty(player, 500_000.0); }
                case 15 -> { player.closeInventory(); bountyService.addSelfBounty(player, 1_000_000.0); }
                case 16 -> {
                    player.closeInventory();
                    player.sendMessage(Text.color("&6&lBMC-Bounty &8» &7Use command: &e/bounty self <amount>&7 to place custom self bounty."));
                }
                case 22 -> openMain(player);
                default -> sound(player, Sound.UI_BUTTON_CLICK);
            }
            return;
        }
        if (slot == 45 && holder.page() > 0) {
            reopenPaged(player, holder.type(), holder.page() - 1);
        } else if (slot == 47 && isBountyPage(holder.type())) {
            openBounties(player, 0);
        } else if (slot == 53) {
            reopenPaged(player, holder.type(), holder.page() + 1);
        } else if (slot == 49) {
            openMain(player);
        } else if (slot == 51 && isBountyPage(holder.type())) {
            openNewestBounties(player, 0);
        } else {
            sound(player, Sound.UI_BUTTON_CLICK);
        }
    }

    private void reopenPaged(Player player, MenuType type, int page) {
        if (type == MenuType.BOUNTIES_HIGHEST) {
            openBounties(player, page);
        } else if (type == MenuType.BOUNTIES_NEWEST) {
            openNewestBounties(player, page);
        } else if (type == MenuType.HUNTERS) {
            openHunters(player, page);
        } else if (type == MenuType.HISTORY) {
            openHistory(player, page);
        }
    }

    private void decorate(Inventory inventory) {
        Material accent = material(plugin.getConfig().getString("gui.accent", "GRAY_STAINED_GLASS_PANE"), Material.GRAY_STAINED_GLASS_PANE);
        ItemStack border = Items.item(accent, " ", List.of());
        for (int i = 0; i < inventory.getSize(); i++) {
            if (i < 9 || i >= inventory.getSize() - 9) {
                inventory.setItem(i, border);
            }
        }
        if (inventory.getSize() >= 54) {
            inventory.setItem(49, Items.item(Material.NETHER_STAR, "&f&lHome", List.of("&7Return to main menu")));
        }
    }

    private void navigation(Inventory inventory, int page, int total, MenuType type) {
        inventory.setItem(45, Items.item(Material.ARROW, "&fPrevious Page", List.of("&7Go back")));
        if (isBountyPage(type)) {
            inventory.setItem(47, Items.item(Material.GOLD_INGOT, "&6Sort: Highest", List.of("&7Order by largest reward")));
            inventory.setItem(51, Items.item(Material.CLOCK, "&fSort: Newest", List.of("&7Order by recently updated")));
        }
        if ((page + 1) * 28 < total) {
            inventory.setItem(53, Items.item(Material.ARROW, "&fNext Page", List.of("&7Keep browsing")));
        }
        inventory.setItem(49, Items.item(Material.NETHER_STAR, "&f&lHome", List.of("&7Return to main menu")));
    }

    private List<Integer> contentSlots() {
        List<Integer> slots = new ArrayList<>();
        for (int row = 1; row <= 4; row++) {
            for (int col = 1; col <= 7; col++) {
                slots.add(row * 9 + col);
            }
        }
        return slots;
    }

    private Material material(String name, Material fallback) {
        Material material = Material.matchMaterial(name == null ? "" : name);
        return material == null ? fallback : material;
    }

    private String wantedStars(int level) {
        return level <= 0 ? "None" : "*".repeat(Math.min(5, level));
    }

    private boolean isBountyPage(MenuType type) {
        return type == MenuType.BOUNTIES_HIGHEST || type == MenuType.BOUNTIES_NEWEST;
    }

    private String wantedLabel(int level) {
        return level <= 0 ? "None" : "Wanted " + level + " " + wantedStars(level);
    }

    private String formatTime(long millis) {
        if (millis <= 0L) {
            return "Unknown";
        }
        return DATE_FORMAT.format(Instant.ofEpochMilli(millis));
    }

    private String value(String input) {
        return input == null || input.isBlank() ? "Unknown" : input;
    }

    private void sound(Player player, Sound sound) {
        if (plugin.getConfig().getBoolean("gui.sounds", true)) {
            player.playSound(player.getLocation(), sound, 0.6f, 1.1f);
        }
    }

    private void openBedrockMain(Player player) {
        SimpleForm.Builder form = SimpleForm.builder()
            .title("BMC-Bounty")
            .content("Select an option:")
            .button("Active Bounties\nPublic hunt board")
            .button("Newest Contracts\nFresh targets")
            .button("Top Hunters\nLeaderboard")
            .button("Your Profile\nStats")
            .button("Self Bounty\nDare the server!")
            .button("Search Player\nFast lookup")
            .button("Personal Contracts\nHitman missions")
            .button("Claim History\nAudit trail");

        form.validResultHandler((f, response) -> {
            switch (response.clickedButtonId()) {
                case 0 -> openBounties(player, 0, MenuType.BOUNTIES_HIGHEST);
                case 1 -> openBounties(player, 0, MenuType.BOUNTIES_NEWEST);
                case 2 -> openHunters(player, 0);
                case 3 -> openStats(player);
                case 4 -> openBedrockSelfBounty(player);
                case 5 -> player.performCommand("bounty search");
                case 6 -> player.sendMessage(Text.color("&6&lBMC-Bounty &8» &eContracts are assigned automatically when targets are available."));
                case 7 -> openHistory(player, 0);
            }
        });

        FloodgateUtil.sendForm(player, form.build());
    }

    private void openBedrockBounties(Player player, int page, MenuType type) {
        var future = type == MenuType.BOUNTIES_NEWEST ? bountyService.newestBounties(500) : bountyService.topBounties(500);
        future.thenAccept(bounties -> Scheduler.runTaskForEntity(plugin, player, () -> {
            SimpleForm.Builder form = SimpleForm.builder()
                .title("Bounties | " + (type == MenuType.BOUNTIES_NEWEST ? "Newest" : "Highest"))
                .content("Page " + (page + 1) + " | Select a bounty to track:");

            int start = page * 28;
            List<Bounty> thisPage = new ArrayList<>();
            for (int i = 0; i < 28 && (start + i) < bounties.size(); i++) {
                Bounty b = bounties.get(start + i);
                thisPage.add(b);
                form.button(b.getTargetName() + "\nReward: " + Text.money(b.getAmount()));
            }

            if (page > 0) form.button("<< Previous Page");
            if (start + 28 < bounties.size()) form.button("Next Page >>");
            form.button("Close");

            form.validResultHandler((f, response) -> {
                int index = response.clickedButtonId();
                if (index < thisPage.size()) {
                    player.performCommand("bounty track " + thisPage.get(index).getTargetName());
                } else if (response.clickedButton().text().contains("Previous Page")) {
                    openBounties(player, page - 1, type);
                } else if (response.clickedButton().text().contains("Next Page")) {
                    openBounties(player, page + 1, type);
                }
            });

            FloodgateUtil.sendForm(player, form.build());
        }));
    }

    private void openBedrockSearch(Player player, OfflinePlayer target) {
        bountyService.bounty(target.getUniqueId()).thenAccept(optional -> Scheduler.runTaskForEntity(plugin, player, () -> {
            org.geysermc.cumulus.form.ModalForm.Builder form = org.geysermc.cumulus.form.ModalForm.builder()
                .title("Bounty Search");

            if (optional.isEmpty()) {
                form.content("Player: " + BountyService.safeName(target) + "\n\nStatus: No Active Bounty\nThis player is not currently listed.");
                form.button1("Close").button2("Close");
            } else {
                Bounty bounty = optional.get();
                form.content("Player: " + bounty.getTargetName() + "\n\nReward: " + Text.money(bounty.getAmount()) + "\nCreator: " + value(bounty.getCreatorName()) + "\nWanted: " + wantedLabel(bountyService.wantedLevel(bounty.getAmount())));
                form.button1("Track").button2("Close");
                form.validResultHandler((f, response) -> {
                    if (response.clickedFirst()) {
                        player.performCommand("bounty track " + bounty.getTargetName());
                    }
                });
            }
            if (optional.isEmpty()) {
                form.validResultHandler((f, response) -> {});
            }

            FloodgateUtil.sendForm(player, form.build());
        }));
    }

    private void openBedrockHunters(Player player, int page) {
        bountyService.topHunters("earned", 500).thenAccept(stats -> Scheduler.runTaskForEntity(plugin, player, () -> {
            SimpleForm.Builder form = SimpleForm.builder()
                .title("Top Hunters | Page " + (page + 1))
                .content("Most profitable hunters:");

            int start = page * 28;
            List<HunterStats> thisPage = new ArrayList<>();
            for (int i = 0; i < 28 && (start + i) < stats.size(); i++) {
                HunterStats s = stats.get(start + i);
                thisPage.add(s);
                form.button("#" + (start + i + 1) + " " + s.getPlayerName() + "\nEarned: " + Text.money(s.getEarned()));
            }

            if (page > 0) form.button("<< Previous Page");
            if (start + 28 < stats.size()) form.button("Next Page >>");
            form.button("Close");

            form.validResultHandler((f, response) -> {
                if (response.clickedButton().text().contains("Previous Page")) {
                    openHunters(player, page - 1);
                } else if (response.clickedButton().text().contains("Next Page")) {
                    openHunters(player, page + 1);
                }
            });

            FloodgateUtil.sendForm(player, form.build());
        }));
    }

    private void openBedrockHistory(Player player, int page) {
        bountyService.recentClaims(500).thenAccept(claims -> Scheduler.runTaskForEntity(plugin, player, () -> {
            SimpleForm.Builder form = SimpleForm.builder()
                .title("Claim History | Page " + (page + 1))
                .content("Recent bounty claims:");

            int start = page * 28;
            List<ClaimRecord> thisPage = new ArrayList<>();
            for (int i = 0; i < 28 && (start + i) < claims.size(); i++) {
                ClaimRecord c = claims.get(start + i);
                thisPage.add(c);
                form.button(c.targetName() + "\nClaimed by " + c.killerName() + " (" + Text.money(c.amount()) + ")");
            }

            if (page > 0) form.button("<< Previous Page");
            if (start + 28 < claims.size()) form.button("Next Page >>");
            form.button("Close");

            form.validResultHandler((f, response) -> {
                if (response.clickedButton().text().contains("Previous Page")) {
                    openHistory(player, page - 1);
                } else if (response.clickedButton().text().contains("Next Page")) {
                    openHistory(player, page + 1);
                }
            });

            FloodgateUtil.sendForm(player, form.build());
        }));
    }

    private void openBedrockStats(Player player) {
        bountyService.stats(player).thenAccept(stats -> Scheduler.runTaskForEntity(plugin, player, () -> {
            org.geysermc.cumulus.form.ModalForm.Builder form = org.geysermc.cumulus.form.ModalForm.builder()
                .title("Your Bounty Stats")
                .content("Kills: " + stats.getKills() + "\nStreak: " + stats.getStreak() + "\nBest Streak: " + stats.getBestStreak() + "\nEarned: " + Text.money(stats.getEarned()) + "\nBiggest Claim: " + Text.money(stats.getBiggestClaim()))
                .button1("Close").button2("Close");

            form.validResultHandler((f, response) -> {});

            FloodgateUtil.sendForm(player, form.build());
        }));
    }

    private void openBedrockSelfBounty(Player player) {
        SimpleForm.Builder form = SimpleForm.builder()
            .title("Self Bounty")
            .content("Place a bounty on yourself!\nYour coordinates will be broadcast until you die.")
            .button("$1,000")
            .button("$10,000")
            .button("$50,000")
            .button("$100,000")
            .button("$500,000")
            .button("$1,000,000")
            .button("Cancel");

        form.validResultHandler((f, response) -> {
            switch (response.clickedButtonId()) {
                case 0 -> bountyService.addSelfBounty(player, 1_000.0);
                case 1 -> bountyService.addSelfBounty(player, 10_000.0);
                case 2 -> bountyService.addSelfBounty(player, 50_000.0);
                case 3 -> bountyService.addSelfBounty(player, 100_000.0);
                case 4 -> bountyService.addSelfBounty(player, 500_000.0);
                case 5 -> bountyService.addSelfBounty(player, 1_000_000.0);
            }
        });

        FloodgateUtil.sendForm(player, form.build());
    }
}
