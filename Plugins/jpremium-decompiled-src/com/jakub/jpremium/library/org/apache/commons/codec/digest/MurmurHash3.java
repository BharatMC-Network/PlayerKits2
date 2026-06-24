/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.digest;

import com.jakub.jpremium.library.org.apache.commons.codec.binary.StringUtils;

public final class MurmurHash3 {
    @Deprecated
    public static final long NULL_HASHCODE = 2862933555777941757L;
    public static final int DEFAULT_SEED = 104729;
    static final int LONG_BYTES = 8;
    static final int INTEGER_BYTES = 4;
    static final int SHORT_BYTES = 2;
    private static final int C1_32 = -862048943;
    private static final int C2_32 = 461845907;
    private static final int R1_32 = 15;
    private static final int R2_32 = 13;
    private static final int M_32 = 5;
    private static final int N_32 = -430675100;
    private static final long C1 = -8663945395140668459L;
    private static final long C2 = 5545529020109919103L;
    private static final int R1 = 31;
    private static final int R2 = 27;
    private static final int R3 = 33;
    private static final int M = 5;
    private static final int N1 = 1390208809;
    private static final int N2 = 944331445;

    private MurmurHash3() {
    }

    public static int hash32(long l2, long l3) {
        return MurmurHash3.hash32(l2, l3, 104729);
    }

    public static int hash32(long l2, long l3, int n2) {
        int n3 = n2;
        long l4 = Long.reverseBytes(l2);
        long l5 = Long.reverseBytes(l3);
        n3 = MurmurHash3.mix32((int)l4, n3);
        n3 = MurmurHash3.mix32((int)(l4 >>> 32), n3);
        n3 = MurmurHash3.mix32((int)l5, n3);
        n3 = MurmurHash3.mix32((int)(l5 >>> 32), n3);
        return MurmurHash3.fmix32(n3 ^= 0x10);
    }

    public static int hash32(long l2) {
        return MurmurHash3.hash32(l2, 104729);
    }

    public static int hash32(long l2, int n2) {
        int n3 = n2;
        long l3 = Long.reverseBytes(l2);
        n3 = MurmurHash3.mix32((int)l3, n3);
        n3 = MurmurHash3.mix32((int)(l3 >>> 32), n3);
        return MurmurHash3.fmix32(n3 ^= 8);
    }

    @Deprecated
    public static int hash32(byte[] byArray) {
        return MurmurHash3.hash32(byArray, 0, byArray.length, 104729);
    }

    @Deprecated
    public static int hash32(String string) {
        byte[] byArray = StringUtils.getBytesUtf8(string);
        return MurmurHash3.hash32(byArray, 0, byArray.length, 104729);
    }

    @Deprecated
    public static int hash32(byte[] byArray, int n2) {
        return MurmurHash3.hash32(byArray, n2, 104729);
    }

    @Deprecated
    public static int hash32(byte[] byArray, int n2, int n3) {
        return MurmurHash3.hash32(byArray, 0, n2, n3);
    }

    @Deprecated
    public static int hash32(byte[] byArray, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7 = n4;
        int n8 = n3 >> 2;
        for (n6 = 0; n6 < n8; ++n6) {
            n5 = n2 + (n6 << 2);
            int n9 = MurmurHash3.getLittleEndianInt(byArray, n5);
            n7 = MurmurHash3.mix32(n9, n7);
        }
        n6 = n2 + (n8 << 2);
        n5 = 0;
        switch (n2 + n3 - n6) {
            case 3: {
                n5 ^= byArray[n6 + 2] << 16;
            }
            case 2: {
                n5 ^= byArray[n6 + 1] << 8;
            }
            case 1: {
                n5 ^= byArray[n6];
                n5 *= -862048943;
                n5 = Integer.rotateLeft(n5, 15);
                n7 ^= (n5 *= 461845907);
            }
        }
        return MurmurHash3.fmix32(n7 ^= n3);
    }

    public static int hash32x86(byte[] byArray) {
        return MurmurHash3.hash32x86(byArray, 0, byArray.length, 0);
    }

    public static int hash32x86(byte[] byArray, int n2, int n3, int n4) {
        int n5;
        int n6;
        int n7 = n4;
        int n8 = n3 >> 2;
        for (n6 = 0; n6 < n8; ++n6) {
            n5 = n2 + (n6 << 2);
            int n9 = MurmurHash3.getLittleEndianInt(byArray, n5);
            n7 = MurmurHash3.mix32(n9, n7);
        }
        n6 = n2 + (n8 << 2);
        n5 = 0;
        switch (n2 + n3 - n6) {
            case 3: {
                n5 ^= (byArray[n6 + 2] & 0xFF) << 16;
            }
            case 2: {
                n5 ^= (byArray[n6 + 1] & 0xFF) << 8;
            }
            case 1: {
                n5 ^= byArray[n6] & 0xFF;
                n5 *= -862048943;
                n5 = Integer.rotateLeft(n5, 15);
                n7 ^= (n5 *= 461845907);
            }
        }
        return MurmurHash3.fmix32(n7 ^= n3);
    }

