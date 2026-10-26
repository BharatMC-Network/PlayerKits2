package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

/**
 * LinkCommand — /link and /discord link on Velocity
 * Generates an in-game verification code to link with Discord bot
 */
public class LinkCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public LinkCommand(BharatMCSocial plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player player)) {
            invocation.source().sendMessage(Component.text("This command can only be run by a player.", NamedTextColor.RED));
            return;
        }

        player.sendMessage(Component.text("⏳ Generating your Discord link code...", NamedTextColor.GRAY));

        // Direct Redis execution — no HTTP overhead or REST requests needed!
        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            try {
                String code = plugin.getRedisManager().withConnection(cmds -> {
                    String userKey = "bmc:link:user:" + player.getUsername().toLowerCase();
                    String existing = cmds.get(userKey);
                    if (existing != null) {
                        return existing;
                    }

                    // Generate a 6-character code
                    String chars = "23456789ABCDEFGHJKLMNPQRSTUVWXYZ";
                    StringBuilder sb = new StringBuilder("BMC-");
                    java.security.SecureRandom rng = new java.security.SecureRandom();
                    for (int i = 0; i < 6; i++) {
                        sb.append(chars.charAt(rng.nextInt(chars.length())));
                    }
                    String newCode = sb.toString();

                    com.google.gson.JsonObject payload = new com.google.gson.JsonObject();
                    payload.addProperty("username", player.getUsername());
                    payload.addProperty("uuid", player.getUniqueId().toString());
                    payload.addProperty("createdAt", System.currentTimeMillis());

                    // Store code in Redis with 5 minute TTL (300 seconds)
                    cmds.setex("bmc:link:code:" + newCode, 300, payload.toString());
                    cmds.setex(userKey, 300, newCode);
                    return newCode;
                });

                Component copyableCode = Component.text(code, NamedTextColor.YELLOW, TextDecoration.BOLD)
                    .hoverEvent(HoverEvent.showText(Component.text("Click to copy link code", NamedTextColor.GRAY)))
                    .clickEvent(ClickEvent.copyToClipboard(code));

                Component discordLink = Component.text("[Click to Join Discord]", NamedTextColor.BLUE, TextDecoration.UNDERLINED)
                    .hoverEvent(HoverEvent.showText(Component.text("https://discord.gg/bharatmc", NamedTextColor.AQUA)))
                    .clickEvent(ClickEvent.openUrl("https://discord.gg/bharatmc"));

                player.sendMessage(Component.text()
                    .append(Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", NamedTextColor.DARK_GRAY))
                    .append(Component.text("           BHARATMC DISCORD LINK\n\n", NamedTextColor.GOLD, TextDecoration.BOLD))
                    .append(Component.text("Your Verification Code: ", NamedTextColor.WHITE))
                    .append(copyableCode)
                    .append(Component.text("\n\n1. Join our Discord: ", NamedTextColor.GRAY))
                    .append(discordLink)
                    .append(Component.text("\n2. In any channel or bot DM, run:\n   ", NamedTextColor.GRAY))
                    .append(Component.text("/link code:" + code, NamedTextColor.AQUA, TextDecoration.BOLD)
                        .clickEvent(ClickEvent.copyToClipboard("/link code:" + code))
                        .hoverEvent(HoverEvent.showText(Component.text("Click to copy command", NamedTextColor.GRAY))))
                    .append(Component.text("\n\n⏳ This code will expire in 5 minutes.", NamedTextColor.DARK_GRAY, TextDecoration.ITALIC))
                    .append(Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", NamedTextColor.DARK_GRAY))
                    .build()
                );
            } catch (Exception e) {
                plugin.getLogger().error("Failed to generate link code via Redis: " + e.getMessage());
                player.sendMessage(Component.text("❌ Failed to generate link code. Please try again later.", NamedTextColor.RED));
            }
        }).schedule();
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return true; // All players can link their accounts
    }
}
