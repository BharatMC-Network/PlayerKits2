/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.plugin.TabExecutor
 *  net.md_5.bungee.command.ConsoleCommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.n;
import java.util.Collections;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.plugin.TabExecutor;
import net.md_5.bungee.command.ConsoleCommandSender;

/*
 * Renamed from com.jakub.jpremium.H
 */
public abstract class h_0
extends n
implements TabExecutor {
    public h_0(JPremium jPremium, String string) {
        super(jPremium, string, "jpremium.command." + string);
    }

    @Override
    public void a(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length < 1) {
            this.a(commandSender, null, stringArray);
        } else {
            try {
                Optional<at_0> optional;
                String string = stringArray[0];
                Optional<UUID> optional2 = az.e(string);
                if (optional2.isPresent()) {
                    ProxiedPlayer proxiedPlayer = this.b.getPlayer(optional2.get());
                    optional = proxiedPlayer == null ? this.d.a(optional2.get()) : this.a.k().a(optional2.get());
                } else {
                    ProxiedPlayer proxiedPlayer = this.b.getPlayer(string);
                    Optional<at_0> optional3 = optional = proxiedPlayer == null ? this.d.a(string) : this.a.k().a(proxiedPlayer.getUniqueId());
                }
                if (optional.isPresent() && this.a(commandSender) && this.a(optional.get())) {
                    this.e.a(commandSender, "forceForbiddenProtectedAccount");
                    return;
                }
                this.a(commandSender, optional.orElse(null), stringArray);
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
            }
        }
    }

    public Iterable<String> onTabComplete(CommandSender commandSender, String[] stringArray) {
        if (stringArray.length != 1) {
            return Collections.emptyList();
        }
        String string = stringArray[0].toLowerCase();
        return this.b.getPlayers().stream().map(CommandSender::getName).filter(string2 -> string2.toLowerCase().startsWith(string)).collect(Collectors.toList());
    }

    public void a(at_0 at_02, String ... stringArray) {
        this.a(null, at_02, az.a(stringArray, at_02.getLastNickname()));
    }

    public abstract void a(CommandSender var1, at_0 var2, String ... var3);

    private boolean a(CommandSender commandSender) {
        return !(commandSender instanceof ConsoleCommandSender);
    }

    private boolean a(at_0 at_02) {
        return this.c.d("protectedAccounts").contains(at_02.getUniqueId().toString());
    }
}

