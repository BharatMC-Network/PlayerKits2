/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.ProxyServer
 *  net.md_5.bungee.api.plugin.Command
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.ao;
import com.jakub.jpremium.aq;
import com.jakub.jpremium.ar;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.resolver.Resolver;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.ProxyServer;
import net.md_5.bungee.api.plugin.Command;

public abstract class n
extends Command {
    protected final JPremium a;
    protected final ProxyServer b;
    protected final ar c;
    protected final ak_0 d;
    protected final aq e;
    protected final ao f;
    protected final Resolver g;

    protected n(JPremium jPremium, String string, String string2) {
        super(string, string2, jPremium.a(string));
        this.a = jPremium;
        this.b = jPremium.getProxy();
        this.c = jPremium.a();
        this.d = jPremium.j();
        this.e = jPremium.c();
        this.f = jPremium.d();
        this.g = jPremium.e();
    }

    public void execute(CommandSender commandSender, String[] stringArray) {
        this.a.a(() -> {
            try {
                this.a(commandSender, stringArray);
            }
            catch (Throwable throwable) {
                this.a.getLogger().severe("An error occurred during processing %s command for %s".formatted(this.getName(), commandSender.getName()));
                throwable.printStackTrace();
            }
        });
    }

    public abstract void a(CommandSender var1, String[] var2);
}

