/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import java.net.URL;
import java.net.URLClassLoader;

/*
 * Renamed from com.jakub.jpremium.aG
 */
public class ag_0
extends URLClassLoader {
    public ag_0(URL[] uRLArray) {
        super(uRLArray, ClassLoader.getSystemClassLoader().getParent());
    }

    static {
        ClassLoader.registerAsParallelCapable();
    }
}

