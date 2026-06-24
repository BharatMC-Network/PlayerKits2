package net.bharatmc.vote.velocity;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.command.CommandSource;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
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
        
        String backendUrl = plugin.getConfig().backendUrl;
        String voteUrl;
        if (backendUrl != null && !backendUrl.isEmpty()) {
            if (backendUrl.endsWith("/")) backendUrl = backendUrl.substring(0, backendUrl.length() - 1);
            String storeBase = backendUrl.replace("/api", "");
            voteUrl = storeBase + "/vote";
        } else {
            voteUrl = "https://bharatmc.net/vote";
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

