package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/** /report <player> <reason> */
public class ReportCommand implements SimpleCommand {

    private final BharatMCSocial plugin;
    // Anti-abuse: tracks last report time per "reporter:target" pair
    private final Map<String, Long> recentReports = new ConcurrentHashMap<>();

    public ReportCommand(BharatMCSocial plugin) { this.plugin = plugin; }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) return;
        String[] args = invocation.arguments();

        if (args.length < 2) {
            sender.sendMessage(plugin.getLang().get("report.usage"));
            return;
        }

        String targetName = args[0];
        String reason = String.join(" ", Arrays.copyOfRange(args, 1, args.length));

        if (sender.getUsername().equalsIgnoreCase(targetName)) {
            sender.sendMessage(plugin.getLang().get("report.self"));
            return;
        }

        String cooldownKey = sender.getUniqueId() + ":" + targetName.toLowerCase();
        long now = System.currentTimeMillis();
        if (recentReports.containsKey(cooldownKey) && (now - recentReports.get(cooldownKey)) < 600_000L) {
            sender.sendMessage(plugin.getLang().get("report.cooldown"));
            return;
        }

        plugin.getApiClient().resolvePlayer(targetName).thenAccept(data -> {
            if (data == null || !data.has("uuid")) {
                sender.sendMessage(plugin.getLang().raw("general.no-player", "{player}", targetName));
                return;
            }
            UUID targetUuid = UUID.fromString(data.get("uuid").getAsString());
            String serverCtx = sender.getCurrentServer().map(s -> s.getServerInfo().getName()).orElse(plugin.getLang().str("general.unknown-server"));

            plugin.getApiClient()
                .sendReport(sender.getUniqueId(), sender.getUsername(), targetUuid, targetName, reason, serverCtx)
                .thenAccept(ok -> {
                    if (ok) {
                        recentReports.put(cooldownKey, now);
                        sender.sendMessage(plugin.getLang().get("report.success"));
                        sender.sendMessage(plugin.getLang().raw("report.success-detail",
                            "{player}", targetName, "{reason}", reason));
                    } else {
                        sender.sendMessage(plugin.getLang().get("report.error"));
                    }
                });
        });
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        if (invocation.arguments().length <= 1) {
            String p = invocation.arguments().length == 1 ? invocation.arguments()[0].toLowerCase() : "";
            return plugin.getPlayerCacheManager().getSuggestions(p);
        }
        if (invocation.arguments().length == 2)
            return List.of("hacking", "chat_abuse", "harassment", "spam", "teaming", "exploiting");
        return List.of();
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.report");
    }
}
