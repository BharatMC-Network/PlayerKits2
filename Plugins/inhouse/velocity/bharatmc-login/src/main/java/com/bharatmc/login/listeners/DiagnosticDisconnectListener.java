package com.bharatmc.login.listeners;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.event.PostOrder;
import com.bharatmc.login.BharatLogin;

public class DiagnosticDisconnectListener {
    private final BharatLogin plugin;

    public DiagnosticDisconnectListener(BharatLogin plugin) {
        this.plugin = plugin;
    }

    @Subscribe(order = PostOrder.FIRST)
    public void onDisconnectEarly(DisconnectEvent event) {
        if (plugin.isDebugEnabled()) {
            String username = (event != null && event.getPlayer() != null) ? event.getPlayer().getUsername() : "unknown";
            plugin.debug("[DEBUG][SESSION] DISCONNECT_FIRST username={}", username);
        }
    }
    
    @Subscribe(order = PostOrder.LAST)
    public void onDisconnectLate(DisconnectEvent event) {
        if (plugin.isDebugEnabled()) {
            String username = (event != null && event.getPlayer() != null) ? event.getPlayer().getUsername() : "unknown";
            plugin.debug("[DEBUG][SESSION] DISCONNECT_LAST username={}", username);
        }
    }

}
