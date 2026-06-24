/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.pool;

import com.jakub.jpremium.library.org.apache.http.concurrent.FutureCallback;
import java.util.concurrent.Future;

public interface ConnPool<T, E> {
    public Future<E> lease(T var1, Object var2, FutureCallback<E> var3);

    public void release(E var1, boolean var2);
}

