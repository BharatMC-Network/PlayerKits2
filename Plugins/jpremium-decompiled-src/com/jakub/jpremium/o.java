/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatColor
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.chat.TextComponent
 *  net.md_5.bungee.api.plugin.Command
 */
package com.jakub.jpremium;

import com.jakub.jpremium.bungee.JPremium;
import java.io.IOException;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.plugin.Command;

public class o
extends Command {
    private final JPremium a;

    public o(JPremium jPremium) {
        super("jreload", "jpremium.command.reload", new String[0]);
        this.a = jPremium;
    }

    public void execute(CommandSender commandSender, String[] stringArray) {
        try {
            this.a.a().a();
            this.a.b().a();
            this.a.m();
            this.a.n();
            if (this.a.l()) {
                commandSender.sendMessage(TextComponent.fromLegacyText((String)ChatColor.translateAlternateColorCodes((char)'&', (String)"&8[&a&l\u00bb&8] &7JPremium configuration files have been reloaded! Please notice that some features require server re-join or server restart to reload!")));
            }
        }
        catch (IOException iOException) {
            commandSender.sendMessage(TextComponent.fromLegacyText((String)ChatColor.translateAlternateColorCodes((char)'&', (String)"&8[&c&l\u00bb&8] &7Could not reload JPremium configuration files! Please go to the BungeeCord console for more information!")));
            iOException.printStackTrace();
        }
    }
}

