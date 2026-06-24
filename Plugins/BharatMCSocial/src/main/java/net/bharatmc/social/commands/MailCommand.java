package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import net.kyori.adventure.text.Component;

import java.util.List;
import java.util.UUID;

/**
 * /mail <inbox|send|clear|read>
 * Offline messaging system — messages stored on API, delivered on next login.
 */
public class MailCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public MailCommand(BharatMCSocial plugin) {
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
            sendHelp(sender);
            return;
        }

        switch (args[0].toLowerCase()) {
            case "inbox", "read" -> handleInbox(sender);
            case "send" -> {
                if (args.length < 3) {
                    sender.sendMessage(plugin.getLang().get("mail.usage"));
                    return;
                }
                String target = args[1];
                String msg = String.join(" ", java.util.Arrays.copyOfRange(args, 2, args.length));
                handleSend(sender, target, msg);
            }
            case "clear" -> handleClear(sender);
            default -> sendHelp(sender);
        }
    }

    private void handleInbox(Player sender) {
        plugin.getMailManager().getInbox(sender.getUniqueId()).thenAccept(mails -> {
            if (mails == null || mails.isEmpty()) {
                sender.sendMessage(plugin.getLang().get("mail.empty"));
                return;
            }
            sender.sendMessage(plugin.getLang().get("mail.header"));
            sender.sendMessage(plugin.getLang().raw("mail.title", "{count}", String.valueOf(mails.size())));
            sender.sendMessage(plugin.getLang().get("mail.header"));

            for (var mail : mails) {
                var m = mail.getAsJsonObject();
                String id = m.has("id") ? m.get("id").getAsString() : plugin.getLang().str("general.unknown");
                String from = m.has("sender_name") ? m.get("sender_name").getAsString() : plugin.getLang().str("general.unknown");
                String message = m.has("message") ? m.get("message").getAsString() : "";
                String time = m.has("sent_at") ? m.get("sent_at").getAsString() : "";
                boolean read = m.has("read_at") && !m.get("read_at").isJsonNull();
                
                Component entry = plugin.getLang().raw("mail.entry", "{id}", id, "{sender}", from, "{message}", message, "{time}", time);
                sender.sendMessage(entry);
            }

            sender.sendMessage(plugin.getLang().get("mail.header"));
            sender.sendMessage(plugin.getLang().get("mail.read-all"));
            
            // Mark all as read
            plugin.getMailManager().markAllRead(sender.getUniqueId());
        });
    }

    private void handleSend(Player sender, String targetName, String message) {
        if (message.length() > 500) {
            sender.sendMessage(plugin.getLang().raw("mail.too-long", "{max}", "500"));
            return;
        }
        plugin.getApiClient().resolvePlayer(targetName).thenAccept(data -> {
            if (data == null || !data.has("uuid")) {
                sender.sendMessage(plugin.getLang().raw("general.no-player", "{player}", targetName));
                return;
            }
            UUID targetUuid = java.util.UUID.fromString(data.get("uuid").getAsString());
            plugin.getApiClient().sendMail(sender.getUniqueId(), sender.getUsername(), targetUuid, message)
                .thenAccept(ok -> {
                    if (ok) {
                        sender.sendMessage(plugin.getLang().raw("mail.sent", "{player}", targetName));
                        // Notify if online
                        plugin.getServer().getPlayer(targetUuid).ifPresent(p ->
                            plugin.getMessageRouter().sendActionBarAndChat(p,
                                plugin.getLang().raw("mail.received-notify", "{player}", sender.getUsername()))
                        );
                    } else {
                        sender.sendMessage(plugin.getLang().get("general.error"));
                    }
                });
        });
    }

    private void handleClear(Player sender) {
        plugin.getMailManager().clearInbox(sender.getUniqueId()).thenAccept(ok -> {
            if (ok) sender.sendMessage(plugin.getLang().get("mail.cleared"));
            else sender.sendMessage(plugin.getLang().get("general.error"));
        });
    }

    private void sendHelp(Player p) {
        p.sendMessage(plugin.getLang().get("mail.header"));
        p.sendMessage(plugin.getLang().raw("mail.title", "{count}", "?"));
        p.sendMessage(plugin.getLang().get("mail.header"));
        p.sendMessage(plugin.getLang().get("mail.usage"));
        p.sendMessage(plugin.getLang().get("mail.header"));
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        if (invocation.arguments().length <= 1)
            return List.of("inbox", "send", "clear");
        if (invocation.arguments().length == 2 && invocation.arguments()[0].equalsIgnoreCase("send")) {
            String p = invocation.arguments()[1].toLowerCase();
            return plugin.getPlayerCacheManager().getSuggestions(p);
        }
        return List.of();
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.mail");
    }
}
