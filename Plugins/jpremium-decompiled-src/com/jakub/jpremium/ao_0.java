/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jakub.jpremium.library.com.zaxxer.hikari.HikariConfig
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ab_0;
import com.jakub.jpremium.an_0;
import com.jakub.jpremium.library.com.zaxxer.hikari.HikariConfig;

/*
 * Renamed from com.jakub.jpremium.aO
 */
public class ao_0
extends an_0 {
    public ao_0(ab_0 ab_02) {
        super(ab_02);
    }

    @Override
    protected void a(ab_0 ab_02, HikariConfig hikariConfig) {
        hikariConfig.setDriverClassName("com.jakub.jpremium.library.org.mariadb.jdbc.Driver");
        hikariConfig.setJdbcUrl(String.format("jdbc:mariadb://%s/%s", ab_02.a(), ab_02.d()));
    }
}