    @Deprecated
    public static long hash64(long l2) {
        long l3 = 104729L;
        long l4 = Long.reverseBytes(l2);
        int n2 = 8;
        l4 *= -8663945395140668459L;
        l4 = Long.rotateLeft(l4, 31);
        l3 ^= (l4 *= 5545529020109919103L);
        l3 = Long.rotateLeft(l3, 27) * 5L + 1390208809L;
        l3 ^= 8L;
        l3 = MurmurHash3.fmix64(l3);
        return l3;
    }

    @Deprecated
    public static long hash64(int n2) {
        long l2 = (long)Integer.reverseBytes(n2) & 0xFFFFFFFFL;
        int n3 = 4;
        long l3 = 104729L;
        l2 *= -8663945395140668459L;
        l2 = Long.rotateLeft(l2, 31);
        l3 ^= (l2 *= 5545529020109919103L);
        l3 ^= 4L;
        l3 = MurmurHash3.fmix64(l3);
        return l3;
    }

    @Deprecated
    public static long hash64(short s2) {
        long l2 = 104729L;
        long l3 = 0L;
        l3 ^= ((long)s2 & 0xFFL) << 8;
        l3 ^= (long)((s2 & 0xFF00) >> 8) & 0xFFL;
        l3 *= -8663945395140668459L;
        l3 = Long.rotateLeft(l3, 31);
        l2 ^= (l3 *= 5545529020109919103L);
        l2 ^= 2L;
        l2 = MurmurHash3.fmix64(l2);
        return l2;
    }

    @Deprecated
    public static long hash64(byte[] byArray) {
        return MurmurHash3.hash64(byArray, 0, byArray.length, 104729);
    }

    @Deprecated
    public static long hash64(byte[] byArray, int n2, int n3) {
        return MurmurHash3.hash64(byArray, n2, n3, 104729);
    }

    @Deprecated
    public static long hash64(byte[] byArray, int n2, int n3, int n4) {
        long l2 = n4;
        int n5 = n3 >> 3;
        for (int i2 = 0; i2 < n5; ++i2) {
            int n6 = n2 + (i2 << 3);
            long l3 = MurmurHash3.getLittleEndianLong(byArray, n6);
            l3 *= -8663945395140668459L;
            l3 = Long.rotateLeft(l3, 31);
            l2 ^= (l3 *= 5545529020109919103L);
            l2 = Long.rotateLeft(l2, 27) * 5L + 1390208809L;
        }
        long l4 = 0L;
        int n7 = n2 + (n5 << 3);
        switch (n2 + n3 - n7) {
            case 7: {
                l4 ^= ((long)byArray[n7 + 6] & 0xFFL) << 48;
            }
            case 6: {
                l4 ^= ((long)byArray[n7 + 5] & 0xFFL) << 40;
            }
            case 5: {
                l4 ^= ((long)byArray[n7 + 4] & 0xFFL) << 32;
            }
            case 4: {
                l4 ^= ((long)byArray[n7 + 3] & 0xFFL) << 24;
            }
            case 3: {
                l4 ^= ((long)byArray[n7 + 2] & 0xFFL) << 16;
            }
            case 2: {
                l4 ^= ((long)byArray[n7 + 1] & 0xFFL) << 8;
            }
            case 1: {
                l4 ^= (long)byArray[n7] & 0xFFL;
                l4 *= -8663945395140668459L;
                l4 = Long.rotateLeft(l4, 31);
                l2 ^= (l4 *= 5545529020109919103L);
            }
        }
        l2 ^= (long)n3;
        l2 = MurmurHash3.fmix64(l2);
        return l2;
    }

    public static long[] hash128(byte[] byArray) {
        return MurmurHash3.hash128(byArray, 0, byArray.length, 104729);
    }

    public static long[] hash128x64(byte[] byArray) {
        return MurmurHash3.hash128x64(byArray, 0, byArray.length, 0);
    }

    @Deprecated
    public static long[] hash128(String string) {
        byte[] byArray = StringUtils.getBytesUtf8(string);
        return MurmurHash3.hash128(byArray, 0, byArray.length, 104729);
    }

    @Deprecated
    public static long[] hash128(byte[] byArray, int n2, int n3, int n4) {
        return MurmurHash3.hash128x64(byArray, n2, n3, n4);
    }

