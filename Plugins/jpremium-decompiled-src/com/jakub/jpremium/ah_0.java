/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.jakub.jpremium.aH
 */
package com.jakub.jpremium;

import com.jakub.jpremium.aH;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.Collection;
import sun.misc.Unsafe;

/*
 * Renamed from com.jakub.jpremium.aH
 */
public abstract class ah_0 {
    private final URLClassLoader a;

    public static ah_0 a(URLClassLoader uRLClassLoader) {
        if (b.a()) {
            return new b(uRLClassLoader);
        }
        if (c.a()) {
            return new c(uRLClassLoader);
        }
        return com.jakub.jpremium.aH$a.a;
    }

    protected ah_0(URLClassLoader uRLClassLoader) {
        this.a = uRLClassLoader;
    }

    public abstract void a(URL var1);

    private static void a(Throwable throwable) {
        throw new UnsupportedOperationException("JPremium is unable to inject into the plugin URLClassLoader.\nYou may be able to fix this problem by adding the following command-line argument directly after the 'java' command in your start script: \n'--add-opens java.base/java.lang=ALL-UNNAMED'", throwable);
    }

    private static class b
    extends aH {
        private static final Method a;

        private static boolean a() {
            return a != null;
        }

        private b(URLClassLoader uRLClassLoader) {
            super(uRLClassLoader);
        }

        public void a(URL uRL) {
            try {
                a.invoke((Object)((aH)this).a, uRL);
            }
            catch (ReflectiveOperationException reflectiveOperationException) {
                aH.a((Throwable)reflectiveOperationException);
            }
        }

        static {
            Method method;
            try {
                method = URLClassLoader.class.getDeclaredMethod("addURL", URL.class);
                method.setAccessible(true);
            }
            catch (Exception exception) {
                method = null;
            }
            a = method;
        }
    }

    private static class c
    extends aH {
        private static final Unsafe a;
        private final Collection<URL> b;
        private final Collection<URL> c;

        private static boolean a() {
            return a != null;
        }

        private c(URLClassLoader uRLClassLoader) {
            super(uRLClassLoader);
            Collection collection;
            Collection collection2;
            try {
                Object object = com.jakub.jpremium.aH$c.a(URLClassLoader.class, uRLClassLoader, "ucp");
                collection2 = (Collection)com.jakub.jpremium.aH$c.a(object.getClass(), object, "unopenedUrls");
                collection = (Collection)com.jakub.jpremium.aH$c.a(object.getClass(), object, "path");
            }
            catch (Throwable throwable) {
                collection2 = null;
                collection = null;
            }
            this.b = collection2;
            this.c = collection;
        }

        private static Object a(Class<?> clazz, Object object, String string) {
            Field field = clazz.getDeclaredField(string);
            long l2 = a.objectFieldOffset(field);
            return a.getObject(object, l2);
        }

        /*
         * WARNING - Removed try catching itself - possible behaviour change.
         */
        public void a(URL uRL) {
            if (this.b == null || this.c == null) {
                aH.a((Throwable)new NullPointerException("unopenedURLs or pathURLs"));
            }
            Collection<URL> collection = this.b;
            synchronized (collection) {
                this.b.add(uRL);
                this.c.add(uRL);
            }
        }

        static {
            Unsafe unsafe;
            try {
                Field field = Unsafe.class.getDeclaredField("theUnsafe");
                field.setAccessible(true);
                unsafe = (Unsafe)field.get(null);
            }
            catch (Throwable throwable) {
                unsafe = null;
            }
            a = unsafe;
        }
    }

    private static class a
    extends aH {
        private static final a a = new a();

        private a() {
            super(null);
        }

        public void a(URL uRL) {
            aH.a(null);
        }
    }
}

