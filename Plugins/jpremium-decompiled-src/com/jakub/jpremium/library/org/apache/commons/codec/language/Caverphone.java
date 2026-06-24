/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.language;

import com.jakub.jpremium.library.org.apache.commons.codec.EncoderException;
import com.jakub.jpremium.library.org.apache.commons.codec.StringEncoder;
import com.jakub.jpremium.library.org.apache.commons.codec.language.Caverphone2;

@Deprecated
public class Caverphone
implements StringEncoder {
    private final Caverphone2 encoder = new Caverphone2();

    public String caverphone(String string) {
        return this.encoder.encode(string);
    }

    @Override
    public Object encode(Object object) {
        if (!(object instanceof String)) {
            throw new EncoderException("Parameter supplied to Caverphone encode is not of type java.lang.String");
        }
        return this.caverphone((String)object);
    }

    @Override
    public String encode(String string) {
        return this.caverphone(string);
    }

    public boolean isCaverphoneEqual(String string, String string2) {
        return this.caverphone(string).equals(this.caverphone(string2));
    }
}

