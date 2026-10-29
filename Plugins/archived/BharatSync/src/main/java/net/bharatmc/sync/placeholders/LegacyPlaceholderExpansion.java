package net.bharatmc.sync.placeholders;

import net.bharatmc.sync.BharatSync;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;

public class LegacyPlaceholderExpansion extends PlaceholderExpansion {
    private final BharatSync plugin;
    private final ComprehensivePlaceholderExpansion delegate;

    public LegacyPlaceholderExpansion(BharatSync plugin, ComprehensivePlaceholderExpansion delegate) {
        this.plugin = plugin;
        this.delegate = delegate;
    }

    @Override
    public String getIdentifier() {
        return "bharatsync";
    }

    @Override
    public String getAuthor() {
        return "BharatMC";
    }

    @Override
    public String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(org.bukkit.entity.Player player, String params) {
        return onRequest((OfflinePlayer) player, params);
    }

    @Override
    public String onRequest(OfflinePlayer player, String params) {
        return delegate.onRequest(player, params);
    }
}
