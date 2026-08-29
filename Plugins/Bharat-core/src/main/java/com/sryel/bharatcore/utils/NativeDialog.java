package com.sryel.bharatcore.utils;

import io.papermc.paper.dialog.Dialog;
import io.papermc.paper.registry.data.dialog.DialogBase;
import io.papermc.paper.registry.data.dialog.body.DialogBody;
import io.papermc.paper.registry.data.dialog.input.DialogInput;
import io.papermc.paper.registry.data.dialog.type.DialogType;
import io.papermc.paper.registry.data.dialog.action.DialogAction;
import io.papermc.paper.registry.data.dialog.ActionButton;
import io.papermc.paper.event.player.PlayerCustomClickEvent;
import io.papermc.paper.connection.PlayerGameConnection;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.key.Key;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.util.List;
import java.util.function.Consumer;

public class NativeDialog implements Listener {
    private final Plugin plugin;

    public NativeDialog(Plugin plugin) {
        this.plugin = plugin;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    public static void showTextInput(Player player, String title, String promptLabel, String defaultText, Consumer<String> onResult, Runnable onCancel) {
        DialogManager.pendingTextInputs.put(player.getUniqueId(), onResult);
        DialogManager.pendingCancels.put(player.getUniqueId(), onCancel);

        Key okKey  = Key.key("bharatcore", "dialog_ok");
        Key cancelKey = Key.key("bharatcore", "dialog_cancel");

        DialogAction actionOk     = DialogAction.customClick(okKey, null);
        DialogAction actionCancel = DialogAction.customClick(cancelKey, null);

        ActionButton okBtn = ActionButton.create(
            Component.text("  ✔  SUBMIT  ").color(NamedTextColor.GREEN).decorate(TextDecoration.BOLD),
            Component.empty(), 150, actionOk);
        ActionButton cancelBtn = ActionButton.create(
            Component.text("  ✖  CANCEL  ").color(NamedTextColor.RED).decorate(TextDecoration.BOLD),
            Component.empty(), 150, actionCancel);

        Component titleComp = Component.text("「 " + title + " 」").color(TextColor.fromHexString("#FFD700")).decorate(TextDecoration.BOLD);
        Component promptComp = Component.text("▶  " + promptLabel).color(TextColor.fromHexString("#00FBFF"));
        Component inputLabel = Component.text("Type below:").color(NamedTextColor.WHITE);

        Dialog dialog = Dialog.create(factory -> factory.empty()
            .type(DialogType.multiAction(List.of(okBtn), cancelBtn, 1))
            .base(DialogBase.create(
                titleComp, titleComp, true, false, DialogBase.DialogAfterAction.CLOSE,
                List.of(DialogBody.plainMessage(promptComp)),
                List.of(DialogInput.text("input", inputLabel).initial(defaultText != null ? defaultText : "").maxLength(200).width(200).build())
            ))
        );
        player.showDialog(dialog);
    }

    public static void showButtonList(Player player, String title, String body, List<DialogManager.ButtonData> buttons, Consumer<String> onResult, Runnable onCancel) {
        DialogManager.pendingButtonLists.put(player.getUniqueId(), onResult);
        DialogManager.pendingCancels.put(player.getUniqueId(), onCancel);

        List<ActionButton> actionButtons = new java.util.ArrayList<>();
        for (DialogManager.ButtonData btn : buttons) {
            Key btnKey = Key.key("bharatcore", "btn_" + btn.id);
            DialogAction action = DialogAction.customClick(btnKey, null);
            actionButtons.add(ActionButton.create(
                Component.text(btn.label).color(btn.color).decorate(TextDecoration.BOLD),
                Component.empty(), 150, action
            ));
        }

        Key cancelKey = Key.key("bharatcore", "dialog_cancel");
        DialogAction cancelAction = DialogAction.customClick(cancelKey, null);
        ActionButton cancelBtn = ActionButton.create(
            Component.text("  ✖  CANCEL  ").color(NamedTextColor.RED).decorate(TextDecoration.BOLD),
            Component.empty(), 150, cancelAction
        );

        Component titleComp = Component.text("⚜ " + title + " ⚜").color(TextColor.fromHexString("#FFD700")).decorate(TextDecoration.BOLD);
        Component bodyComp = Component.text(body).color(TextColor.fromHexString("#00FBFF"));

        Dialog dialog = Dialog.create(factory -> factory.empty()
            .type(DialogType.multiAction(actionButtons, cancelBtn, 1))
            .base(DialogBase.create(
                titleComp, titleComp, true, false, DialogBase.DialogAfterAction.CLOSE,
                List.of(DialogBody.plainMessage(bodyComp)),
                List.of()
            ))
        );
        player.showDialog(dialog);
    }

    public static void showConfirmationDialog(Player player, String title, String body, Runnable onConfirm, Runnable onCancel) {
        DialogManager.pendingConfirms.put(player.getUniqueId(), onConfirm);
        DialogManager.pendingConfirmCancels.put(player.getUniqueId(), onCancel);

        Key okKey     = Key.key("bharatcore", "confirm_ok");
        Key cancelKey = Key.key("bharatcore", "confirm_cancel");

        DialogAction actionOk     = DialogAction.customClick(okKey, null);
        DialogAction actionCancel = DialogAction.customClick(cancelKey, null);

        ActionButton okBtn = ActionButton.create(
            Component.text("  ✔  CONFIRM  ").color(NamedTextColor.GREEN).decorate(TextDecoration.BOLD),
            Component.empty(), 150, actionOk);
        ActionButton cancelBtn = ActionButton.create(
            Component.text("  ✖  CANCEL  ").color(NamedTextColor.RED).decorate(TextDecoration.BOLD),
            Component.empty(), 150, actionCancel);

        Component titleComp = Component.text("「 " + title + " 」").color(TextColor.fromHexString("#FFD700")).decorate(TextDecoration.BOLD);
        Component bodyComp = Component.text(body).color(TextColor.fromHexString("#00FBFF"));

        Dialog dialog = Dialog.create(factory -> factory.empty()
            .type(DialogType.multiAction(List.of(okBtn), cancelBtn, 1))
            .base(DialogBase.create(
                titleComp, titleComp, true, false, DialogBase.DialogAfterAction.CLOSE,
                List.of(DialogBody.plainMessage(bodyComp)),
                List.of()
            ))
        );
        player.showDialog(dialog);
    }

    @EventHandler
    public void onClick(PlayerCustomClickEvent e) {
        Key key = e.getIdentifier();
        if (!key.namespace().equals("bharatcore")) return;

        Player player;
        if (e.getCommonConnection() instanceof PlayerGameConnection conn) {
            player = conn.getPlayer();
        } else {
            return;
        }

        java.util.UUID uuid = player.getUniqueId();
        String value = key.value();

        switch (value) {
            case "dialog_cancel" -> {
                DialogManager.pendingTextInputs.remove(uuid);
                DialogManager.pendingButtonLists.remove(uuid);
                Runnable onCancel = DialogManager.pendingCancels.remove(uuid);
                if (onCancel != null) SchedulerUtil.runGlobalTask(onCancel);
            }
            case "dialog_ok" -> {
                Consumer<String> onResult = DialogManager.pendingTextInputs.remove(uuid);
                DialogManager.pendingCancels.remove(uuid);

                if (onResult != null) {
                    String result = "";
                    try {
                        var view = e.getDialogResponseView();
                        if (view != null) {
                            String text = view.getText("input");
                            if (text != null) result = text;
                        }
                    } catch (Throwable ex) {
                        try {
                            if (e.getTag() != null) {
                                String tagStr = e.getTag().string();
                                int idx = tagStr.indexOf("input:");
                                if (idx != -1) {
                                    int start = tagStr.indexOf("\"", idx + 6) + 1;
                                    int end   = tagStr.indexOf("\"", start);
                                    if (start > 0 && end > start) result = tagStr.substring(start, end);
                                }
                            }
                        } catch (Throwable ignored) {}
                    }
                    final String finalResult = result;
                    SchedulerUtil.runGlobalTask(() -> onResult.accept(finalResult));
                }
            }
            case "confirm_ok" -> {
                Runnable onConfirm = DialogManager.pendingConfirms.remove(uuid);
                DialogManager.pendingConfirmCancels.remove(uuid);
                if (onConfirm != null) SchedulerUtil.runGlobalTask(onConfirm);
            }
            case "confirm_cancel" -> {
                Runnable onCancel = DialogManager.pendingConfirmCancels.remove(uuid);
                DialogManager.pendingConfirms.remove(uuid);
                if (onCancel != null) SchedulerUtil.runGlobalTask(onCancel);
            }
            default -> {
                if (value.startsWith("btn_")) {
                    String btnId = value.substring(4);
                    Consumer<String> onClick = DialogManager.pendingButtonLists.remove(uuid);
                    DialogManager.pendingCancels.remove(uuid);
                    if (onClick != null) {
                        SchedulerUtil.runGlobalTask(() -> onClick.accept(btnId));
                    }
                }
            }
        }
    }
}
