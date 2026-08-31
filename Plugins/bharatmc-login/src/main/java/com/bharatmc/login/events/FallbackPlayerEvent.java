package com.bharatmc.login.events;

import com.velocitypowered.api.event.ResultedEvent;
import com.velocitypowered.api.proxy.Player;
import net.kyori.adventure.text.Component;

public class FallbackPlayerEvent implements ResultedEvent<ResultedEvent.GenericResult> {
    private final Player player;
    private final Component reason;
    private GenericResult result;

    public FallbackPlayerEvent(Player player, Component reason) {
        this.player = player;
        this.reason = reason;
        this.result = GenericResult.allowed();
    }

    public FallbackPlayerEvent(Player player, String reason) {
        this.player = player;
        this.reason = Component.text(reason);
        this.result = GenericResult.allowed();
    }

    public Player getPlayer() {
        return player;
    }

    public Component getReason() {
        return reason;
    }

    @Override
    public GenericResult getResult() {
        return result;
    }

    @Override
    public void setResult(GenericResult result) {
        this.result = result;
    }
}
