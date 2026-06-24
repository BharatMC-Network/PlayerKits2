package net.bharatmc.sync.utils;

import java.util.ArrayList;
import java.util.List;

/**
 * BharatMC Banner Utility for Minecraft Plugins
 * Creates beautiful console banners for plugin startup
 */
public class BharatMCBanner {
    
    private final String pluginName;
    private final String version;
    private final String mcVersion;
    private final String serverType;
    
    public BharatMCBanner(String pluginName, String version, String mcVersion, String serverType) {
        this.pluginName = pluginName;
        this.version = version;
        this.mcVersion = mcVersion;
        this.serverType = serverType;
    }
    
    /**
     * Display the main BharatMC banner
     */
    public void displayMainBanner() {
        List<String> banner = new ArrayList<>();
        banner.add("");
        banner.add("╔══════════════════════════════════════════════════════════════╗");
        banner.add("║                                                              ║");
        banner.add("║    ██████╗ ██╗  ██╗ █████╗ ██████╗  █████╗ ████████╗        ║");
        banner.add("║    ██╔══██╗██║  ██║██╔══██╗██╔══██╗██╔══██╗╚══██╔══╝        ║");
        banner.add("║    ██████╔╝███████║███████║██████╔╝███████║   ██║             ║");
        banner.add("║    ██╔══██╗██╔══██║██╔══██║██╔══██╗██╔══██║   ██║             ║");
        banner.add("║    ██████╔╝██║  ██║██║  ██║██║  ██║██║  ██║   ██║             ║");
        banner.add("║    ╚═════╝ ╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝╚═╝  ╚═╝   ╚═╝             ║");
        banner.add("║                                                              ║");
        banner.add("║                    ███╗   ███╗ ██████╗                      ║");
        banner.add("║                    ████╗ ████║██╔════╝                      ║");
        banner.add("║                    ██╔████╔██║██║                           ║");
        banner.add("║                    ██║╚██╔╝██║██║                           ║");
        banner.add("║                    ██║ ╚═╝ ██║╚██████╗                      ║");
        banner.add("║                    ╚═╝     ╚═╝ ╚═════╝                      ║");
        banner.add("║                                                              ║");
        banner.add("║                    🚀 " + String.format("%-22s", pluginName) + " 🚀                  ║");
        banner.add("║                                                              ║");
        banner.add("╚══════════════════════════════════════════════════════════════╝");
        banner.add("");
        
        for (String line : banner) {
            System.out.println(line);
        }
    }
    
    /**
     * Display version information banner
     */
    public void displayVersionBanner() {
        List<String> banner = new ArrayList<>();
        banner.add("╔══════════════════════════════════════════════════════════════╗");
        banner.add("║                    📊 VERSION INFORMATION 📊                ║");
        banner.add("╠══════════════════════════════════════════════════════════════╣");
        banner.add(String.format("║  🎯 Plugin Version: %-40s ║", version));
        banner.add(String.format("║  🖥️  Server Type: %-41s ║", serverType));
        banner.add(String.format("║  🎮 Minecraft Version: %-37s ║", mcVersion));
        banner.add(String.format("║  📅 Started: %-42s ║", java.time.LocalDateTime.now().toString()));
        banner.add("╚══════════════════════════════════════════════════════════════╝");
        banner.add("");
        
        for (String line : banner) {
            System.out.println(line);
        }
    }
    
    /**
     * Display startup progress banner
     */
    public void displayStartupBanner() {
        System.out.println("  [BharatMC] Initializing services...");
    }
    
    /**
     * Display completion banner
     */
    public void displayCompletionBanner() {
        System.out.println("  [BharatMC] " + pluginName + " is now READY.");
        System.out.println(" ");
    }
    
    /**
     * Display error banner
     */
    public void displayErrorBanner(String error) {
        System.err.println("  [BharatMC] ERROR: " + error);
    }
    
    /**
     * Display a custom message banner
     */
    public void displayMessageBanner(String title, String message) {
        System.out.println("  [BharatMC] " + title + ": " + message);
    }
    
    /**
     * Display a progress step
     */
    public void displayProgressStep(int step, int total, String message) {
        System.out.println(String.format("  [BharatMC] [%d/%d] %s", step, total, message));
    }
    
    /**
     * Display all banners in sequence
     */
    public void displayFullStartupSequence() {
        displayMainBanner();
        displayVersionBanner();
    }
    
    /**
     * Create a banner for Velocity plugin
     */
    public static BharatMCBanner forVelocity(String version, String mcVersion) {
        return new BharatMCBanner("Velocity Integration", version, mcVersion, "Velocity Proxy");
    }
    
    /**
     * Create a banner for Backend plugin
     */
    public static BharatMCBanner forBackend(String version, String mcVersion) {
        return new BharatMCBanner("Sync Backend", version, mcVersion, "Spigot/Paper");
    }
}
