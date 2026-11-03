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

        player.sendMessage(Component.text("⏳ Checking account status and generating your link code...", NamedTextColor.GRAY));

        plugin.getApiClient().generateLinkCode(player.getUsername(), player.getUniqueId())
            .thenAccept(res -> {
                if (res == null || !res.has("success") || !res.get("success").getAsBoolean()) {
                    String msg = (res != null && res.has("message")) ? res.get("message").getAsString() : "Internal server error";
                    plugin.getLogger().warn("Failed to generate link code for {}: {}", player.getUsername(), msg);
                    player.sendMessage(Component.text("❌ Failed to generate link code: " + msg, NamedTextColor.RED));
                    return;
                }

                // If player is already linked, notify them clearly without issuing a new code
                if (res.has("alreadyLinked") && res.get("alreadyLinked").getAsBoolean()) {
                    String discordTag = "Unknown";
                    if (res.has("data") && res.getAsJsonObject("data").has("discordUsername")) {
                        discordTag = res.getAsJsonObject("data").get("discordUsername").getAsString();
                    }

                    player.sendMessage(Component.text()
                        .append(Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", NamedTextColor.DARK_GRAY))
                        .append(Component.text("           BHARATMC DISCORD LINK\n\n", NamedTextColor.GOLD, TextDecoration.BOLD))
                        .append(Component.text("ℹ️ Your Minecraft account is already linked to Discord!\n", NamedTextColor.YELLOW))
                        .append(Component.text("Linked Discord: ", NamedTextColor.GRAY))
                        .append(Component.text(discordTag, NamedTextColor.AQUA, TextDecoration.BOLD))
                        .append(Component.text("\n\nTo unlink your account, run ", NamedTextColor.GRAY))
                        .append(Component.text("/unlink", NamedTextColor.WHITE, TextDecoration.BOLD))
                        .append(Component.text(" in the BharatMC Discord server.", NamedTextColor.GRAY))
                        .append(Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", NamedTextColor.DARK_GRAY))
                        .build()
                    );
                    return;
                }

                String code = res.has("code") ? res.get("code").getAsString() : null;
                if (code == null) {
                    player.sendMessage(Component.text("❌ Received invalid code from authentication server.", NamedTextColor.RED));
                    return;
                }

                int expirySeconds = res.has("expiresInSeconds") ? res.get("expiresInSeconds").getAsInt() : 300;
                int expiryMinutes = Math.max(1, expirySeconds / 60);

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
                    .append(Component.text("\n\n⏳ This code will expire in " + expiryMinutes + " minutes.", NamedTextColor.DARK_GRAY, TextDecoration.ITALIC))
                    .append(Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", NamedTextColor.DARK_GRAY))
                    .build()
                );
            })
            .exceptionally(ex -> {
                plugin.getLogger().error("Error calling backend /internal/link/generate-code: {}", ex.getMessage());
                player.sendMessage(Component.text("❌ Authentication service timeout. Please try again later.", NamedTextColor.RED));
                return null;
            });
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return true; // All players can link their accounts
    }
}
