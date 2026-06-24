package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import java.util.List;

/** /dnd — toggles Do Not Disturb mode */
public class DndCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public DndCommand(BharatMCSocial plugin) { this.plugin = plugin; }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) return;

        boolean currently = plugin.getMessageRouter().isDnd(sender.getUniqueId());
        plugin.getMessageRouter().setDnd(sender.getUniqueId(), !currently);

        if (!currently) {
            sender.sendMessage(plugin.getLang().get("dnd.enabled"));
            sender.sendActionBar(plugin.getLang().get("dnd.enabled-bar"));
        } else {
            sender.sendMessage(plugin.getLang().get("dnd.disabled"));
            sender.sendActionBar(plugin.getLang().get("dnd.disabled-bar"));
        }
    }

    @Override public List<String> suggest(Invocation i) { return List.of(); }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.dnd");
    }
}
