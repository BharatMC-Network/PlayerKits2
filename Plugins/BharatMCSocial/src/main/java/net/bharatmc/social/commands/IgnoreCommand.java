package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * /ignore <player>   — block all communications (isUnignore=false)
 * /unignore <player> — unblock                  (isUnignore=true)
 */
public class IgnoreCommand implements SimpleCommand {

    private final BharatMCSocial plugin;
    private final boolean isUnignore;

    public IgnoreCommand(BharatMCSocial plugin, boolean isUnignore) {
        this.plugin = plugin;
        this.isUnignore = isUnignore;
    }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) return;
        String[] args = invocation.arguments();

        if (args.length < 1) {
            sender.sendMessage(plugin.getLang().get(isUnignore ? "ignore.usage-unignore" : "ignore.usage-ignore"));
            return;
        }

        String targetName = args[0];

        if (sender.getUsername().equalsIgnoreCase(targetName)) {
            sender.sendMessage(plugin.getLang().get("ignore.self"));
            return;
        }

        plugin.getApiClient().resolvePlayer(targetName).thenAccept(data -> {
            if (data == null || !data.has("uuid")) {
                sender.sendMessage(plugin.getLang().raw("general.no-player", "{player}", targetName));
                return;
            }
            UUID targetUuid = UUID.fromString(data.get("uuid").getAsString());

            if (isUnignore) {
                plugin.getApiClient().unblockPlayer(sender.getUniqueId(), targetUuid).thenAccept(ok -> {
                    if (ok) {
                        plugin.getIgnoreManager().removeFromCache(sender.getUniqueId(), targetUuid);
                        sender.sendMessage(plugin.getLang().raw("ignore.unblocked", "{player}", targetName));
                    } else {
                        sender.sendMessage(plugin.getLang().raw("ignore.not-blocked", "{player}", targetName));
                    }
                });
            } else {
                plugin.getApiClient().blockPlayer(sender.getUniqueId(), targetUuid).thenAccept(ok -> {
                    if (ok) {
                        plugin.getIgnoreManager().addToCache(sender.getUniqueId(), targetUuid);
                        sender.sendMessage(plugin.getLang().raw("ignore.blocked", "{player}", targetName));
                    } else {
                        sender.sendMessage(plugin.getLang().get("general.error"));
                    }
                });
            }
        });
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        String partial = invocation.arguments().length >= 1 ? invocation.arguments()[0].toLowerCase() : "";
        return plugin.getPlayerCacheManager().getSuggestions(partial);
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.block");
    }
}
