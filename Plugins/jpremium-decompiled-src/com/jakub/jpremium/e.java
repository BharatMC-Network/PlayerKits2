/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.ItemStack
 *  org.bukkit.inventory.meta.ItemMeta
 *  org.bukkit.inventory.meta.MapMeta
 *  org.bukkit.map.MapCanvas
 *  org.bukkit.map.MapFont
 *  org.bukkit.map.MapRenderer
 *  org.bukkit.map.MapView
 *  org.bukkit.map.MinecraftFont
 */
package com.jakub.jpremium;

import com.jakub.jpremium.a;
import com.jakub.jpremium.b;
import java.awt.Image;
import java.awt.image.BufferedImage;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.MapMeta;
import org.bukkit.map.MapCanvas;
import org.bukkit.map.MapFont;
import org.bukkit.map.MapRenderer;
import org.bukkit.map.MapView;
import org.bukkit.map.MinecraftFont;

public class e
extends MapRenderer {
    private static final short a = 0;
    private final a b;
    private final b c;
    private final Material d;
    private final ItemStack e;
    private final boolean f;

    public ItemStack a() {
        return this.e;
    }

    public e(a a2, b b2) {
        super(true);
        this.b = a2;
        this.c = b2;
        this.f = this.e();
        this.d = this.d();
        this.e = this.c();
    }

    public void render(MapView mapView, MapCanvas mapCanvas, Player player) {
        a.a a2 = this.b.a(player.getUniqueId()).orElseThrow(() -> new NullPointerException("A user object is not exist!"));
        if (!a2.f() || a2.e()) {
            return;
        }
        BufferedImage bufferedImage = this.c.a();
        String string = this.c.d().replace("%captcha_code%", a2.c());
        int n2 = (128 - bufferedImage.getWidth()) / 2;
        int n3 = (100 - bufferedImage.getHeight()) / 2 + 23;
        int n4 = (128 - MinecraftFont.Font.getWidth(string)) / 2;
        for (int i2 = 0; i2 < 128; ++i2) {
            for (int i3 = 0; i3 < 128; ++i3) {
                mapCanvas.setPixelColor(i2, i3, null);
            }
        }
        mapCanvas.drawText(n4, 8, (MapFont)MinecraftFont.Font, string);
        mapCanvas.drawImage(n2, n3, (Image)bufferedImage);
        a2.a(true);
    }

    public void b() {
        MapView mapView = (MapView)Bukkit.getServer().getClass().getMethod("getMap", this.f ? Short.TYPE : Integer.TYPE).invoke((Object)Bukkit.getServer(), (short)0);
        if (mapView == null) {
            mapView = Bukkit.createMap((World)((World)Bukkit.getWorlds().get(0)));
        }
        mapView.getRenderers().forEach(arg_0 -> ((MapView)mapView).removeRenderer(arg_0));
        mapView.addRenderer((MapRenderer)this);
    }

    private ItemStack c() {
        ItemStack itemStack = new ItemStack(this.d);
        MapMeta mapMeta = (MapMeta)itemStack.getItemMeta();
        if (this.f) {
            ItemStack.class.getMethod("setDurability", Short.TYPE).invoke((Object)itemStack, (short)0);
        } else {
            MapMeta.class.getMethod("setMapId", Integer.TYPE).invoke((Object)mapMeta, (short)0);
        }
        itemStack.setItemMeta((ItemMeta)mapMeta);
        return itemStack;
    }

    private Material d() {
        return this.f ? Material.MAP : Material.FILLED_MAP;
    }

    private boolean e() {
        return Integer.parseInt(Bukkit.getServer().getBukkitVersion().split("\\.")[1].split("\\.")[0].split("-")[0]) < 13;
    }
}

