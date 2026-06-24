/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.comphenix.protocol.PacketType
 *  com.comphenix.protocol.PacketType$Handshake$Client
 *  com.comphenix.protocol.PacketType$Login$Server
 *  com.comphenix.protocol.PacketType$Protocol
 *  com.comphenix.protocol.ProtocolLibrary
 *  com.comphenix.protocol.events.ListenerPriority
 *  com.comphenix.protocol.events.PacketAdapter
 *  com.comphenix.protocol.events.PacketContainer
 *  com.comphenix.protocol.events.PacketEvent
 *  com.comphenix.protocol.events.PacketListener
 *  com.comphenix.protocol.injector.temporary.TemporaryPlayerFactory
 *  com.comphenix.protocol.wrappers.WrappedChatComponent
 *  org.bukkit.entity.Player
 *  org.bukkit.plugin.Plugin
 */
package com.jakub.jpremium;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.ListenerPriority;
import com.comphenix.protocol.events.PacketAdapter;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.events.PacketEvent;
import com.comphenix.protocol.events.PacketListener;
import com.comphenix.protocol.injector.temporary.TemporaryPlayerFactory;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.jakub.jpremium.b;
import com.jakub.jpremium.h;
import java.util.logging.Logger;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

public class i
extends PacketAdapter {
    private final Logger a;
    private final b b;
    private final h c;

    private i(Plugin plugin, Logger logger, b b2) {
        super(plugin, ListenerPriority.LOW, new PacketType[]{PacketType.Handshake.Client.SET_PROTOCOL});
        this.a = logger;
        this.b = b2;
        this.c = new h(logger, b2);
    }

    public static void a(Plugin plugin, Logger logger, b b2) {
        ProtocolLibrary.getProtocolManager().addPacketListener((PacketListener)new i(plugin, logger, b2));
    }

    public void onPacketReceiving(PacketEvent packetEvent) {
        PacketContainer packetContainer = packetEvent.getPacket();
        PacketType.Protocol protocol = (PacketType.Protocol)packetContainer.getProtocols().read(0);
        String string = (String)packetContainer.getStrings().read(0);
        if (protocol != PacketType.Protocol.LOGIN) {
            return;
        }
        h.a a2 = this.c.a(string);
        if (a2.d()) {
            packetContainer.getStrings().write(0, (Object)a2.e());
        } else {
            packetContainer.getStrings().write(0, (Object)"null");
            this.a(packetEvent.getPlayer());
        }
    }

    private void a(Player player) {
        PacketContainer packetContainer = new PacketContainer(PacketType.Login.Server.DISCONNECT);
        WrappedChatComponent wrappedChatComponent = WrappedChatComponent.fromText((String)this.b.e());
        packetContainer.getModifier().writeDefaults();
        packetContainer.getChatComponents().write(0, (Object)wrappedChatComponent);
        ProtocolLibrary.getProtocolManager().sendServerPacket(player, packetContainer);
        try {
            TemporaryPlayerFactory.getInjectorFromPlayer((Player)player).disconnect(this.b.e());
        }
        catch (NoClassDefFoundError noClassDefFoundError) {
            this.a.severe("Your server probably uses an old version of ProtocolLib. Please update your ProtocolLib to version 5.0.0 or higher!");
            throw noClassDefFoundError;
        }
    }
}

