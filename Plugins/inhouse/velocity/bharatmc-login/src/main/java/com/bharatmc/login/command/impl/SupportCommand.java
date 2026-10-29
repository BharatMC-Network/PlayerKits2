package com.bharatmc.login.command.impl;

import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.kyori.adventure.text.Component;

import java.util.List;

public class SupportCommand implements SimpleCommand {

    @Override
    public boolean hasPermission(Invocation invocation) {
        return true;
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        return List.of();
    }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player)) {
            invocation.source().sendMessage(Component.text("This command is for players only."));
            return;
        }

        Player player = (Player) invocation.source();

        player.sendMessage(AuthUtils.color("§f"));
        player.sendMessage(AuthUtils.color("§8§m══════════════════════════════════════════════════"));
        player.sendMessage(AuthUtils.color("     §b§lBharatMC Support §8— §7Need Help?"));
        player.sendMessage(AuthUtils.color("§8§m══════════════════════════════════════════════════"));
        player.sendMessage(AuthUtils.color("§7If you're having issues with login or registration:"));
        player.sendMessage(AuthUtils.color("§e  Discord: §f§nhttps://bharatmc.gg/bharatmc"));
        player.sendMessage(AuthUtils.color("§e  Website: §f§nhttps://bharatmc.net/support"));
        player.sendMessage(AuthUtils.color("§8§m══════════════════════════════════════════════════"));
        player.sendMessage(AuthUtils.color("§f"));
    }
}
