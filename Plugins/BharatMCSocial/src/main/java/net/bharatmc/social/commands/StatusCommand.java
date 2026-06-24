package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import java.util.Arrays;
import java.util.List;

/** /status set <msg> | clear | view [player] */
public class StatusCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public StatusCommand(BharatMCSocial plugin) { this.plugin = plugin; }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) return;
        String[] args = invocation.arguments();
        if (args.length == 0) { sendHelp(sender); return; }

        switch (args[0].toLowerCase()) {
            case "set" -> {
                if (args.length < 2) {
                    sender.sendMessage(plugin.getLang().get("status.usage-set"));
                    return;
                }
                String status = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
                if (status.length() > 64) {
                    sender.sendMessage(plugin.getLang().get("status.set-too-long"));
                    return;
                }
                // TODO: POST to /social/status with custom_status
                sender.sendMessage(plugin.getLang().raw("status.set-success", "{status}", status));
            }
            case "clear" -> {
                // TODO: POST to /social/status with custom_status = null
                sender.sendMessage(plugin.getLang().get("status.cleared"));
            }
            case "view" -> {
                String target = args.length >= 2 ? args[1] : sender.getUsername();
                // TODO: GET /social/status/:uuid
                sender.sendMessage(plugin.getLang().raw("status.view", "{player}", target, "{status}", plugin.getLang().str("general.loading")));
            }
            default -> sendHelp(sender);
        }
    }

    private void sendHelp(Player p) {
        p.sendMessage(plugin.getLang().get("status.header"));
        p.sendMessage(plugin.getLang().get("status.title"));
        p.sendMessage(plugin.getLang().get("status.header"));
        p.sendMessage(plugin.getLang().get("status.help-set"));
        p.sendMessage(plugin.getLang().get("status.help-clear"));
        p.sendMessage(plugin.getLang().get("status.help-view"));
        p.sendMessage(plugin.getLang().get("status.header"));
    }

    @Override
    public List<String> suggest(Invocation i) {
        if (i.arguments().length <= 1) return List.of("set", "clear", "view");
        return List.of();
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.status");
    }
}
