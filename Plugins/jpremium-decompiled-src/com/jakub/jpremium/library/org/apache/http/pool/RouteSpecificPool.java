/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.pool;

import com.jakub.jpremium.library.org.apache.http.pool.PoolEntry;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.Asserts;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.Future;

abstract class RouteSpecificPool<T, C, E extends PoolEntry<T, C>> {
    private final T route;
    private final Set<E> leased;
    private final LinkedList<E> available;
    private final LinkedList<Future<E>> pending;

    RouteSpecificPool(T t2) {
        this.route = t2;
        this.leased = new HashSet();
        this.available = new LinkedList();
        this.pending = new LinkedList();
    }

    protected abstract E createEntry(C var1);

    public final T getRoute() {
        return this.route;
    }

    public int getLeasedCount() {
        return this.leased.size();
    }

    public int getPendingCount() {
        return this.pending.size();
    }

    public int getAvailableCount() {
        return this.available.size();
    }

    public int getAllocatedCount() {
        return this.available.size() + this.leased.size();
    }

    public E getFree(Object object) {
        if (!this.available.isEmpty()) {
            PoolEntry poolEntry;
            Iterator iterator;
            if (object != null) {
                iterator = this.available.iterator();
                while (iterator.hasNext()) {
                    poolEntry = (PoolEntry)iterator.next();
                    if (!object.equals(poolEntry.getState())) continue;
                    iterator.remove();
                    this.leased.add(poolEntry);
                    return (E)poolEntry;
                }
            }
            iterator = this.available.iterator();
            while (iterator.hasNext()) {
                poolEntry = (PoolEntry)iterator.next();
                if (poolEntry.getState() != null) continue;
                iterator.remove();
                this.leased.add(poolEntry);
                return (E)poolEntry;
            }
        }
        return null;
    }

    public E getLastUsed() {
        return (E)(this.available.isEmpty() ? null : (PoolEntry)this.available.getLast());
    }

    public boolean remove(E e2) {
        Args.notNull(e2, "Pool entry");
        return this.available.remove(e2) || this.leased.remove(e2);
    }

    public void free(E e2, boolean bl2) {
        Args.notNull(e2, "Pool entry");
        boolean bl3 = this.leased.remove(e2);
        Asserts.check(bl3, "Entry %s has not been leased from this pool", e2);
        if (bl2) {
            this.available.addFirst(e2);
        }
    }

    public E add(C c2) {
        E e2 = this.createEntry(c2);
        this.leased.add(e2);
        return e2;
    }

    public void queue(Future<E> future) {
        if (future == null) {
            return;
        }
        this.pending.add(future);
    }

    public Future<E> nextPending() {
        return this.pending.poll();
    }

    public void unqueue(Future<E> future) {
        if (future == null) {
            return;
        }
        this.pending.remove(future);
    }

    public void shutdown() {
        for (Future object : this.pending) {
            object.cancel(true);
        }
        this.pending.clear();
        for (PoolEntry poolEntry : this.available) {
            poolEntry.close();
        }
        this.available.clear();
        for (PoolEntry poolEntry : this.leased) {
            poolEntry.close();
        }
        this.leased.clear();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[route: ");
        stringBuilder.append(this.route);
        stringBuilder.append("][leased: ");
        stringBuilder.append(this.leased.size());
        stringBuilder.append("][available: ");
        stringBuilder.append(this.available.size());
        stringBuilder.append("][pending: ");
        stringBuilder.append(this.pending.size());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

