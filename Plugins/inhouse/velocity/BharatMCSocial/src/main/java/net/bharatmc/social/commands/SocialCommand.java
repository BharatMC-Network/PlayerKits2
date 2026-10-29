package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import java.util.List;

/** /social — help hub + admin reload */
public class SocialCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public SocialCommand(BharatMCSocial plugin) { this.plugin = plugin; }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) return;
        String[] args = invocation.arguments();

        // Admin: /social reload
        if (args.length > 0 && args[0].equalsIgnoreCase("reload")
                && sender.hasPermission("bharatmc.social.admin")) {
            try {
                plugin.getConfig().load();
                plugin.getLang().reload();
                sender.sendMessage(plugin.getLang().get("general.reload-success"));
            } catch (Exception e) {
                sender.sendMessage(plugin.getLang().raw("general.reload-fail", "{error}", e.getMessage()));
            }
            return;
        }

        // Help menu
        sender.sendMessage(plugin.getLang().get("social.header"));
        sender.sendMessage(plugin.getLang().get("social.title"));
        sender.sendMessage(plugin.getLang().get("social.header"));
        sender.sendMessage(plugin.getLang().get("social.cmd-msg"));
        sender.sendMessage(plugin.getLang().get("social.cmd-reply"));
        sender.sendMessage(plugin.getLang().get("social.cmd-friend"));
        sender.sendMessage(plugin.getLang().get("social.cmd-mail"));
        sender.sendMessage(plugin.getLang().get("social.cmd-ignore"));
        sender.sendMessage(plugin.getLang().get("social.cmd-dnd"));
        sender.sendMessage(plugin.getLang().get("social.cmd-status"));
        sender.sendMessage(plugin.getLang().get("social.cmd-profile"));
        sender.sendMessage(plugin.getLang().get("social.cmd-lastseen"));
        sender.sendMessage(plugin.getLang().get("social.cmd-emote"));
        sender.sendMessage(plugin.getLang().get("social.cmd-report"));
        sender.sendMessage(plugin.getLang().get("social.header"));
        sender.sendMessage(plugin.getLang().get("social.website"));
        sender.sendMessage(plugin.getLang().get("social.header"));
    }

    @Override
    public List<String> suggest(Invocation i) {
        if (i.source().hasPermission("bharatmc.social.admin") && i.arguments().length <= 1)
            return List.of("reload");
        return List.of();
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.use");
    }
}
