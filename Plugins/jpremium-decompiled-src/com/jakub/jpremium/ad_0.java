/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jakub.jpremium.aC
 */
package com.jakub.jpremium;

import com.jakub.jpremium.aC;
import com.jakub.jpremium.ac_0;
import com.jakub.jpremium.ae_0;
import com.jakub.jpremium.ag_0;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/*
 * Renamed from com.jakub.jpremium.aD
 */
public class ad_0 {
    public static final Set<ac_0> a = EnumSet.of(aC.ASM, aC.ASM_COMMONS, aC.JAR_RELOCATOR);
    private static final String b = "me.lucko.jarrelocator.JarRelocator";
    private static final String c = "run";
    private final Constructor<?> d;
    private final Method e;

    public ad_0(ae_0 ae_02) {
        ag_0 ag_02 = null;
        try {
            ag_02 = ae_02.a(a);
            Class<?> clazz = ag_02.loadClass(b);
            this.d = clazz.getDeclaredConstructor(File.class, File.class, Map.class);
            this.d.setAccessible(true);
            this.e = clazz.getDeclaredMethod(c, new Class[0]);
            this.e.setAccessible(true);
        }
        catch (Exception exception) {
            try {
                if (ag_02 != null) {
                    ag_02.close();
                }
            }
            catch (IOException iOException) {
                exception.addSuppressed(iOException);
            }
            throw new RuntimeException(exception);
        }
    }

    public void a(Path path, Path path2, Set<ac_0.a> set) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (ac_0.a a2 : set) {
            hashMap.put(a2.a(), a2.b());
        }
        Iterator<ac_0.a> iterator = this.d.newInstance(path.toFile(), path2.toFile(), hashMap);
        this.e.invoke(iterator, new Object[0]);
    }
}

