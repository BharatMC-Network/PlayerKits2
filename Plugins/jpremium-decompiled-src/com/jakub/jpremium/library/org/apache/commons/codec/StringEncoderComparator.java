/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec;

import com.jakub.jpremium.library.org.apache.commons.codec.EncoderException;
import com.jakub.jpremium.library.org.apache.commons.codec.StringEncoder;
import java.util.Comparator;

public class StringEncoderComparator
implements Comparator {
    private final StringEncoder stringEncoder;

    @Deprecated
    public StringEncoderComparator() {
        this.stringEncoder = null;
    }

    public StringEncoderComparator(StringEncoder stringEncoder) {
        this.stringEncoder = stringEncoder;
    }

    public int compare(Object object, Object object2) {
        int n2 = 0;
        try {
            Comparable comparable = (Comparable)this.stringEncoder.encode(object);
            Comparable comparable2 = (Comparable)this.stringEncoder.encode(object2);
            n2 = comparable.compareTo(comparable2);
        }
        catch (EncoderException encoderException) {
            n2 = 0;
        }
        return n2;
    }
}

