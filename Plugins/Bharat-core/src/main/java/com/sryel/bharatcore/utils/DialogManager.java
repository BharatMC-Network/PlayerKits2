package com.sryel.bharatcore.utils;

import io.papermc.paper.dialog.Dialog;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.body.DialogBody;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.ActionButton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import java.util.List;
import java.util.UUID;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import io.papermc.paper.event.player.PlayerCustomClickEvent;
import io.papermc.paper.connection.PlayerGameConnection;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import net.kyori.adventure.key.Key;
import org.bukkit.Bukkit;
import com.viaversion.viaversion.api.Via;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;

public class DialogManager implements Listener {

    // Static plugin reference, set once on init
    private static Plugin PLUGIN;

    private static final Map<UUID, Consumer<String>> pendingTextInputs = new HashMap<>();
    private static final Map<UUID, Runnable> pendingCancels = new HashMap<>();
    private static final Map<UUID, Runnable> pendingConfirms = new HashMap<>();
    private static final Map<UUID, Runnable> pendingConfirmCancels = new HashMap<>();

    public DialogManager(Plugin plugin) {
        PLUGIN = plugin;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    // ─── Text Input ─────────────────────────────────────────────────────────

    public static void showTextInput(Player player, String title, String promptLabel, String defaultText, Consumer<String> onResult, Runnable onCancel) {
        // Bedrock players use Floodgate forms (handled separately) or chat fallback
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            chatFallback(player, title, promptLabel);
            pendingTextInputs.put(player.getUniqueId(), onResult);
            pendingCancels.put(player.getUniqueId(), onCancel);
            return;
        }

        if (isNativeSupported(player)) {
            pendingTextInputs.put(player.getUniqueId(), onResult);
            pendingCancels.put(player.getUniqueId(), onCancel);

            Key okKey  = Key.key("bharatcore", "dialog_ok");
            Key cancelKey = Key.key("bharatcore", "dialog_cancel");

            DialogAction actionOk     = DialogAction.customClick(okKey, null);
            DialogAction actionCancel = DialogAction.customClick(cancelKey, null);

            ActionButton okBtn = ActionButton.create(
                Component.text("  ✔  SUBMIT  ")
                    .color(NamedTextColor.GREEN)
                    .decorate(TextDecoration.BOLD),
                Component.empty(), 150, actionOk);
            ActionButton cancelBtn = ActionButton.create(
                Component.text("  ✖  CANCEL  ")
                    .color(NamedTextColor.RED)
                    .decorate(TextDecoration.BOLD),
                Component.empty(), 150, actionCancel);

            // Title: gold + bold | Body: aqua | Input label: white
            Component titleComp = Component.text("「 " + title + " 」")
                .color(TextColor.fromHexString("#FFD700"))
                .decorate(TextDecoration.BOLD);
            Component promptComp = Component.text("▶  " + promptLabel)
                .color(TextColor.fromHexString("#00FBFF"));
            Component inputLabel = Component.text("Type below:")
                .color(NamedTextColor.WHITE);

            Dialog dialog = Dialog.create(factory -> factory.empty()
                .type(DialogType.multiAction(List.of(okBtn), cancelBtn, 1))
                .base(DialogBase.create(
                    titleComp,
                    titleComp,
                    true,
                    false,
                    DialogBase.DialogAfterAction.CLOSE,
                    List.of(DialogBody.plainMessage(promptComp)),
                    List.of(
                        DialogInput.text("input", inputLabel)
                            .initial(defaultText != null ? defaultText : "")
                            .maxLength(200)
                            .width(200)
                            .build()
                    )
                ))
            );
            player.showDialog(dialog);
        } else {
            // Java < 1.21.2 → chat fallback
            pendingTextInputs.put(player.getUniqueId(), onResult);
            pendingCancels.put(player.getUniqueId(), onCancel);
            chatFallback(player, title, promptLabel);
        }
    }

    // ─── Confirmation Dialog ─────────────────────────────────────────────────

    public static void showConfirmationDialog(Player player, String title, String body, Runnable onConfirm, Runnable onCancel) {
        // Bedrock → chest GUI fallback
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            player.closeInventory();
            player.openInventory(new com.sryel.bharatcore.gui.GenericConfirmMenu(player, title, onConfirm, onCancel).getInventory());
            return;
        }

