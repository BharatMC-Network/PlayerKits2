package dev.strafbefehl.BharatHub.command.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.Description;
import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.config.Messages;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.module.modules.world.Parkour;
import dev.strafbefehl.BharatHub.utility.TextUtil;
import org.bukkit.entity.Player;

@CommandAlias("setparkourspawn|setpkspawn")
@Description("Set the parkour spawn point")
@CommandPermission("deluxehub.command.setparkourspawn")
public class SetParkourSpawnCommand extends BaseCommand {

    private final DeluxeHubPlugin plugin;

    public SetParkourSpawnCommand(DeluxeHubPlugin plugin) {
        this.plugin = plugin;
    }

    @Default
    public void onDefault(Player player) {
        Parkour parkour = (Parkour) plugin.getModuleManager().getModule(ModuleType.PARKOUR);
        if (parkour == null) {
            player.sendMessage(TextUtil.color("&cParkour module is disabled!"));
            return;
        }

        parkour.setParkourSpawn(player.getLocation());
        Messages.PARKOUR_SPAWN_SET.send(player);
    }
}
