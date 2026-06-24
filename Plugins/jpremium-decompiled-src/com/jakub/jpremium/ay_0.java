/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.proxy.Player
 *  net.kyori.adventure.text.Component
 *  net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import java.util.Locale;
import java.util.Optional;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

/*
 * Renamed from com.jakub.jpremium.aY
 */
public abstract class ay_0
extends av_0 {
    private final Component j;

    protected ay_0(JPremiumVelocity jPremiumVelocity, String string) {
        super(jPremiumVelocity, string, null);
        this.j = LegacyComponentSerializer.legacyAmpersand().deserialize("&cThat command can be only executed by a player! Alternative command: /force" + this.h.toLowerCase(Locale.ROOT));
    }

    @Override
    public void a(CommandSource commandSource, String[] stringArray) {
        if (commandSource instanceof Player) {
            Player player = (Player)commandSource;
            Optional<at_0> optional = this.a.m().a(player.getUniqueId());
            if (optional.isEmpty()) {
                this.a.h().warning("Could not execute command %s for player %s due to missing user!".formatted(this.a(), player.getUsername()));
                return;
            }
            this.a(player, optional.get(), stringArray);
        } else {
            commandSource.sendMessage(this.j);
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

    public abstract void a(Player var1, at_0 var2, String[] var3);
}

