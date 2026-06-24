/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.binary;

import com.jakub.jpremium.library.org.apache.commons.codec.binary.BaseNCodec;
import com.jakub.jpremium.library.org.apache.commons.codec.binary.StringUtils;

public class Base32
extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR = new byte[]{13, 10};
    private static final byte[] DECODE_TABLE = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
    private static final byte[] ENCODE_TABLE = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 50, 51, 52, 53, 54, 55};
    private static final byte[] HEX_DECODE_TABLE = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31};
    private static final byte[] HEX_ENCODE_TABLE = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86};
    private static final long MASK_7BITS = 127L;
    private static final long MASK_6BITS = 63L;
    private static final int MASK_5BITS = 31;
    private static final long MASK_4BITS = 15L;
    private static final long MASK_3BITS = 7L;
    private static final long MASK_2BITS = 3L;
    private static final long MASK_1BITS = 1L;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    public Base32() {
        this(false);
    }

    public Base32(byte by2) {
        this(false, by2);
    }

    public Base32(boolean bl2) {
        this(0, null, bl2, 61);
    }

    public Base32(boolean bl2, byte by2) {
        this(0, null, bl2, by2);
    }

    public Base32(int n2) {
        this(n2, CHUNK_SEPARATOR);
    }

    public Base32(int n2, byte[] byArray) {
        this(n2, byArray, false, 61);
    }

    public Base32(int n2, byte[] byArray, boolean bl2) {
        this(n2, byArray, bl2, 61);
    }

    public Base32(int n2, byte[] byArray, boolean bl2, byte by2) {
        super(5, 8, n2, byArray == null ? 0 : byArray.length, by2);
        if (bl2) {
            this.encodeTable = HEX_ENCODE_TABLE;
            this.decodeTable = HEX_DECODE_TABLE;
        } else {
            this.encodeTable = ENCODE_TABLE;
            this.decodeTable = DECODE_TABLE;
        }
        if (n2 > 0) {
            if (byArray == null) {
                throw new IllegalArgumentException("lineLength " + n2 + " > 0, but lineSeparator is null");
            }
            if (this.containsAlphabetOrPad(byArray)) {
                String string = StringUtils.newStringUtf8(byArray);
                throw new IllegalArgumentException("lineSeparator must not contain Base32 characters: [" + string + "]");
            }
            this.encodeSize = 8 + byArray.length;
            this.lineSeparator = new byte[byArray.length];
            System.arraycopy(byArray, 0, this.lineSeparator, 0, byArray.length);
        } else {
            this.encodeSize = 8;
            this.lineSeparator = null;
        }
        this.decodeSize = this.encodeSize - 1;
        if (this.isInAlphabet(by2) || Base32.isWhiteSpace(by2)) {
            throw new IllegalArgumentException("pad must not be in alphabet or whitespace");
        }
    }

    @Override
    void decode(byte[] byArray, int n2, int n3, BaseNCodec.Context context) {
        if (context.eof) {
            return;
        }
        if (n3 < 0) {
            context.eof = true;
        }
        for (int i2 = 0; i2 < n3; ++i2) {
            byte by2;
            byte by3;
            if ((by3 = byArray[n2++]) == this.pad) {
                context.eof = true;
                break;
            }
            byte[] byArray2 = this.ensureBufferSize(this.decodeSize, context);
            if (by3 < 0 || by3 >= this.decodeTable.length || (by2 = this.decodeTable[by3]) < 0) continue;
            context.modulus = (context.modulus + 1) % 8;
            context.lbitWorkArea = (context.lbitWorkArea << 5) + (long)by2;
            if (context.modulus != 0) continue;
            byArray2[context.pos++] = (byte)(context.lbitWorkArea >> 32 & 0xFFL);
            byArray2[context.pos++] = (byte)(context.lbitWorkArea >> 24 & 0xFFL);
            byArray2[context.pos++] = (byte)(context.lbitWorkArea >> 16 & 0xFFL);
            byArray2[context.pos++] = (byte)(context.lbitWorkArea >> 8 & 0xFFL);
            byArray2[context.pos++] = (byte)(context.lbitWorkArea & 0xFFL);
        }
        if (context.eof && context.modulus >= 2) {
            byte[] byArray3 = this.ensureBufferSize(this.decodeSize, context);
            switch (context.modulus) {
                case 2: {
                    Base32.validateCharacter(3L, context);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 2 & 0xFFL);
                    break;
                }
                case 3: {
                    Base32.validateCharacter(127L, context);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 7 & 0xFFL);
                    break;
                }
                case 4: {
                    Base32.validateCharacter(15L, context);
                    context.lbitWorkArea >>= 4;
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 8 & 0xFFL);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea & 0xFFL);
                    break;
                }
                case 5: {
                    Base32.validateCharacter(1L, context);
                    context.lbitWorkArea >>= 1;
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 16 & 0xFFL);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 8 & 0xFFL);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea & 0xFFL);
                    break;
                }
                case 6: {
                    Base32.validateCharacter(63L, context);
                    context.lbitWorkArea >>= 6;
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 16 & 0xFFL);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 8 & 0xFFL);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea & 0xFFL);
                    break;
                }
                case 7: {
                    Base32.validateCharacter(7L, context);
                    context.lbitWorkArea >>= 3;
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 24 & 0xFFL);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 16 & 0xFFL);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea >> 8 & 0xFFL);
                    byArray3[context.pos++] = (byte)(context.lbitWorkArea & 0xFFL);
                    break;
                }
                default: {
                    throw new IllegalStateException("Impossible modulus " + context.modulus);
                }
            }
        }
    }

    @Override
    void encode(byte[] byArray, int n2, int n3, BaseNCodec.Context context) {
        if (context.eof) {
            return;
        }
        if (n3 < 0) {
            context.eof = true;
            if (0 == context.modulus && this.lineLength == 0) {
                return;
            }
            byte[] byArray2 = this.ensureBufferSize(this.encodeSize, context);
            int n4 = context.pos;
            switch (context.modulus) {
                case 0: {
                    break;
                }
                case 1: {
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 3) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea << 2) & 0x1F];
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    break;
                }
                case 2: {
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 11) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 6) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 1) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea << 4) & 0x1F];
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    break;
                }
                case 3: {
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 19) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 14) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 9) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 4) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea << 1) & 0x1F];
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    byArray2[context.pos++] = this.pad;
                    break;
                }
                case 4: {
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 27) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 22) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 17) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 12) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 7) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 2) & 0x1F];
                    byArray2[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea << 3) & 0x1F];
                    byArray2[context.pos++] = this.pad;
                    break;
                }
                default: {
                    throw new IllegalStateException("Impossible modulus " + context.modulus);
                }
            }
            context.currentLinePos += context.pos - n4;
            if (this.lineLength > 0 && context.currentLinePos > 0) {
                System.arraycopy(this.lineSeparator, 0, byArray2, context.pos, this.lineSeparator.length);
                context.pos += this.lineSeparator.length;
            }
        } else {
            for (int i2 = 0; i2 < n3; ++i2) {
                int n5;
                byte[] byArray3 = this.ensureBufferSize(this.encodeSize, context);
                context.modulus = (context.modulus + 1) % 5;
                if ((n5 = byArray[n2++]) < 0) {
                    n5 += 256;
                }
                context.lbitWorkArea = (context.lbitWorkArea << 8) + (long)n5;
                if (0 != context.modulus) continue;
                byArray3[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 35) & 0x1F];
                byArray3[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 30) & 0x1F];
                byArray3[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 25) & 0x1F];
                byArray3[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 20) & 0x1F];
                byArray3[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 15) & 0x1F];
                byArray3[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 10) & 0x1F];
                byArray3[context.pos++] = this.encodeTable[(int)(context.lbitWorkArea >> 5) & 0x1F];
                byArray3[context.pos++] = this.encodeTable[(int)context.lbitWorkArea & 0x1F];
                context.currentLinePos += 8;
                if (this.lineLength <= 0 || this.lineLength > context.currentLinePos) continue;
                System.arraycopy(this.lineSeparator, 0, byArray3, context.pos, this.lineSeparator.length);
                context.pos += this.lineSeparator.length;
                context.currentLinePos = 0;
            }
        }
    }

    @Override
    public boolean isInAlphabet(byte by2) {
        return by2 >= 0 && by2 < this.decodeTable.length && this.decodeTable[by2] != -1;
    }

    private static void validateCharacter(long l2, BaseNCodec.Context context) {
        if ((context.lbitWorkArea & l2) != 0L) {
            throw new IllegalArgumentException("Last encoded character (before the paddings if any) is a valid base 32 alphabet but not a possible value. Expected the discarded bits to be zero.");
        }
    }
}

