package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;

/**
 * UnlinkCommand — /unlink and /discord unlink on Velocity
 * Unlinks the player's Minecraft account from Discord.
 */
public class UnlinkCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    public UnlinkCommand(BharatMCSocial plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player player)) {
            invocation.source().sendMessage(Component.text("This command can only be run by a player.", NamedTextColor.RED));
            return;
        }

        player.sendMessage(Component.text("⏳ Processing account unlinking...", NamedTextColor.GRAY));

        plugin.getApiClient().unlinkAccount(player.getUsername())
            .thenAccept(res -> {
                if (res != null && res.has("success") && res.get("success").getAsBoolean()) {
                    player.sendMessage(Component.text()
                        .append(Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", NamedTextColor.DARK_GRAY))
                        .append(Component.text("           BHARATMC DISCORD LINK\n\n", NamedTextColor.GOLD, TextDecoration.BOLD))
                        .append(Component.text("✅ Your Discord account has been unlinked successfully!\n", NamedTextColor.GREEN))
                        .append(Component.text("You can link a new account anytime with ", NamedTextColor.GRAY))
                        .append(Component.text("/link", NamedTextColor.AQUA, TextDecoration.BOLD))
                        .append(Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", NamedTextColor.DARK_GRAY))
                        .build()
                    );
                } else {
                    String msg = (res != null && res.has("message")) ? res.get("message").getAsString() : "No linked account found.";
                    player.sendMessage(Component.text("❌ " + msg, NamedTextColor.RED));
                }
            })
            .exceptionally(ex -> {
                plugin.getLogger().error("Error calling /internal/link/unlink: {}", ex.getMessage());
                player.sendMessage(Component.text("❌ Authentication service timeout. Please try again later.", NamedTextColor.RED));
                return null;
            });
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return true;
    }
}

