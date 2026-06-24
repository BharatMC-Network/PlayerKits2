/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ac_0;
import com.jakub.jpremium.ae_0;
import com.jakub.jpremium.ag_0;
import com.jakub.jpremium.am_0;
import java.lang.reflect.Constructor;
import java.nio.file.Path;
import java.sql.Connection;
import java.util.EnumSet;
import java.util.Properties;
import java.util.Set;

/*
 * Renamed from com.jakub.jpremium.aR
 */
public class ar_0
extends am_0 {
    private static final Set<ac_0> a = EnumSet.of(ac_0.SQLITE_DRIVER, ac_0.SLF4J_API, ac_0.SLF4J_SIMPLE);

    public ar_0(Path path, ae_0 ae_02) {
        super(path, ae_02);
    }

    @Override
    protected Connection a(Path path, ae_0 ae_02) {
        try {
            ag_0 ag_02 = ae_02.a(a);
            Class<?> clazz = ag_02.loadClass("org.sqlite.jdbc4.JDBC4Connection");
            Constructor<?> constructor = clazz.getConstructor(String.class, String.class, Properties.class);
            return (Connection)constructor.newInstance(path.toString(), path.toString(), new Properties());
        }
        catch (Exception exception) {
            throw new RuntimeException(exception);
        }
    }
}

