/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.ChatColor
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.chat.TextComponent
 *  net.md_5.bungee.api.plugin.Command
 *  net.md_5.bungee.api.plugin.PluginDescription
 */
package com.jakub.jpremium;

import com.jakub.jpremium.bungee.JPremium;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.plugin.Command;
import net.md_5.bungee.api.plugin.PluginDescription;

/*
 * Renamed from com.jakub.jpremium.p
 */
public class p_0
extends Command {
    private final BaseComponent[] a;

    public p_0(JPremium jPremium) {
        super("jbungee", "", new String[]{"jpremium"});
        PluginDescription pluginDescription = jPremium.getDescription();
        String string = pluginDescription.getVersion();
        String string2 = String.format(ChatColor.translateAlternateColorCodes((char)'&', (String)"&8[&a&l\u00bb&8] &7JPremium &a%s &7by &aJakubson"), string);
        this.a = TextComponent.fromLegacyText((String)string2);
    }

    public void execute(CommandSender commandSender, String[] stringArray) {
        commandSender.sendMessage(this.a);
    }
}

