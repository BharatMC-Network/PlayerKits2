package com.sryel.bmcorders.manager;

import com.sryel.bmcorders.BMCOrders;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;

public class OrderLogger {

    private final BMCOrders plugin;
    private final File logFile;
    private final SimpleDateFormat dateFormat;

    public OrderLogger(BMCOrders plugin) {
        this.plugin = plugin;
        File logsDir = new File(plugin.getDataFolder(), "logs");
        if (!logsDir.exists()) {
            logsDir.mkdirs();
        }
        this.logFile = new File(logsDir, "orders.log");
        this.dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    public synchronized void log(String message) {
        String timestamp = dateFormat.format(new Date());
        String entry = "[" + timestamp + "] " + message;
        
        plugin.getLogger().info("[Transaction] " + message);

        try (FileWriter fw = new FileWriter(logFile, true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(entry);
        } catch (IOException e) {
            plugin.getLogger().log(Level.SEVERE, "Could not write to orders.log file", e);
        }
    }
}
