package com.sryel.bharatcore.utils;

import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import java.util.List;
import java.util.UUID;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.Bukkit;
import com.viaversion.viaversion.api.Via;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;

public class DialogManager implements Listener {

    private static Plugin PLUGIN;
    
    // Check if the server actually has the Paper Dialog API classes loaded
    private static final boolean HAS_DIALOG_API;
    static {
        boolean hasApi = false;
        try {
            Class.forName("io.papermc.paper.registry.data.dialog.action.DialogAction");
            hasApi = true;
        } catch (Throwable t) {}
        HAS_DIALOG_API = hasApi;
    }

    public static class ButtonData {
        public final String id;
        public final String label;
        public final NamedTextColor color;
        public ButtonData(String id, String label, NamedTextColor color) {
            this.id = id;
            this.label = label;
            this.color = color;
        }
    }

    static final Map<UUID, Consumer<String>> pendingTextInputs = new HashMap<>();
    static final Map<UUID, Consumer<String>> pendingButtonLists = new HashMap<>();
    static final Map<UUID, Runnable> pendingCancels = new HashMap<>();
    static final Map<UUID, Runnable> pendingConfirms = new HashMap<>();
    static final Map<UUID, Runnable> pendingConfirmCancels = new HashMap<>();

    public DialogManager(Plugin plugin) {
        PLUGIN = plugin;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
        
        if (HAS_DIALOG_API) {
            new NativeDialog(plugin);
        }
    }

    // ─── Text Input ─────────────────────────────────────────────────────────

    public static void showTextInput(Player player, String title, String promptLabel, String defaultText, Consumer<String> onResult, Runnable onCancel) {
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            chatFallback(player, title, promptLabel);
            pendingTextInputs.put(player.getUniqueId(), onResult);
            pendingCancels.put(player.getUniqueId(), onCancel);
            return;
        }

        if (HAS_DIALOG_API && isNativeSupported(player)) {
            NativeDialog.showTextInput(player, title, promptLabel, defaultText, onResult, onCancel);
            return;
        }

        // Java fallback
        pendingTextInputs.put(player.getUniqueId(), onResult);
        pendingCancels.put(player.getUniqueId(), onCancel);
        chatFallback(player, title, promptLabel);
    }

    // 🔹 Button List Dialog 🔹

    public static void showButtonList(Player player, String title, String body, List<ButtonData> buttons, Consumer<String> onResult, Runnable onCancel) {
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
                .title(title)
                .content(body);
            for (ButtonData btn : buttons) {
                form.button(btn.label);
            }
            form.validResultHandler(response -> {
                int index = response.clickedButtonId();
                if (index >= 0 && index < buttons.size()) {
                    String clickedId = buttons.get(index).id;
                    com.sryel.bharatcore.utils.SchedulerUtil.runGlobalTask(() -> onResult.accept(clickedId));
                }
            });
            form.closedOrInvalidResultHandler(response -> {
                if (onCancel != null) com.sryel.bharatcore.utils.SchedulerUtil.runGlobalTask(onCancel);
            });
            FloodgateUtil.sendForm(player, form.build());
            return;
        }

        if (HAS_DIALOG_API && isNativeSupported(player)) {
            NativeDialog.showButtonList(player, title, body, buttons, onResult, onCancel);
        }
        // Fallback for older Java handled in the specific Menu classes
    }

    // 🔹 Confirmation Dialog 🔹─────────────────────────────────────────────────

    public static void showConfirmationDialog(Player player, String title, String body, Runnable onConfirm, Runnable onCancel) {
        if (FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            player.closeInventory();
            player.openInventory(new com.sryel.bharatcore.gui.GenericConfirmMenu(player, title, onConfirm, onCancel).getInventory());
            return;
        }

        if (HAS_DIALOG_API && isNativeSupported(player)) {
            NativeDialog.showConfirmationDialog(player, title, body, onConfirm, onCancel);
            return;
        }
        
        // Java fallback
        player.closeInventory();
        player.openInventory(new com.sryel.bharatcore.gui.GenericConfirmMenu(player, title, onConfirm, onCancel).getInventory());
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
            if (onCancel != null) SchedulerUtil.runGlobalTask(onCancel);
            CC.send(player, "<error>Action cancelled.");
            return;
        }

        Consumer<String> onResult = pendingTextInputs.remove(uuid);
        pendingCancels.remove(uuid);
        if (onResult != null) {
            SchedulerUtil.runGlobalTask(() -> onResult.accept(input));
        }
    }

    // ─── Cleanup on Quit ─────────────────────────────────────────────────────

    @EventHandler
    public void onPlayerQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        UUID uuid = event.getPlayer().getUniqueId();
        pendingTextInputs.remove(uuid);
        pendingButtonLists.remove(uuid);
        pendingCancels.remove(uuid);
        pendingConfirms.remove(uuid);
        pendingConfirmCancels.remove(uuid);
    }

    // ─── Helpers ─────────────────────────────────────────────────────────────

    public static boolean isNativeSupported(Player player) {
        try {
            if (Bukkit.getPluginManager().getPlugin("ViaVersion") != null) {
                int version = Via.getAPI().getPlayerVersion(player.getUniqueId());
                return version >= 768; // 1.21.2+
            }
        } catch (Throwable ignored) {}
        return true;
    }

    private static void chatFallback(Player player, String title, String promptLabel) {
        player.closeInventory();
        CC.send(player, "\n<#00fbff><bold>" + title + "</bold>\n<gray>" + promptLabel + " Please type in chat.\n<gray>Type <white>cancel <gray>to abort.\n");
    }
}
