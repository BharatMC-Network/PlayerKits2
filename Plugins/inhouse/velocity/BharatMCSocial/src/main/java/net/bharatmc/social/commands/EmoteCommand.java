package net.bharatmc.social.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/** /emote <hug|wave|gg|highfive|poke> <player> — also callable via aliases /hug /wave etc. */
public class EmoteCommand implements SimpleCommand {

    private final BharatMCSocial plugin;

    private static final List<String> EMOTES = List.of("hug", "wave", "gg", "highfive", "poke");

    // emote → [lang-key-sender, lang-key-receiver]
    private static final Map<String, String[]> EMOTE_KEYS = Map.of(
        "hug",      new String[]{"emote.hug-sender",      "emote.hug-receiver"},
        "wave",     new String[]{"emote.wave-sender",     "emote.wave-receiver"},
        "gg",       new String[]{"emote.gg-sender",       "emote.gg-receiver"},
        "highfive", new String[]{"emote.highfive-sender", "emote.highfive-receiver"},
        "poke",     new String[]{"emote.poke-sender",     "emote.poke-receiver"}
    );

    // per-player cooldown tracking
    private final Map<UUID, Long> cooldowns = new ConcurrentHashMap<>();

    public EmoteCommand(BharatMCSocial plugin) { this.plugin = plugin; }

    @Override
    public void execute(Invocation invocation) {
        if (!(invocation.source() instanceof Player sender)) return;

        if (!plugin.getConfig().isEmotesEnabled()) {
            sender.sendMessage(plugin.getLang().get("emote.disabled"));
            return;
        }

        String[] args = invocation.arguments();
        String cmdAlias = invocation.alias().toLowerCase();

        String emoteName;
        String targetName;

        if (EMOTES.contains(cmdAlias)) {
            // Called as /hug, /wave, etc.
            emoteName = cmdAlias;
            if (args.length < 1) {
                sender.sendMessage(plugin.getLang().get("emote.usage"));
                return;
            }
            targetName = args[0];
        } else {
            // Called as /emote <type> <player>
            if (args.length < 2) {
                sender.sendMessage(plugin.getLang().get("emote.usage"));
                return;
            }
            emoteName = args[0].toLowerCase();
            targetName = args[1];
        }

        if (!EMOTES.contains(emoteName)) {
            sender.sendMessage(plugin.getLang().raw("emote.invalid", "{list}", String.join(", ", EMOTES)));
            return;
        }

        if (sender.getUsername().equalsIgnoreCase(targetName)) {
            sender.sendMessage(plugin.getLang().get("emote.self"));
            return;
        }

        // Cooldown check
        long now = System.currentTimeMillis();
        long last = cooldowns.getOrDefault(sender.getUniqueId(), 0L);
        long cooldownMs = plugin.getConfig().getEmoteCooldown() * 1000L;
        if ((now - last) < cooldownMs) {
            long remaining = (cooldownMs - (now - last)) / 1000;
            sender.sendMessage(plugin.getLang().raw("emote.cooldown", "{seconds}", String.valueOf(remaining)));
            return;
        }

        plugin.getServer().getPlayer(targetName).ifPresentOrElse(target -> {
            if (plugin.getMessageRouter().isDnd(target.getUniqueId())) {
                sender.sendMessage(plugin.getLang().raw("emote.dnd", "{player}", targetName));
                return;
            }

            String[] keys = EMOTE_KEYS.get(emoteName);

            sender.sendMessage(plugin.getLang().raw(keys[0],
                "{sender}", sender.getUsername(), "{receiver}", targetName));
            target.sendMessage(plugin.getLang().raw(keys[1],
                "{sender}", sender.getUsername(), "{receiver}", targetName));
            target.sendActionBar(plugin.getLang().raw(keys[1],
                "{sender}", sender.getUsername(), "{receiver}", targetName));

            cooldowns.put(sender.getUniqueId(), now);

        }, () -> sender.sendMessage(plugin.getLang().raw("general.no-player", "{player}", targetName)));
    }

    @Override
    public List<String> suggest(Invocation invocation) {
        String cmdAlias = invocation.alias().toLowerCase();
        if (EMOTES.contains(cmdAlias)) {
            String p = invocation.arguments().length >= 1 ? invocation.arguments()[0].toLowerCase() : "";
            return plugin.getPlayerCacheManager().getSuggestions(p);
        }
        if (invocation.arguments().length <= 1) return EMOTES;
        if (invocation.arguments().length == 2) {
            String p = invocation.arguments()[1].toLowerCase();
            return plugin.getPlayerCacheManager().getSuggestions(p);
        }
        return List.of();
    }

    @Override
    public boolean hasPermission(Invocation invocation) {
        return invocation.source().hasPermission("bharatmc.social.emote");
    }
}
