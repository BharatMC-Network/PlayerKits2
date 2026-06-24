/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jakub.jpremium.library.com.zaxxer.hikari.HikariConfig
 *  com.jakub.jpremium.library.com.zaxxer.hikari.HikariDataSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ab_0;
import com.jakub.jpremium.al_0;
import com.jakub.jpremium.library.com.zaxxer.hikari.HikariConfig;
import com.jakub.jpremium.library.com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.util.Objects;

/*
 * Renamed from com.jakub.jpremium.aN
 */
public abstract class an_0
implements al_0 {
    private final ab_0 a;
    private final HikariDataSource b = new HikariDataSource();

    public an_0(ab_0 ab_02) {
        this.a = Objects.requireNonNull(ab_02, "configuration");
    }

    protected abstract void a(ab_0 var1, HikariConfig var2);

    @Override
    public void a() {
        this.b.setPoolName("JPremium-Hikari");
        this.b.setUsername(this.a.b());
        this.b.setPassword(this.a.c());
        this.b.setMinimumIdle(this.a.g());
        this.b.setMaxLifetime((long)this.a.f());
        this.b.setMaximumPoolSize(this.a.e());
        this.b.setConnectionTimeout((long)this.a.i());
        this.b.setKeepaliveTime((long)this.a.h());
        this.a.j().forEach((arg_0, arg_1) -> ((HikariDataSource)this.b).addDataSourceProperty(arg_0, arg_1));
        this.a(this.a, (HikariConfig)this.b);
    }

    @Override
    public void b() {
        this.b.close();
    }

    @Override
    public Connection c() {
        return this.b.getConnection();
    }
}

