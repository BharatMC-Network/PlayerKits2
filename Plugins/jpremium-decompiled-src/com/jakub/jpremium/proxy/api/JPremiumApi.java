/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.proxy.api;

import com.jakub.jpremium.proxy.api.App;
import java.util.Objects;

public class JPremiumApi {
    private static App app;

    public static App getApp() {
        if (Objects.isNull(app)) {
            throw new IllegalStateException("App is not initialized yet!");
        }
        return app;
    }

    public static synchronized void setApp(App app) {
        if (Objects.nonNull(JPremiumApi.app)) {
            throw new IllegalStateException("App is already initialized!");
        }
        JPremiumApi.app = app;
    }
}

