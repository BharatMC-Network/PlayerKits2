package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;

import java.util.List;

/**
 * /r <message> — reply to last private message sender.
 * Alias: /reply
 */
public class ReplyCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public ReplyCommand(BharatMCSocial plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) {
            invocation.source().sendMessage(plugin.getLang().get("general.players-only"));
            return;
        }

        String[] args = invocation.arguments();
        if (args.length == 0) {
            sender.sendMessage(plugin.getLang().get("msg.usage"));
            return;
        }

        String message = String.join(" ", args);
        plugin.getMessageRouter().routeReply(sender, message);
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        return List.of();
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.msg");
    }
}
