/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.Command
 *  com.velocitypowered.api.command.CommandInvocation
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.command.SimpleCommand
 *  com.velocitypowered.api.command.SimpleCommand$Invocation
 *  com.velocitypowered.api.proxy.ProxyServer
 *  net.kyori.adventure.identity.Identity
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.bw_0;
import com.jakub.jpremium.by_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.proxy.api.resolver.Resolver;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.Command;
import com.velocitypowered.api.command.CommandInvocation;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.identity.Identity;

/*
 * Renamed from com.jakub.jpremium.aV
 */
public abstract class av_0
implements SimpleCommand {
    protected final JPremiumVelocity a;
    protected final ProxyServer b;
    protected final bz_0 c;
    protected final ak_0 d;
    protected final by_0 e;
    protected final bw_0 f;
    protected final Resolver g;
    protected final String h;
    protected final String i;

    public String a() {
        return this.h;
    }

    public String b() {
        return this.i;
    }

    public void c() {
        this.b.getCommandManager().register(this.h, (Command)this, this.a.a(this.h));
    }

    protected av_0(JPremiumVelocity jPremiumVelocity, String string, String string2) {
        this.a = jPremiumVelocity;
        this.b = jPremiumVelocity.g();
        this.c = jPremiumVelocity.a();
        this.d = jPremiumVelocity.l();
        this.e = jPremiumVelocity.c();
        this.f = jPremiumVelocity.d();
        this.g = jPremiumVelocity.e();
        this.h = string;
        this.i = string2;
    }

    public void a(SimpleCommand.Invocation invocation) {
        this.a.a(() -> {
            try {
                this.a(invocation.source(), (String[])invocation.arguments());
            }
            catch (Throwable throwable) {
                this.a.h().severe("An error occurred during processing %s command for %s".formatted(this.h, invocation.source().get(Identity.NAME)));
                throwable.printStackTrace();
            }
        });
    }

    public boolean b(SimpleCommand.Invocation invocation) {
        return this.i == null || invocation.source().hasPermission(this.i);
    }

    public abstract void a(CommandSource var1, String[] var2);

    public /* synthetic */ boolean hasPermission(CommandInvocation commandInvocation) {
        return this.b((SimpleCommand.Invocation)commandInvocation);
    }

    public /* synthetic */ void execute(CommandInvocation commandInvocation) {
        this.a((SimpleCommand.Invocation)commandInvocation);
    }
}

