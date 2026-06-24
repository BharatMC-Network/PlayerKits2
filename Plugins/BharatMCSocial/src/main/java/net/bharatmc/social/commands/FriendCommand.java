package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * /friend <add|remove|list|online|requests|accept|deny>
 * Aliases: /f /friends
 *
 * All messages served from LangManager (lang/<language>.yml).
 */
public class FriendCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public FriendCommand(BharatMCSocial plugin) {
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

        String sub = args[0].toLowerCase();
        switch (sub) {
            case "add" -> {
                if (args.length < 2) { sender.sendMessage(plugin.getLang().get("friend.usage-add")); return; }
                handleAdd(sender, args[1]);
            }
            case "remove", "delete" -> {
                if (args.length < 2) { sender.sendMessage(plugin.getLang().get("friend.usage-remove")); return; }
                handleRemove(sender, args[1]);
            }
            case "list", "ls"        -> handleList(sender);
            case "online"            -> handleOnline(sender);
            case "requests", "req"   -> handleRequests(sender);
            case "accept", "yes" -> {
                if (args.length < 2) { sender.sendMessage(plugin.getLang().get("friend.usage-accept")); return; }
                handleAccept(sender, args[1]);
            }
            case "deny", "decline", "no" -> {
                if (args.length < 2) { sender.sendMessage(plugin.getLang().get("friend.usage-deny")); return; }
                handleDeny(sender, args[1]);
            }
            default -> sendHelp(sender);
        }
    }

    private void handleAdd(Player sender, String targetName) {
        if (sender.getUsername().equalsIgnoreCase(targetName)) {
            sender.sendMessage(plugin.getLang().get("friend.self"));
            return;
        }

        plugin.getApiClient().resolvePlayer(targetName).thenAccept(data -> {
            if (data == null || !data.has("uuid")) {
                sender.sendMessage(plugin.getLang().raw("general.no-player", "{player}", targetName));
                return;
            }
            UUID targetUuid = UUID.fromString(data.get("uuid").getAsString());

            plugin.getFriendManager().isFriend(sender.getUniqueId(), targetUuid).thenAccept(areFriends -> {
                if (areFriends) {
                    sender.sendMessage(plugin.getLang().raw("friend.already-friends", "{player}", targetName));
                    return;
                }
                plugin.getFriendManager().getFriendCount(sender.getUniqueId()).thenAccept(count -> {
                    if (count >= plugin.getConfig().getMaxFriends()) {
                        sender.sendMessage(plugin.getLang().raw("friend.max-reached",
                            "{max}", String.valueOf(plugin.getConfig().getMaxFriends())));
                        return;
                    }
                    plugin.getApiClient().sendFriendRequest(sender.getUniqueId(), sender.getUsername(), targetUuid)
                        .thenAccept(ok -> {
                            if (ok) {
                                sender.sendMessage(plugin.getLang().raw("friend.request-sent", "{player}", targetName));
                                // Notify target if online
                                plugin.getServer().getPlayer(targetUuid).ifPresent(target -> {
                                    plugin.getMessageRouter().sendActionBarAndChat(target,
                                        plugin.getLang().raw("friend.request-received", "{player}", sender.getUsername()));
                                    if (plugin.getMessageRouter().isPurged(sender.getUniqueId())) {
                                        target.sendMessage(net.kyori.adventure.text.Component.text(" "));
                                        target.sendMessage(net.kyori.adventure.text.Component.text("          §c§lWARNING: §7This user (" + sender.getUsername() + ") was previously purged or unregistered."));
                                        target.sendMessage(net.kyori.adventure.text.Component.text(" "));
                                    }
                                });
                            } else {
                                sender.sendMessage(plugin.getLang().raw("friend.request-pending", "{player}", targetName));
                            }
                        });
                });
            });
        });
    }

    private void handleRemove(Player sender, String targetName) {
        plugin.getApiClient().resolvePlayer(targetName).thenAccept(data -> {
            if (data == null || !data.has("uuid")) {
                sender.sendMessage(plugin.getLang().raw("general.no-player", "{player}", targetName));
                return;
            }
            UUID targetUuid = UUID.fromString(data.get("uuid").getAsString());
            plugin.getApiClient().removeFriend(sender.getUniqueId(), targetUuid).thenAccept(ok -> {
                if (ok) {
                    plugin.getFriendManager().invalidateCache(sender.getUniqueId());
                    sender.sendMessage(plugin.getLang().raw("friend.removed", "{player}", targetName));
                } else {
                    sender.sendMessage(plugin.getLang().raw("friend.not-friends", "{player}", targetName));
                }
            });
        });
    }

    private void handleList(Player sender) {
        sender.sendMessage(plugin.getLang().get("friend.header"));
        sender.sendMessage(plugin.getLang().raw("friend.list-title", "{player}", sender.getUsername()));
        sender.sendMessage(plugin.getLang().get("friend.header"));

        plugin.getApiClient().getFriendList(sender.getUniqueId()).thenAccept(friends -> {
            if (friends.isEmpty()) {
                sender.sendMessage(plugin.getLang().get("friend.empty-list"));
            } else {
                for (var elem : friends) {
                    var f = elem.getAsJsonObject();
                    String name     = f.has("username") ? f.get("username").getAsString() : plugin.getLang().str("general.unknown");
                    boolean online  = f.has("is_online") && f.get("is_online").getAsBoolean();
                    String server   = f.has("server") && !f.get("server").isJsonNull() ? f.get("server").getAsString() : plugin.getLang().str("general.unknown-server");
                    String lastSeen = f.has("last_seen") ? f.get("last_seen").getAsString() : "";

                    if (online) {
                        sender.sendMessage(plugin.getLang().raw("friend.online-entry",
                            "{player}", name, "{server}", server));
                    } else {
                        sender.sendMessage(plugin.getLang().raw("friend.offline-entry",
                            "{player}", name, "{server}", server, "{time}", lastSeen));
                    }
                }
            }
            sender.sendMessage(plugin.getLang().get("friend.header"));
            sender.sendMessage(plugin.getLang().get("friend.help-list"));
        });
    }

    private void handleOnline(Player sender) {
        sender.sendMessage(plugin.getLang().get("friend.header"));
        sender.sendMessage(plugin.getLang().get("friend.online-title"));
        sender.sendMessage(plugin.getLang().get("friend.header"));

        plugin.getApiClient().getFriendList(sender.getUniqueId()).thenAccept(friends -> {
            long onlineCount = 0;
            for (var elem : friends) {
                var f = elem.getAsJsonObject();
                if (!f.has("is_online") || !f.get("is_online").getAsBoolean()) continue;
                onlineCount++;
                String name   = f.get("username").getAsString();
                String server = f.has("server") ? f.get("server").getAsString() : plugin.getLang().str("general.unknown-server");
                sender.sendMessage(plugin.getLang().raw("friend.online-entry",
                    "{player}", name, "{server}", server));
            }
            if (onlineCount == 0) sender.sendMessage(plugin.getLang().get("friend.empty-online"));
            sender.sendMessage(plugin.getLang().get("friend.header"));
        });
    }

    private void handleRequests(Player sender) {
        sender.sendMessage(plugin.getLang().get("friend.header"));
        sender.sendMessage(plugin.getLang().get("friend.requests-title"));
        sender.sendMessage(plugin.getLang().get("friend.header"));

        plugin.getApiClient().getPendingRequests(sender.getUniqueId()).thenAccept(requests -> {
            if (requests.isEmpty()) {
                sender.sendMessage(plugin.getLang().get("friend.empty-requests"));
            } else {
                for (var elem : requests) {
                    var r    = elem.getAsJsonObject();
                    String name = r.has("requester_name") ? r.get("requester_name").getAsString() : plugin.getLang().str("general.unknown");
                    sender.sendMessage(plugin.getLang().raw("friend.request-entry",
                        "{player}", name));
                }
            }
            sender.sendMessage(plugin.getLang().get("friend.header"));
        });
    }

    private void handleAccept(Player sender, String targetName) {
        plugin.getApiClient().resolvePlayer(targetName).thenAccept(data -> {
            if (data == null || !data.has("uuid")) {
                sender.sendMessage(plugin.getLang().raw("general.no-player", "{player}", targetName));
                return;
            }
            UUID targetUuid = UUID.fromString(data.get("uuid").getAsString());
            plugin.getApiClient().acceptFriendRequest(sender.getUniqueId(), targetUuid).thenAccept(ok -> {
                if (ok) {
                    plugin.getFriendManager().invalidateCache(sender.getUniqueId());
                    sender.sendMessage(plugin.getLang().raw("friend.accepted", "{player}", targetName));
                    // Notify requester if online
                    plugin.getServer().getPlayer(targetUuid).ifPresent(p ->
                        plugin.getMessageRouter().sendActionBarAndChat(p,
                            plugin.getLang().raw("friend.accepted", "{player}", sender.getUsername()))
                    );
                } else {
                    sender.sendMessage(plugin.getLang().get("friend.accept-error"));
                }
            });
        });
    }

    private void handleDeny(Player sender, String targetName) {
        plugin.getApiClient().resolvePlayer(targetName).thenAccept(data -> {
            if (data == null || !data.has("uuid")) {
                sender.sendMessage(plugin.getLang().raw("general.no-player", "{player}", targetName));
                return;
            }
            UUID targetUuid = UUID.fromString(data.get("uuid").getAsString());
            plugin.getApiClient().declineFriendRequest(sender.getUniqueId(), targetUuid).thenAccept(ok ->
                sender.sendMessage(plugin.getLang().raw("friend.denied", "{player}", targetName))
            );
        });
    }

    private void sendHelp(Player p) {
        p.sendMessage(plugin.getLang().get("friend.header"));
        p.sendMessage(plugin.getLang().get("friend.help-title"));
        p.sendMessage(plugin.getLang().get("friend.header"));
        p.sendMessage(plugin.getLang().get("friend.help-add"));
        p.sendMessage(plugin.getLang().get("friend.help-remove"));
        p.sendMessage(plugin.getLang().get("friend.help-list"));
        p.sendMessage(plugin.getLang().get("friend.help-online"));
        p.sendMessage(plugin.getLang().get("friend.help-requests"));
        p.sendMessage(plugin.getLang().get("friend.help-accept"));
        p.sendMessage(plugin.getLang().get("friend.help-deny"));
        p.sendMessage(plugin.getLang().get("friend.header"));
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        String[] args = invocation.arguments();
        if (args.length <= 1) return List.of("add", "remove", "list", "online", "requests", "accept", "deny");
        if (args.length == 2 && List.of("add", "remove", "accept", "deny").contains(args[0].toLowerCase())) {
            String partial = args[1];
            return plugin.getPlayerCacheManager().getSuggestions(partial);
        }
        return List.of();
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.friend");
    }
}
