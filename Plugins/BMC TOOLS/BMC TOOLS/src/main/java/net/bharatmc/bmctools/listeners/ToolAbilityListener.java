package net.bharatmc.bmctools.listeners;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import net.bharatmc.bmctools.BMCToolsPlugin;
import net.bharatmc.bmctools.items.CustomItemService;
import net.bharatmc.bmctools.items.ToolType;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Ageable;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

public final class ToolAbilityListener implements Listener {
    private static final BlockFace[] FACES = new BlockFace[] {
            BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST, BlockFace.UP, BlockFace.DOWN
    };

    private final BMCToolsPlugin plugin;
    private final CustomItemService itemService;
    private final Map<UUID, BlockFace> lastFaces = new HashMap<UUID, BlockFace>();
    private final Set<String> syntheticBreaks = new HashSet<String>();

    public ToolAbilityListener(BMCToolsPlugin plugin, CustomItemService itemService) {
        this.plugin = plugin;
        this.itemService = itemService;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onInteract(PlayerInteractEvent event) {
        if (event.getHand() != null && event.getHand() != EquipmentSlot.HAND) {
            return;
        }

        Player player = event.getPlayer();
        ItemStack item = event.getItem();
        ToolType type = itemService.getToolType(item);
        if (type == null) {
            return;
        }
        if (itemService.consumeIfExpired(player, item)) {
            event.setCancelled(true);
            return;
        }

        if (event.getAction() == Action.LEFT_CLICK_BLOCK && event.getClickedBlock() != null) {
            lastFaces.put(player.getUniqueId(), event.getBlockFace());
            if (type == ToolType.CULTIVATOR_HOE) {
                handleCropHarvest(event, player, item, event.getClickedBlock());
            }
            return;
        }

        if (event.getAction() == Action.RIGHT_CLICK_BLOCK && type == ToolType.CULTIVATOR_HOE && event.getClickedBlock() != null) {
            handleCultivate(event, player, item, event.getClickedBlock());
            return;
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onBlockBreak(BlockBreakEvent event) {
        Player player = event.getPlayer();
        ItemStack tool = player.getInventory().getItemInMainHand();
        ToolType type = itemService.getToolType(tool);
        if (type == null || itemService.consumeIfExpired(player, tool)) {
            return;
        }

        String key = key(event.getBlock());
        if (syntheticBreaks.contains(key)) {
            return;
        }

        if (type == ToolType.HYPER_PICKAXE) {
            breakHyperBlocks(player, tool, event.getBlock(), lastFaces.get(player.getUniqueId()));
        } else if (type == ToolType.LUMBERJACK_AXE && isLog(event.getBlock().getType())) {
            breakTree(player, tool, event.getBlock());
        }
    }

    private void breakHyperBlocks(Player player, ItemStack tool, Block origin, BlockFace face) {
        if (face == null) {
            face = BlockFace.UP;
        }
        int broken = 0;
        for (Block block : plane(origin, face)) {
            if (block.equals(origin) || !canAbilityBreak(block)) {
                continue;
            }
            if (breakWithProtection(player, block, tool)) {
                broken++;
            }
        }
        itemService.damageTool(player, tool, broken);
    }

    private List<Block> plane(Block origin, BlockFace face) {
        List<Block> blocks = new ArrayList<Block>(8);
        for (int a = -1; a <= 1; a++) {
            for (int b = -1; b <= 1; b++) {
                if (a == 0 && b == 0) {
                    continue;
                }
                if (face == BlockFace.UP || face == BlockFace.DOWN) {
                    blocks.add(origin.getRelative(a, 0, b));
                } else if (face == BlockFace.NORTH || face == BlockFace.SOUTH) {
                    blocks.add(origin.getRelative(a, b, 0));
                } else {
                    blocks.add(origin.getRelative(0, a, b));
                }
            }
        }
        return blocks;
    }

    private void breakTree(Player player, ItemStack tool, Block origin) {
        int max = Math.max(1, plugin.getConfig().getInt("Lumberjack_Axe.Max_Tree_Blocks", 150));
        Set<String> visited = new HashSet<String>();
        Queue<Block> queue = new ArrayDeque<Block>();
        List<Block> logs = new ArrayList<Block>();
        queue.add(origin);
        visited.add(key(origin));

        while (!queue.isEmpty() && logs.size() < max) {
            Block block = queue.poll();
            if (!isLog(block.getType())) {
                continue;
            }
            logs.add(block);
            for (BlockFace face : FACES) {
                Block relative = block.getRelative(face);
                String relativeKey = key(relative);
                if (!visited.contains(relativeKey) && isLog(relative.getType())) {
                    visited.add(relativeKey);
                    queue.add(relative);
                }
            }
        }

        int broken = 0;
        for (Block log : logs) {
            if (log.equals(origin) || !canAbilityBreak(log)) {
                continue;
            }
            if (breakWithProtection(player, log, tool)) {
                broken++;
            }
        }
        itemService.damageTool(player, tool, broken);
    }

    private void handleCultivate(PlayerInteractEvent event, Player player, ItemStack tool, Block clicked) {
        if (event.isCancelled()) {
            return;
        }
        event.setCancelled(true);
        Material seed = seedInHands(player);
        int changed = 0;
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                Block soil = clicked.getRelative(x, 0, z);
                if (canTill(soil) && soil.getRelative(BlockFace.UP).getType() == Material.AIR) {
                    soil.setType(Material.FARMLAND);
                    changed++;
                }
                Block above = soil.getRelative(BlockFace.UP);
                Material crop = seed == null ? null : cropForSeed(seed);
                if (crop != null && soil.getType() == Material.FARMLAND && above.getType() == Material.AIR && removeOne(player, seed)) {
                    above.setType(crop);
                    changed++;
                }
            }
        }
        if (changed > 0) {
            itemService.damageTool(player, tool, 1);
            player.playSound(player.getLocation(), Sound.ITEM_HOE_TILL, 0.8F, 1.2F);
        }
    }

    private void handleCropHarvest(PlayerInteractEvent event, Player player, ItemStack tool, Block clicked) {
        if (event.isCancelled()) {
            return;
        }
        boolean any = false;
        for (int x = -1; x <= 1; x++) {
            for (int z = -1; z <= 1; z++) {
                Block crop = clicked.getRelative(x, 0, z);
                if (!isFullyGrownCrop(crop)) {
                    continue;
                }
                Material cropType = crop.getType();
                if (breakWithProtection(player, crop, tool)) {
                    any = true;
                    replant(player, crop, cropType);
                }
            }
        }
        if (any) {
            event.setCancelled(true);
            itemService.damageTool(player, tool, 1);
        }
    }

    private boolean breakWithProtection(Player player, Block block, ItemStack tool) {
        String key = key(block);
        syntheticBreaks.add(key);
        try {
            BlockBreakEvent breakEvent = new BlockBreakEvent(block, player);
            Bukkit.getPluginManager().callEvent(breakEvent);
            if (breakEvent.isCancelled() || !canAbilityBreak(block)) {
                return false;
            }
            return block.breakNaturally(tool);
        } finally {
            syntheticBreaks.remove(key);
        }
    }

    private boolean isFullyGrownCrop(Block block) {
        if (!(block.getBlockData() instanceof Ageable)) {
            return false;
        }
        Ageable ageable = (Ageable) block.getBlockData();
        return cropForSeed(seedForCrop(block.getType())) != null && ageable.getAge() >= ageable.getMaximumAge();
    }

    private void replant(Player player, Block cropBlock, Material cropType) {
        Material seed = seedForCrop(cropType);
        if (seed == null || !removeOne(player, seed)) {
            return;
        }
        cropBlock.setType(cropType);
        if (cropBlock.getBlockData() instanceof Ageable) {
            Ageable ageable = (Ageable) cropBlock.getBlockData();
            ageable.setAge(0);
            cropBlock.setBlockData(ageable);
        }
    }

    private boolean removeOne(Player player, Material material) {
        ItemStack offhand = player.getInventory().getItemInOffHand();
        if (offhand != null && offhand.getType() == material && offhand.getAmount() > 0) {
            offhand.setAmount(offhand.getAmount() - 1);
            return true;
        }
        for (ItemStack stack : player.getInventory().getContents()) {
            if (stack != null && stack.getType() == material && stack.getAmount() > 0) {
                stack.setAmount(stack.getAmount() - 1);
                return true;
            }
        }
        return false;
    }

    private Material seedInHands(Player player) {
        Material offhand = player.getInventory().getItemInOffHand().getType();
        if (cropForSeed(offhand) != null) {
            return offhand;
        }
        Material mainHand = player.getInventory().getItemInMainHand().getType();
        return cropForSeed(mainHand) == null ? null : mainHand;
    }

    private boolean canTill(Block block) {
        Material type = block.getType();
        return type == Material.GRASS_BLOCK || type == Material.DIRT || type == Material.COARSE_DIRT || type == Material.PODZOL;
    }

    private Material cropForSeed(Material seed) {
        if (seed == Material.WHEAT_SEEDS) {
            return Material.WHEAT;
        }
        if (seed == Material.CARROT) {
            return Material.CARROTS;
        }
        if (seed == Material.POTATO) {
            return Material.POTATOES;
        }
        if (seed == Material.BEETROOT_SEEDS) {
            return Material.BEETROOTS;
        }
        if (seed == Material.NETHER_WART) {
            return Material.NETHER_WART;
        }
        return null;
    }

    private Material seedForCrop(Material crop) {
        if (crop == Material.WHEAT) {
            return Material.WHEAT_SEEDS;
        }
        if (crop == Material.CARROTS) {
            return Material.CARROT;
        }
        if (crop == Material.POTATOES) {
            return Material.POTATO;
        }
        if (crop == Material.BEETROOTS) {
            return Material.BEETROOT_SEEDS;
        }
        if (crop == Material.NETHER_WART) {
            return Material.NETHER_WART;
        }
        return null;
    }

    private boolean isLog(Material material) {
        String name = material.name();
        return name.endsWith("_LOG") || name.endsWith("_STEM") || name.endsWith("_HYPHAE");
    }

    private boolean canAbilityBreak(Block block) {
        Material type = block.getType();
        if (type == Material.AIR || type == Material.BEDROCK || type == Material.BARRIER || type == Material.END_PORTAL_FRAME
                || type == Material.END_PORTAL || type == Material.NETHER_PORTAL || type == Material.COMMAND_BLOCK
                || type == Material.CHAIN_COMMAND_BLOCK || type == Material.REPEATING_COMMAND_BLOCK) {
            return false;
        }
        String name = type.name();
        return !name.contains("SHULKER_BOX") && !name.contains("CHEST") && !name.contains("BARREL")
                && !name.contains("HOPPER") && !name.contains("DISPENSER") && !name.contains("DROPPER")
                && !name.contains("FURNACE") && !name.contains("BREWING_STAND");
    }

    private String key(Block block) {
        Location location = block.getLocation();
        return location.getWorld().getUID() + ":" + location.getBlockX() + ":" + location.getBlockY() + ":" + location.getBlockZ();
    }
}
