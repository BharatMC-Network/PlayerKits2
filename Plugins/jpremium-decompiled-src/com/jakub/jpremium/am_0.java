/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ae_0;
import com.jakub.jpremium.al_0;
import com.jakub.jpremium.au_0;
import java.nio.file.Path;
import java.sql.Connection;
import java.util.Objects;

/*
 * Renamed from com.jakub.jpremium.aM
 */
public abstract class am_0
implements al_0 {
    private final Path a;
    private final ae_0 b;
    private au_0 c;

    public am_0(Path path, ae_0 ae_02) {
        this.a = Objects.requireNonNull(path, "location");
        this.b = Objects.requireNonNull(ae_02, "repository");
    }

    protected abstract Connection a(Path var1, ae_0 var2);

    @Override
    public void a() {
        this.c = new au_0(this.a(this.a, this.b));
    }

    @Override
    public void b() {
        this.c.a();
    }

    @Override
    public Connection c() {
        return this.c;
    }
}

