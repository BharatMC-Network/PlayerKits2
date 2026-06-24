package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.entity.Player;

import java.time.LocalDate;

public class DailyRewardManager {

    private final BharatCore plugin;

    public DailyRewardManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    public void checkAndGiveReward(Player player) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        String today = LocalDate.now().toString();
        if (today.equals(profile.getLastClaimedDate())) {
            CC.send(player, "<red>✗ You already claimed your daily reward today!");
            return;
        }

        double amount = plugin.getConfig().getDouble("shards-settings.daily-reward", 50.0);
        plugin.getShardsManager().addShards(player.getUniqueId(), amount);
        profile.setLastClaimedDate(today);

        CC.send(player, "<#7AFB00>✔ Claimed daily reward: <white>" + amount + " Shards!");
    }
}
