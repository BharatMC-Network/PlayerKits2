package com.bharatmc.login.api.events;

import com.velocitypowered.api.proxy.Player;

/**
 * Fired when an authenticated player disconnects from the proxy.
 */
public class PlayerLogoutEvent {
    private final Player player;
    
    public PlayerLogoutEvent(Player player) {
        this.player = player;
    }
    
    public Player getPlayer() {
        return player;
    }
}
