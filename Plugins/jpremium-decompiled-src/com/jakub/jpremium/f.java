/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.bukkit.plugin.messaging.PluginMessageListener
 *  org.bukkit.potion.PotionEffect
 *  org.bukkit.potion.PotionEffectType
 */
package com.jakub.jpremium;

import com.jakub.jpremium.a;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.au;
import com.jakub.jpremium.b;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.logging.Logger;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class f
implements PluginMessageListener {
    private static final String a = "An unexpected error occurred! Please join to the server again! If the error still occur, please contact with the staff!";
    private static final String b = "An unexpected exception occurred during decoding the plugin channel message from %s connection!";
    private static final String c = "The server received an incorrect access token (%s) from %s connection!";
    private final Logger d;
    private final a e;
    private final b f;
    private final ItemStack g;

    public f(Logger logger, a a2, b b2, ItemStack itemStack) {
        this.d = logger;
        this.e = a2;
        this.f = b2;
        this.g = itemStack;
    }

    public void onPluginMessageReceived(String string, Player player, byte[] byArray) {
        try {
            this.a(player, byArray);
        }
        catch (Throwable throwable) {
            this.a(player, b, player.getName());
            throwable.printStackTrace();
        }
    }

    private void a(Player player, byte[] byArray) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        String string = this.f.b();
        String string2 = dataInputStream.readUTF();
        String string3 = dataInputStream.readUTF();
        String string4 = dataInputStream.readUTF();
        String string5 = dataInputStream.readUTF();
        if (!string.equals(string2)) {
            this.a(player, c, au.a(string2), player.getName());
            return;
        }
        a.a a2 = this.e.a(player.getUniqueId()).orElseThrow(() -> new NullPointerException("A user object is not exist!"));
        a2.a(at_0.a.valueOf(string3));
        a2.a(string4);
        a2.b(string5);
        this.a(player, a2.b());
        this.b(player, a2.b());
        this.c(player, a2.b());
    }

    private void a(Player player, String string, Object ... objectArray) {
        player.kickPlayer(a);
        this.d.warning(String.format(string, objectArray));
        this.e.a(player.getUniqueId()).ifPresent(this.e::b);
    }

    private void a(Player player, at_0.a a2) {
        if (this.f.g()) {
            player.setWalkSpeed(a2.a() ? 0.2f : 0.0f);
            player.setFlySpeed(a2.a() ? 0.1f : 0.0f);
        }
    }

    private void b(Player player, at_0.a a2) {
        if (this.f.i()) {
            if (a2.a()) {
                player.removePotionEffect(PotionEffectType.BLINDNESS);
            } else {
                player.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 50000, 1));
            }
        }
    }

    private void c(Player player, at_0.a a2) {
        int n2 = this.f.j();
        if (n2 >= 0) {
            PlayerInventory playerInventory = player.getInventory();
            ItemStack itemStack = playerInventory.getItem(n2);
            if (a2.equals((Object)at_0.a.UNREGISTERED)) {
                playerInventory.setItem(n2, this.g);
                playerInventory.setHeldItemSlot(n2);
            } else if (itemStack != null && itemStack.equals((Object)this.g)) {
                playerInventory.setItem(n2, new ItemStack(Material.AIR));
            }
        }
    }
}

