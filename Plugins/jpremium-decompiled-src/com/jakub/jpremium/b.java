/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.configuration.file.FileConfiguration
 *  org.bukkit.configuration.file.YamlConfiguration
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import javax.imageio.ImageIO;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

public class b {
    private static final Path a = Paths.get("resources/backend", new String[0]);
    private static final Path b = Paths.get("plugins/JPremium", new String[0]);
    private static final Path c = Paths.get("configuration.yml", new String[0]);
    private static final Path d = Paths.get("image.png", new String[0]);
    private BufferedImage e;
    private String f;
    private String g;
    private String h;
    private String i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;
    private int n;

    public BufferedImage a() {
        return this.e;
    }

    public String b() {
        return this.f;
    }

    public String c() {
        return this.g;
    }

    public String d() {
        return this.h;
    }

    public String e() {
        return this.i;
    }

    public boolean f() {
        return this.j;
    }

    public boolean g() {
        return this.k;
    }

    public boolean h() {
        return this.l;
    }

    public boolean i() {
        return this.m;
    }

    public int j() {
        return this.n;
    }

    public b() {
        this.k();
        this.m();
    }

    private void k() {
        Path path = b.resolve(c);
        Path path2 = b.resolve(d);
        if (Files.notExists(b, new LinkOption[0])) {
            Files.createDirectory(b, new FileAttribute[0]);
        }
        if (Files.notExists(path, new LinkOption[0])) {
            Files.copy(this.a(c), path, new CopyOption[0]);
        }
        if (Files.notExists(path2, new LinkOption[0])) {
            Files.copy(this.a(d), path2, new CopyOption[0]);
        }
    }

    private InputStream a(Path path) {
        return this.getClass().getClassLoader().getResourceAsStream(a.resolve(path).toString().replace("\\", "/"));
    }

    private FileConfiguration l() {
        return YamlConfiguration.loadConfiguration((File)b.resolve(c).toFile());
    }

    private void m() {
        FileConfiguration fileConfiguration = this.l();
        this.e = ImageIO.read(b.resolve(d).toFile());
        this.f = fileConfiguration.getString("accessToken", "");
        this.g = fileConfiguration.getString("spawnLocation", "");
        this.h = at.b(fileConfiguration.getString("captchaMessage", "Your captcha is %captcha_code%"));
        this.i = at.a(fileConfiguration.getString("disconnectionMessage", "&8[&c&l\u00bb&8] &7Please join to the server via &amc.example.com&7!"));
        this.j = fileConfiguration.getBoolean("accessTokenDisabled", false);
        this.k = fileConfiguration.getBoolean("restrictedMovement", true);
        this.l = fileConfiguration.getBoolean("restrictedInteractions", true);
        this.m = fileConfiguration.getBoolean("blindnessEffect", true);
        this.n = at.a(fileConfiguration.getInt("captchaMapSlot", 0));
    }
}

