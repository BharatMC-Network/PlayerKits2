package com.sryel.bharatcore.hooks;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.SchedulerUtil;
import com.sryel.bharatcore.utils.CC;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import net.luckperms.api.event.EventBus;
import net.luckperms.api.event.node.NodeAddEvent;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.Node;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.List;

public class LuckPermsSecurityHook {

    private final BharatCore plugin;

    public LuckPermsSecurityHook(BharatCore plugin) {
        this.plugin = plugin;
    }

    public void register() {
        if (!Bukkit.getPluginManager().isPluginEnabled("LuckPerms")) {
            return;
        }

        LuckPerms api = LuckPermsProvider.get();
        EventBus eventBus = api.getEventBus();

        eventBus.subscribe(plugin, NodeAddEvent.class, this::onNodeAdd);
        plugin.getLogger().info("[Security] LuckPerms Security Hook activated. Monitoring NodeAddEvent.");
    }

    private void onNodeAdd(NodeAddEvent event) {
        if (!event.isUser()) {
            return; // We only care about user permission changes, not global groups
        }

        Node node = event.getNode();
        String nodeKey = node.getKey().toLowerCase();

        // Check if the permission being added is dangerous
        if (isDangerousNode(nodeKey)) {
            User targetUser = (User) event.getTarget();
            final String targetName = targetUser.getUsername() == null ? "Unknown" : targetUser.getUsername();

            // Check if the target is in the allowed owners list
            List<String> allowedOwners = plugin.getConfig().getStringList("security.allowed-owners");
            boolean isAllowed = false;

            for (String allowed : allowedOwners) {
                if (allowed.equalsIgnoreCase(targetName) || allowed.equalsIgnoreCase(targetUser.getUniqueId().toString())) {
                    isAllowed = true;
                    break;
                }
            }

            if (!isAllowed) {
                plugin.getLogger().severe("[SECURITY ALERT] Unauthorized assignment of dangerous permission '" + nodeKey + "' to user " + targetName + "!");
                
                // Immediately strip the node asynchronously to avoid deadlocks with LuckPerms storage
                SchedulerUtil.runAsync(() -> {
                    try {
                        LuckPerms api = LuckPermsProvider.get();
                        User u = api.getUserManager().getUser(targetUser.getUniqueId());
                        if (u != null) {
                            u.data().remove(node);
                            api.getUserManager().saveUser(u).join();
                            plugin.getLogger().info("[Security] Automatically stripped dangerous permission '" + nodeKey + "' from " + targetName + ".");
                            
                            // Alert online staff
                            net.kyori.adventure.text.Component alertMsg = CC.parseMixed("&4&l[SECURITY] <error>Unauthorized permission '<warning>" + nodeKey + "<error>' stripped from <warning>" + targetName + "<error>.");
                            for (Player p : Bukkit.getOnlinePlayers()) {
                                if (p.hasPermission("bharatcore.notify") || p.isOp()) {
                                    p.sendMessage(alertMsg);
                                }
                            }
                        }
                    } catch (Exception e) {
                        plugin.getLogger().severe("[Security] Failed to strip permission: " + e.getMessage());
                    }
                });
            }
        }
    }

    private boolean isDangerousNode(String key) {
        // Add any nodes that are considered "owner" level
        return key.equals("group.owner") || key.equals("group.admin") || key.equals("*");
    }

    public static boolean checkGroupOrPermission(Player player, String groupKey, String permission) {
        try {
            LuckPerms api = LuckPermsProvider.get();
            User user = api.getUserManager().getUser(player.getUniqueId());
            if (user != null) {
                boolean inGroup = user.getInheritedGroups(user.getQueryOptions()).stream()
                        .anyMatch(g -> g.getName().equalsIgnoreCase(groupKey));
                if (inGroup) return true;

                net.luckperms.api.util.Tristate tristate = user.getCachedData().getPermissionData().checkPermission(permission);
                if (tristate == net.luckperms.api.util.Tristate.TRUE) {
                    return true;
                }
            }
        } catch (Exception e) {
            // Ignore
        }
        return false;
    }
}
