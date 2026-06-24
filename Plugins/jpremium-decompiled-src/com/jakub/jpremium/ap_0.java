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
 * Renamed from com.jakub.jpremium.aP
 */
public class ap_0
extends an_0 {
    public ap_0(ab_0 ab_02) {
        super(ab_02);
    }

    @Override
    protected void a(ab_0 ab_02, HikariConfig hikariConfig) {
        hikariConfig.setDriverClassName("com.jakub.jpremium.library.com.mysql.cj.jdbc.Driver");
        hikariConfig.setJdbcUrl(String.format("jdbc:mysql://%s/%s", ab_02.a(), ab_02.d()));
        hikariConfig.addDataSourceProperty("cachePrepStmts", (Object)"true");
        hikariConfig.addDataSourceProperty("prepStmtCacheSize", (Object)"250");
        hikariConfig.addDataSourceProperty("prepStmtCacheSqlLimit", (Object)"2048");
        hikariConfig.addDataSourceProperty("useServerPrepStmts", (Object)"true");
        hikariConfig.addDataSourceProperty("useLocalSessionState", (Object)"true");
        hikariConfig.addDataSourceProperty("rewriteBatchedStatements", (Object)"true");
        hikariConfig.addDataSourceProperty("cacheResultSetMetadata", (Object)"true");
        hikariConfig.addDataSourceProperty("cacheServerConfiguration", (Object)"true");
        hikariConfig.addDataSourceProperty("elideSetAutoCommits", (Object)"true");
        hikariConfig.addDataSourceProperty("maintainTimeStats", (Object)"false");
    }
}

