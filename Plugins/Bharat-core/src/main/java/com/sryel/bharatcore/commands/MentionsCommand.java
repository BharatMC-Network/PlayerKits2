package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;

public class MentionsCommand {

    private final BharatCore plugin;

    public MentionsCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("togglementions")
    @Description("Toggle chat mentions")
    public void toggleMentions(Player p) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
        if (profile == null) return;
        
        boolean newState = !profile.isMentionsEnabled();
        profile.setMentionsEnabled(newState);
        
        String prefix = plugin.getConfig().getString("chat-settings.mentions.prefix", "<#ffe474><bold>MENTIONS </bold><gray>→ <reset>");
        String soundStr = plugin.getConfig().getString("chat-settings.mentions.sound", "entity.experience_orb.pickup");
        p.playSound(p.getLocation(), soundStr.toLowerCase(), 1f, 1f);
        
        if (newState) CC.send(p, prefix + "<success>Enabled <reset>chat mentions for you.");
        else CC.send(p, prefix + "<error>Disabled <reset>chat mentions for you.");
    }
}
