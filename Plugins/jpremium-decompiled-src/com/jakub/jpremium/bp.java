/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.proxy.ConsoleCommandSource
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.ConsoleCommandSource;
import com.velocitypowered.api.proxy.Player;
import java.util.Optional;
import java.util.UUID;

public abstract class bp
extends av_0 {
    protected bp(JPremiumVelocity jPremiumVelocity, String string) {
        super(jPremiumVelocity, string, "jpremium.command." + string);
    }

    @Override
    public void a(CommandSource commandSource, String[] stringArray) {
        if (stringArray.length < 1) {
            this.a(commandSource, null, stringArray);
        } else {
            try {
                Optional<at_0> optional;
                String string = stringArray[0];
                Optional<UUID> optional2 = az.e(string);
                if (optional2.isPresent()) {
                    Optional optional3 = this.b.getPlayer(optional2.get());
                    optional = optional3.isEmpty() ? this.d.a(optional2.get()) : this.a.m().a(optional2.get());
                } else {
                    Optional optional4 = this.b.getPlayer(string);
                    Optional<at_0> optional5 = optional = optional4.isEmpty() ? this.d.a(string) : this.a.m().a(((Player)optional4.get()).getUniqueId());
                }
                if (optional.isPresent() && this.a(commandSource) && this.a(optional.get())) {
                    this.e.a(commandSource, "forceForbiddenProtectedAccount");
                    return;
                }
                this.a(commandSource, optional.orElse(null), stringArray);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    private boolean a(CommandSource commandSource) {
        return !(commandSource instanceof ConsoleCommandSource);
    }

    private boolean a(at_0 at_02) {
        return this.c.d("protectedAccounts").contains(at_02.getUniqueId().toString());
    }

    public void a(at_0 at_02, String ... stringArray) {
        this.a(null, at_02, az.a(stringArray, at_02.getLastNickname()));
    }

    public abstract void a(CommandSource var1, at_0 var2, String ... var3);
}

