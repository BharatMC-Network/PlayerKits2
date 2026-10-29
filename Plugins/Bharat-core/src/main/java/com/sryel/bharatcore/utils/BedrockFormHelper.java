package com.sryel.bharatcore.utils;

import org.bukkit.entity.Player;
import java.util.List;
import java.util.function.Consumer;

/**
 * Isolated helper class for Geyser/Cumulus Form creation.
 * Placed in its own class so DialogManager bytecode verification
 * succeeds even when Cumulus classes are not present on the server classpath.
 */
public class BedrockFormHelper {

    public static void showSimpleForm(Player player, String title, String body, 
                                      List<DialogManager.ButtonData> buttons, 
                                      Consumer<String> onResult, Runnable onCancel) {
        try {
            org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
                    .title(CC.toBedrock(title))
                    .content(CC.toBedrock(body));

            for (DialogManager.ButtonData btn : buttons) {
                form.button(CC.toBedrock(btn.label));
            }

            form.validResultHandler(response -> {
                int index = response.clickedButtonId();
                if (index >= 0 && index < buttons.size()) {
                    String clickedId = buttons.get(index).id;
                    SchedulerUtil.runGlobalTask(() -> onResult.accept(clickedId));
                }
            });

            form.closedOrInvalidResultHandler(response -> {
                if (onCancel != null) SchedulerUtil.runGlobalTask(onCancel);
            });

            FloodgateUtil.sendForm(player, form.build());
        } catch (Throwable t) {
            // Cumulus not present or incompatible version
            if (onCancel != null) {
                SchedulerUtil.runGlobalTask(onCancel);
            }
        }
    }
}
