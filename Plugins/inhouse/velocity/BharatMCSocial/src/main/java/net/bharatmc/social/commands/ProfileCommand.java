package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.List;
import java.util.stream.Collectors;

/** /profile [player] — view social profile */
public class ProfileCommand implements SimpleCommand {
    private final BharatMCSocial plugin;
    public ProfileCommand(BharatMCSocial plugin) { this.plugin = plugin; }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) return;
        String[] args = invocation.arguments();
        String targetName = args.length >= 1 ? args[0] : sender.getUsername();

        sender.sendMessage(plugin.getLang().get("profile.header"));
        sender.sendMessage(plugin.getLang().raw("profile.title", "{player}", targetName));
        sender.sendMessage(plugin.getLang().get("profile.header"));

        // Check if online in-game or on Website
        plugin.getServer().getPlayer(targetName).ifPresentOrElse(target -> {
            String server = target.getCurrentServer().map(s -> s.getServerInfo().getName()).orElse(plugin.getLang().str("general.unknown-server"));
            boolean dnd = plugin.getMessageRouter().isDnd(target.getUniqueId());
            sender.sendMessage(plugin.getLang().raw("profile.status-online", "{server}", server, "{dnd}", dnd ? plugin.getLang().str("profile.dnd-tag") : ""));
            sender.sendMessage(plugin.getLang().get("profile.friends-count"));
            sender.sendMessage(plugin.getLang().raw("profile.action-msg", "{player}", targetName));
            sender.sendMessage(plugin.getLang().raw("profile.action-add", "{player}", targetName));
        }, () -> {
            boolean isWebOnline = plugin.getRedisManager() != null
                    && plugin.getRedisManager().isPlayerWebOnline(targetName, null);
            if (isWebOnline) {
                sender.sendMessage(plugin.getLang().raw("profile.status-online", "{server}", "WEB", "{dnd}", ""));
                sender.sendMessage(plugin.getLang().raw("profile.action-msg", "{player}", targetName));
                sender.sendMessage(plugin.getLang().raw("profile.action-add", "{player}", targetName));
            } else {
                sender.sendMessage(plugin.getLang().get("profile.status-offline"));
                sender.sendMessage(plugin.getLang().raw("profile.action-mail", "{player}", targetName));
            }
        });
        sender.sendMessage(plugin.getLang().get("profile.header"));
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        String p = invocation.arguments().length >= 1 ? invocation.arguments()[0].toLowerCase() : "";
        return plugin.getPlayerCacheManager().getSuggestions(p);
    }

    private Component leg(String s) { return LegacyComponentSerializer.legacyAmpersand().deserialize(s); }
}
