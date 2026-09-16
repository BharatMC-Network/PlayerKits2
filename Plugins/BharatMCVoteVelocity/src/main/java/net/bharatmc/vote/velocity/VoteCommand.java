package net.bharatmc.vote.velocity;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.command.CommandSource;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import java.net.URI;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class VoteCommand implements SimpleCommand {

    private final BharatMCVoteVelocity plugin;

    public VoteCommand(BharatMCVoteVelocity plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(Invocation invocation) {
        CommandSource source = invocation.source();
        
        String voteUrl = null;
        if (plugin.getConfig() != null && plugin.getConfig().voteUrl != null) {
            voteUrl = plugin.getConfig().voteUrl.trim();
        }

        if (voteUrl == null || voteUrl.isEmpty()) {
            String backendUrl = plugin.getConfig() != null ? plugin.getConfig().backendUrl : null;
            if (backendUrl != null && !backendUrl.trim().isEmpty()) {
                try {
                    URI uri = URI.create(backendUrl.trim());
                    String scheme = uri.getScheme() != null ? uri.getScheme() : "https";
                    String host = uri.getHost();
                    if (host != null && host.startsWith("api.")) {
                        host = host.substring(4);
                    }
                    int port = uri.getPort();
                    String portStr = (port > 0 && port != 80 && port != 443) ? ":" + port : "";
                    voteUrl = scheme + "://" + host + portStr + "/vote";
                } catch (Exception e) {
                    voteUrl = "https://bharatmc.net/vote";
                }
            } else {
                voteUrl = "https://bharatmc.net/vote";
            }
        }

        if (!voteUrl.startsWith("http://") && !voteUrl.startsWith("https://")) {
            voteUrl = "https://" + voteUrl;
        }
        
        source.sendMessage(Component.text("Vote for rewards at: ", NamedTextColor.GRAY)
                .append(Component.text(voteUrl, NamedTextColor.AQUA)
                        .clickEvent(ClickEvent.openUrl(voteUrl))
                        .hoverEvent(HoverEvent.showText(Component.text("Click to open link!", NamedTextColor.YELLOW)))
                        .decorate(TextDecoration.UNDERLINED)));
    }

    @Override
    public boolean hasPermission(final Invocation invocation) {
        return true; // No permission required
    }

    @Override
    public List<String> suggest(final Invocation invocation) {
        return Collections.emptyList();
    }

    @Override
    public CompletableFuture<List<String>> suggestAsync(final Invocation invocation) {
        return CompletableFuture.completedFuture(Collections.emptyList());
    }
}

