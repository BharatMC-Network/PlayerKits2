package com.sryel.bharatcore.managers.skills;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.models.skills.StoredReward;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SkillRewardManager {

    private final BharatCore plugin;
    private final NamespacedKey pdcKey;
    private FileConfiguration rewardsConfig;
    private File rewardsFile;

    public SkillRewardManager(BharatCore plugin) {
        this.plugin = plugin;
        this.pdcKey = new NamespacedKey(plugin, "unclaimed_skill_rewards");
        loadConfig();
    }

    public void loadConfig() {
        rewardsFile = new File(plugin.getDataFolder(), "skills_rewards.yml");
        if (!rewardsFile.exists()) {
            plugin.saveResource("skills_rewards.yml", false);
        }
        rewardsConfig = YamlConfiguration.loadConfiguration(rewardsFile);
    }

    public FileConfiguration getRewardsConfig() {
        return rewardsConfig;
    }

    public List<StoredReward> getUnclaimedRewards(Player player) {
        List<StoredReward> list = new ArrayList<>();
        if (!player.getPersistentDataContainer().has(pdcKey, PersistentDataType.STRING)) {
            return list;
        }

        String raw = player.getPersistentDataContainer().get(pdcKey, PersistentDataType.STRING);
        if (raw == null || raw.isEmpty()) return list;

        String[] parts = raw.split("~");
        for (String p : parts) {
            StoredReward reward = StoredReward.fromString(p);
            if (reward != null) list.add(reward);
        }
        return list;
    }

    public void saveUnclaimedRewards(Player player, List<StoredReward> rewards) {
        if (rewards.isEmpty()) {
            player.getPersistentDataContainer().remove(pdcKey);
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (StoredReward r : rewards) {
            sb.append(r.toString()).append("~");
        }
        player.getPersistentDataContainer().set(pdcKey, PersistentDataType.STRING, sb.toString());
    }

    public void addReward(Player player, StoredReward reward) {
        List<StoredReward> rewards = getUnclaimedRewards(player);
        rewards.add(reward);
        saveUnclaimedRewards(player, rewards);
    }

    public void removeReward(Player player, UUID rewardId) {
        List<StoredReward> rewards = getUnclaimedRewards(player);
        rewards.removeIf(r -> r.getId().equals(rewardId));
        saveUnclaimedRewards(player, rewards);
    }

    public StoredReward getConfiguredReward(String skillName, int level) {
        ConfigurationSection section = rewardsConfig.getConfigurationSection("rewards." + skillName.toLowerCase() + "." + level);
        if (section == null) return null;

        String effectType = section.getString("effect", "HASTE");
        int amplifier = section.getInt("amplifier", 0);
        int durationSeconds = section.getInt("duration_seconds", 300);
        String customName = section.getString("name", skillName + " Level " + level + " Reward");

        return new StoredReward(
                UUID.randomUUID(),
                skillName,
                level,
                effectType,
                amplifier,
                durationSeconds,
                customName,
                System.currentTimeMillis()
        );
    }
}