    public static long[] hash128x64(byte[] byArray, int n2, int n3, int n4) {
        return MurmurHash3.hash128x64(byArray, n2, n3, (long)n4 & 0xFFFFFFFFL);
    }

    private static long[] hash128x64(byte[] byArray, int n2, int n3, long l2) {
        long l3;
        long l4 = l2;
        long l5 = l2;
        int n4 = n3 >> 4;
        for (int i2 = 0; i2 < n4; ++i2) {
            int n5 = n2 + (i2 << 4);
            l3 = MurmurHash3.getLittleEndianLong(byArray, n5);
            long l6 = MurmurHash3.getLittleEndianLong(byArray, n5 + 8);
            l3 *= -8663945395140668459L;
            l3 = Long.rotateLeft(l3, 31);
            l4 ^= (l3 *= 5545529020109919103L);
            l4 = Long.rotateLeft(l4, 27);
            l4 += l5;
            l4 = l4 * 5L + 1390208809L;
            l6 *= 5545529020109919103L;
            l6 = Long.rotateLeft(l6, 33);
            l5 ^= (l6 *= -8663945395140668459L);
            l5 = Long.rotateLeft(l5, 31);
            l5 += l4;
            l5 = l5 * 5L + 944331445L;
        }
        long l7 = 0L;
        l3 = 0L;
        int n6 = n2 + (n4 << 4);
        switch (n2 + n3 - n6) {
            case 15: {
                l3 ^= ((long)byArray[n6 + 14] & 0xFFL) << 48;
            }
            case 14: {
                l3 ^= ((long)byArray[n6 + 13] & 0xFFL) << 40;
            }
            case 13: {
                l3 ^= ((long)byArray[n6 + 12] & 0xFFL) << 32;
            }
            case 12: {
                l3 ^= ((long)byArray[n6 + 11] & 0xFFL) << 24;
            }
            case 11: {
                l3 ^= ((long)byArray[n6 + 10] & 0xFFL) << 16;
            }
            case 10: {
                l3 ^= ((long)byArray[n6 + 9] & 0xFFL) << 8;
            }
            case 9: {
                l3 ^= (long)(byArray[n6 + 8] & 0xFF);
                l3 *= 5545529020109919103L;
                l3 = Long.rotateLeft(l3, 33);
                l5 ^= (l3 *= -8663945395140668459L);
            }
            case 8: {
                l7 ^= ((long)byArray[n6 + 7] & 0xFFL) << 56;
            }
            case 7: {
                l7 ^= ((long)byArray[n6 + 6] & 0xFFL) << 48;
            }
            case 6: {
                l7 ^= ((long)byArray[n6 + 5] & 0xFFL) << 40;
            }
            case 5: {
                l7 ^= ((long)byArray[n6 + 4] & 0xFFL) << 32;
            }
            case 4: {
                l7 ^= ((long)byArray[n6 + 3] & 0xFFL) << 24;
            }
            case 3: {
                l7 ^= ((long)byArray[n6 + 2] & 0xFFL) << 16;
            }
            case 2: {
                l7 ^= ((long)byArray[n6 + 1] & 0xFFL) << 8;
            }
            case 1: {
                l7 ^= (long)(byArray[n6] & 0xFF);
                l7 *= -8663945395140668459L;
                l7 = Long.rotateLeft(l7, 31);
                l4 ^= (l7 *= 5545529020109919103L);
            }
        }
        l4 ^= (long)n3;
        l4 += (l5 ^= (long)n3);
        l5 += l4;
        l4 = MurmurHash3.fmix64(l4);
        l5 = MurmurHash3.fmix64(l5);
        l4 += l5;
        return new long[]{l4, l5 += l4};
    }

    private static long getLittleEndianLong(byte[] byArray, int n2) {
        return (long)byArray[n2] & 0xFFL | ((long)byArray[n2 + 1] & 0xFFL) << 8 | ((long)byArray[n2 + 2] & 0xFFL) << 16 | ((long)byArray[n2 + 3] & 0xFFL) << 24 | ((long)byArray[n2 + 4] & 0xFFL) << 32 | ((long)byArray[n2 + 5] & 0xFFL) << 40 | ((long)byArray[n2 + 6] & 0xFFL) << 48 | ((long)byArray[n2 + 7] & 0xFFL) << 56;
    }

    private static int getLittleEndianInt(byte[] byArray, int n2) {
        return byArray[n2] & 0xFF | (byArray[n2 + 1] & 0xFF) << 8 | (byArray[n2 + 2] & 0xFF) << 16 | (byArray[n2 + 3] & 0xFF) << 24;
    }

