package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.models.skills.StoredReward;
import dev.aurelium.auraskills.api.event.skill.SkillLevelUpEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public class AuraSkillsListener implements Listener {

    private final BharatCore plugin;

    public AuraSkillsListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onSkillLevelUp(SkillLevelUpEvent event) {
        Player player = event.getPlayer();
        String skillName = event.getSkill().name();
        int newLevel = event.getLevel();

        StoredReward reward = plugin.getSkillRewardManager().getConfiguredReward(skillName, newLevel);
        if (reward != null) {
            plugin.getSkillRewardManager().addReward(player, reward);
            player.sendMessage(com.sryel.bharatcore.utils.CC.translate("&a&lLEVEL UP! &7You unlocked the &e" + reward.getCustomName() + " &7token!"));
            player.sendMessage(com.sryel.bharatcore.utils.CC.translate("&7Type &b/skills claim &7to activate this buff when you're ready."));
        }
    }
}
