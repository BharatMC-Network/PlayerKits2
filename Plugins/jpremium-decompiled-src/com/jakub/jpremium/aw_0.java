/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandInvocation
 *  com.velocitypowered.api.command.RawCommand
 *  com.velocitypowered.api.command.RawCommand$Invocation
 *  net.kyori.adventure.text.Component
 *  net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandInvocation;
import com.velocitypowered.api.command.RawCommand;
import java.io.IOException;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

/*
 * Renamed from com.jakub.jpremium.aW
 */
public class aw_0
implements RawCommand {
    private final JPremiumVelocity a;

    public aw_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity;
    }

    public void a(RawCommand.Invocation invocation) {
        try {
            this.a.a().a();
            this.a.b().a();
            this.a.o();
            this.a.p();
            if (this.a.n()) {
                invocation.source().sendMessage((Component)LegacyComponentSerializer.legacyAmpersand().deserialize("&8[&a&l\u00bb&8] &7JPremium configuration files have been reloaded! Please notice that some features require server re-join or server restart to reload!"));
            }
        }
        catch (IOException iOException) {
            invocation.source().sendMessage((Component)LegacyComponentSerializer.legacyAmpersand().deserialize("&8[&c&l\u00bb&8] &7Could not reload JPremium configuration files! Please go to the BungeeCord console for more information!"));
            iOException.printStackTrace();
        }
    }

    public boolean b(RawCommand.Invocation invocation) {
        return invocation.source().hasPermission("jpremium.command.reload");
    }

    public /* synthetic */ boolean hasPermission(CommandInvocation commandInvocation) {
        return this.b((RawCommand.Invocation)commandInvocation);
    }

    public /* synthetic */ void execute(CommandInvocation commandInvocation) {
        this.a((RawCommand.Invocation)commandInvocation);
    }
}