    private static int mix32(int n2, int n3) {
        n2 *= -862048943;
        n2 = Integer.rotateLeft(n2, 15);
        return Integer.rotateLeft(n3 ^= (n2 *= 461845907), 13) * 5 + -430675100;
    }

    private static int fmix32(int n2) {
        n2 ^= n2 >>> 16;
        n2 *= -2048144789;
        n2 ^= n2 >>> 13;
        n2 *= -1028477387;
        n2 ^= n2 >>> 16;
        return n2;
    }

    private static long fmix64(long l2) {
        l2 ^= l2 >>> 33;
        l2 *= -49064778989728563L;
        l2 ^= l2 >>> 33;
        l2 *= -4265267296055464877L;
        l2 ^= l2 >>> 33;
        return l2;
    }

    @Deprecated
    public static class IncrementalHash32
    extends IncrementalHash32x86 {
        @Override
        @Deprecated
        int finalise(int n2, int n3, byte[] byArray, int n4) {
            int n5 = n2;
            int n6 = 0;
            switch (n3) {
                case 3: {
                    n6 ^= byArray[2] << 16;
                }
                case 2: {
                    n6 ^= byArray[1] << 8;
                }
                case 1: {
                    n6 ^= byArray[0];
                    n6 *= -862048943;
                    n6 = Integer.rotateLeft(n6, 15);
                    n5 ^= (n6 *= 461845907);
                }
            }
            return MurmurHash3.fmix32(n5 ^= n4);
        }
    }

    public static class IncrementalHash32x86 {
        private static final int BLOCK_SIZE = 4;
        private final byte[] unprocessed = new byte[3];
        private int unprocessedLength;
        private int totalLen;
        private int hash;

        public final void start(int n2) {
            this.totalLen = 0;
            this.unprocessedLength = 0;
            this.hash = n2;
        }

        public final void add(byte[] byArray, int n2, int n3) {
            int n4;
            int n5;
            int n6;
            int n7;
            if (n3 <= 0) {
                return;
            }
            this.totalLen += n3;
            if (this.unprocessedLength + n3 - 4 < 0) {
                System.arraycopy(byArray, n2, this.unprocessed, this.unprocessedLength, n3);
                this.unprocessedLength += n3;
                return;
            }
            if (this.unprocessedLength > 0) {
                n7 = -1;
                switch (this.unprocessedLength) {
                    case 1: {
                        n7 = IncrementalHash32x86.orBytes(this.unprocessed[0], byArray[n2], byArray[n2 + 1], byArray[n2 + 2]);
                        break;
                    }
                    case 2: {
                        n7 = IncrementalHash32x86.orBytes(this.unprocessed[0], this.unprocessed[1], byArray[n2], byArray[n2 + 1]);
                        break;
                    }
                    case 3: {
                        n7 = IncrementalHash32x86.orBytes(this.unprocessed[0], this.unprocessed[1], this.unprocessed[2], byArray[n2]);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("Unprocessed length should be 1, 2, or 3: " + this.unprocessedLength);
                    }
                }
                this.hash = MurmurHash3.mix32(n7, this.hash);
                n6 = 4 - this.unprocessedLength;
                n5 = n2 + n6;
                n4 = n3 - n6;
            } else {
                n5 = n2;
                n4 = n3;
            }
            n7 = n4 >> 2;
            for (n6 = 0; n6 < n7; ++n6) {
                int n8 = n5 + (n6 << 2);
                int n9 = MurmurHash3.getLittleEndianInt(byArray, n8);
                this.hash = MurmurHash3.mix32(n9, this.hash);
            }
            n6 = n7 << 2;
            this.unprocessedLength = n4 - n6;
            if (this.unprocessedLength != 0) {
                System.arraycopy(byArray, n5 + n6, this.unprocessed, 0, this.unprocessedLength);
            }
        }

        public final int end() {
            return this.finalise(this.hash, this.unprocessedLength, this.unprocessed, this.totalLen);
        }

        int finalise(int n2, int n3, byte[] byArray, int n4) {
            int n5 = n2;
            int n6 = 0;
            switch (n3) {
                case 3: {
                    n6 ^= (byArray[2] & 0xFF) << 16;
                }
                case 2: {
                    n6 ^= (byArray[1] & 0xFF) << 8;
                }
                case 1: {
                    n6 ^= byArray[0] & 0xFF;
                    n6 *= -862048943;
                    n6 = Integer.rotateLeft(n6, 15);
                    n5 ^= (n6 *= 461845907);
                }
            }
            return MurmurHash3.fmix32(n5 ^= n4);
        }

        private static int orBytes(byte by2, byte by3, byte by4, byte by5) {
            return by2 & 0xFF | (by3 & 0xFF) << 8 | (by4 & 0xFF) << 16 | (by5 & 0xFF) << 24;
        }
    }
}

