/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.Player
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.player.PlayerJoinEvent
 *  org.bukkit.event.player.PlayerLoginEvent
 *  org.bukkit.event.player.PlayerLoginEvent$Result
 *  org.bukkit.event.player.PlayerQuitEvent
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.PlayerInventory
 *  org.bukkit.potion.PotionEffectType
 */
package com.jakub.jpremium;

import com.jakub.jpremium.a;
import com.jakub.jpremium.b;
import java.util.Objects;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerLoginEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.potion.PotionEffectType;

public class g
implements Listener {
    private final a a;
    private final b b;
    private final ItemStack c;

    public g(a a2, b b2, ItemStack itemStack) {
        this.a = a2;
        this.b = b2;
        this.c = itemStack;
    }

    @EventHandler(priority=EventPriority.LOWEST)
    public void a(PlayerLoginEvent playerLoginEvent) {
        this.a.a(a.a.a(playerLoginEvent.getPlayer()));
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void b(PlayerLoginEvent playerLoginEvent) {
        if (!playerLoginEvent.getResult().equals((Object)PlayerLoginEvent.Result.ALLOWED)) {
            this.a.a(playerLoginEvent.getPlayer().getUniqueId()).ifPresent(this.a::b);
        }
    }

    @EventHandler
    public void a(PlayerJoinEvent playerJoinEvent) {
        String[] stringArray = this.b.c().split("/");
        if (Objects.equals(stringArray.length, 6)) {
            playerJoinEvent.getPlayer().teleport(new Location(Bukkit.getWorld((String)stringArray[0]), Double.parseDouble(stringArray[1]), Double.parseDouble(stringArray[2]), Double.parseDouble(stringArray[3]), Float.parseFloat(stringArray[4]), Float.parseFloat(stringArray[5])));
        }
    }

    @EventHandler
    public void a(PlayerQuitEvent playerQuitEvent) {
        Player player = playerQuitEvent.getPlayer();
        this.a(player);
        this.b(player);
        this.c(player);
        this.a.a(player.getUniqueId()).ifPresent(this.a::b);
    }

    private void a(Player player) {
        if (this.b.g()) {
            player.setWalkSpeed(0.2f);
            player.setFlySpeed(0.1f);
        }
    }

    private void b(Player player) {
        if (this.b.i()) {
            player.removePotionEffect(PotionEffectType.BLINDNESS);
        }
    }

    private void c(Player player) {
        PlayerInventory playerInventory;
        ItemStack itemStack;
        int n2 = this.b.j();
        if (n2 >= 0 && (itemStack = (playerInventory = player.getInventory()).getItem(n2)) != null && itemStack.equals((Object)this.c)) {
            playerInventory.setItem(n2, new ItemStack(Material.AIR));
        }
    }
}

