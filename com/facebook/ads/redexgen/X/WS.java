package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WS implements BV {
    public static byte[] A07;
    public static String[] A08 = {"ovn62aUcwqSIvWTqoELg4J4D8wHkUDmq", "Ycr5XQrqBi4bqXq", "xp8qJzBZ1bRZYruPJEcRAHgYPTR5RYjX", "i3q4o3QoTWkNmhcyfYOgrV6edePVNuRX", "3foLzBlJQPuSe9je9cnopJfCpNuQ", "jIofLs5qujimwrYxWQlB52zkZNTbvGhY", "Oin2hfMzoDcJa9P29jyigMxfd8hffyV", "DiUz7SyfwAQ"};
    public static final BY A09;
    public static final int A0A;
    public static final byte[] A0B;
    public static final byte[] A0C;
    public static final int[] A0D;
    public static final int[] A0E;
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC0523Bh A03;
    public boolean A04;
    public boolean A05;
    public final byte[] A06 = new byte[1];

    public static String A03(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            byte b10 = (byte) ((bArrCopyOfRange[i13] - i12) - 104);
            String[] strArr = A08;
            if (strArr[4].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            A08[7] = "o17bMTHd2bo";
            bArrCopyOfRange[i13] = b10;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        byte[] bArr = {-89, -19, -7, -24, -12, -20, -89, -5, 0, -9, -20, -89, -65, -67, -35, -23, -18, -90, -17, -19, 13, 25, 30, -7, Field.QUOTE, 14, -42, 14, 58, 64, Field.IMPORT, Field.GLOSSARY, -21, Field.SYMBOL, 58, Field.BARCODE, -21, Field.EQ, Field.AUTONUMOUT, Field.SYMBOL, Field.GLOSSARY, -21, 12, 24, 29, -21, Field.MACROBUTTON, 48, 44, Field.GLOSSARY, 48, 61, -7, Field.PAGEREF, Field.NOTEREF, Field.NOTEREF, Field.SECTION, Field.INCLUDEPICTURE, 61, Field.NOTEREF, -4, 29, 41, Field.DDEAUTO, -4, 36, Field.TOA, Field.ADDIN, 60, Field.FORMCHECKBOX, Field.INCLUDETEXT, Field.BARCODE, -5, Field.MERGESEQ, 60, Field.BARCODE, Field.BARCODE, Field.INCLUDETEXT, Field.TOA, Field.SECTIONPAGES, -5, 61, Field.INCLUDETEXT, Field.AUTOTEXT, 78, -5, Field.SECTION, 74, 77, -5, Field.SECTION, 77, 60, Field.NOTEREF, 64, -5, Field.INCLUDEPICTURE, 64, 60, Field.BARCODE, 64, 77, -5, -53, -65, -34, -55, Field.INCLUDEPICTURE, Field.CONTROL, Field.FORMTEXT, Field.MERGESEQ, Field.ADDIN, 17, 21, Field.TOA, 82, 82, -3, 17, 0, 5, 11, -53, -3, 9, 14, -55, 19, -2};
        if (A08[6].length() != 31) {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[0] = "iWdi7SFZoODeZbEJMl3L6ntPbKeDMNvO";
        strArr[2] = "0wFRuzGYIju4XbKNAoPYNxHAh615x32s";
        A07 = bArr;
    }

    static {
        A05();
        A09 = new WT();
        A0D = new int[]{13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
        A0E = new int[]{18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        A0B = C0671Hs.A0i(A03(12, 6, 52));
        A0C = C0671Hs.A0i(A03(18, 9, 100));
        A0A = A0E[8];
    }

    private int A00(int i10) throws C9Y {
        String strA03;
        if (!A07(i10)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(A03(53, 12, ShapeTypes.ACCENT_BORDER_CALLOUT_3));
            if (!this.A05) {
                strA03 = A03(103, 2, 21);
            } else if (A08[6].length() == 31) {
                A08[7] = "wEjTIiVmShi";
                strA03 = A03(105, 2, 31);
            }
            sb2.append(strA03);
            sb2.append(A03(0, 12, 31));
            sb2.append(i10);
            throw new C9Y(sb2.toString());
        }
        if (this.A05) {
            return A0E[i10];
        }
        int[] iArr = A0D;
        if (A08[6].length() == 31) {
            String[] strArr = A08;
            strArr[4] = "W5GqdpRCUv4UTAd2FZcqfYNQbOUH";
            strArr[1] = "vSYrWd8JkI4l23w";
            return iArr[i10];
        }
        throw new RuntimeException();
    }

    private int A01(BW bw) throws InterruptedException, IOException {
        bw.AES();
        bw.ADP(this.A06, 0, 1);
        byte b10 = this.A06[0];
        if ((b10 & 131) <= 0) {
            return A00((b10 >> 3) & 15);
        }
        throw new C9Y(A03(65, 38, ShapeTypes.ACCENT_BORDER_CALLOUT_2) + ((int) b10));
    }

    private int A02(BW bw) throws InterruptedException, IOException {
        if (this.A00 == 0) {
            try {
                this.A01 = A01(bw);
                this.A00 = this.A01;
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iAEW = this.A03.AEW(bw, this.A00, true);
        if (iAEW == -1) {
            return -1;
        }
        int bytesAppended = this.A00;
        this.A00 = bytesAppended - iAEW;
        int bytesAppended2 = this.A00;
        if (bytesAppended2 > 0) {
            return 0;
        }
        this.A03.AEY(this.A02, 1, this.A01, 0, null);
        this.A02 += 20000;
        return 0;
    }

    private void A04() {
        if (!this.A04) {
            this.A04 = true;
            this.A03.A5X(Format.A06(null, this.A05 ? A03(ShapeTypes.WEDGE_RECT_CALLOUT, 12, 52) : A03(107, 10, ShapeTypes.RIBBON), null, -1, A0A, 1, this.A05 ? 16000 : 8000, -1, null, null, 0, null));
        }
    }

    private boolean A06(int i10) {
        return !this.A05 && (i10 < 12 || i10 > 14);
    }

    private boolean A07(int i10) {
        return i10 >= 0 && i10 <= 15 && (A08(i10) || A06(i10));
    }

    private boolean A08(int i10) {
        if (this.A05) {
            if (i10 >= 10) {
                if (A08[6].length() != 31) {
                    throw new RuntimeException();
                }
                A08[5] = "qMGeUOCLNxoOBJxwE1u31s5i7NTepy4l";
                if (i10 > 13) {
                }
            }
            return true;
        }
        return false;
    }

    private boolean A09(BW bw) throws InterruptedException, IOException {
        if (A0A(bw, A0B)) {
            this.A05 = false;
            bw.AFJ(A0B.length);
            return true;
        }
        if (!A0A(bw, A0C)) {
            return false;
        }
        this.A05 = true;
        bw.AFJ(A0C.length);
        return true;
    }

    private boolean A0A(BW bw, byte[] bArr) throws InterruptedException, IOException {
        bw.AES();
        byte[] bArr2 = new byte[bArr.length];
        bw.ADP(bArr2, 0, bArr.length);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        bx.AEd(new WU(-9223372036854775807L));
        this.A03 = bx.AFc(0, 1);
        bx.A5G();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        if (bw.A7P() != 0 || A09(bw)) {
            A04();
            return A02(bw);
        }
        throw new C9Y(A03(27, 26, 99));
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        this.A02 = 0L;
        this.A01 = 0;
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        return A09(bw);
    }
}
