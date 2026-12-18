package pk.ajneb97.managers;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.RegisteredServiceProvider;
import pk.ajneb97.PlayerKits2;

import java.lang.reflect.Method;
import java.util.UUID;

public class DependencyManager {

    private PlayerKits2 plugin;

    private boolean isPlaceholderAPI;
    private Economy vaultEconomy;
    private boolean isPaper;

    private boolean bharatCoreChecked;
    private Method getCombatManagerMethod;
    private Method isInCombatMethod;
    private Method getJailManagerMethod;
    private Method isJailedMethod;

    public DependencyManager(PlayerKits2 plugin){
        this.plugin = plugin;

        if(Bukkit.getServer().getPluginManager().getPlugin("PlaceholderAPI") != null){
            isPlaceholderAPI = true;
        }
        if(Bukkit.getServer().getPluginManager().getPlugin("Vault") != null){
            RegisteredServiceProvider<Economy> rsp = Bukkit.getServer().getServicesManager().getRegistration(Economy.class);
            if(rsp != null){
                vaultEconomy = rsp.getProvider();
            }
        }
        try{
            Class.forName("com.destroystokyo.paper.ParticleBuilder");
            isPaper = true;
        }catch(Exception e){

        }
    }

    public boolean isPlaceholderAPI() {
        return isPlaceholderAPI;
    }

    public Economy getVaultEconomy() {
        return vaultEconomy;
    }

    public boolean isPaper() {
        return isPaper;
    }

    private Plugin getBharatCore() {
        Plugin bharatCore = Bukkit.getServer().getPluginManager().getPlugin("Bharatcore");
        if (bharatCore == null || !bharatCore.isEnabled()) {
            return null;
        }
        if (!bharatCoreChecked) {
            bharatCoreChecked = true;
            try {
                Class<?> coreClass = bharatCore.getClass();
                getCombatManagerMethod = coreClass.getMethod("getCombatManager");
                getJailManagerMethod = coreClass.getMethod("getJailManager");
            } catch (Throwable ignored) {
            }
        }
        return bharatCore;
    }

    public boolean isPlayerInCombat(Player player) {
        if (player == null) return false;
        Plugin bharatCore = getBharatCore();
        if (bharatCore == null || getCombatManagerMethod == null) return false;
        try {
            Object combatManager = getCombatManagerMethod.invoke(bharatCore);
            if (combatManager == null) return false;
            if (isInCombatMethod == null) {
                isInCombatMethod = combatManager.getClass().getMethod("isInCombat", UUID.class);
            }
            Object result = isInCombatMethod.invoke(combatManager, player.getUniqueId());
            return Boolean.TRUE.equals(result);
        } catch (Throwable ignored) {
            return false;
        }
    }

    public boolean isPlayerJailed(Player player) {
        if (player == null) return false;
        Plugin bharatCore = getBharatCore();
        if (bharatCore == null || getJailManagerMethod == null) return false;
        try {
            Object jailManager = getJailManagerMethod.invoke(bharatCore);
            if (jailManager == null) return false;
            if (isJailedMethod == null) {
                isJailedMethod = jailManager.getClass().getMethod("isJailed", UUID.class);
            }
            Object result = isJailedMethod.invoke(jailManager, player.getUniqueId());
            return Boolean.TRUE.equals(result);
        } catch (Throwable ignored) {
            return false;
        }
    }
}
