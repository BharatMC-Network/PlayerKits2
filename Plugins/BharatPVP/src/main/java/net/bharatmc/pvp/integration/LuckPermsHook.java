package net.bharatmc.pvp.integration;

import net.bharatmc.pvp.BharatPVP;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.types.PrefixNode;
import org.bukkit.entity.Player;

import java.util.Optional;

public class LuckPermsHook {

    private final BharatPVP plugin;

    public LuckPermsHook(BharatPVP plugin) {
        this.plugin = plugin;
    }

    public String getPrefix(Player player) {
        LuckPerms lp = LuckPermsProvider.get();
        User user = lp.getUserManager().getUser(player.getUniqueId());
        if (user == null) return "";
        
        // Use practice-specific context if possible, otherwise global
        String prefix = user.getCachedData().getMetaData().getPrefix();
        return prefix != null ? prefix : "";
    }

    public boolean hasRank(Player player, String rank) {
        return player.hasPermission("group." + rank.toLowerCase());
    }
}