        if (isNativeSupported(player)) {
            pendingConfirms.put(player.getUniqueId(), onConfirm);
            pendingConfirmCancels.put(player.getUniqueId(), onCancel);

            Key okKey     = Key.key("bharatcore", "confirm_ok");
            Key cancelKey = Key.key("bharatcore", "confirm_cancel");

            DialogAction actionOk     = DialogAction.customClick(okKey, null);
            DialogAction actionCancel = DialogAction.customClick(cancelKey, null);

            ActionButton okBtn = ActionButton.create(
                Component.text("  ✔  CONFIRM  ")
                    .color(NamedTextColor.GREEN)
                    .decorate(TextDecoration.BOLD),
                Component.empty(), 150, actionOk);
            ActionButton cancelBtn = ActionButton.create(
                Component.text("  ✖  CANCEL  ")
                    .color(NamedTextColor.RED)
                    .decorate(TextDecoration.BOLD),
                Component.empty(), 150, actionCancel);

            Component titleComp = Component.text("「 " + title + " 」")
                .color(TextColor.fromHexString("#FFD700"))
                .decorate(TextDecoration.BOLD);
            Component bodyComp = Component.text(body)
                .color(TextColor.fromHexString("#00FBFF"));

            Dialog dialog = Dialog.create(factory -> factory.empty()
                .type(DialogType.multiAction(List.of(okBtn), cancelBtn, 1))
                .base(DialogBase.create(
                    titleComp,
                    titleComp,
                    true,
                    false,
                    DialogBase.DialogAfterAction.CLOSE,
                    List.of(DialogBody.plainMessage(bodyComp)),
                    List.of()
                ))
            );
            player.showDialog(dialog);
        } else {
            // Java < 1.21.2 → chest GUI fallback
            player.closeInventory();
            player.openInventory(new com.sryel.bharatcore.gui.GenericConfirmMenu(player, title, onConfirm, onCancel).getInventory());
        }
    }

    // ─── Event Handler ────────────────────────────────────────────────────────

    @EventHandler
    public void onClick(PlayerCustomClickEvent e) {
        Key key = e.getIdentifier();
        if (!key.namespace().equals("bharatcore")) return;

        // Resolve player from connection
        Player player;
        if (e.getCommonConnection() instanceof PlayerGameConnection conn) {
            player = conn.getPlayer();
        } else {
            return;
        }

        UUID uuid = player.getUniqueId();
        String value = key.value();

        switch (value) {
            case "dialog_cancel" -> {
                pendingTextInputs.remove(uuid);
                Runnable onCancel = pendingCancels.remove(uuid);
                if (onCancel != null) Bukkit.getScheduler().runTask(PLUGIN, onCancel);
            }
            case "dialog_ok" -> {
                Consumer<String> onResult = pendingTextInputs.remove(uuid);
                pendingCancels.remove(uuid);

                if (onResult != null) {
                    // Use getDialogResponseView() — the correct Paper API method
                    String result = "";
                    try {
                        var view = e.getDialogResponseView();
                        if (view != null) {
                            String text = view.getText("input");
                            if (text != null) result = text;
                        }
                    } catch (Throwable ex) {
                        // Fallback: raw tag string if API unavailable
                        try {
                            if (e.getTag() != null) {
                                String tagStr = e.getTag().string();
                                int idx = tagStr.indexOf("input:");
                                if (idx != -1) {
                                    // Could be input:"value" or input:"value"
                                    int start = tagStr.indexOf("\"", idx + 6) + 1;
                                    int end   = tagStr.indexOf("\"", start);
                                    if (start > 0 && end > start) result = tagStr.substring(start, end);
                                }
                            }
                        } catch (Throwable ignored) {}
                    }
                    final String finalResult = result;
                    Bukkit.getScheduler().runTask(PLUGIN, () -> onResult.accept(finalResult));
                }
            }
            case "confirm_ok" -> {
                Runnable onConfirm = pendingConfirms.remove(uuid);
                pendingConfirmCancels.remove(uuid);
                if (onConfirm != null) Bukkit.getScheduler().runTask(PLUGIN, onConfirm);
            }
            case "confirm_cancel" -> {
                Runnable onCancel = pendingConfirmCancels.remove(uuid);
                pendingConfirms.remove(uuid);
                if (onCancel != null) Bukkit.getScheduler().runTask(PLUGIN, onCancel);
            }
        }
    }

    // ─── Chat Fallback Listener ───────────────────────────────────────────────

    @EventHandler(priority = org.bukkit.event.EventPriority.LOWEST)
    public void onChatInput(io.papermc.paper.event.player.AsyncChatEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();

        if (!pendingTextInputs.containsKey(uuid)) return;

        event.setCancelled(true);
        String input = PlainTextComponentSerializer.plainText().serialize(event.message()).trim();

        if (input.equalsIgnoreCase("cancel")) {
            Runnable onCancel = pendingCancels.remove(uuid);
            pendingTextInputs.remove(uuid);
            if (onCancel != null) Bukkit.getScheduler().runTask(PLUGIN, onCancel);
            CC.send(player, "<red>Action cancelled.");
            return;
        }

        Consumer<String> onResult = pendingTextInputs.remove(uuid);
        pendingCancels.remove(uuid);
        if (onResult != null) {
            Bukkit.getScheduler().runTask(PLUGIN, () -> onResult.accept(input));
        }
    }

    // ─── Cleanup on Quit ─────────────────────────────────────────────────────

    @EventHandler
    public void onPlayerQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        pendingTextInputs.remove(uuid);
        pendingCancels.remove(uuid);
        pendingConfirms.remove(uuid);
        pendingConfirmCancels.remove(uuid);
    }

    // ─── Helpers ─────────────────────────────────────────────────────────────

    /**
     * Returns true if the player is on a 1.21.2+ Java client (protocol >= 768).
     * Bedrock players are excluded here — handle them separately first.
     */
    private static boolean isNativeSupported(Player player) {
        try {
            if (Bukkit.getPluginManager().getPlugin("ViaVersion") != null) {
                int version = Via.getAPI().getPlayerVersion(player.getUniqueId());
                return version >= 768; // 1.21.2+
            }
        } catch (Throwable ignored) {}
        // No ViaVersion = server is already 1.21.2+, assume native supported
        return true;
    }

    private static void chatFallback(Player player, String title, String promptLabel) {
        player.closeInventory();
        CC.send(player, "\n<#00fbff><bold>" + title + "</bold>\n<gray>" + promptLabel + " Please type in chat.\n<gray>Type <white>cancel <gray>to abort.\n");
    }
}
