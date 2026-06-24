package net.sryel.tempfly.manager;

import net.sryel.tempfly.TempFly;
import org.bukkit.Bukkit;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class LicenseManager {

    // BuiltByBit Placeholders (Filled automatically by BBB during download)
    private static final String USER_ID = "%%__USER__%%";
    private static final String RESOURCE_ID = "%%__RESOURCE__%%";
    private static final String NONCE = "%%__NONCE__%%";
    
    private static final String API_URL = "http://api.sryel.com/v1/verify"; // Update to your domain later
    private static final String PRODUCT = "Lands-Fly";

    private final TempFly plugin;
    private boolean validated = false;

    public LicenseManager(TempFly plugin) {
        this.plugin = plugin;
    }

    public void checkLicense() {
        Bukkit.getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                if (USER_ID.contains("%%")) {
                    plugin.getLogger().info("Licensed to: Dev Environment (Bypass Active)");
                    validated = true;
                    return;
                }

                // Get Server IP
                String ip = Bukkit.getIp().isEmpty() ? "127.0.0.1" : Bukkit.getIp();

                // Call Sryel API: /v1/verify?bbb_id=...&product=...&ip=...
                URL url = new URL(API_URL + "?bbb_id=" + USER_ID + "&product=" + PRODUCT + "&ip=" + ip);
                
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(5000);

                int responseCode = conn.getResponseCode();
                if (responseCode == 200) {
                    BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                    String res = in.readLine();
                    in.close();

                    if (res != null && res.contains("\"valid\":true")) {
                        validated = true;
                        plugin.getLogger().info("License validated! Welcome, " + USER_ID);
                    } else {
                        handleLicenseError("IP Mismatch or Invalid License. Reset at license.sryel.com");
                    }
                } else {
                    plugin.getLogger().warning("License server unreachable. Entering Soft-Fail.");
                    validated = true; 
                }
            } catch (Exception e) {
                plugin.getLogger().warning("License check error: " + e.getMessage());
                validated = true;
            }
        });
    }

    private void handleLicenseError(String reason) {
        Bukkit.getScheduler().runTask(plugin, () -> {
            plugin.getLogger().severe("========================================");
            plugin.getLogger().severe("          SRYEL STUDIOS - LICENSING");
            plugin.getLogger().severe("  Status: ACCESS DENIED");
            plugin.getLogger().severe("  Reason: " + reason);
            plugin.getLogger().severe("  Purchase: builtbybit.com");
            plugin.getLogger().severe("========================================");
            Bukkit.getPluginManager().disablePlugin(plugin);
        });
    }

    public boolean isValidated() {
        return validated;
    }
}
