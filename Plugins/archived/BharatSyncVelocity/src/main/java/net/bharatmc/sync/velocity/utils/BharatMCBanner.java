package net.bharatmc.sync.velocity.utils;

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
        banner.add("║                    🚀 " + pluginName + " 🚀                   ║");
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
        List<String> banner = new ArrayList<>();
        banner.add("╔══════════════════════════════════════════════════════════════╗");
        banner.add("║                    🚀 STARTING " + pluginName + " 🚀                  ║");
        banner.add("╠══════════════════════════════════════════════════════════════╣");
        banner.add("║  🔄 Loading configuration files...                         ║");
        banner.add("║  🌐 Connecting to backend API...                           ║");
        banner.add("║  🔐 Initializing authentication...                          ║");
        banner.add("║  📊 Setting up command handlers...                        ║");
        banner.add("║  🎮 Registering event listeners...                       ║");
        banner.add("║  💾 Loading cache systems...                              ║");
        banner.add("║  🔍 Starting monitoring services...                      ║");
        banner.add("╚══════════════════════════════════════════════════════════════╝");
        banner.add("");
        
        for (String line : banner) {
            System.out.println(line);
        }
    }
    
    /**
     * Display completion banner
     */
    public void displayCompletionBanner() {
        List<String> banner = new ArrayList<>();
        banner.add("");
        banner.add("╔══════════════════════════════════════════════════════════════╗");
        banner.add("║                    ✅ " + pluginName + " READY ✅                     ║");
        banner.add("╠══════════════════════════════════════════════════════════════╣");
        banner.add("║  🎯 Plugin: ENABLED                                        ║");
        banner.add("║  🌐 Backend Connection: ACTIVE                              ║");
        banner.add("║  🔐 Authentication: ENABLED                                ║");
        banner.add("║  📊 Command System: READY                                  ║");
        banner.add("║  🎮 Event Listeners: ACTIVE                                ║");
        banner.add("║  💾 Cache System: LOADED                                   ║");
        banner.add("║  🔍 Monitoring: ENABLED                                    ║");
        banner.add("║                                                              ║");
        banner.add("║  🌟 " + pluginName + " is now ready for players!              ║");
        banner.add("║  🎉 All systems operational!                               ║");
        banner.add("╚══════════════════════════════════════════════════════════════╝");
        banner.add("");
        
        for (String line : banner) {
            System.out.println(line);
        }
    }
    
    /**
     * Display error banner
     */
    public void displayErrorBanner(String error) {
        List<String> banner = new ArrayList<>();
        banner.add("");
        banner.add("╔══════════════════════════════════════════════════════════════╗");
        banner.add("║                    ❌ STARTUP ERROR ❌                      ║");
        banner.add("╠══════════════════════════════════════════════════════════════╣");
        banner.add(String.format("║  Error: %-50s ║", error.length() > 50 ? error.substring(0, 47) + "..." : error));
        banner.add("║                                                              ║");
        banner.add("║  🔧 Please check the logs above for more details            ║");
        banner.add("║  📞 Contact support if the issue persists                   ║");
        banner.add("╚══════════════════════════════════════════════════════════════╝");
        banner.add("");
        
        for (String line : banner) {
            System.out.println(line);
        }
    }
    
    /**
     * Display a custom message banner
     */
    public void displayMessageBanner(String title, String message) {
        List<String> banner = new ArrayList<>();
        banner.add("");
        banner.add("╔══════════════════════════════════════════════════════════════╗");
        banner.add(String.format("║  %-58s ║", title));
        banner.add("╠══════════════════════════════════════════════════════════════╣");
        banner.add(String.format("║  %-58s ║", message));
        banner.add("╚══════════════════════════════════════════════════════════════╝");
        banner.add("");
        
        for (String line : banner) {
            System.out.println(line);
        }
    }
    
    /**
     * Display a progress step
     */
    public void displayProgressStep(int step, int total, String message) {
        int progress = Math.round((float) step / total * 100);
        int barLength = 30;
        int filledLength = Math.round((float) progress / 100 * barLength);
        
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < filledLength; i++) {
            bar.append("█");
        }
        for (int i = filledLength; i < barLength; i++) {
            bar.append("░");
        }
        
        System.out.println(String.format("🔄 [%d/%d] %s [%s] %d%%", step, total, message, bar.toString(), progress));
    }
    
    /**
     * Display all banners in sequence
     */
    public void displayFullStartupSequence() {
        displayMainBanner();
        displayVersionBanner();
        displayStartupBanner();
    }
    
    /**
     * Create a banner for Velocity plugin
     */
    public static BharatMCBanner forVelocity(String version, String mcVersion) {
        return new BharatMCBanner("BHARATMC VELOCITY", version, mcVersion, "Velocity Proxy");
    }
    
    /**
     * Create a banner for Backend plugin
     */
    public static BharatMCBanner forBackend(String version, String mcVersion) {
        return new BharatMCBanner("BHARATMC BACKEND", version, mcVersion, "Spigot/Paper");
    }
}
