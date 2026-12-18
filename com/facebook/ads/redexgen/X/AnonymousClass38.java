package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.38, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass38 extends BI {
    public static byte[] A0C;
    public static String[] A0D = {"", "UOqHcTLtEs7RiTmy1QusyMeFEB23VRO4", "RTk1kBX5PmCwF3vSKDHM5RpxSToEVllh", "JV0f3puRHBuDT0TwlUq0wFp", "x2su64Hvd39hRMCT3aa5nJ2s0reV8jFq", "Uq5EuILG8kpYquwld9Hd2RiG7wrTKtDW", "n7d5UKOeFpSokQbO2p0B5", "QmvZ7EzKQdyrN87iPZyE0qt0G2nn9i3V"};
    public static final int[] A0E;
    public static final int[] A0F;
    public static final int[] A0G;
    public static final int[] A0H;
    public static final int[] A0I;
    public static final int[] A0J;
    public static final int[] A0K;
    public byte A00;
    public byte A01;
    public int A02;
    public int A03;
    public List<FQ> A05;
    public List<FQ> A06;
    public boolean A07;
    public final int A08;
    public final int A09;
    public final C0655Hc A0A = new C0655Hc();
    public final ArrayList<FX> A0B = new ArrayList<>();
    public FX A04 = new FX(0, 4);

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        byte[] bArr = {-18, -3, -3, -7, -10, -16, -18, 1, -10, -4, -5, -68, 5, -70, -6, -3, -63, -70, -16, -14, -18, -70, -61, -67, -59};
        if (A0D[3].length() == 21) {
            throw new RuntimeException();
        }
        A0D[5] = "Dii1DZOZQfkEzXA6fYCCVz7kQ8ZnR11r";
        A0C = bArr;
    }

    static {
        A07();
        A0G = new int[]{11, 1, 3, 12, 14, 5, 7, 9};
        A0F = new int[]{0, 4, 8, 12, 16, 20, 24, 28};
        A0K = new int[]{-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
        A0E = new int[]{32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, UnknownRecord.BITMAP_00E9, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, ShapeTypes.BORDER_CALLOUT_2, ShapeTypes.BORDER_CALLOUT_3, ShapeTypes.ACCENT_BORDER_CALLOUT_1, ShapeTypes.ACCENT_BORDER_CALLOUT_2, ShapeTypes.ACCENT_BORDER_CALLOUT_3, ShapeTypes.WEDGE_RECT_CALLOUT, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, ShapeTypes.WEDGE_ELLIPSE_CALLOUT, ShapeTypes.CLOUD_CALLOUT, ShapeTypes.CLOUD, ShapeTypes.RIBBON, 231, 247, 209, 241, 9632};
        A0H = new int[]{ShapeTypes.GEAR_9, ShapeTypes.MATH_PLUS, 189, 191, 8482, ShapeTypes.ACTION_BUTTON_HOME, ShapeTypes.ACTION_BUTTON_HELP, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
        A0I = new int[]{193, 201, 211, 218, 220, 252, 8216, ShapeTypes.ACTION_BUTTON_BLANK, 42, 39, 8212, ShapeTypes.ACTION_BUTTON_RETURN, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, UnknownRecord.PHONETICPR_00EF, 212, 217, 249, 219, ShapeTypes.ACTION_BUTTON_SOUND, ShapeTypes.CHART_PLUS};
        A0J = new int[]{195, 227, 205, 204, 236, 210, 242, 213, 245, ShapeTypes.RIBBON_2, ShapeTypes.ELLIPSE_RIBBON_2, 92, 94, 95, ShapeTypes.ELLIPSE_RIBBON, ShapeTypes.LEFT_RIGHT_RIBBON, 196, 228, 214, 246, 223, ShapeTypes.ACTION_BUTTON_FORWARD_NEXT, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    }

    public AnonymousClass38(String str, int i10) {
        this.A08 = A04(0, 25, 86).equals(str) ? 2 : 3;
        if (i10 != 3 && i10 != 4) {
            this.A09 = 1;
        } else {
            this.A09 = 2;
        }
        A0B(0);
        A06();
    }

    public static char A00(byte b10) {
        int index = A0E[(b10 & 127) - 32];
        return (char) index;
    }

    public static char A01(byte b10) {
        int index = A0I[b10 & 31];
        return (char) index;
    }

    public static char A02(byte b10) {
        int index = A0J[b10 & 31];
        return (char) index;
    }

    public static char A03(byte b10) {
        int index = A0H[b10 & 15];
        return (char) index;
    }

    private List<FQ> A05() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this.A0B.size(); i10++) {
            FQ fqA05 = this.A0B.get(i10).A05();
            if (fqA05 != null) {
                arrayList.add(fqA05);
            }
        }
        return arrayList;
    }

    private void A06() {
        this.A04.A09(this.A02);
        this.A0B.clear();
        this.A0B.add(this.A04);
    }

    private void A08(byte b10) {
        this.A04.A08(' ');
        int style = (b10 >> 1) & 7;
        this.A04.A0E(style, (b10 & 1) == 1);
    }

    private void A09(byte b10) {
        if (b10 == 32) {
            A0B(2);
            return;
        }
        if (b10 == 41) {
            A0B(3);
            return;
        }
        if (A0D[3].length() == 21) {
            throw new RuntimeException();
        }
        String[] strArr = A0D;
        strArr[7] = "9d7LrSC95YNpFpIRkBqghV3eSsBj0BFB";
        strArr[1] = "VzEby1MIwgBQMEQkzn7AFdCR4jnBMcb1";
        switch (b10) {
            case 37:
                A0B(1);
                A0C(2);
                return;
            case 38:
                A0B(1);
                A0C(3);
                return;
            case 39:
                A0B(1);
                A0C(4);
                return;
            default:
                int i10 = this.A02;
                if (i10 == 0) {
                    return;
                }
                if (b10 == 33) {
                    this.A04.A06();
                    return;
                }
                if (b10 == 36) {
                    return;
                }
                switch (b10) {
                    case 44:
                        this.A05 = null;
                        if (i10 != 1 && i10 != 3) {
                            return;
                        }
                        A06();
                        return;
                    case 45:
                        if (i10 != 1 || this.A04.A0F()) {
                            return;
                        }
                        this.A04.A07();
                        return;
                    case 46:
                        A06();
                        return;
                    case 47:
                        this.A05 = A05();
                        A06();
                        return;
                    default:
                        return;
                }
        }
    }

    private void A0A(byte b10, byte b11) {
        int i10 = A0G[b10 & 7];
        int row = b11 & 32;
        int row2 = row != 0 ? 1 : 0;
        if (row2 != 0) {
            i10++;
        }
        int row3 = this.A04.A04();
        if (i10 != row3) {
            int row4 = this.A02;
            if (row4 != 1 && !this.A04.A0F()) {
                this.A04 = new FX(this.A02, this.A03);
                this.A0B.add(this.A04);
            }
            this.A04.A0C(i10);
        }
        int cursorOrStyle = (b11 & 16) == 16 ? 1 : 0;
        int row5 = b11 & 1;
        boolean isCursor = row5 == 1;
        int row6 = b11 >> 1;
        int i11 = row6 & 7;
        FX fx = this.A04;
        int row7 = cursorOrStyle != 0 ? 8 : i11;
        fx.A0E(row7, isCursor);
        if (cursorOrStyle != 0) {
            FX fx2 = this.A04;
            int row8 = A0F[i11];
            fx2.A0B(row8);
        }
    }

    private void A0B(int i10) {
        if (this.A02 == i10) {
            return;
        }
        int i11 = this.A02;
        this.A02 = i10;
        A06();
        String[] strArr = A0D;
        String str = strArr[6];
        String str2 = strArr[0];
        int length = str.length();
        int oldCaptionMode = str2.length();
        if (length == oldCaptionMode) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[7] = "ABJBOr9tpuOfw3WTn1dkaeDCVhgUjFFd";
        strArr2[1] = "d4G6TzBMILcpXDpqIyaB8VlXWHVbvB7r";
        if (i11 == 3 || i10 == 1 || i10 == 0) {
            this.A05 = null;
        }
    }

    private void A0C(int i10) {
        this.A03 = i10;
        this.A04.A0A(i10);
    }

    public static boolean A0D(byte b10) {
        return (b10 & 240) == 16;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x007d  */
    private boolean A0E(byte b10, byte b11) {
        boolean zA0D = A0D(b10);
        if (zA0D) {
            boolean isRepeatableControl = this.A07;
            if (isRepeatableControl && this.A00 == b10 && this.A01 == b11) {
                this.A07 = false;
                if (A0D[3].length() == 21) {
                    throw new RuntimeException();
                }
                String[] strArr = A0D;
                strArr[7] = "tLHt8UhnxX3deh7O9w8vVVmAo0sQxALm";
                strArr[1] = "EbP4Ke60ENtBy2kbmKo88ltRhFojrrj9";
                return true;
            }
            this.A07 = true;
            this.A00 = b10;
            this.A01 = b11;
        }
        boolean isRepeatableControl2 = A0F(b10, b11);
        if (isRepeatableControl2) {
            A08(b11);
        } else {
            boolean isRepeatableControl3 = A0H(b10, b11);
            if (isRepeatableControl3) {
                A0A(b10, b11);
            } else {
                boolean isRepeatableControl4 = A0I(b10, b11);
                if (isRepeatableControl4) {
                    this.A04.A0D(b11 - 32);
                } else {
                    boolean zA0G = A0G(b10, b11);
                    String[] strArr2 = A0D;
                    if (strArr2[6].length() != strArr2[0].length()) {
                        A0D[5] = "swbvKOmcGgaLmVTPPwnrE4ARixZyKCFo";
                        if (zA0G) {
                            A09(b11);
                        }
                    } else {
                        String[] strArr3 = A0D;
                        strArr3[7] = "bB00fVvIMETGp28QmAgSrtQi1elcPeSe";
                        strArr3[1] = "LRx4WR8VImivhrBFvPxZGhVFm5yp8QMB";
                        if (zA0G) {
                            A09(b11);
                        }
                    }
                }
            }
        }
        return zA0D;
    }

    public static boolean A0F(byte b10, byte b11) {
        return (b10 & 247) == 17 && (b11 & 240) == 32;
    }

    public static boolean A0G(byte b10, byte b11) {
        return (b10 & 247) == 20 && (b11 & 240) == 32;
    }

    public static boolean A0H(byte b10, byte b11) {
        return (b10 & 240) == 16 && (b11 & 192) == 64;
    }

    public static boolean A0I(byte b10, byte b11) {
        return (b10 & 247) == 23 && b11 >= 33 && b11 <= 35;
    }

    @Override // com.facebook.ads.redexgen.X.BI
    public final FR A0L() {
        List<FQ> list = this.A05;
        this.A06 = list;
        return new V3(list);
    }

    @Override // com.facebook.ads.redexgen.X.BI
    /* JADX INFO: renamed from: A0M */
    public final /* bridge */ /* synthetic */ BK A4n() throws FS {
        return super.A4n();
    }

    @Override // com.facebook.ads.redexgen.X.BI
    /* JADX INFO: renamed from: A0N */
    public final /* bridge */ /* synthetic */ BJ A4o() throws FS {
        return super.A4o();
    }

    @Override // com.facebook.ads.redexgen.X.BI
    /* JADX INFO: renamed from: A0O */
    public final /* bridge */ /* synthetic */ void ADo(BK bk) throws FS {
        super.ADo(bk);
    }

    @Override // com.facebook.ads.redexgen.X.BI
    public final void A0P(BK bk) {
        this.A0A.A0b(bk.A01.array(), bk.A01.limit());
        boolean z10 = false;
        boolean zA0E = false;
        while (true) {
            int iA04 = this.A0A.A04();
            int i10 = this.A08;
            if (iA04 >= i10) {
                byte ccData2 = i10 == 2 ? (byte) -4 : (byte) this.A0A.A0E();
                byte ccData1 = (byte) (this.A0A.A0E() & ShapeTypes.VERTICAL_SCROLL);
                byte ccDataHeader = (byte) (this.A0A.A0E() & ShapeTypes.VERTICAL_SCROLL);
                if ((ccData2 & 6) == 4 && (this.A09 != 1 || (ccData2 & 1) == 0)) {
                    if (this.A09 != 2 || (ccData2 & 1) == 1) {
                        if (ccData1 != 0 || ccDataHeader != 0) {
                            z10 = true;
                            if ((ccData1 & 247) == 17) {
                                int i11 = ccDataHeader & 240;
                                if (A0D[3].length() != 21) {
                                    A0D[5] = "eaZSvvtKQ377g5qz65V0guECH3aHDc35";
                                    if (i11 == 48) {
                                        this.A04.A08(A03(ccDataHeader));
                                    }
                                }
                                throw new RuntimeException();
                            }
                            if ((ccData1 & 246) == 18 && (ccDataHeader & 224) == 32) {
                                FX fx = this.A04;
                                if (A0D[3].length() == 21) {
                                    throw new RuntimeException();
                                }
                                String[] strArr = A0D;
                                strArr[6] = "seUeLqtTdSBoap5Vmsj4c";
                                strArr[0] = "";
                                fx.A06();
                                if ((ccData1 & 1) == 0) {
                                    this.A04.A08(A01(ccDataHeader));
                                } else {
                                    this.A04.A08(A02(ccDataHeader));
                                }
                            } else if ((ccData1 & 224) == 0) {
                                zA0E = A0E(ccData1, ccDataHeader);
                            } else {
                                this.A04.A08(A00(ccData1));
                                if ((ccDataHeader & 224) != 0) {
                                    this.A04.A08(A00(ccDataHeader));
                                }
                            }
                        }
                    }
                }
            } else {
                if (z10) {
                    if (!zA0E) {
                        this.A07 = false;
                    }
                    int i12 = this.A02;
                    if (i12 == 1 || i12 == 3) {
                        this.A05 = A05();
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.BI
    public final boolean A0R() {
        return this.A05 != this.A06;
    }

    @Override // com.facebook.ads.redexgen.X.BI, com.facebook.ads.redexgen.X.InterfaceC0506Ao
    public final void AE4() {
    }

    @Override // com.facebook.ads.redexgen.X.BI, com.facebook.ads.redexgen.X.V6
    public final /* bridge */ /* synthetic */ void AF5(long j10) {
        super.AF5(j10);
    }

    @Override // com.facebook.ads.redexgen.X.BI, com.facebook.ads.redexgen.X.InterfaceC0506Ao
    public final void flush() {
        super.flush();
        this.A05 = null;
        this.A06 = null;
        A0B(0);
        A0C(4);
        A06();
        this.A07 = false;
        this.A00 = (byte) 0;
        this.A01 = (byte) 0;
    }
}
