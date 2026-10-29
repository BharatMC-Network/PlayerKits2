package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import java.util.List;

/** /ignorelist — show all blocked players */
public class IgnoreListCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public IgnoreListCommand(BharatMCSocial plugin) { this.plugin = plugin; }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) return;

        plugin.getApiClient().getBlockList(sender.getUniqueId()).thenAccept(blocked -> {
            sender.sendMessage(plugin.getLang().get("ignore.header"));
            sender.sendMessage(plugin.getLang().get("ignore.title"));
            sender.sendMessage(plugin.getLang().get("ignore.header"));

            if (blocked.isEmpty()) {
                sender.sendMessage(plugin.getLang().get("ignore.empty"));
            } else {
                for (var e : blocked) {
                    var b = e.getAsJsonObject();
                    String name = b.has("username") ? b.get("username").getAsString() : plugin.getLang().str("general.unknown");
                    sender.sendMessage(plugin.getLang().raw("ignore.entry", "{player}", name));
                }
            }
            sender.sendMessage(plugin.getLang().get("ignore.header"));
        });
    }

    @Override public List<String> suggest(Invocation i) { return List.of(); }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.block");
    }
}
