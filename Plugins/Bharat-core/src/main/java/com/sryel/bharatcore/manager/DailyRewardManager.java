package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.entity.Player;

import java.time.LocalDate;
import java.time.ZoneId;

public class DailyRewardManager {

    private final BharatCore plugin;

    public DailyRewardManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    private String getTodayString() {
        String tz = plugin.getConfig().getString("timezone", "Asia/Kolkata");
        try {
            return LocalDate.now(ZoneId.of(tz)).toString();
        } catch (Exception e) {
            return LocalDate.now(ZoneId.of("Asia/Kolkata")).toString();
        }
    }

    public boolean canClaim(Player player) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return false;
        
        String today = getTodayString();
        return !today.equals(profile.getLastClaimedDate());
    }

    public void checkAndGiveReward(Player player) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        String today = getTodayString();
        if (today.equals(profile.getLastClaimedDate())) {
            CC.send(player, "<error>✗ You already claimed your daily reward today! Next reward at 12 AM.");
            return;
        }

        double amount = plugin.getConfig().getDouble("shards-settings.daily-reward", 50.0);
        plugin.getShardsManager().addShards(player.getUniqueId(), amount);
        profile.setLastClaimedDate(today);

        CC.send(player, "<#7AFB00>✔ Claimed daily reward: <white>" + amount + " Shards!");
    }
}
