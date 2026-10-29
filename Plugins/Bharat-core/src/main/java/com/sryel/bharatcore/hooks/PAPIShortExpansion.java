package com.sryel.bharatcore.hooks;

import com.sryel.bharatcore.BharatCore;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.YamlConfiguration;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Short-prefix PAPI expansion — use %bc_player%, %bc_player_name%, %bc_colored_name%
 */
public class PAPIShortExpansion extends PlaceholderExpansion {

    private final BharatCore plugin;

    public PAPIShortExpansion(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Override public boolean canRegister() { return true; }
    @Override public boolean persist() { return true; }
    @Override public @NotNull String getAuthor() { return "brdshado"; }
    @Override public @NotNull String getIdentifier() { return "bc"; }
    @Override public @NotNull String getVersion() { return plugin.getPluginMeta().getVersion(); }

    @Override
    public String onRequest(OfflinePlayer offlinePlayer, @NotNull String identifier) {
        if (offlinePlayer == null) return "";
        UUID uuid = offlinePlayer.getUniqueId();

        // %bc_player%, %bc_player_name%, %bc_colored_name% — all return colored name
        if (identifier.equalsIgnoreCase("player") || identifier.equalsIgnoreCase("player_name") || identifier.equalsIgnoreCase("colored_name")) {
            String nick = plugin.getNickManager().getNick(uuid);
            if (nick != null) return nick;

            if (!plugin.isModuleEnabled("namecolor")) return offlinePlayer.getName();
            
            String colorId = plugin.getNameColorManager().getEquipped(uuid);
            if (colorId == null) return offlinePlayer.getName();

            // Thread-safe permission check (Read-Only)
            if (offlinePlayer.isOnline() && offlinePlayer.getPlayer() != null && !offlinePlayer.getPlayer().hasPermission("bharatcore.namecolor." + colorId)) {
                return offlinePlayer.getName();
            }

            YamlConfiguration nCfg = plugin.getConfigManager().nameColorMenuConfig;
            String tag = nCfg.getString("name-colors." + colorId + ".tag-string", "");
            return !tag.isEmpty() ? tag + offlinePlayer.getName() : offlinePlayer.getName();
        }

        // %bc_coins%, %bc_balance%
        String lowerId = identifier.toLowerCase();
        if (lowerId.equals("coins") || lowerId.equals("balance") || lowerId.equals("amount")
                || lowerId.equals("coins_formatted") || lowerId.equals("balance_formatted")) {
            return new com.sryel.bharatcore.hooks.BMCPlaceholderExpansion(plugin, "bmc").onRequest(offlinePlayer, lowerId);
        }

        return null;
    }
}
