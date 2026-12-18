package androidx.appcompat.widget.wps.fc.codec;

import a.j;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;

/* JADX INFO: loaded from: classes.dex */
public class Base32 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR = {13, 10};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Field.BARCODE, -1, -1, 26, Field.NUMWORDS, Field.NUMCHARS, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};
    private static final byte[] ENCODE_TABLE = {Field.SECTION, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.FILESIZE, Field.FORMTEXT, Field.FORMCHECKBOX, Field.NOTEREF, Field.TOA, 74, Field.MERGESEQ, 76, 77, 78, Field.AUTOTEXT, 80, Field.ADDIN, 82, Field.FORMDROPDOWN, Field.ADVANCE, Field.DOCPROPERTY, 86, Field.CONTROL, Field.HYPERLINK, Field.AUTOTEXTLIST, Field.LISTNUM, Field.GOTOBUTTON, Field.MACROBUTTON, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.AUTONUM, Field.IMPORT};
    private static final byte[] HEX_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Field.BARCODE, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, Field.NUMWORDS, Field.NUMCHARS, 29, 30, 31, 32};
    private static final byte[] HEX_ENCODE_TABLE = {48, Field.EQ, Field.GOTOBUTTON, Field.MACROBUTTON, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.AUTONUM, Field.IMPORT, 56, Field.SYMBOL, Field.SECTION, Field.SECTIONPAGES, Field.INCLUDEPICTURE, Field.INCLUDETEXT, Field.FILESIZE, Field.FORMTEXT, Field.FORMCHECKBOX, Field.NOTEREF, Field.TOA, 74, Field.MERGESEQ, 76, 77, 78, Field.AUTOTEXT, 80, Field.ADDIN, 82, Field.FORMDROPDOWN, Field.ADVANCE, Field.DOCPROPERTY, 86};
    private static final int MASK_5BITS = 31;
    private long bitWorkArea;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    public Base32() {
        this(false);
    }

    public Base32(int i10) {
        this(i10, CHUNK_SEPARATOR);
    }

    public Base32(int i10, byte[] bArr) {
        this(i10, bArr, false);
    }

    public Base32(int i10, byte[] bArr, boolean z10) {
        super(5, 8, i10, bArr == null ? 0 : bArr.length);
        if (z10) {
            this.encodeTable = HEX_ENCODE_TABLE;
            this.decodeTable = HEX_DECODE_TABLE;
        } else {
            this.encodeTable = ENCODE_TABLE;
            this.decodeTable = DECODE_TABLE;
        }
        if (i10 <= 0) {
            this.encodeSize = 8;
            this.lineSeparator = null;
        } else {
            if (bArr == null) {
                throw new IllegalArgumentException(j.h("lineLength ", i10, " > 0, but lineSeparator is null"));
            }
            if (containsAlphabetOrPad(bArr)) {
                throw new IllegalArgumentException(a.i("lineSeparator must not contain Base32 characters: [", StringUtils.newStringUtf8(bArr), "]"));
            }
            this.encodeSize = bArr.length + 8;
            byte[] bArr2 = new byte[bArr.length];
            this.lineSeparator = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        this.decodeSize = this.encodeSize - 1;
    }

    public Base32(boolean z10) {
        this(0, null, z10);
    }

    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    @Override // androidx.appcompat.widget.wps.fc.codec.BaseNCodec
    public void decode(byte[] bArr, int i10, int i11) {
        byte b10;
        if (this.eof) {
        }
        ?? r3 = 1;
        if (i11 < 0) {
            this.eof = true;
        }
        int i12 = i10;
        int i13 = 0;
        while (i13 < i11) {
            int i14 = i12 + 1;
            byte b11 = bArr[i12];
            if (b11 == 61) {
                this.eof = r3;
                break;
            }
            ensureBufferSize(this.decodeSize);
            if (b11 >= 0) {
                byte[] bArr2 = this.decodeTable;
                if (b11 < bArr2.length && (b10 = bArr2[b11]) >= 0) {
                    int i15 = (this.modulus + r3) % 8;
                    this.modulus = i15;
                    long j10 = (this.bitWorkArea << 5) + ((long) b10);
                    this.bitWorkArea = j10;
                    if (i15 == 0) {
                        byte[] bArr3 = this.buffer;
                        int i16 = this.pos;
                        int i17 = i16 + 1;
                        bArr3[i16] = (byte) ((j10 >> 32) & 255);
                        int i18 = i17 + 1;
                        bArr3[i17] = (byte) ((j10 >> 24) & 255);
                        int i19 = i18 + 1;
                        bArr3[i18] = (byte) ((j10 >> 16) & 255);
                        int i20 = i19 + 1;
                        bArr3[i19] = (byte) ((j10 >> 8) & 255);
                        this.pos = i20 + 1;
                        bArr3[i20] = (byte) (j10 & 255);
                    }
                }
            }
            i13++;
            i12 = i14;
            r3 = 1;
        }
        if (!this.eof || this.modulus < 2) {
            return;
        }
        ensureBufferSize(this.decodeSize);
        switch (this.modulus) {
            case 2:
                byte[] bArr4 = this.buffer;
                int i21 = this.pos;
                this.pos = i21 + 1;
                bArr4[i21] = (byte) ((this.bitWorkArea >> 2) & 255);
                break;
            case 3:
                byte[] bArr5 = this.buffer;
                int i22 = this.pos;
                this.pos = i22 + 1;
                bArr5[i22] = (byte) ((this.bitWorkArea >> 7) & 255);
                break;
            case 4:
                long j11 = this.bitWorkArea >> 4;
                this.bitWorkArea = j11;
                byte[] bArr6 = this.buffer;
                int i23 = this.pos;
                int i24 = i23 + 1;
                bArr6[i23] = (byte) ((j11 >> 8) & 255);
                this.pos = i24 + 1;
                bArr6[i24] = (byte) (j11 & 255);
                break;
            case 5:
                long j12 = this.bitWorkArea >> 1;
                this.bitWorkArea = j12;
                byte[] bArr7 = this.buffer;
                int i25 = this.pos;
                int i26 = i25 + 1;
                bArr7[i25] = (byte) ((j12 >> 16) & 255);
                int i27 = i26 + 1;
                bArr7[i26] = (byte) ((j12 >> 8) & 255);
                this.pos = i27 + 1;
                bArr7[i27] = (byte) (j12 & 255);
                break;
            case 6:
                long j13 = this.bitWorkArea >> 6;
                this.bitWorkArea = j13;
                byte[] bArr8 = this.buffer;
                int i28 = this.pos;
                int i29 = i28 + 1;
                bArr8[i28] = (byte) ((j13 >> 16) & 255);
                int i30 = i29 + 1;
                bArr8[i29] = (byte) ((j13 >> 8) & 255);
                this.pos = i30 + 1;
                bArr8[i30] = (byte) (j13 & 255);
                break;
            case 7:
                long j14 = this.bitWorkArea >> 3;
                this.bitWorkArea = j14;
                byte[] bArr9 = this.buffer;
                int i31 = this.pos;
                int i32 = i31 + 1;
                bArr9[i31] = (byte) ((j14 >> 24) & 255);
                int i33 = i32 + 1;
                bArr9[i32] = (byte) ((j14 >> 16) & 255);
                int i34 = i33 + 1;
                bArr9[i33] = (byte) ((j14 >> 8) & 255);
                this.pos = i34 + 1;
                bArr9[i34] = (byte) (j14 & 255);
                break;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.codec.BaseNCodec
    public void encode(byte[] bArr, int i10, int i11) {
        if (this.eof) {
            return;
        }
        if (i11 >= 0) {
            int i12 = i10;
            int i13 = 0;
            while (i13 < i11) {
                ensureBufferSize(this.encodeSize);
                int i14 = (this.modulus + 1) % 5;
                this.modulus = i14;
                int i15 = i12 + 1;
                int i16 = bArr[i12];
                if (i16 < 0) {
                    i16 += 256;
                }
                long j10 = (this.bitWorkArea << 8) + ((long) i16);
                this.bitWorkArea = j10;
                if (i14 == 0) {
                    byte[] bArr2 = this.buffer;
                    int i17 = this.pos;
                    int i18 = i17 + 1;
                    byte[] bArr3 = this.encodeTable;
                    bArr2[i17] = bArr3[((int) (j10 >> 35)) & 31];
                    int i19 = i18 + 1;
                    bArr2[i18] = bArr3[((int) (j10 >> 30)) & 31];
                    int i20 = i19 + 1;
                    bArr2[i19] = bArr3[((int) (j10 >> 25)) & 31];
                    int i21 = i20 + 1;
                    bArr2[i20] = bArr3[((int) (j10 >> 20)) & 31];
                    int i22 = i21 + 1;
                    bArr2[i21] = bArr3[((int) (j10 >> 15)) & 31];
                    int i23 = i22 + 1;
                    bArr2[i22] = bArr3[((int) (j10 >> 10)) & 31];
                    int i24 = i23 + 1;
                    bArr2[i23] = bArr3[((int) (j10 >> 5)) & 31];
                    int i25 = i24 + 1;
                    this.pos = i25;
                    bArr2[i24] = bArr3[((int) j10) & 31];
                    int i26 = this.currentLinePos + 8;
                    this.currentLinePos = i26;
                    int i27 = this.lineLength;
                    if (i27 > 0 && i27 <= i26) {
                        byte[] bArr4 = this.lineSeparator;
                        System.arraycopy(bArr4, 0, bArr2, i25, bArr4.length);
                        this.pos += this.lineSeparator.length;
                        this.currentLinePos = 0;
                    }
                }
                i13++;
                i12 = i15;
            }
            return;
        }
        this.eof = true;
        if (this.modulus == 0 && this.lineLength == 0) {
            return;
        }
        ensureBufferSize(this.encodeSize);
        int i28 = this.pos;
        int i29 = this.modulus;
        if (i29 == 1) {
            byte[] bArr5 = this.buffer;
            int i30 = i28 + 1;
            byte[] bArr6 = this.encodeTable;
            long j11 = this.bitWorkArea;
            bArr5[i28] = bArr6[((int) (j11 >> 3)) & 31];
            int i31 = i30 + 1;
            bArr5[i30] = bArr6[((int) (j11 << 2)) & 31];
            int i32 = i31 + 1;
            bArr5[i31] = 61;
            int i33 = i32 + 1;
            bArr5[i32] = 61;
            int i34 = i33 + 1;
            bArr5[i33] = 61;
            int i35 = i34 + 1;
            bArr5[i34] = 61;
            int i36 = i35 + 1;
            bArr5[i35] = 61;
            this.pos = i36 + 1;
            bArr5[i36] = 61;
        } else if (i29 == 2) {
            byte[] bArr7 = this.buffer;
            int i37 = i28 + 1;
            byte[] bArr8 = this.encodeTable;
            long j12 = this.bitWorkArea;
            bArr7[i28] = bArr8[((int) (j12 >> 11)) & 31];
            int i38 = i37 + 1;
            bArr7[i37] = bArr8[((int) (j12 >> 6)) & 31];
            int i39 = i38 + 1;
            bArr7[i38] = bArr8[((int) (j12 >> 1)) & 31];
            int i40 = i39 + 1;
            bArr7[i39] = bArr8[((int) (j12 << 4)) & 31];
            int i41 = i40 + 1;
            bArr7[i40] = 61;
            int i42 = i41 + 1;
            bArr7[i41] = 61;
            int i43 = i42 + 1;
            bArr7[i42] = 61;
            this.pos = i43 + 1;
            bArr7[i43] = 61;
        } else if (i29 == 3) {
            byte[] bArr9 = this.buffer;
            int i44 = i28 + 1;
            byte[] bArr10 = this.encodeTable;
            long j13 = this.bitWorkArea;
            bArr9[i28] = bArr10[((int) (j13 >> 19)) & 31];
            int i45 = i44 + 1;
            bArr9[i44] = bArr10[((int) (j13 >> 14)) & 31];
            int i46 = i45 + 1;
            bArr9[i45] = bArr10[((int) (j13 >> 9)) & 31];
            int i47 = i46 + 1;
            bArr9[i46] = bArr10[((int) (j13 >> 4)) & 31];
            int i48 = i47 + 1;
            bArr9[i47] = bArr10[((int) (j13 << 1)) & 31];
            int i49 = i48 + 1;
            bArr9[i48] = 61;
            int i50 = i49 + 1;
            bArr9[i49] = 61;
            this.pos = i50 + 1;
            bArr9[i50] = 61;
        } else if (i29 == 4) {
            byte[] bArr11 = this.buffer;
            int i51 = i28 + 1;
            byte[] bArr12 = this.encodeTable;
            long j14 = this.bitWorkArea;
            bArr11[i28] = bArr12[((int) (j14 >> 27)) & 31];
            int i52 = i51 + 1;
            bArr11[i51] = bArr12[((int) (j14 >> 22)) & 31];
            int i53 = i52 + 1;
            bArr11[i52] = bArr12[((int) (j14 >> 17)) & 31];
            int i54 = i53 + 1;
            bArr11[i53] = bArr12[((int) (j14 >> 12)) & 31];
            int i55 = i54 + 1;
            bArr11[i54] = bArr12[((int) (j14 >> 7)) & 31];
            int i56 = i55 + 1;
            bArr11[i55] = bArr12[((int) (j14 >> 2)) & 31];
            int i57 = i56 + 1;
            bArr11[i56] = bArr12[((int) (j14 << 3)) & 31];
            this.pos = i57 + 1;
            bArr11[i57] = 61;
        }
        int i58 = this.currentLinePos;
        int i59 = this.pos;
        int i60 = (i59 - i28) + i58;
        this.currentLinePos = i60;
        if (this.lineLength <= 0 || i60 <= 0) {
            return;
        }
        byte[] bArr13 = this.lineSeparator;
        System.arraycopy(bArr13, 0, this.buffer, i59, bArr13.length);
        this.pos += this.lineSeparator.length;
    }

    @Override // androidx.appcompat.widget.wps.fc.codec.BaseNCodec
    public boolean isInAlphabet(byte b10) {
        if (b10 >= 0) {
            byte[] bArr = this.decodeTable;
            if (b10 < bArr.length && bArr[b10] != -1) {
                return true;
            }
        }
        return false;
    }
}
