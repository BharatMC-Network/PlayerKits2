package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.List;
import java.util.stream.Collectors;

/** /lastseen <player> — when and where a player was last online */
public class LastSeenCommand implements SimpleCommand {
    private final BharatMCSocial plugin;
    public LastSeenCommand(BharatMCSocial plugin) { this.plugin = plugin; }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) return;
        String[] args = invocation.arguments();
        if (args.length < 1) { sender.sendMessage(plugin.getLang().get("lastseen.usage")); return; }

        String targetName = args[0];

        // Check if online first
        plugin.getServer().getPlayer(targetName).ifPresentOrElse(online -> {
            String srv = online.getCurrentServer().map(s -> s.getServerInfo().getName()).orElse(plugin.getLang().str("general.unknown-server"));
            sender.sendMessage(plugin.getLang().raw("lastseen.online", "{player}", targetName, "{server}", srv));
        }, () -> {
            boolean isWebOnline = plugin.getRedisManager() != null
                    && plugin.getRedisManager().isPlayerWebOnline(targetName, null);
            if (isWebOnline) {
                sender.sendMessage(plugin.getLang().raw("lastseen.online", "{player}", targetName, "{server}", "WEB"));
                return;
            }
            // Fetch from API
            plugin.getApiClient().resolvePlayer(targetName).thenAccept(data -> {
                if (data == null || !data.has("uuid")) {
                    sender.sendMessage(plugin.getLang().raw("general.no-player", "{player}", targetName));
                    return;
                }
                java.util.UUID uuid = java.util.UUID.fromString(data.get("uuid").getAsString());
                // GET /social/status/:uuid
                plugin.getApiClient().resolvePlayer(data.get("uuid").getAsString()).thenAccept(status -> {
                    // We'll use the status endpoint — for now show basic info
                    String lastServer = data.has("last_server") ? data.get("last_server").getAsString() : plugin.getLang().str("general.unknown-server");
                    String lastSeen   = data.has("last_seen")   ? data.get("last_seen").getAsString()   : plugin.getLang().str("general.unknown");
                    sender.sendMessage(plugin.getLang().raw("lastseen.offline", "{player}", targetName, "{server}", lastServer, "{time}", lastSeen));
                });
            });
        });
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        String p = invocation.arguments().length >= 1 ? invocation.arguments()[0].toLowerCase() : "";
        return plugin.getPlayerCacheManager().getSuggestions(p);
    }

    private Component leg(String s) { return LegacyComponentSerializer.legacyAmpersand().deserialize(s); }
}
