/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.language;

import com.jakub.jpremium.library.org.apache.commons.codec.EncoderException;
import com.jakub.jpremium.library.org.apache.commons.codec.StringEncoder;

public abstract class AbstractCaverphone
implements StringEncoder {
    @Override
    public Object encode(Object object) {
        if (!(object instanceof String)) {
            throw new EncoderException("Parameter supplied to Caverphone encode is not of type java.lang.String");
        }
        return this.encode((String)object);
    }

    public boolean isEncodeEqual(String string, String string2) {
        return this.encode(string).equals(this.encode(string2));
    }
}

