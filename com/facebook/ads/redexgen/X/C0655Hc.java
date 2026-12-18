package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0655Hc {
    public static byte[] A03;
    public static String[] A04 = {"oSbtVRwphkTFlAHrFUFfvlQVewHH9uZD", "ke9406sA8vEe4ogcratlCLLRCygX4Y6v", "LkVrMYKeL4j", "rD3J2lWEcQES1OY4rXh7UnGCqOy7njew", "qJRaOB7ViewD6", "qa5huEKLFbsop1eqm4Yriado9DIEiYjV", "GSl3McmMnOZYTOuxGBg0tC3pnH", "ySC3qX4TjccxO5mLdOZ"};
    public byte[] A00;
    public int A01;
    public int A02;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b10 = bArrCopyOfRange[i13];
            String[] strArr = A04;
            if (strArr[6].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[5] = "EdmI6fYX5kJGCYPfpqvG1yUufp2PCRFX";
            strArr2[3] = "bDUsxAC2PGUD72vhZpZ7z8M6PcC6y0P6";
            bArrCopyOfRange[i13] = (byte) ((b10 - i12) - 116);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{Field.GOTOBUTTON, Field.CONTROL, Field.SHAPE, 74, Field.DOCPROPERTY, 82, 77, 9, Field.USERADDRESS, 61, Field.GLOSSARY, 22, 33, 9, Field.BIDIOUTLINE, 78, Field.LISTNUM, Field.GREETINGLINE, 78, Field.CONTROL, 76, 78, 9, 76, Field.HYPERLINK, Field.CONTROL, Field.ADDRESSBLOCK, 82, Field.CONTROL, Field.GREETINGLINE, 74, Field.ADDRESSBLOCK, 82, Field.HYPERLINK, Field.CONTROL, 9, Field.MERGESEQ, 98, Field.ADDRESSBLOCK, 78, Field.QUOTE, 9, 41, 78, 86, Field.SECTION, 76, Field.TOA, Field.INCLUDETEXT, 0, Field.AUTONUMLGL, Field.AUTONUMOUT, Field.ASK, 13, 24, 0, Field.FORMDROPDOWN, Field.FILESIZE, Field.ADDIN, Field.DOCPROPERTY, Field.FILESIZE, 78, Field.INCLUDEPICTURE, Field.FILESIZE, 0, Field.FORMTEXT, Field.TOA, 82, Field.FORMDROPDOWN, Field.ADVANCE, 0, Field.SECTIONPAGES, Field.AUTOTEXTLIST, Field.ADVANCE, Field.FILESIZE, 26, 0, -35, -8, -7, -87, -21, -14, -3, -87, -9, -8, -3, -87, 3, -18, -5, -8, -61, -87, -32, -33, -47, -72, -61};
    }

    static {
        A01();
    }

    public C0655Hc() {
    }

    public C0655Hc(int i10) {
        this.A00 = new byte[i10];
        this.A01 = i10;
    }

    public C0655Hc(byte[] bArr) {
        this.A00 = bArr;
        this.A01 = bArr.length;
    }

    public C0655Hc(byte[] bArr, int i10) {
        this.A00 = bArr;
        this.A01 = i10;
    }

    public final char A02() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        return (char) ((bArr[i10 + 1] & 255) | ((bArr[i10] & 255) << 8));
    }

    public final double A03() {
        return Double.longBitsToDouble(A0L());
    }

    public final int A04() {
        return this.A01 - this.A02;
    }

    public final int A05() {
        byte[] bArr = this.A00;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public final int A06() {
        return this.A02;
    }

    public final int A07() {
        return this.A01;
    }

    public final int A08() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        int i11 = (bArr[i10] & 255) << 24;
        int i12 = this.A02;
        this.A02 = i12 + 1;
        int i13 = i11 | ((bArr[i12] & 255) << 16);
        int i14 = this.A02;
        this.A02 = i14 + 1;
        int i15 = i13 | ((bArr[i14] & 255) << 8);
        int i16 = this.A02;
        this.A02 = i16 + 1;
        return (bArr[i16] & 255) | i15;
    }

    public final int A09() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        int i11 = ((bArr[i10] & 255) << 24) >> 8;
        int i12 = this.A02;
        this.A02 = i12 + 1;
        int i13 = i11 | ((bArr[i12] & 255) << 8);
        int i14 = this.A02;
        this.A02 = i14 + 1;
        return (bArr[i14] & 255) | i13;
    }

    public final int A0A() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        int i11 = bArr[i10] & 255;
        int i12 = this.A02;
        this.A02 = i12 + 1;
        int i13 = i11 | ((bArr[i12] & 255) << 8);
        int i14 = this.A02;
        this.A02 = i14 + 1;
        int i15 = i13 | ((bArr[i14] & 255) << 16);
        int i16 = this.A02;
        this.A02 = i16 + 1;
        return ((bArr[i16] & 255) << 24) | i15;
    }

    public final int A0B() {
        int iA0A = A0A();
        if (iA0A >= 0) {
            return iA0A;
        }
        throw new IllegalStateException(A00(77, 18, 21) + iA0A);
    }

    public final int A0C() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        int i11 = bArr[i10] & 255;
        int i12 = this.A02;
        this.A02 = i12 + 1;
        return ((bArr[i12] & 255) << 8) | i11;
    }

    public final int A0D() {
        int b10 = A0E();
        int b11 = A0E();
        int b12 = A0E();
        int b13 = A0E();
        int b14 = (b10 << 21) | (b11 << 14);
        int b15 = b12 << 7;
        return b14 | b15 | b13;
    }

    public final int A0E() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        return bArr[i10] & 255;
    }

    public final int A0F() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        int i11 = (bArr[i10] & 255) << 8;
        int i12 = this.A02;
        this.A02 = i12 + 1;
        int i13 = (bArr[i12] & 255) | i11;
        int result = this.A02;
        this.A02 = result + 2;
        return i13;
    }

    public final int A0G() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        int i11 = (bArr[i10] & 255) << 16;
        int i12 = this.A02;
        this.A02 = i12 + 1;
        int i13 = i11 | ((bArr[i12] & 255) << 8);
        int i14 = this.A02;
        this.A02 = i14 + 1;
        return (bArr[i14] & 255) | i13;
    }

    public final int A0H() {
        int iA08 = A08();
        if (iA08 >= 0) {
            return iA08;
        }
        throw new IllegalStateException(A00(77, 18, 21) + iA08);
    }

    public final int A0I() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        int i11 = (bArr[i10] & 255) << 8;
        int i12 = this.A02;
        this.A02 = i12 + 1;
        return (bArr[i12] & 255) | i11;
    }

    public final long A0J() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        long j10 = ((long) bArr[i10]) & 255;
        int i11 = this.A02;
        this.A02 = i11 + 1;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i12 = this.A02;
        this.A02 = i12 + 1;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i13 = this.A02;
        this.A02 = i13 + 1;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 24);
        int i14 = this.A02;
        this.A02 = i14 + 1;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 32);
        int i15 = this.A02;
        this.A02 = i15 + 1;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 40);
        int i16 = this.A02;
        this.A02 = i16 + 1;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 48);
        int i17 = this.A02;
        this.A02 = i17 + 1;
        return j16 | ((255 & ((long) bArr[i17])) << 56);
    }

    public final long A0K() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        long j10 = ((long) bArr[i10]) & 255;
        int i11 = this.A02;
        this.A02 = i11 + 1;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 8);
        int i12 = this.A02;
        this.A02 = i12 + 1;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 16);
        int i13 = this.A02;
        this.A02 = i13 + 1;
        return j12 | ((255 & ((long) bArr[i13])) << 24);
    }

    public final long A0L() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        long j10 = (((long) bArr[i10]) & 255) << 56;
        int i11 = this.A02;
        this.A02 = i11 + 1;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 48);
        int i12 = this.A02;
        this.A02 = i12 + 1;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 40);
        int i13 = this.A02;
        this.A02 = i13 + 1;
        long j13 = j12 | ((((long) bArr[i13]) & 255) << 32);
        int i14 = this.A02;
        this.A02 = i14 + 1;
        long j14 = j13 | ((((long) bArr[i14]) & 255) << 24);
        int i15 = this.A02;
        this.A02 = i15 + 1;
        long j15 = j14 | ((((long) bArr[i15]) & 255) << 16);
        int i16 = this.A02;
        this.A02 = i16 + 1;
        long j16 = j15 | ((((long) bArr[i16]) & 255) << 8);
        int i17 = this.A02;
        this.A02 = i17 + 1;
        return j16 | (255 & ((long) bArr[i17]));
    }

    public final long A0M() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        long j10 = (((long) bArr[i10]) & 255) << 24;
        int i11 = this.A02;
        this.A02 = i11 + 1;
        long j11 = j10 | ((((long) bArr[i11]) & 255) << 16);
        int i12 = this.A02;
        this.A02 = i12 + 1;
        long j12 = j11 | ((((long) bArr[i12]) & 255) << 8);
        int i13 = this.A02;
        this.A02 = i13 + 1;
        return j12 | (255 & ((long) bArr[i13]));
    }

    public final long A0N() {
        long jA0L = A0L();
        if (jA0L >= 0) {
            return jA0L;
        }
        throw new IllegalStateException(A00(77, 18, 21) + jA0L);
    }

    public final long A0O() {
        int i10 = 0;
        byte[] bArr = this.A00;
        int length = this.A02;
        long j10 = bArr[length];
        for (int i11 = 7; i11 >= 0; i11--) {
            int length2 = 1 << i11;
            if ((((long) length2) & j10) == 0) {
                if (i11 < 6) {
                    int length3 = 1 << i11;
                    j10 &= (long) (length3 - 1);
                    i10 = 7 - i11;
                    break;
                }
                if (i11 != 7) {
                    break;
                }
                i10 = 1;
                break;
            }
        }
        if (i10 != 0) {
            for (int x = 1; x < i10; x++) {
                byte[] bArr2 = this.A00;
                int i12 = this.A02;
                if (A04[2].length() != 11) {
                    throw new RuntimeException();
                }
                A04[2] = "bgE5KGMxqsO";
                byte b10 = bArr2[i12 + x];
                if ((b10 & 192) != 128) {
                    throw new NumberFormatException(A00(0, 42, ShapeTypes.WEDGE_RECT_CALLOUT) + j10);
                }
                int length4 = b10 & Field.BARCODE;
                j10 = (j10 << 6) | ((long) length4);
            }
            int length5 = this.A02;
            this.A02 = length5 + i10;
            return j10;
        }
        throw new NumberFormatException(A00(42, 35, 108) + j10);
    }

    public final String A0P() {
        if (A04() == 0) {
            return null;
        }
        int i10 = this.A02;
        while (i10 < lineLimit) {
            int lineLimit = this.A00[i10];
            if (C0671Hs.A0d(lineLimit)) {
                break;
            }
            i10++;
        }
        int i11 = this.A02;
        int lineLimit2 = i10 - i11;
        if (lineLimit2 >= 3) {
            byte[] bArr = this.A00;
            if (bArr[i11] == -17) {
                int lineLimit3 = i11 + 1;
                if (bArr[lineLimit3] == -69) {
                    int lineLimit4 = i11 + 2;
                    if (bArr[lineLimit4] == -65) {
                        this.A02 = i11 + 3;
                    }
                }
            }
        }
        byte[] bArr2 = this.A00;
        int i12 = this.A02;
        int lineLimit5 = i10 - i12;
        String strA0R = C0671Hs.A0R(bArr2, i12, lineLimit5);
        this.A02 = i10;
        int i13 = this.A02;
        int i14 = this.A01;
        if (i13 == i14) {
            return strA0R;
        }
        if (this.A00[i13] == 13) {
            int lineLimit6 = i13 + 1;
            this.A02 = lineLimit6;
            int lineLimit7 = this.A02;
            if (lineLimit7 == i14) {
                return strA0R;
            }
        }
        byte[] bArr3 = this.A00;
        String line = A04[0];
        if (line.charAt(27) == 'i') {
            throw new RuntimeException();
        }
        A04[7] = "dK52fOK8jWv7xyi3a3n";
        int i15 = this.A02;
        if (bArr3[i15] == 10) {
            int i16 = i15 + 1;
            String line2 = A04[0];
            if (line2.charAt(27) != 'i') {
                String[] strArr = A04;
                strArr[5] = "CzkRNJa9FDUHAtzqy7ViO0FrfGLEXvBM";
                strArr[3] = "L6K2rBVJE7KS5cY2UbZwATPHMS3LrQAX";
                this.A02 = i16;
            } else {
                A04[0] = "fuXjTapUFN2iKU6xFo1uSk4UrCSPBhbp";
                this.A02 = i16;
            }
        }
        return strA0R;
    }

    public final String A0Q() {
        if (A04() == 0) {
            return null;
        }
        int i10 = this.A02;
        while (i10 < stringLimit) {
            int stringLimit = this.A00[i10];
            if (stringLimit == 0) {
                break;
            }
            i10++;
        }
        byte[] bArr = this.A00;
        int i11 = this.A02;
        int stringLimit2 = i10 - i11;
        String strA0R = C0671Hs.A0R(bArr, i11, stringLimit2);
        this.A02 = i10;
        int i12 = this.A02;
        int stringLimit3 = this.A01;
        if (i12 < stringLimit3) {
            int stringLimit4 = i12 + 1;
            this.A02 = stringLimit4;
        }
        return strA0R;
    }

    public final String A0R(int i10) {
        if (i10 == 0) {
            return A00(0, 0, 25);
        }
        int i11 = i10;
        int stringLength = this.A02;
        int lastIndex = (stringLength + i10) - 1;
        int stringLength2 = this.A01;
        if (lastIndex < stringLength2) {
            int stringLength3 = this.A00[lastIndex];
            if (stringLength3 == 0) {
                i11--;
            }
        }
        byte[] bArr = this.A00;
        int stringLength4 = this.A02;
        String strA0R = C0671Hs.A0R(bArr, stringLength4, i11);
        String[] strArr = A04;
        String str = strArr[6];
        String str2 = strArr[4];
        int lastIndex2 = str.length();
        int stringLength5 = str2.length();
        if (lastIndex2 == stringLength5) {
            throw new RuntimeException();
        }
        String[] strArr2 = A04;
        strArr2[6] = "dyM2aynMSNvMWhKjh5bvH5o1wH";
        strArr2[4] = "u6o51QVZzHu50";
        int stringLength6 = this.A02;
        this.A02 = stringLength6 + i10;
        return strA0R;
    }

    public final String A0S(int i10) {
        return A0T(i10, Charset.forName(A00(95, 5, 23)));
    }

    public final String A0T(int i10, Charset charset) {
        String str = new String(this.A00, this.A02, i10, charset);
        this.A02 += i10;
        return str;
    }

    public final short A0U() {
        byte[] bArr = this.A00;
        int i10 = this.A02;
        this.A02 = i10 + 1;
        int i11 = (bArr[i10] & 255) << 8;
        int i12 = this.A02;
        this.A02 = i12 + 1;
        return (short) ((bArr[i12] & 255) | i11);
    }

    public final void A0V() {
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0W(int i10) {
        A0b(A05() < i10 ? new byte[i10] : this.A00, i10);
    }

    public final void A0X(int i10) {
        HD.A03(i10 >= 0 && i10 <= this.A00.length);
        this.A01 = i10;
    }

    public final void A0Y(int i10) {
        HD.A03(i10 >= 0 && i10 <= this.A01);
        this.A02 = i10;
    }

    public final void A0Z(int i10) {
        A0Y(this.A02 + i10);
    }

    public final void A0a(C0654Hb c0654Hb, int i10) {
        A0c(c0654Hb.A00, 0, i10);
        c0654Hb.A07(0);
    }

    public final void A0b(byte[] bArr, int i10) {
        this.A00 = bArr;
        this.A01 = i10;
        this.A02 = 0;
    }

    public final void A0c(byte[] bArr, int i10, int i11) {
        System.arraycopy(this.A00, this.A02, bArr, i10, i11);
        this.A02 += i11;
    }
}
