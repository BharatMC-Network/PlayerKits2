package com.sryel.bharatcore.coinshop;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.bukkit.annotation.CommandPermission;
import org.bukkit.entity.Player;

/**
 * /coinshop — opens the BharatCore coinshop GUI.
 * Module gate: only registered when modules.coinshop: true in config.yml.
 */
@Command("coinshop")
@Description("Browse and purchase cosmetics with BMC Coins")
@CommandPermission("bharatcore.coinshop")
public class CoinShopCommand {

    private final BharatCore plugin;

    public CoinShopCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command("coinshop")
    public void onCoinShop(Player player) {
        if (!plugin.isModuleEnabled("coinshop")) {
            CC.send(player, "<red>The Coinshop is not available on this server.");
            return;
        }
        SchedulerUtil.runSync(() -> new CoinShopMainMenu(player).open());
    }
}
