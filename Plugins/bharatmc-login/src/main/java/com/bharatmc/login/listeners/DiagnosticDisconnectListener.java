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
        String username = (event != null && event.getPlayer() != null) ? event.getPlayer().getUsername() : "unknown";
        System.out.println("[RawDebug-Diagnostic-FIRST] DisconnectEvent fired for " + username);
    }
    
    @Subscribe(order = PostOrder.LAST)
    public void onDisconnectLate(DisconnectEvent event) {
        String username = (event != null && event.getPlayer() != null) ? event.getPlayer().getUsername() : "unknown";
        System.out.println("[RawDebug-Diagnostic-LAST] DisconnectEvent fired for " + username);
    }
}
