/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.entity.Entity
 *  org.bukkit.event.Cancellable
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.block.BlockBreakEvent
 *  org.bukkit.event.block.BlockPlaceEvent
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.entity.EntityDamageEvent
 *  org.bukkit.event.entity.EntityTargetLivingEntityEvent
 *  org.bukkit.event.entity.EntityToggleGlideEvent
 *  org.bukkit.event.entity.FoodLevelChangeEvent
 *  org.bukkit.event.inventory.InventoryClickEvent
 *  org.bukkit.event.inventory.InventoryOpenEvent
 *  org.bukkit.event.player.AsyncPlayerChatEvent
 *  org.bukkit.event.player.PlayerCommandPreprocessEvent
 *  org.bukkit.event.player.PlayerDropItemEvent
 *  org.bukkit.event.player.PlayerInteractEntityEvent
 *  org.bukkit.event.player.PlayerInteractEvent
 *  org.bukkit.event.player.PlayerItemHeldEvent
 *  org.bukkit.event.player.PlayerPickupItemEvent
 *  org.bukkit.event.player.PlayerSwapHandItemsEvent
 */
package com.jakub.jpremium;

import com.jakub.jpremium.k;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.EntityTargetLivingEntityEvent;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemHeldEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;

public class l {
    private l() {
        throw new AssertionError();
    }

    public static class b
    extends k {
        public b(com.jakub.jpremium.a a2) {
            super(a2);
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(PlayerSwapHandItemsEvent playerSwapHandItemsEvent) {
            this.a((Cancellable)playerSwapHandItemsEvent, (Entity)playerSwapHandItemsEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(EntityToggleGlideEvent entityToggleGlideEvent) {
            this.a((Cancellable)entityToggleGlideEvent, entityToggleGlideEvent.getEntity());
        }
    }

    public static class a
    extends k {
        public a(com.jakub.jpremium.a a2) {
            super(a2);
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(BlockBreakEvent blockBreakEvent) {
            this.a((Cancellable)blockBreakEvent, (Entity)blockBreakEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(BlockPlaceEvent blockPlaceEvent) {
            this.a((Cancellable)blockPlaceEvent, (Entity)blockPlaceEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(EntityDamageEvent entityDamageEvent) {
            this.a((Cancellable)entityDamageEvent, entityDamageEvent.getEntity());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(EntityDamageByEntityEvent entityDamageByEntityEvent) {
            this.a((Cancellable)entityDamageByEntityEvent, entityDamageByEntityEvent.getDamager());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(EntityTargetLivingEntityEvent entityTargetLivingEntityEvent) {
            this.a((Cancellable)entityTargetLivingEntityEvent, (Entity)entityTargetLivingEntityEvent.getTarget());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(FoodLevelChangeEvent foodLevelChangeEvent) {
            this.a((Cancellable)foodLevelChangeEvent, (Entity)foodLevelChangeEvent.getEntity());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(InventoryOpenEvent inventoryOpenEvent) {
            this.a((Cancellable)inventoryOpenEvent, (Entity)inventoryOpenEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(InventoryClickEvent inventoryClickEvent) {
            this.a((Cancellable)inventoryClickEvent, (Entity)inventoryClickEvent.getWhoClicked());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(AsyncPlayerChatEvent asyncPlayerChatEvent) {
            this.a((Cancellable)asyncPlayerChatEvent, (Entity)asyncPlayerChatEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(PlayerCommandPreprocessEvent playerCommandPreprocessEvent) {
            this.a((Cancellable)playerCommandPreprocessEvent, (Entity)playerCommandPreprocessEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(PlayerInteractEvent playerInteractEvent) {
            this.a((Cancellable)playerInteractEvent, (Entity)playerInteractEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(PlayerInteractEntityEvent playerInteractEntityEvent) {
            this.a((Cancellable)playerInteractEntityEvent, (Entity)playerInteractEntityEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(PlayerItemHeldEvent playerItemHeldEvent) {
            this.a((Cancellable)playerItemHeldEvent, (Entity)playerItemHeldEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(PlayerDropItemEvent playerDropItemEvent) {
            this.a((Cancellable)playerDropItemEvent, (Entity)playerDropItemEvent.getPlayer());
        }

        @EventHandler(priority=EventPriority.HIGH, ignoreCancelled=true)
        public void a(PlayerPickupItemEvent playerPickupItemEvent) {
            this.a((Cancellable)playerPickupItemEvent, (Entity)playerPickupItemEvent.getPlayer());
        }
    }
}

