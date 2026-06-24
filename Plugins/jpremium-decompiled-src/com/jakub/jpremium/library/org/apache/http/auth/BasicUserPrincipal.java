/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.auth;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.LangUtils;
import java.io.Serializable;
import java.security.Principal;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public final class BasicUserPrincipal
implements Serializable,
Principal {
    private static final long serialVersionUID = -2266305184969850467L;
    private final String username;

    public BasicUserPrincipal(String string) {
        Args.notNull(string, "User name");
        this.username = string;
    }

    @Override
    public String getName() {
        return this.username;
    }

    @Override
    public int hashCode() {
        int n2 = 17;
        n2 = LangUtils.hashCode(n2, this.username);
        return n2;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof BasicUserPrincipal) {
            BasicUserPrincipal basicUserPrincipal = (BasicUserPrincipal)object;
            if (LangUtils.equals(this.username, basicUserPrincipal.username)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[principal: ");
        stringBuilder.append(this.username);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

