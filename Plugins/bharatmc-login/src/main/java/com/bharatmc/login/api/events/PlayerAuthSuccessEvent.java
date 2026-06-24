package com.bharatmc.login.api.events;

import com.velocitypowered.api.proxy.Player;

/**
 * Fired when a player successfully logs in via the auth system.
 * (This includes password login, premium auto-login, session resume, or 2FA completion).
 */
public class PlayerAuthSuccessEvent {
    private final Player player;
    
    public PlayerAuthSuccessEvent(Player player) {
        this.player = player;
    }
    
    public Player getPlayer() {
        return player;
    }
}
