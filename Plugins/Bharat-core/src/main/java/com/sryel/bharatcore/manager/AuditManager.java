package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

public class AuditManager {

    private final BharatCore plugin;
    private final File logFile;
    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    public AuditManager(BharatCore plugin) {
        this.plugin = plugin;
        this.logFile = new File(plugin.getDataFolder(), "logs/audit.log");
        ensureFileExists();
    }

    private void ensureFileExists() {
        File parent = logFile.getParentFile();
        if (!parent.exists()) parent.mkdirs();

        if (logFile.exists() && logFile.length() > 5 * 1024 * 1024) { // 5MB limit
            File oldFile = new File(parent, "audit-old.log");
            if (oldFile.exists()) oldFile.delete();
            logFile.renameTo(oldFile);
        }

        if (!logFile.exists()) {
            try {
                logFile.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().warning("Could not create audit.log file.");
            }
        }
    }

    public void log(CommandSender sender, String action, String details) {
        if (!plugin.isModuleEnabled("audit")) return;

        String name = (sender instanceof Player) ? sender.getName() : "CONSOLE";
        String uuid = (sender instanceof Player) ? ((Player) sender).getUniqueId().toString() : "00000000-0000-0000-0000-000000000000";
        
        String logLine = String.format("[%s] [%s | %s] %s: %s", 
                dateFormat.format(new Date()), 
                name, uuid, action, details);

        // Async write to file
        SchedulerUtil.runAsync(() -> {
            try (FileWriter fw = new FileWriter(logFile, true);
                 PrintWriter pw = new PrintWriter(fw)) {
                pw.println(logLine);
            } catch (IOException e) {
                plugin.getLogger().severe("Error writing to audit.log: " + e.getMessage());
            }
        });

        // Broadcast to online admins if configured
        if (plugin.getConfig().getBoolean("staff-settings.audit-broadcast", true)) {
            String detailsLower = details.toLowerCase();
            boolean isDangerous = detailsLower.contains(" /op ") || detailsLower.startsWith("/op ") ||
                                  detailsLower.contains(" /deop ") || detailsLower.startsWith("/deop ") ||
                                  detailsLower.contains(" /lp ") || detailsLower.startsWith("/lp ") ||
                                  detailsLower.contains(" /luckperms ") || detailsLower.startsWith("/luckperms ");
            String color = (action.equals("CONSOLE_CMD") || action.equals("PLAYER_CMD") || action.equals("OP_CMD")) && isDangerous
                           ? "&4&lALERT " : "<neutral>[<error>Audit<neutral>] ";
            
            net.kyori.adventure.text.Component broadcast = CC.parseMixed(color + "<neutral>" + name + " <highlight>" + action + " <neutral>" + details);
            for (Player p : Bukkit.getOnlinePlayers()) {
                if (p.hasPermission("bharatcore.audit.view")) {
                    p.sendMessage(broadcast);
                }
            }
        }
    }

    public void log(String action, String details) {
        log(Bukkit.getConsoleSender(), action, details);
    }
}
