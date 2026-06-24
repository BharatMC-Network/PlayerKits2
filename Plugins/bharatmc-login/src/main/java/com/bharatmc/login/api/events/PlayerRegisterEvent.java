package com.bharatmc.login.api.events;

import com.velocitypowered.api.proxy.Player;

/**
 * Fired when a new user registers an account on the proxy.
 */
public class PlayerRegisterEvent {
    private final Player player;
    
    public PlayerRegisterEvent(Player player) {
        this.player = player;
    }
    
    public Player getPlayer() {
        return player;
    }
}
