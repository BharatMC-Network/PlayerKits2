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

        // 1. Authoritative check via API client (queries Postgres database users table)
        plugin.getApiClient().generateLinkCode(player.getUsername(), player.getUniqueId())
            .thenAccept(res -> {
                if (res != null && res.has("success") && res.get("success").getAsBoolean()) {
                    if (res.has("alreadyLinked") && res.get("alreadyLinked").getAsBoolean()) {
                        String discordTag = "Unknown";
                        if (res.has("data") && res.getAsJsonObject("data").has("discordUsername")) {
                            discordTag = res.getAsJsonObject("data").get("discordUsername").getAsString();
                        }
                        sendAlreadyLinkedMessage(player, discordTag);
                        return;
                    }

                    String code = res.has("code") ? res.get("code").getAsString() : null;
                    if (code != null) {
                        int expirySeconds = res.has("expiresInSeconds") ? res.get("expiresInSeconds").getAsInt() : 300;
                        sendLinkCodeMessage(player, code, expirySeconds);
                        return;
                    }
                }

                // If API returned error or empty, try direct Redis fallback
                fallbackToRedis(player);
            })
            .exceptionally(ex -> {
                plugin.getLogger().warn("Backend API check failed, falling back to direct Redis: {}", ex.getMessage());
                fallbackToRedis(player);
                return null;
            });
    }

    private void fallbackToRedis(Player player) {
        if (plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed()) {
            try {
                net.bharatmc.social.redis.SocialRedisManager.LinkCodeResult redisResult =
                        plugin.getRedisManager().generateLinkCodeDirect(player.getUsername(), player.getUniqueId());

                if (redisResult != null && redisResult.success) {
                    if (redisResult.alreadyLinked) {
                        sendAlreadyLinkedMessage(player, redisResult.discordUsername != null ? redisResult.discordUsername : "Unknown");
                    } else {
                        sendLinkCodeMessage(player, redisResult.code, redisResult.expiresInSeconds);
                    }
                    return;
                }
            } catch (Exception redisEx) {
                plugin.getLogger().warn("Direct Redis fallback also failed: {}", redisEx.getMessage());
            }
        }
        player.sendMessage(Component.text("❌ Authentication service timeout. Please try again later.", NamedTextColor.RED));
    }

    private void sendAlreadyLinkedMessage(Player player, String discordTag) {
        player.sendMessage(Component.text()
            .append(Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", NamedTextColor.DARK_GRAY))
            .append(Component.text("           BHARATMC DISCORD LINK\n\n", NamedTextColor.GOLD, TextDecoration.BOLD))
            .append(Component.text("ℹ️ Your Minecraft account is already linked to Discord!\n", NamedTextColor.YELLOW))
            .append(Component.text("Linked Discord: ", NamedTextColor.GRAY))
            .append(Component.text(discordTag, NamedTextColor.AQUA, TextDecoration.BOLD))
            .append(Component.text("\n\nTo unlink your account, run ", NamedTextColor.GRAY))
            .append(Component.text("/unlink", NamedTextColor.WHITE, TextDecoration.BOLD)
                .clickEvent(ClickEvent.suggestCommand("/unlink"))
                .hoverEvent(HoverEvent.showText(Component.text("Click to unlink in-game", NamedTextColor.GRAY))))
            .append(Component.text(" in-game, or in the BharatMC Discord server.", NamedTextColor.GRAY))
            .append(Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", NamedTextColor.DARK_GRAY))
            .build()
        );
    }

    private void sendLinkCodeMessage(Player player, String code, int expirySeconds) {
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
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return true; // All players can link their accounts
    }
}
