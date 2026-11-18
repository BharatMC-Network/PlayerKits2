package com.bharatmc.qr;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.map.MapView;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;
import java.util.List;

public class BharatQRPlugin extends JavaPlugin implements CommandExecutor, TabCompleter {

    @Override
    public void onEnable() {
        if (getCommand("qr") != null) {
            getCommand("qr").setExecutor(this);
            getCommand("qr").setTabCompleter(this);
        }
        getLogger().info("BharatQR has been enabled successfully!");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            sender.sendMessage("§e==== §6§lBharatMC QR Testing §e====");
            sender.sendMessage("§a/qr map [upi/discord/store] §7- §6Get a Map in your hand §a(100% instant phone scan!)");
            sender.sendMessage("§b/qr chat <upi/discord/store> §7- Send QR into chat");
            sender.sendMessage("§eQuick test: §f/qr map upi 199");
            return true;
        }

        String mode = "map"; // default to high-def map
        String target = args[0].toLowerCase();
        int startIndex = 1;

        if (target.equalsIgnoreCase("chat") || target.equalsIgnoreCase("map")) {
            mode = target;
            if (args.length > 1) {
                target = args[1].toLowerCase();
                startIndex = 2;
            } else {
                target = "upi";
            }
        }

        String targetPayload = "";
        String title = "BharatMC QR";
        String subtitle = "Scan with your phone";

        switch (target) {
            case "discord":
                targetPayload = "https://discord.gg/bharatmc";
                title = "BharatMC Discord";
                subtitle = "discord.gg/bharatmc";
                break;
            case "store":
                targetPayload = "https://store.bharatmc.com";
                title = "BharatMC Webstore";
                subtitle = "store.bharatmc.com";
                break;
            case "upi":
                String amount = (args.length > startIndex) ? args[startIndex] : "100";
                targetPayload = "upi://pay?pa=paytm@bharatmc&pn=BharatMC&am=" + amount + "&cu=INR&tn=BMC_ORDER";
                title = "Pay Rs." + amount + " (UPI)";
                subtitle = "GPay / PhonePe / Paytm";
                break;
            case "custom":
                if (args.length <= startIndex) {
                    sender.sendMessage("§cUsage: /qr " + mode + " custom <url or text>");
                    return true;
                }
                targetPayload = String.join(" ", Arrays.copyOfRange(args, startIndex, args.length));
                title = "Scan QR Code";
                subtitle = "Custom Link";
                break;
            default:
                // If user just typed "/qr upi 199" or "/qr discord"
                if (target.equals("upi") || target.equals("discord") || target.equals("store")) {
                    // handled above
                } else {
                    targetPayload = target;
                    title = "Scan QR Code";
                }
                break;
        }

        if (targetPayload.isEmpty()) {
            targetPayload = "https://bharatmc.com";
        }

        if (mode.equalsIgnoreCase("map")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("§cOnly in-game players can receive a QR Map!");
                return true;
            }
            Player player = (Player) sender;
            giveQRMap(player, targetPayload, title, subtitle);
            player.sendMessage("§a✔ §lQR Code Map placed in your off-hand! §7Look down & scan with your phone.");
            return true;
        } else {
            // Chat mode
            sender.sendMessage("");
            sender.sendMessage("§6§l" + title + " §7(" + subtitle + "):");
            List<String> qrLines = ChatQRGenerator.generateChatQR(targetPayload);
            for (String line : qrLines) {
                sender.sendMessage(line);
            }
            sender.sendMessage("§8Payload: §7" + targetPayload);
            sender.sendMessage("");
            return true;
        }
    }

    private void giveQRMap(Player player, String payload, String title, String subtitle) {
        MapView view = Bukkit.createMap(player.getWorld());
        view.getRenderers().forEach(view::removeRenderer);
        view.addRenderer(new QRMapRenderer(payload, title, subtitle));

        ItemStack mapItem = new ItemStack(Material.FILLED_MAP);
        MapMeta meta = (MapMeta) mapItem.getItemMeta();
        if (meta != null) {
            meta.setMapView(view);
            meta.setDisplayName("§a§l" + title + " §7(Scan to Pay)");
            meta.setLore(Arrays.asList(
                    "§7" + subtitle,
                    "§eHold in hand and point your phone camera"
            ));
            mapItem.setItemMeta(meta);
        }

        // Put in player's offhand (F key slot) so it displays large on screen without dropping current item
        player.getInventory().setItemInOffHand(mapItem);
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return Arrays.asList("map", "chat", "upi", "discord", "store", "custom");
        }
        if (args.length == 2) {
            if (args[0].equalsIgnoreCase("map") || args[0].equalsIgnoreCase("chat")) {
                return Arrays.asList("upi", "discord", "store", "custom");
            }
            if (args[0].equalsIgnoreCase("upi")) {
                return Arrays.asList("49", "99", "199", "499", "999");
            }
        }
        if (args.length == 3 && (args[1].equalsIgnoreCase("upi"))) {
            return Arrays.asList("49", "99", "199", "499", "999");
        }
        return List.of();
    }
}
