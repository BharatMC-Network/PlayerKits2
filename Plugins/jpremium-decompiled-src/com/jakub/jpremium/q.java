/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.chat.TextComponent
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.n;
import java.util.Optional;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.connection.ProxiedPlayer;

public abstract class q
extends n {
    private final BaseComponent h = TextComponent.fromLegacy((String)("\u00a7cThat command can be only executed by a player! Alternative command: /force" + this.getName().toLowerCase()));

    public q(JPremium jPremium, String string) {
        super(jPremium, string, null);
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) {
        if (commandSender instanceof ProxiedPlayer) {
            ProxiedPlayer proxiedPlayer = (ProxiedPlayer)commandSender;
            Optional<at_0> optional = this.a.k().a(proxiedPlayer.getUniqueId());
            if (optional.isEmpty()) {
                this.a.getLogger().warning("Could not execute command %s for player %s due to missing user!".formatted(this.getName(), proxiedPlayer.getName()));
                return;
            }
            this.a(proxiedPlayer, optional.get(), stringArray);
        } else {
            commandSender.sendMessage(this.h);
        }
    }

    protected void a(at_0 at_02, String string, Runnable runnable) {
        if (this.c.b("riskyCommandsConfirmation")) {
            this.e.a(at_02, string, new String[0]);
            at_02.a(runnable);
        } else {
            runnable.run();
        }
    }

    public abstract void a(ProxiedPlayer var1, at_0 var2, String[] var3);
}

