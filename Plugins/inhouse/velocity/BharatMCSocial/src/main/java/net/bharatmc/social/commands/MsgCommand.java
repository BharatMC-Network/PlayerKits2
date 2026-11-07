package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import java.util.*;

/** /msg <player> <message> — Aliases: /pm /dm /tell /w */
public class MsgCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public MsgCommand(BharatMCSocial plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) {
            invocation.source().sendMessage(plugin.getLang().get("general.players-only"));
            return;
        }
        String[] args = invocation.arguments();
        if (args.length < 2) {
            sender.sendMessage(plugin.getLang().get("msg.usage"));
            return;
        }
        String recipientName = args[0];
        String message = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
        plugin.getMessageRouter().routePrivateMessage(sender, recipientName, message);
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        if (invocation.arguments().length <= 1) {
            String partial = invocation.arguments().length == 1 ? invocation.arguments()[0] : "";
            Player requester = invocation.source() instanceof Player p ? p : null;
            return plugin.getPlayerCacheManager().getPrioritizedSuggestions(requester, partial);
        }
        return List.of();
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.msg");
    }
}
