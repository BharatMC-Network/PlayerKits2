/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.methods;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.client.methods.AbortableHttpRequest;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpExecutionAware;
import com.jakub.jpremium.library.org.apache.http.client.utils.CloneUtils;
import com.jakub.jpremium.library.org.apache.http.concurrent.Cancellable;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionRequest;
import com.jakub.jpremium.library.org.apache.http.conn.ConnectionReleaseTrigger;
import com.jakub.jpremium.library.org.apache.http.message.AbstractHttpMessage;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicMarkableReference;

public abstract class AbstractExecutionAwareRequest
extends AbstractHttpMessage
implements HttpRequest,
AbortableHttpRequest,
HttpExecutionAware,
Cloneable {
    private final AtomicMarkableReference<Cancellable> cancellableRef = new AtomicMarkableReference<Object>(null, false);

    protected AbstractExecutionAwareRequest() {
    }

    @Override
    @Deprecated
    public void setConnectionRequest(final ClientConnectionRequest clientConnectionRequest) {
        this.setCancellable(new Cancellable(){

            @Override
            public boolean cancel() {
                clientConnectionRequest.abortRequest();
                return true;
            }
        });
    }

    @Override
    @Deprecated
    public void setReleaseTrigger(final ConnectionReleaseTrigger connectionReleaseTrigger) {
        this.setCancellable(new Cancellable(){

            @Override
            public boolean cancel() {
                try {
                    connectionReleaseTrigger.abortConnection();
                    return true;
                }
                catch (IOException iOException) {
                    return false;
                }
            }
        });
    }

    @Override
    public void abort() {
        while (!this.cancellableRef.isMarked()) {
            Cancellable cancellable = this.cancellableRef.getReference();
            if (!this.cancellableRef.compareAndSet(cancellable, cancellable, false, true) || cancellable == null) continue;
            cancellable.cancel();
        }
    }

    @Override
    public boolean isAborted() {
        return this.cancellableRef.isMarked();
    }

    @Override
    public void setCancellable(Cancellable cancellable) {
        Cancellable cancellable2 = this.cancellableRef.getReference();
        if (!this.cancellableRef.compareAndSet(cancellable2, cancellable, false, false)) {
            cancellable.cancel();
        }
    }

    public Object clone() {
        AbstractExecutionAwareRequest abstractExecutionAwareRequest = (AbstractExecutionAwareRequest)super.clone();
        abstractExecutionAwareRequest.headergroup = CloneUtils.cloneObject(this.headergroup);
        abstractExecutionAwareRequest.params = CloneUtils.cloneObject(this.params);
        return abstractExecutionAwareRequest;
    }

    @Deprecated
    public void completed() {
        this.cancellableRef.set(null, false);
    }

    public void reset() {
        boolean bl2;
        Cancellable cancellable;
        do {
            bl2 = this.cancellableRef.isMarked();
            cancellable = this.cancellableRef.getReference();
            if (cancellable == null) continue;
            cancellable.cancel();
        } while (!this.cancellableRef.compareAndSet(cancellable, null, bl2, false));
    }
}

