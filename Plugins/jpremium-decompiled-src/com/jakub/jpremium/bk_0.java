/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.command.CommandExecuteEvent
 *  com.velocitypowered.api.event.command.CommandExecuteEvent$CommandResult
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.command.CommandExecuteEvent;
import com.velocitypowered.api.proxy.Player;
import java.util.List;
import java.util.Objects;

/*
 * Renamed from com.jakub.jpremium.bK
 */
public class bk_0 {
    private final bz_0 a;
    private final as_0 b;

    public bk_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity.a();
        this.b = jPremiumVelocity.m();
    }

    @Subscribe
    public void a(CommandExecuteEvent commandExecuteEvent) {
        if (commandExecuteEvent.getCommandSource() instanceof Player) {
            List<String> list;
            Player player = (Player)commandExecuteEvent.getCommandSource();
            at_0 at_02 = this.b.a(player.getUniqueId()).orElse(null);
            if (Objects.isNull(at_02)) {
                commandExecuteEvent.setResult(CommandExecuteEvent.CommandResult.denied());
                return;
            }
            if (!at_02.isLogged() && !(list = this.a.d("logoutUserCommands")).contains(this.b(commandExecuteEvent))) {
                commandExecuteEvent.setResult(CommandExecuteEvent.CommandResult.denied());
            }
        }
    }

    private String b(CommandExecuteEvent commandExecuteEvent) {
        return commandExecuteEvent.getCommand().split(" ")[0];
    }
}

