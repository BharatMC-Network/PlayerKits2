/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandInvocation
 *  com.velocitypowered.api.command.RawCommand
 *  com.velocitypowered.api.command.RawCommand$Invocation
 *  com.velocitypowered.api.plugin.PluginContainer
 *  net.kyori.adventure.text.Component
 *  net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandInvocation;
import com.velocitypowered.api.command.RawCommand;
import com.velocitypowered.api.plugin.PluginContainer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

/*
 * Renamed from com.jakub.jpremium.aX
 */
public class ax_0
implements RawCommand {
    private final Component a;

    public ax_0(JPremiumVelocity jPremiumVelocity) {
        String string = ((PluginContainer)jPremiumVelocity.g().getPluginManager().getPlugin("jpremium").orElseThrow()).getDescription().getVersion().orElse("<unknown>");
        String string2 = String.format("&8[&a&l\u00bb&8] &7JPremium &a%s &7by &aJakubson", string);
        this.a = LegacyComponentSerializer.legacyAmpersand().deserialize(string2);
    }

    public void a(RawCommand.Invocation invocation) {
        invocation.source().sendMessage(this.a);
    }

    public /* synthetic */ void execute(CommandInvocation commandInvocation) {
        this.a((RawCommand.Invocation)commandInvocation);
    }
}

