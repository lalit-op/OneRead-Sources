package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.google.ads.ADRequestList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1 {
    public static byte[] A00;
    public static String[] A01 = {"b", "1fRxwJ5XE31BEFto", "uScK6DjhwaakoKLKywWqQqJcG3f6AUTY", "4Hlq2lRki9cJUEzjlqXKmdMa0dcUUFBD", "g78w6vvkNWOU54nDIB5PtPh0iS7AkCQe", "b", "Krct3XGjvdQG30dTRHyGL58gGhCYlC87", "LauCO"};
    public static final int A02;
    public static final int A03;
    public static final int A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<long[], long[]> A05(WE we2) {
        WD wdA07;
        if (we2 == null || (wdA07 = we2.A07(AbstractC0532Bw.A0P)) == null) {
            return Pair.create(null, null);
        }
        C0655Hc c0655Hc = wdA07.A00;
        c0655Hc.A0Y(8);
        int iA01 = AbstractC0532Bw.A01(c0655Hc.A08());
        int iA0H = c0655Hc.A0H();
        long[] jArr = new long[iA0H];
        long[] jArr2 = new long[iA0H];
        for (int i10 = 0; i10 < iA0H; i10++) {
            jArr[i10] = iA01 == 1 ? c0655Hc.A0N() : c0655Hc.A0M();
            jArr2[i10] = iA01 == 1 ? c0655Hc.A0L() : c0655Hc.A08();
            if (c0655Hc.A0U() != 1) {
                throw new IllegalArgumentException(A0I(272, 23, 92));
            }
            c0655Hc.A0Z(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C0 A0B(C0655Hc c0655Hc) {
        long jA0M;
        int i10;
        c0655Hc.A0Y(8);
        int iA01 = AbstractC0532Bw.A01(c0655Hc.A08());
        c0655Hc.A0Z(iA01 == 0 ? 8 : 16);
        int iA08 = c0655Hc.A08();
        c0655Hc.A0Z(4);
        boolean z10 = true;
        String[] strArr = A01;
        if (strArr[0].length() != strArr[5].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[0] = ADRequestList.ORDER_R;
        strArr2[5] = ADRequestList.SELF;
        int iA06 = c0655Hc.A06();
        int i11 = iA01 == 0 ? 4 : 8;
        for (int i12 = 0; i12 < i11; i12++) {
            if (c0655Hc.A00[iA06 + i12] != -1) {
                z10 = false;
                break;
            }
        }
        if (z10) {
            c0655Hc.A0Z(i11);
            jA0M = -9223372036854775807L;
        } else {
            jA0M = iA01 == 0 ? c0655Hc.A0M() : c0655Hc.A0N();
            if (jA0M == 0) {
                jA0M = -9223372036854775807L;
            }
        }
        c0655Hc.A0Z(16);
        int iA09 = c0655Hc.A08();
        int iA010 = c0655Hc.A08();
        c0655Hc.A0Z(4);
        int iA011 = c0655Hc.A08();
        int iA012 = c0655Hc.A08();
        if (iA09 == 0 && iA010 == 65536 && iA011 == (-65536) && iA012 == 0) {
            i10 = 90;
        } else if (iA09 == 0 && iA010 == (-65536) && iA011 == 65536 && iA012 == 0) {
            i10 = 270;
        } else {
            i10 = (iA09 == (-65536) && iA010 == 0 && iA011 == 0 && iA012 == (-65536)) ? ShapeTypes.MATH_EQUAL : 0;
        }
        return new C0(iA08, jA0M, i10);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static CH A0C(WE we2, WD wd2, long j10, DrmInitData drmInitData, boolean z10, boolean z11) throws C9Y {
        long j11 = j10;
        WE weA06 = we2.A06(AbstractC0532Bw.A0e);
        int iA02 = A02(weA06.A07(AbstractC0532Bw.A0W).A00);
        if (iA02 == -1) {
            return null;
        }
        C0 c0A0B = A0B(we2.A07(AbstractC0532Bw.A1K).A00);
        if (j11 == -9223372036854775807L) {
            j11 = c0A0B.A02;
        }
        long jA04 = A04(wd2.A00);
        if (A01[6].charAt(18) != 'y') {
            throw new RuntimeException();
        }
        A01[7] = "VRI";
        long jA0F = j11 == -9223372036854775807L ? -9223372036854775807L : C0671Hs.A0F(j11, 1000000L, jA04);
        WE weA07 = weA06.A06(AbstractC0532Bw.A0i).A06(AbstractC0532Bw.A17);
        Pair<Long, String> pairA06 = A06(weA06.A07(AbstractC0532Bw.A0d).A00);
        C0535Bz c0535BzA0A = A0A(weA07.A07(AbstractC0532Bw.A1B).A00, c0A0B.A00, c0A0B.A01, (String) pairA06.second, drmInitData, z11);
        long[] jArr = null;
        long[] jArr2 = null;
        if (!z10) {
            Pair<long[], long[]> pairA05 = A05(we2.A06(AbstractC0532Bw.A0O));
            jArr = (long[]) pairA05.first;
            jArr2 = (long[]) pairA05.second;
        }
        if (c0535BzA0A.A02 == null) {
            return null;
        }
        return new CH(c0A0B.A00, iA02, ((Long) pairA06.first).longValue(), jA04, jA0F, c0535BzA0A.A02, c0535BzA0A.A01, c0535BzA0A.A03, c0535BzA0A.A00, jArr, jArr2);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static CI A0D(C0655Hc c0655Hc, int i10, int i11, String str) {
        int i12 = i10 + 8;
        while (i12 - i10 < i11) {
            c0655Hc.A0Y(i12);
            int iA08 = c0655Hc.A08();
            if (c0655Hc.A08() == AbstractC0532Bw.A1H) {
                int iA01 = AbstractC0532Bw.A01(c0655Hc.A08());
                c0655Hc.A0Z(1);
                int i13 = 0;
                int i14 = 0;
                if (iA01 == 0) {
                    c0655Hc.A0Z(1);
                } else {
                    int iA0E = c0655Hc.A0E();
                    i13 = (iA0E & 240) >> 4;
                    i14 = iA0E & 15;
                }
                boolean z10 = c0655Hc.A0E() == 1;
                int iA0E2 = c0655Hc.A0E();
                byte[] bArr = new byte[16];
                c0655Hc.A0c(bArr, 0, bArr.length);
                byte[] bArr2 = null;
                if (z10 && iA0E2 == 0) {
                    int iA0E3 = c0655Hc.A0E();
                    if (A01[3].charAt(18) == 'y') {
                        throw new RuntimeException();
                    }
                    A01[6] = "4wz2pNpdOED2I1F7uwyPx7ja9AIbtNj6";
                    bArr2 = new byte[iA0E3];
                    c0655Hc.A0c(bArr2, 0, iA0E3);
                }
                return new CI(z10, str, iA0E2, bArr, i13, i14, bArr2);
            }
            i12 += iA08;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0261 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x0267  */
    /* JADX WARN: Code duplicated, block: B:107:0x02da  */
    /* JADX WARN: Code duplicated, block: B:109:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:130:0x0390  */
    /* JADX WARN: Code duplicated, block: B:132:0x0394  */
    /* JADX WARN: Code duplicated, block: B:212:0x056a  */
    /* JADX WARN: Code duplicated, block: B:217:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x01b6 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0214 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:45:0x011e  */
    /* JADX WARN: Code duplicated, block: B:48:0x013e A[ADDED_TO_REGION, LOOP:1: B:48:0x013e->B:51:0x0155, LOOP_START, PHI: r5 r6
  0x013e: PHI (r5v22 int) = (r5v20 int), (r5v25 int) binds: [B:47:0x013c, B:51:0x0155] A[DONT_GENERATE, DONT_INLINE]
  0x013e: PHI (r6v17 long) = (r6v13 long), (r6v19 long) binds: [B:47:0x013c, B:51:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0140  */
    /* JADX WARN: Code duplicated, block: B:51:0x0155 A[LOOP:1: B:48:0x013e->B:51:0x0155, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x0163 A[ADDED_TO_REGION, LOOP:2: B:53:0x0163->B:55:0x0167, LOOP_START, PHI: r15 r25 r26
  0x0163: PHI (r15v9 int) = (r15v7 int), (r15v10 int) binds: [B:52:0x0161, B:55:0x0167] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r25v9 int) = (r25v5 int), (r25v10 int) binds: [B:52:0x0161, B:55:0x0167] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r26v5 int) = (r26v3 int), (r26v7 int) binds: [B:52:0x0161, B:55:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0165 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x0182  */
    /* JADX WARN: Code duplicated, block: B:62:0x018d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0192  */
    /* JADX WARN: Code duplicated, block: B:67:0x0199  */
    /* JADX WARN: Code duplicated, block: B:70:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:96:0x021a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0228 A[LOOP:8: B:92:0x0201->B:98:0x0228, LOOP_END] */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static CK A0E(CH ch2, WE we2, BZ bz) throws C9Y {
        InterfaceC0534By wb2;
        boolean z10;
        int i10;
        long j10;
        String strA0I;
        CH ch3;
        long[] jArr;
        int[] iArr;
        boolean zA02;
        long[] jArr2;
        int[] iArr2;
        long[] jArr3;
        int[] iArr3;
        long j11;
        long j12;
        long jA0F;
        long j13;
        int i11;
        int i12;
        boolean z11;
        boolean z12;
        int i13;
        WD wdA07 = we2.A07(AbstractC0532Bw.A1D);
        if (wdA07 != null) {
            wb2 = new WC(wdA07);
        } else {
            WD wdA08 = we2.A07(AbstractC0532Bw.A1F);
            if (wdA08 == null) {
                throw new C9Y(A0I(230, 42, 96));
            }
            wb2 = new WB(wdA08);
        }
        int iA7V = wb2.A7V();
        if (iA7V == 0) {
            return new CK(ch2, new long[0], new int[0], 0, new long[0], new int[0], -9223372036854775807L);
        }
        boolean z13 = false;
        WD wdA09 = we2.A07(AbstractC0532Bw.A18);
        if (wdA09 == null) {
            z13 = true;
            wdA09 = we2.A07(AbstractC0532Bw.A0C);
        }
        C0655Hc c0655Hc = wdA09.A00;
        C0655Hc c0655Hc2 = we2.A07(AbstractC0532Bw.A1A).A00;
        int i14 = AbstractC0532Bw.A1E;
        if (A01[4].charAt(24) == 'i') {
            A01[3] = "VC45zkewNZzpqmaBl1H7tUMq9GmKccOG";
            C0655Hc c0655Hc3 = we2.A07(i14).A00;
            WD wdA010 = we2.A07(AbstractC0532Bw.A1C);
            C0655Hc c0655Hc4 = wdA010 != null ? wdA010.A00 : null;
            WD wdA011 = we2.A07(AbstractC0532Bw.A0D);
            C0655Hc c0655Hc5 = wdA011 != null ? wdA011.A00 : null;
            C0533Bx c0533Bx = new C0533Bx(c0655Hc2, c0655Hc, z13);
            c0655Hc3.A0Y(12);
            int iA0H = c0655Hc3.A0H() - 1;
            int iA0H2 = c0655Hc3.A0H();
            int iA0H3 = c0655Hc3.A0H();
            int iA0H4 = 0;
            int iA0H5 = 0;
            int iA08 = 0;
            if (c0655Hc5 != null) {
                c0655Hc5.A0Y(12);
                iA0H5 = c0655Hc5.A0H();
            }
            int iA0H6 = -1;
            int iA0H7 = 0;
            if (c0655Hc4 != null) {
                c0655Hc4.A0Y(12);
                iA0H7 = c0655Hc4.A0H();
                if (iA0H7 > 0) {
                    iA0H6 = c0655Hc4.A0H() - 1;
                } else {
                    c0655Hc4 = null;
                }
            }
            boolean zA8j = wb2.A8j();
            if (A01[7].length() == 14) {
                A01[3] = "JmCEQgBO3I7S12cR5vZQ3WUXD6vvV57N";
                if (zA8j) {
                    if (!A0I(492, 9, 73).equals(ch2.A07.A0O)) {
                    }
                }
                i10 = 0;
                j10 = 0;
                strA0I = A0I(128, 11, 7);
                if (z10) {
                    ch3 = ch2;
                    jArr = new long[c0533Bx.A05];
                    iArr = new int[c0533Bx.A05];
                    while (true) {
                        zA02 = c0533Bx.A02();
                        if (A01[4].charAt(24) != 'i') {
                            throw new RuntimeException();
                        }
                        String[] strArr = A01;
                        strArr[0] = "0";
                        strArr[5] = "p";
                        if (!zA02) {
                            C4 c4A00 = C5.A00(C0671Hs.A05(ch3.A07.A0A, ch3.A07.A05), jArr, iArr, iA0H3);
                            jArr2 = c4A00.A04;
                            iArr2 = c4A00.A03;
                            i10 = c4A00.A00;
                            jArr3 = c4A00.A05;
                            iArr3 = c4A00.A02;
                            j11 = c4A00.A01;
                            break;
                        }
                        jArr[c0533Bx.A00] = c0533Bx.A02;
                        iArr[c0533Bx.A00] = c0533Bx.A01;
                    }
                } else {
                    jArr2 = new long[iA7V];
                    iArr2 = new int[iA7V];
                    jArr3 = new long[iA7V];
                    iArr3 = new int[iA7V];
                    j13 = 0;
                    i11 = 0;
                    for (i12 = 0; i12 < iA7V; i12++) {
                        while (i11 == 0) {
                            HD.A04(c0533Bx.A02());
                            if (A01[2].charAt(2) != 't') {
                                A01[7] = "3XDIuarfTH54Gh2sDFB8u";
                                j13 = c0533Bx.A02;
                                i11 = c0533Bx.A01;
                            }
                        }
                        if (c0655Hc5 != null) {
                            while (iA0H4 == 0) {
                                iA0H4 = c0655Hc5.A0H();
                                iA08 = c0655Hc5.A08();
                                iA0H5--;
                            }
                            iA0H4--;
                        }
                        jArr2[i12] = j13;
                        iArr2[i12] = wb2.ADv();
                        if (iArr2[i12] > i10) {
                            i10 = iArr2[i12];
                        }
                        jArr3[i12] = j10 + ((long) iA08);
                        if (c0655Hc4 == null) {
                            i13 = 1;
                        } else {
                            i13 = 0;
                        }
                        iArr3[i12] = i13;
                        if (i12 == iA0H6) {
                            iArr3[i12] = 1;
                            iA0H7--;
                            if (iA0H7 > 0) {
                                iA0H6 = c0655Hc4.A0H() - 1;
                            }
                        }
                        j10 += (long) iA0H3;
                        iA0H2--;
                        if (iA0H2 != 0) {
                        }
                        j13 += (long) iArr2[i12];
                        i11--;
                    }
                    j11 = j10 + ((long) iA08);
                    if (iA0H4 == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    HD.A03(z11);
                    while (iA0H5 > 0) {
                        if (c0655Hc5.A0H() == 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        HD.A03(z12);
                        c0655Hc5.A08();
                        iA0H5--;
                    }
                    if (iA0H7 != 0) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(A0I(198, 32, 66));
                        ch3 = ch2;
                        sb2.append(ch3.A00);
                        sb2.append(A0I(94, 34, 29));
                        sb2.append(iA0H7);
                        sb2.append(A0I(0, 35, 33));
                        sb2.append(iA0H2);
                        sb2.append(A0I(35, 26, 27));
                        sb2.append(i11);
                        sb2.append(A0I(61, 33, 101));
                        sb2.append(iA0H);
                        Log.w(strA0I, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(A0I(198, 32, 66));
                        ch3 = ch2;
                        sb3.append(ch3.A00);
                        sb3.append(A0I(94, 34, 29));
                        sb3.append(iA0H7);
                        sb3.append(A0I(0, 35, 33));
                        sb3.append(iA0H2);
                        sb3.append(A0I(35, 26, 27));
                        sb3.append(i11);
                        sb3.append(A0I(61, 33, 101));
                        sb3.append(iA0H);
                        Log.w(strA0I, sb3.toString());
                    }
                }
                j12 = ch3.A06;
                if (A01[1].length() == 12) {
                    throw new RuntimeException();
                }
                A01[1] = "FwiqhkpeYDomvhq2EKU52c";
                jA0F = C0671Hs.A0F(j11, 1000000L, j12);
                if (ch3.A08 != null) {
                }
                C0671Hs.A0a(jArr3, 1000000L, ch3.A06);
                return new CK(ch2, jArr2, iArr2, i10, jArr3, iArr3, jA0F);
            }
            A01[4] = "hEJdTsd1BrdgtnhVHuIKNZxoiMcvZFQc";
            if (zA8j) {
                if (!A0I(492, 9, 73).equals(ch2.A07.A0O) && iA0H == 0 && iA0H5 == 0 && iA0H7 == 0) {
                    z10 = true;
                }
            }
            i10 = 0;
            j10 = 0;
            strA0I = A0I(128, 11, 7);
            if (z10) {
                ch3 = ch2;
                jArr = new long[c0533Bx.A05];
                iArr = new int[c0533Bx.A05];
                while (true) {
                    zA02 = c0533Bx.A02();
                    if (A01[4].charAt(24) != 'i') {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A01;
                    strArr2[0] = "0";
                    strArr2[5] = "p";
                    if (!zA02) {
                        C4 c4A01 = C5.A00(C0671Hs.A05(ch3.A07.A0A, ch3.A07.A05), jArr, iArr, iA0H3);
                        jArr2 = c4A01.A04;
                        iArr2 = c4A01.A03;
                        i10 = c4A01.A00;
                        jArr3 = c4A01.A05;
                        iArr3 = c4A01.A02;
                        j11 = c4A01.A01;
                        break;
                    }
                    jArr[c0533Bx.A00] = c0533Bx.A02;
                    iArr[c0533Bx.A00] = c0533Bx.A01;
                }
            } else {
                jArr2 = new long[iA7V];
                iArr2 = new int[iA7V];
                jArr3 = new long[iA7V];
                iArr3 = new int[iA7V];
                j13 = 0;
                i11 = 0;
                while (i12 < iA7V) {
                    while (i11 == 0) {
                        HD.A04(c0533Bx.A02());
                        if (A01[2].charAt(2) != 't') {
                            A01[7] = "3XDIuarfTH54Gh2sDFB8u";
                            j13 = c0533Bx.A02;
                            i11 = c0533Bx.A01;
                        }
                    }
                    if (c0655Hc5 != null) {
                        while (iA0H4 == 0 && iA0H5 > 0) {
                            iA0H4 = c0655Hc5.A0H();
                            iA08 = c0655Hc5.A08();
                            iA0H5--;
                        }
                        iA0H4--;
                    }
                    jArr2[i12] = j13;
                    iArr2[i12] = wb2.ADv();
                    if (iArr2[i12] > i10) {
                        i10 = iArr2[i12];
                    }
                    jArr3[i12] = j10 + ((long) iA08);
                    if (c0655Hc4 == null) {
                        i13 = 1;
                    } else {
                        i13 = 0;
                    }
                    iArr3[i12] = i13;
                    if (i12 == iA0H6) {
                        iArr3[i12] = 1;
                        iA0H7--;
                        if (iA0H7 > 0) {
                            iA0H6 = c0655Hc4.A0H() - 1;
                        }
                    }
                    j10 += (long) iA0H3;
                    iA0H2--;
                    if (iA0H2 != 0 && iA0H > 0) {
                        iA0H2 = c0655Hc3.A0H();
                        iA0H3 = c0655Hc3.A08();
                        iA0H--;
                    }
                    j13 += (long) iArr2[i12];
                    i11--;
                }
                j11 = j10 + ((long) iA08);
                if (iA0H4 == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                HD.A03(z11);
                while (iA0H5 > 0) {
                    if (c0655Hc5.A0H() == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    HD.A03(z12);
                    c0655Hc5.A08();
                    iA0H5--;
                }
                if (iA0H7 != 0 && iA0H2 == 0 && i11 == 0 && iA0H == 0) {
                    ch3 = ch2;
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(A0I(198, 32, 66));
                    ch3 = ch2;
                    sb4.append(ch3.A00);
                    sb4.append(A0I(94, 34, 29));
                    sb4.append(iA0H7);
                    sb4.append(A0I(0, 35, 33));
                    sb4.append(iA0H2);
                    sb4.append(A0I(35, 26, 27));
                    sb4.append(i11);
                    sb4.append(A0I(61, 33, 101));
                    sb4.append(iA0H);
                    Log.w(strA0I, sb4.toString());
                }
            }
            j12 = ch3.A06;
            if (A01[1].length() == 12) {
                throw new RuntimeException();
            }
            A01[1] = "FwiqhkpeYDomvhq2EKU52c";
            jA0F = C0671Hs.A0F(j11, 1000000L, j12);
            if (ch3.A08 != null || bz.A03()) {
                C0671Hs.A0a(jArr3, 1000000L, ch3.A06);
                return new CK(ch2, jArr2, iArr2, i10, jArr3, iArr3, jA0F);
            }
            if (ch3.A08.length == 1 && ch3.A03 == 1 && jArr3.length >= 2) {
                long j14 = ch3.A09[0];
                long jA0F2 = j14 + C0671Hs.A0F(ch3.A08[0], ch3.A06, ch3.A05);
                if (A0N(jArr3, j11, j14, jA0F2)) {
                    long jA0F3 = C0671Hs.A0F(j14 - jArr3[0], ch3.A07.A0C, ch3.A06);
                    long jA0F4 = C0671Hs.A0F(j11 - jA0F2, ch3.A07.A0C, ch3.A06);
                    if (jA0F3 != 0 || jA0F4 != 0) {
                        if (A01[2].charAt(2) != 't') {
                            A01[3] = "z4WQtHIBcqblQzdyIworCXVHJIvpyF1J";
                            if (jA0F3 <= 2147483647L) {
                                if (jA0F4 <= 2147483647L) {
                                    bz.A00 = (int) jA0F3;
                                    bz.A01 = (int) jA0F4;
                                    C0671Hs.A0a(jArr3, 1000000L, ch3.A06);
                                    return new CK(ch2, jArr2, iArr2, i10, jArr3, iArr3, jA0F);
                                }
                            }
                        } else if (jA0F3 <= 2147483647L) {
                            if (jA0F4 <= 2147483647L) {
                                bz.A00 = (int) jA0F3;
                                bz.A01 = (int) jA0F4;
                                C0671Hs.A0a(jArr3, 1000000L, ch3.A06);
                                return new CK(ch2, jArr2, iArr2, i10, jArr3, iArr3, jA0F);
                            }
                        }
                    }
                }
            }
            if (ch3.A08.length == 1 && ch3.A08[0] == 0) {
                long j15 = ch3.A09[0];
                for (int i15 = 0; i15 < jArr3.length; i15++) {
                    jArr3[i15] = C0671Hs.A0F(jArr3[i15] - j15, 1000000L, ch3.A06);
                }
                return new CK(ch2, jArr2, iArr2, i10, jArr3, iArr3, C0671Hs.A0F(j11 - j15, 1000000L, ch3.A06));
            }
            boolean z14 = ch3.A03 == 1;
            int i16 = 0;
            int i17 = 0;
            boolean z15 = false;
            if (A01[1].length() == 12) {
                throw new RuntimeException();
            }
            A01[4] = "qt4h24nIc7oXyulLjyzZhaznixydq7Eo";
            for (int i18 = 0; i18 < ch3.A08.length; i18++) {
                long j16 = ch3.A09[i18];
                if (j16 != -1) {
                    long jA0F5 = C0671Hs.A0F(ch3.A08[i18], ch3.A06, ch3.A05);
                    int iA0A = C0671Hs.A0A(jArr3, j16, true, true);
                    int iA0A2 = C0671Hs.A0A(jArr3, j16 + jA0F5, z14, false);
                    i16 += iA0A2 - iA0A;
                    z15 |= i17 != iA0A;
                    i17 = iA0A2;
                }
            }
            boolean z16 = z15 | (i16 != iA7V);
            if (A01[7].length() != 14) {
                A01[7] = "ss";
                long[] jArr4 = z16 ? new long[i16] : jArr2;
                int[] iArr4 = z16 ? new int[i16] : iArr2;
                if (z16) {
                    i10 = 0;
                }
                int[] iArr5 = z16 ? new int[i16] : iArr3;
                long[] jArr5 = new long[i16];
                long j17 = 0;
                int i19 = 0;
                for (int i20 = 0; i20 < ch3.A08.length; i20++) {
                    long j18 = ch3.A09[i20];
                    long j19 = ch3.A08[i20];
                    if (j18 != -1) {
                        long jA0F6 = C0671Hs.A0F(j19, ch3.A06, ch3.A05) + j18;
                        int iA0A3 = C0671Hs.A0A(jArr3, j18, true, true);
                        int iA0A4 = C0671Hs.A0A(jArr3, jA0F6, z14, false);
                        if (z16) {
                            int i21 = iA0A4 - iA0A3;
                            System.arraycopy(jArr2, iA0A3, jArr4, i19, i21);
                            System.arraycopy(iArr2, iA0A3, iArr4, i19, i21);
                            System.arraycopy(iArr3, iA0A3, iArr5, i19, i21);
                        }
                        if (iA0A3 < iA0A4) {
                            int i22 = iArr5[i19];
                            if (A01[1].length() != 12) {
                                A01[6] = "UVHFBy8NmCeY4jsjXOylt8fGifP1vSrJ";
                                if ((i22 & 1) == 0) {
                                    Log.w(strA0I, A0I(ShapeTypes.FLOW_CHART_TERMINATOR, 59, 39));
                                    throw new WA();
                                }
                            } else if ((i22 & 1) == 0) {
                                Log.w(strA0I, A0I(ShapeTypes.FLOW_CHART_TERMINATOR, 59, 39));
                                throw new WA();
                            }
                        }
                        while (iA0A3 < iA0A4) {
                            jArr5[i19] = C0671Hs.A0F(j17, 1000000L, ch3.A05) + C0671Hs.A0F(jArr3[iA0A3] - j18, 1000000L, ch3.A06);
                            if (z16 && iArr4[i19] > i10) {
                                i10 = iArr2[iA0A3];
                            }
                            i19++;
                            iA0A3++;
                        }
                    }
                    j17 += j19;
                }
                return new CK(ch2, jArr4, iArr4, i10, jArr5, iArr5, C0671Hs.A0F(j17, 1000000L, ch3.A06));
            }
            z10 = false;
            i10 = 0;
            j10 = 0;
            strA0I = A0I(128, 11, 7);
            if (z10) {
                ch3 = ch2;
                jArr = new long[c0533Bx.A05];
                iArr = new int[c0533Bx.A05];
                while (true) {
                    zA02 = c0533Bx.A02();
                    if (A01[4].charAt(24) != 'i') {
                        throw new RuntimeException();
                    }
                    String[] strArr3 = A01;
                    strArr3[0] = "0";
                    strArr3[5] = "p";
                    if (!zA02) {
                        C4 c4A02 = C5.A00(C0671Hs.A05(ch3.A07.A0A, ch3.A07.A05), jArr, iArr, iA0H3);
                        jArr2 = c4A02.A04;
                        iArr2 = c4A02.A03;
                        i10 = c4A02.A00;
                        jArr3 = c4A02.A05;
                        iArr3 = c4A02.A02;
                        j11 = c4A02.A01;
                        break;
                    }
                    jArr[c0533Bx.A00] = c0533Bx.A02;
                    iArr[c0533Bx.A00] = c0533Bx.A01;
                }
            } else {
                jArr2 = new long[iA7V];
                iArr2 = new int[iA7V];
                jArr3 = new long[iA7V];
                iArr3 = new int[iA7V];
                j13 = 0;
                i11 = 0;
                while (i12 < iA7V) {
                    while (i11 == 0) {
                        HD.A04(c0533Bx.A02());
                        if (A01[2].charAt(2) != 't') {
                            A01[7] = "3XDIuarfTH54Gh2sDFB8u";
                            j13 = c0533Bx.A02;
                            i11 = c0533Bx.A01;
                        }
                    }
                    if (c0655Hc5 != null) {
                        while (iA0H4 == 0) {
                            iA0H4 = c0655Hc5.A0H();
                            iA08 = c0655Hc5.A08();
                            iA0H5--;
                        }
                        iA0H4--;
                    }
                    jArr2[i12] = j13;
                    iArr2[i12] = wb2.ADv();
                    if (iArr2[i12] > i10) {
                        i10 = iArr2[i12];
                    }
                    jArr3[i12] = j10 + ((long) iA08);
                    if (c0655Hc4 == null) {
                        i13 = 1;
                    } else {
                        i13 = 0;
                    }
                    iArr3[i12] = i13;
                    if (i12 == iA0H6) {
                        iArr3[i12] = 1;
                        iA0H7--;
                        if (iA0H7 > 0) {
                            iA0H6 = c0655Hc4.A0H() - 1;
                        }
                    }
                    j10 += (long) iA0H3;
                    iA0H2--;
                    if (iA0H2 != 0) {
                    }
                    j13 += (long) iArr2[i12];
                    i11--;
                }
                j11 = j10 + ((long) iA08);
                if (iA0H4 == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                HD.A03(z11);
                while (iA0H5 > 0) {
                    if (c0655Hc5.A0H() == 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    HD.A03(z12);
                    c0655Hc5.A08();
                    iA0H5--;
                }
                if (iA0H7 != 0) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(A0I(198, 32, 66));
                    ch3 = ch2;
                    sb5.append(ch3.A00);
                    sb5.append(A0I(94, 34, 29));
                    sb5.append(iA0H7);
                    sb5.append(A0I(0, 35, 33));
                    sb5.append(iA0H2);
                    sb5.append(A0I(35, 26, 27));
                    sb5.append(i11);
                    sb5.append(A0I(61, 33, 101));
                    sb5.append(iA0H);
                    Log.w(strA0I, sb5.toString());
                } else {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(A0I(198, 32, 66));
                    ch3 = ch2;
                    sb6.append(ch3.A00);
                    sb6.append(A0I(94, 34, 29));
                    sb6.append(iA0H7);
                    sb6.append(A0I(0, 35, 33));
                    sb6.append(iA0H2);
                    sb6.append(A0I(35, 26, 27));
                    sb6.append(i11);
                    sb6.append(A0I(61, 33, 101));
                    sb6.append(iA0H);
                    Log.w(strA0I, sb6.toString());
                }
            }
            j12 = ch3.A06;
            if (A01[1].length() == 12) {
                throw new RuntimeException();
            }
            A01[1] = "FwiqhkpeYDomvhq2EKU52c";
            jA0F = C0671Hs.A0F(j11, 1000000L, j12);
            if (ch3.A08 != null) {
            }
            C0671Hs.A0a(jArr3, 1000000L, ch3.A06);
            return new CK(ch2, jArr2, iArr2, i10, jArr3, iArr3, jA0F);
        }
        throw new RuntimeException();
    }

    public static String A0I(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0J() {
        A00 = new byte[]{Field.BIDIOUTLINE, 80, -94, -107, -99, -111, -103, -98, -103, -98, -105, -125, -111, -99, -96, -100, -107, -93, 113, -92, -124, -103, -99, -107, -93, -92, -111, -99, -96, 116, -107, -100, -92, -111, 80, 86, 74, -100, -113, -105, -117, -109, -104, -109, -104, -111, 125, -117, -105, -102, -106, -113, -99, 115, -104, 109, -110, -97, -104, -107, 74, -96, -108, -26, -39, -31, -43, -35, -30, -35, -30, -37, -56, -35, -31, -39, -25, -24, -43, -31, -28, -72, -39, -32, -24, -43, -73, -36, -43, -30, -37, -39, -25, -108, 102, 76, -98, -111, -103, -115, -107, -102, -107, -102, -109, 127, -91, -102, -113, -108, -98, -101, -102, -107, -90, -115, -96, -107, -101, -102, 127, -115, -103, -100, -104, -111, -97, 76, Field.CONTROL, -118, -123, -125, 102, 119, -120, -119, 123, -120, -119, 127, -99, -92, -91, -88, -97, -92, -99, 86, -101, -102, -97, -86, 86, -94, -97, -87, -86, 112, 86, -101, -102, -97, -86, 86, -102, -91, -101, -87, 86, -92, -91, -86, 86, -87, -86, -105, -88, -86, 86, -83, -97, -86, -98, 86, -105, 86, -87, -81, -92, -103, 86, -87, -105, -93, -90, -94, -101, 100, -102, -65, -76, -64, -65, -60, -70, -60, -59, -74, -65, -59, 113, -60, -59, -77, -67, 113, -77, -64, -55, 113, -73, -64, -61, 113, -59, -61, -78, -76, -68, 113, -61, -31, -48, -46, -38, -113, -41, -48, -30, -113, -35, -34, -113, -30, -48, -36, -33, -37, -44, -113, -29, -48, -47, -37, -44, -113, -30, -40, -23, -44, -113, -40, -35, -43, -34, -31, -36, -48, -29, -40, -34, -35, -64, -39, -34, -32, -37, -37, -38, -35, -33, -48, -49, -117, -40, -48, -49, -44, -52, -117, -35, -52, -33, -48, -103, -126, -111, -111, -115, -118, -124, -126, -107, -118, -112, -113, 80, -107, -107, -114, -115, 76, -103, -114, -115, -101, -86, -86, -90, -93, -99, -101, -82, -93, -87, -88, 105, -78, 103, -99, -101, -89, -97, -84, -101, 103, -89, -87, -82, -93, -87, -88, -88, -73, -73, -77, -80, -86, -88, -69, -80, -74, -75, 118, -65, 116, -76, -73, 123, 116, -86, -84, -88, 116, 125, 119, 127, 121, -120, -120, -124, -127, 123, 121, -116, -127, -121, -122, Field.FORMCHECKBOX, -112, Field.FILESIZE, -123, -120, 76, Field.FILESIZE, -114, -116, -116, -89, -74, -74, -78, -81, -87, -89, -70, -81, -75, -76, 117, -66, 115, -73, -69, -81, -87, -79, -70, -81, -77, -85, 115, -70, -66, 121, -83, -96, -76, -93, -88, -82, 110, 114, -90, -81, -81, 126, -110, -127, -122, -116, 76, 126, -128, 80, -39, -19, -36, -31, -25, -89, -39, -28, -39, -37, 120, -116, 123, -128, -122, Field.FORMTEXT, 120, -124, -119, Field.INCLUDETEXT, -114, 121, -30, -10, -27, -22, -16, -80, -26, -30, -28, -76, -127, -107, -124, -119, -113, Field.AUTOTEXT, -115, -112, Field.ADVANCE, -127, 77, -116, -127, -108, -115, -49, -29, -46, -41, -35, -99, -37, -34, -45, -43, -71, -51, -68, -63, -57, -121, -54, -71, -49, -21, -1, -18, -13, -7, -71, 0, -8, -18, -72, -18, -2, -3, -96, -76, -93, -88, -82, 110, -75, -83, -93, 109, -93, -77, -78, 109, -89, -93, -36, -16, -33, -28, -22, -86, -15, -23, -33, -87, -33, -17, -18, -87, -29, -33, -74, -21, -19, -22, -31, -28, -25, -32, -72, -25, -35, -19, -69, -70, -69, -119, -17, -18, -17, -1, -65, -63, -54, -65, -65, -63, -54, -49, -55, -50, -49, -46, -54, -89, -38, -43, -45, -71, -49, -32, -53, -122, -39, -50, -43, -37, -46, -54, -122, -56, -53, -122, -42, -43, -39, -49, -38, -49, -36, -53, -127, -118, -127, -114, -123, -111, -116, -128, Field.BARCODE, -128, -109, -114, -116, Field.BARCODE, -120, -110, Field.BARCODE, -116, -128, -115, -125, -128, -109, -114, -111, -104, -12, -20, -5, -24, -114, 125, -113, -121, -8, -24, -19, -18, -91, -26, -7, -12, -14, -91, -18, -8, -91, -14, -26, -13, -23, -26, -7, -12, -9, -2, -8, -12, -6, -13, -31, -29, -48, -30, -76, -91, -82, -93, 96, -95, -76, -81, -83, 96, -87, -77, 96, -83, -95, -82, -92, -95, -76, -81, -78, -71, -58, -73, -54, -58, -74, -87, -92, -91, -61, -74, -79, -78, -68, 124, -128, -76, -67, -67, -112, -125, 126, 127, -119, Field.TOA, 123, -112, 125, -114, -127, 124, 125, -121, Field.FORMCHECKBOX, -128, 125, -114, 123, -21, -34, -39, -38, -28, -92, -19, -94, -21, -29, -39, -93, -28, -29, -89, -93, -21, -27, -83, -95, -108, -113, -112, -102, Field.LISTNUM, -93, Field.HYPERLINK, -95, -103, -113, Field.AUTOTEXTLIST, -102, -103, Field.ADDRESSBLOCK, Field.AUTOTEXTLIST, -95, -101, 100};
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0125  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0148  */
    /* JADX WARN: Code duplicated, block: B:55:0x0154  */
    /* JADX WARN: Code duplicated, block: B:57:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x015a  */
    /* JADX WARN: Code duplicated, block: B:60:0x016b  */
    /* JADX WARN: Code duplicated, block: B:62:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x0171  */
    /* JADX WARN: Code duplicated, block: B:65:0x0188  */
    /* JADX WARN: Code duplicated, block: B:67:0x018c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0194  */
    /* JADX WARN: Code duplicated, block: B:70:0x0198  */
    /* JADX WARN: Code duplicated, block: B:71:0x019e  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c7  */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0K(C0655Hc c0655Hc, int i10, int i11, int i12, int i13, int i14, DrmInitData drmInitData, C0535Bz c0535Bz, int i15) throws C9Y {
        int iA0E;
        int iA0E2;
        DrmInitData drmInitDataA02 = drmInitData;
        int iIntValue = i10;
        c0655Hc.A0Y(i11 + 8 + 8);
        c0655Hc.A0Z(16);
        int iA0I = c0655Hc.A0I();
        int iA0I2 = c0655Hc.A0I();
        boolean z10 = false;
        float fA00 = 1.0f;
        c0655Hc.A0Z(50);
        int iA06 = c0655Hc.A06();
        if (iIntValue == AbstractC0532Bw.A0S) {
            Pair<Integer, CI> pairA09 = A09(c0655Hc, i11, i12);
            if (pairA09 != null) {
                iIntValue = ((Integer) pairA09.first).intValue();
                drmInitDataA02 = drmInitDataA02 == null ? null : drmInitDataA02.A02(((CI) pairA09.second).A02);
                c0535Bz.A03[i15] = (CI) pairA09.second;
            }
            c0655Hc.A0Y(iA06);
        }
        List<byte[]> listSingletonList = null;
        String strA0I = null;
        byte[] bArrA0O = null;
        int i16 = -1;
        String[] strArr = A01;
        if (strArr[0].length() == strArr[5].length()) {
            A01[4] = "jNZq0IwPPShJWAAKA9azFLLmiQKjz3bf";
            while (iA06 - i11 < i12) {
                c0655Hc.A0Y(iA06);
                int iA07 = c0655Hc.A06();
                int iA08 = c0655Hc.A08();
                if (iA08 == 0 && c0655Hc.A06() - i11 == i12) {
                    break;
                }
                HD.A05(iA08 > 0, A0I(574, 32, 87));
                int iA09 = c0655Hc.A08();
                if (iA09 == AbstractC0532Bw.A09) {
                    HD.A04(strA0I == null);
                    strA0I = A0I(710, 9, 11);
                    c0655Hc.A0Y(iA07 + 8);
                    C0673Hu c0673HuA00 = C0673Hu.A00(c0655Hc);
                    listSingletonList = c0673HuA00.A04;
                    c0535Bz.A00 = c0673HuA00.A02;
                    if (!z10) {
                        fA00 = c0673HuA00.A00;
                    }
                } else {
                    int i17 = AbstractC0532Bw.A0Z;
                    if (A01[1].length() != 12) {
                        A01[7] = "trr";
                        if (iA09 == i17) {
                            HD.A04(strA0I == null);
                            strA0I = A0I(719, 10, 9);
                            c0655Hc.A0Y(iA07 + 8);
                            I0 i0A00 = I0.A00(c0655Hc);
                            listSingletonList = i0A00.A01;
                            c0535Bz.A00 = i0A00.A00;
                        } else {
                            int i18 = AbstractC0532Bw.A1V;
                            if (A01[4].charAt(24) != 'i') {
                                A01[4] = "BNWfK92Afgdig3u125odHn9NiRsm91NE";
                                if (iA09 == i18) {
                                    HD.A04(strA0I == null);
                                    if (iIntValue == AbstractC0532Bw.A1T) {
                                        strA0I = A0I(729, 19, 102);
                                    } else {
                                        strA0I = A0I(748, 19, 28);
                                    }
                                } else if (iA09 == AbstractC0532Bw.A0E) {
                                    HD.A04(strA0I == null);
                                    strA0I = A0I(700, 10, 62);
                                } else if (iA09 == AbstractC0532Bw.A0T) {
                                    HD.A04(strA0I == null);
                                    Pair<String, byte[]> pairA07 = A07(c0655Hc, iA07);
                                    strA0I = (String) pairA07.first;
                                    listSingletonList = Collections.singletonList((byte[]) pairA07.second);
                                } else if (iA09 == AbstractC0532Bw.A0q) {
                                    fA00 = A00(c0655Hc, iA07);
                                    z10 = true;
                                } else if (iA09 == AbstractC0532Bw.A1G) {
                                    bArrA0O = A0O(c0655Hc, iA07, iA08);
                                } else if (iA09 == AbstractC0532Bw.A16) {
                                    iA0E = c0655Hc.A0E();
                                    c0655Hc.A0Z(3);
                                    if (iA0E != 0) {
                                        iA0E2 = c0655Hc.A0E();
                                        if (iA0E2 != 0) {
                                            i16 = 0;
                                        } else if (iA0E2 != 1) {
                                            i16 = 1;
                                        } else if (iA0E2 != 2) {
                                            i16 = 2;
                                        } else if (iA0E2 != 3) {
                                            i16 = 3;
                                        }
                                    }
                                }
                            } else {
                                String[] strArr2 = A01;
                                strArr2[0] = "R";
                                strArr2[5] = "z";
                                if (iA09 == i18) {
                                    HD.A04(strA0I == null);
                                    if (iIntValue == AbstractC0532Bw.A1T) {
                                        strA0I = A0I(729, 19, 102);
                                    } else {
                                        strA0I = A0I(748, 19, 28);
                                    }
                                } else if (iA09 == AbstractC0532Bw.A0E) {
                                    HD.A04(strA0I == null);
                                    strA0I = A0I(700, 10, 62);
                                } else if (iA09 == AbstractC0532Bw.A0T) {
                                    HD.A04(strA0I == null);
                                    Pair<String, byte[]> pairA08 = A07(c0655Hc, iA07);
                                    strA0I = (String) pairA08.first;
                                    listSingletonList = Collections.singletonList((byte[]) pairA08.second);
                                } else if (iA09 == AbstractC0532Bw.A0q) {
                                    fA00 = A00(c0655Hc, iA07);
                                    z10 = true;
                                } else if (iA09 == AbstractC0532Bw.A1G) {
                                    bArrA0O = A0O(c0655Hc, iA07, iA08);
                                } else if (iA09 == AbstractC0532Bw.A16) {
                                    iA0E = c0655Hc.A0E();
                                    c0655Hc.A0Z(3);
                                    if (iA0E != 0) {
                                        iA0E2 = c0655Hc.A0E();
                                        if (iA0E2 != 0) {
                                            i16 = 0;
                                        } else if (iA0E2 != 1) {
                                            i16 = 1;
                                        } else if (iA0E2 != 2) {
                                            i16 = 2;
                                        } else if (iA0E2 != 3) {
                                            i16 = 3;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                iA06 += iA08;
            }
            if (strA0I == null) {
                return;
            }
            c0535Bz.A02 = Format.A04(Integer.toString(i13), strA0I, null, -1, -1, iA0I, iA0I2, -1.0f, listSingletonList, i14, fA00, bArrA0O, i16, null, drmInitDataA02);
            return;
        }
        throw new RuntimeException();
    }

    static {
        A0J();
        A08 = C0671Hs.A08(A0I(696, 4, 49));
        A05 = C0671Hs.A08(A0I(662, 4, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT));
        A07 = C0671Hs.A08(A0I(692, 4, 67));
        A04 = C0671Hs.A08(A0I(636, 4, 12));
        A06 = C0671Hs.A08(A0I(666, 4, 95));
        A02 = C0671Hs.A08(A0I(606, 4, 15));
        A03 = C0671Hs.A08(A0I(632, 4, ShapeTypes.CLOUD_CALLOUT));
    }

    public static float A00(C0655Hc c0655Hc, int i10) {
        c0655Hc.A0Y(i10 + 8);
        int vSpacing = c0655Hc.A0H();
        int hSpacing = c0655Hc.A0H();
        return vSpacing / hSpacing;
    }

    public static int A01(C0655Hc c0655Hc) {
        int iA0E = c0655Hc.A0E();
        int size = iA0E & ShapeTypes.VERTICAL_SCROLL;
        while ((iA0E & 128) == 128) {
            iA0E = c0655Hc.A0E();
            int currentByte = iA0E & ShapeTypes.VERTICAL_SCROLL;
            size = (size << 7) | currentByte;
        }
        return size;
    }

    public static int A02(C0655Hc c0655Hc) {
        c0655Hc.A0Y(16);
        int iA08 = c0655Hc.A08();
        int trackType = A05;
        if (iA08 == trackType) {
            return 1;
        }
        int trackType2 = A08;
        if (iA08 == trackType2) {
            return 2;
        }
        int trackType3 = A07;
        if (iA08 == trackType3) {
            return 3;
        }
        int trackType4 = A04;
        if (iA08 == trackType4) {
            return 3;
        }
        int trackType5 = A06;
        if (iA08 == trackType5) {
            return 3;
        }
        int trackType6 = A02;
        if (iA08 == trackType6) {
            return 3;
        }
        int trackType7 = A03;
        if (iA08 == trackType7) {
            return 4;
        }
        return -1;
    }

    public static int A03(C0655Hc c0655Hc, int i10, int i11) {
        int iA06 = c0655Hc.A06();
        while (childAtomPosition < i11) {
            c0655Hc.A0Y(iA06);
            int iA08 = c0655Hc.A08();
            boolean z10 = iA08 > 0;
            int childAtomSize = A01[4].charAt(24);
            if (childAtomSize != 105) {
                throw new RuntimeException();
            }
            A01[4] = "NygnrBLA11LVP9MJCR7n8rNii2RIBIyr";
            HD.A05(z10, A0I(574, 32, 87));
            int childAtomSize2 = c0655Hc.A08();
            int childAtomPosition = AbstractC0532Bw.A0T;
            if (childAtomSize2 == childAtomPosition) {
                return iA06;
            }
            iA06 += iA08;
        }
        return -1;
    }

    public static long A04(C0655Hc c0655Hc) {
        int fullAtom = 8;
        c0655Hc.A0Y(8);
        if (AbstractC0532Bw.A01(c0655Hc.A08()) != 0) {
            fullAtom = 16;
        }
        c0655Hc.A0Z(fullAtom);
        int fullAtom2 = A01[1].length();
        if (fullAtom2 == 12) {
            throw new RuntimeException();
        }
        A01[7] = "3W9G8I03JPUdsev";
        return c0655Hc.A0M();
    }

    public static Pair<Long, String> A06(C0655Hc c0655Hc) {
        c0655Hc.A0Y(8);
        int fullAtom = AbstractC0532Bw.A01(c0655Hc.A08());
        int languageCode = fullAtom == 0 ? 8 : 16;
        c0655Hc.A0Z(languageCode);
        long jA0M = c0655Hc.A0M();
        int version = fullAtom == 0 ? 4 : 8;
        c0655Hc.A0Z(version);
        int iA0I = c0655Hc.A0I();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A0I(0, 0, 85));
        int languageCode2 = iA0I >> 10;
        sb2.append((char) ((languageCode2 & 31) + 96));
        int languageCode3 = iA0I >> 5;
        sb2.append((char) ((languageCode3 & 31) + 96));
        int languageCode4 = iA0I & 31;
        sb2.append((char) (languageCode4 + 96));
        return Pair.create(Long.valueOf(jA0M), sb2.toString());
    }

    public static Pair<String, byte[]> A07(C0655Hc c0655Hc, int i10) {
        c0655Hc.A0Y(i10 + 8 + 4);
        c0655Hc.A0Z(1);
        A01(c0655Hc);
        c0655Hc.A0Z(2);
        int iA0E = c0655Hc.A0E();
        if ((iA0E & 128) != 0) {
            c0655Hc.A0Z(2);
        }
        int i11 = iA0E & 64;
        if (A01[6].charAt(18) != 'y') {
            throw new RuntimeException();
        }
        A01[4] = "xKeFRQRG14ulCThjCTH6nGG5i69swr7b";
        if (i11 != 0) {
            c0655Hc.A0Z(c0655Hc.A0I());
        }
        if ((iA0E & 32) != 0) {
            c0655Hc.A0Z(2);
        }
        c0655Hc.A0Z(1);
        A01(c0655Hc);
        String mimeType = HV.A03(c0655Hc.A0E());
        if (A0I(482, 10, 95).equals(mimeType) || A0I(501, 13, ShapeTypes.RIBBON_2).equals(mimeType) || A0I(514, 16, 48).equals(mimeType)) {
            Pair<String, byte[]> pairCreate = Pair.create(mimeType, null);
            int objectTypeIndication = A01[6].charAt(18);
            if (objectTypeIndication != 121) {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[0] = "4";
            strArr[5] = "i";
            return pairCreate;
        }
        c0655Hc.A0Z(12);
        c0655Hc.A0Z(1);
        int flags = A01(c0655Hc);
        byte[] bArr = new byte[flags];
        c0655Hc.A0c(bArr, 0, flags);
        return Pair.create(mimeType, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0076  */
    public static Pair<Integer, CI> A08(C0655Hc c0655Hc, int i10, int i11) {
        int i12 = i10 + 8;
        int childAtomType = -1;
        int childAtomSize = 0;
        String schemeType = null;
        Integer dataFormat = null;
        while (childPosition < i11) {
            c0655Hc.A0Y(i12);
            int iA08 = c0655Hc.A08();
            int schemeInformationBoxPosition = c0655Hc.A08();
            int childPosition = AbstractC0532Bw.A0U;
            if (schemeInformationBoxPosition == childPosition) {
                int childPosition2 = c0655Hc.A08();
                dataFormat = Integer.valueOf(childPosition2);
            } else {
                int childPosition3 = AbstractC0532Bw.A10;
                if (schemeInformationBoxPosition == childPosition3) {
                    c0655Hc.A0Z(4);
                    schemeType = c0655Hc.A0S(4);
                } else {
                    int childPosition4 = AbstractC0532Bw.A0z;
                    if (schemeInformationBoxPosition == childPosition4) {
                        childAtomType = i12;
                        int schemeInformationBoxPosition2 = A01[1].length();
                        if (schemeInformationBoxPosition2 == 12) {
                            throw new RuntimeException();
                        }
                        A01[4] = "1Dp8zcpsjMOU2LphvBo6Szkhi7qi1syu";
                        childAtomSize = iA08;
                    } else {
                        continue;
                    }
                }
            }
            i12 += iA08;
        }
        int schemeInformationBoxPosition3 = A01[4].charAt(24);
        if (schemeInformationBoxPosition3 != 105) {
            A01[2] = "sI3X7CYNkWTnNUBuJepPqwY6PzAeX7x4";
            if (!A0I(566, 4, 77).equals(schemeType)) {
                if (!A0I(558, 4, 73).equals(schemeType) && !A0I(570, 4, 77).equals(schemeType) && !A0I(562, 4, ShapeTypes.ELLIPSE_RIBBON_2).equals(schemeType)) {
                    return null;
                }
            }
        } else {
            A01[1] = "yPyTXv33PIzdo";
            if (!A0I(566, 4, 77).equals(schemeType)) {
                if (!A0I(558, 4, 73).equals(schemeType)) {
                    return null;
                }
            }
        }
        boolean z10 = true;
        int schemeInformationBoxPosition4 = A01[3].charAt(18);
        if (schemeInformationBoxPosition4 == 121) {
            throw new RuntimeException();
        }
        A01[4] = "c3g2qilHanrF8nzgjzcjaWK2icn944It";
        HD.A05(dataFormat != null, A0I(610, 22, 16));
        HD.A05(childAtomType != -1, A0I(640, 22, ShapeTypes.WEDGE_ROUND_RECT_CALLOUT));
        CI ciA0D = A0D(c0655Hc, childAtomType, childAtomSize, schemeType);
        if (ciA0D == null) {
            z10 = false;
        }
        HD.A05(z10, A0I(670, 22, 49));
        return Pair.create(dataFormat, ciA0D);
    }

    public static Pair<Integer, CI> A09(C0655Hc c0655Hc, int i10, int i11) {
        Pair<Integer, CI> pairA08;
        int iA06 = c0655Hc.A06();
        while (true) {
            int i12 = iA06 - i10;
            if (A01[3].charAt(18) == 'y') {
                throw new RuntimeException();
            }
            A01[6] = "VuSqoU71mDFleviScFynwgGpV5GSmBmr";
            if (i12 < i11) {
                c0655Hc.A0Y(iA06);
                int iA08 = c0655Hc.A08();
                HD.A05(iA08 > 0, A0I(574, 32, 87));
                int childAtomSize = c0655Hc.A08();
                int childPosition = AbstractC0532Bw.A14;
                if (childAtomSize == childPosition && (pairA08 = A08(c0655Hc, iA06, iA08)) != null) {
                    return pairA08;
                }
                iA06 += iA08;
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x010d  */
    public static C0535Bz A0A(C0655Hc c0655Hc, int i10, int childStartPosition, String str, DrmInitData drmInitData, boolean z10) throws C9Y {
        C0655Hc c0655Hc2 = c0655Hc;
        c0655Hc2.A0Y(12);
        int iA08 = c0655Hc2.A08();
        C0535Bz c0535Bz = new C0535Bz(iA08);
        for (int i11 = 0; i11 < iA08; i11++) {
            int numberOfEntries = c0655Hc2.A06();
            int iA09 = c0655Hc2.A08();
            HD.A05(iA09 > 0, A0I(574, 32, 87));
            int iA010 = c0655Hc2.A08();
            if (iA010 != AbstractC0532Bw.A07) {
                int i12 = AbstractC0532Bw.A08;
                if (A01[4].charAt(24) == 'i') {
                    A01[2] = "XfWsLr5EskpQolouThrY0L7T3EnzbtXq";
                    if (iA010 == i12 || iA010 == AbstractC0532Bw.A0S) {
                        c0655Hc2 = c0655Hc2;
                        numberOfEntries = numberOfEntries;
                        iA09 = iA09;
                        A0K(c0655Hc2, iA010, numberOfEntries, iA09, i10, childStartPosition, drmInitData, c0535Bz, i11);
                    } else {
                        int i13 = AbstractC0532Bw.A0m;
                        if (A01[7].length() != 14) {
                            String[] strArr = A01;
                            strArr[0] = "z";
                            strArr[5] = "6";
                            if (iA010 == i13 || iA010 == AbstractC0532Bw.A0Y || iA010 == AbstractC0532Bw.A0X || iA010 == AbstractC0532Bw.A0t || iA010 == AbstractC0532Bw.A1T) {
                                c0655Hc2 = c0655Hc2;
                                numberOfEntries = numberOfEntries;
                                iA09 = iA09;
                                A0K(c0655Hc2, iA010, numberOfEntries, iA09, i10, childStartPosition, drmInitData, c0535Bz, i11);
                            } else {
                                int i14 = AbstractC0532Bw.A1U;
                                if (A01[4].charAt(24) == 'i') {
                                    A01[6] = "2YqAUbM6XE3am7qEi8y8ENpTVaXzAM3G";
                                    if (iA010 == i14) {
                                        c0655Hc2 = c0655Hc2;
                                        numberOfEntries = numberOfEntries;
                                        iA09 = iA09;
                                        A0K(c0655Hc2, iA010, numberOfEntries, iA09, i10, childStartPosition, drmInitData, c0535Bz, i11);
                                    } else if (iA010 != AbstractC0532Bw.A0l) {
                                        c0655Hc2 = c0655Hc2;
                                        A0M(c0655Hc2, iA010, numberOfEntries, iA09, i10, str, z10, drmInitData, c0535Bz, i11);
                                    } else {
                                        c0655Hc2 = c0655Hc2;
                                        A0M(c0655Hc2, iA010, numberOfEntries, iA09, i10, str, z10, drmInitData, c0535Bz, i11);
                                    }
                                } else if (iA010 == i14) {
                                    c0655Hc2 = c0655Hc2;
                                    numberOfEntries = numberOfEntries;
                                    iA09 = iA09;
                                    A0K(c0655Hc2, iA010, numberOfEntries, iA09, i10, childStartPosition, drmInitData, c0535Bz, i11);
                                } else if (iA010 != AbstractC0532Bw.A0l || iA010 == AbstractC0532Bw.A0R || iA010 == AbstractC0532Bw.A05) {
                                    c0655Hc2 = c0655Hc2;
                                    A0M(c0655Hc2, iA010, numberOfEntries, iA09, i10, str, z10, drmInitData, c0535Bz, i11);
                                } else {
                                    int i15 = AbstractC0532Bw.A0N;
                                    if (A01[6].charAt(18) != 'y') {
                                        A01[7] = "sstJHJE2SSSA0gl";
                                        if (iA010 != i15) {
                                            if (iA010 == AbstractC0532Bw.A0J && iA010 != AbstractC0532Bw.A0K && iA010 != AbstractC0532Bw.A0L && iA010 != AbstractC0532Bw.A0M && iA010 != AbstractC0532Bw.A0w && iA010 != AbstractC0532Bw.A0x && iA010 != AbstractC0532Bw.A0b && iA010 != AbstractC0532Bw.A15 && iA010 != AbstractC0532Bw.A04 && iA010 != AbstractC0532Bw.A06) {
                                                if (iA010 == AbstractC0532Bw.A03 || iA010 == AbstractC0532Bw.A1P || iA010 == AbstractC0532Bw.A1X || iA010 == AbstractC0532Bw.A19 || iA010 == AbstractC0532Bw.A0A) {
                                                    c0655Hc2 = c0655Hc2;
                                                    numberOfEntries = numberOfEntries;
                                                    iA09 = iA09;
                                                    A0L(c0655Hc2, iA010, numberOfEntries, iA09, i10, str, c0535Bz);
                                                } else if (iA010 == AbstractC0532Bw.A0B) {
                                                    c0535Bz.A02 = Format.A0B(Integer.toString(i10), A0I(315, 27, 43), null, -1, null);
                                                }
                                            }
                                        }
                                    } else {
                                        A01[4] = "NowU1j8TXSe0umpE5Ib758xlieALevMk";
                                        if (iA010 != i15) {
                                            if (iA010 == AbstractC0532Bw.A0J) {
                                            }
                                        }
                                    }
                                    c0655Hc2 = c0655Hc2;
                                    A0M(c0655Hc2, iA010, numberOfEntries, iA09, i10, str, z10, drmInitData, c0535Bz, i11);
                                }
                            }
                        }
                    }
                }
                throw new RuntimeException();
            }
            c0655Hc2 = c0655Hc2;
            numberOfEntries = numberOfEntries;
            iA09 = iA09;
            A0K(c0655Hc2, iA010, numberOfEntries, iA09, i10, childStartPosition, drmInitData, c0535Bz, i11);
            c0655Hc2.A0Y(numberOfEntries + iA09);
        }
        return c0535Bz;
    }

    public static Metadata A0F(WD wd2, boolean z10) {
        if (z10) {
            return null;
        }
        C0655Hc c0655Hc = wd2.A00;
        c0655Hc.A0Y(8);
        while (c0655Hc.A04() >= 8) {
            int atomPosition = c0655Hc.A06();
            int iA08 = c0655Hc.A08();
            if (c0655Hc.A08() == AbstractC0532Bw.A0h) {
                c0655Hc.A0Y(atomPosition);
                return A0H(c0655Hc, atomPosition + iA08);
            }
            c0655Hc.A0Z(iA08 - 8);
        }
        return null;
    }

    public static Metadata A0G(C0655Hc c0655Hc, int i10) {
        c0655Hc.A0Z(8);
        ArrayList arrayList = new ArrayList();
        while (c0655Hc.A06() < i10) {
            Metadata.Entry entryA01 = C9.A01(c0655Hc);
            if (entryA01 != null) {
                arrayList.add(entryA01);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static Metadata A0H(C0655Hc c0655Hc, int i10) {
        c0655Hc.A0Z(12);
        while (true) {
            int iA06 = c0655Hc.A06();
            if (A01[2].charAt(2) == 't') {
                throw new RuntimeException();
            }
            String[] strArr = A01;
            strArr[0] = "B";
            strArr[5] = "e";
            if (iA06 < i10) {
                int iA07 = c0655Hc.A06();
                int atomType = c0655Hc.A08();
                int atomSize = c0655Hc.A08();
                int atomPosition = AbstractC0532Bw.A0a;
                if (atomSize == atomPosition) {
                    c0655Hc.A0Y(iA07);
                    return A0G(c0655Hc, iA07 + atomType);
                }
                int atomPosition2 = atomType - 8;
                c0655Hc.A0Z(atomPosition2);
            } else {
                return null;
            }
        }
    }

    public static void A0L(C0655Hc c0655Hc, int i10, int i11, int i12, int i13, String str, C0535Bz c0535Bz) throws C9Y {
        String strA0I;
        c0655Hc.A0Y(i11 + 8 + 8);
        List listSingletonList = null;
        long j10 = Long.MAX_VALUE;
        if (i10 == AbstractC0532Bw.A03) {
            strA0I = A0I(295, 20, 18);
        } else if (i10 == AbstractC0532Bw.A1P) {
            strA0I = A0I(388, 28, 55);
            int i14 = (i12 - 8) - 8;
            byte[] bArr = new byte[i14];
            c0655Hc.A0c(bArr, 0, i14);
            listSingletonList = Collections.singletonList(bArr);
        } else if (i10 == AbstractC0532Bw.A1X) {
            strA0I = A0I(367, 21, 9);
        } else if (i10 == AbstractC0532Bw.A19) {
            strA0I = A0I(295, 20, 18);
            j10 = 0;
        } else if (i10 == AbstractC0532Bw.A0A) {
            strA0I = A0I(342, 25, 56);
            c0535Bz.A01 = 1;
        } else {
            throw new IllegalStateException();
        }
        c0535Bz.A02 = Format.A09(Integer.toString(i13), strA0I, null, -1, 0, str, -1, null, j10, listSingletonList);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x019c  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d5  */
    public static void A0M(C0655Hc c0655Hc, int i10, int i11, int i12, int i13, String str, boolean z10, DrmInitData drmInitData, C0535Bz c0535Bz, int i14) throws C9Y {
        int iA0I;
        int iA0F;
        int childPosition;
        int childPosition2;
        DrmInitData drmInitData2 = drmInitData;
        int sampleRate = i10;
        c0655Hc.A0Y(i11 + 8 + 8);
        int quickTimeSoundDescriptionVersion = 0;
        if (z10) {
            quickTimeSoundDescriptionVersion = c0655Hc.A0I();
            c0655Hc.A0Z(6);
        } else {
            c0655Hc.A0Z(8);
        }
        if (quickTimeSoundDescriptionVersion == 0 || quickTimeSoundDescriptionVersion == 1) {
            iA0I = c0655Hc.A0I();
            c0655Hc.A0Z(6);
            iA0F = c0655Hc.A0F();
            if (quickTimeSoundDescriptionVersion == 1) {
                c0655Hc.A0Z(16);
            }
        } else if (quickTimeSoundDescriptionVersion == 2) {
            c0655Hc.A0Z(16);
            iA0F = (int) Math.round(c0655Hc.A03());
            iA0I = c0655Hc.A0H();
            c0655Hc.A0Z(20);
        } else {
            return;
        }
        int channelCount = c0655Hc.A06();
        if (sampleRate == AbstractC0532Bw.A0R) {
            Pair<Integer, CI> pairA09 = A09(c0655Hc, i11, i12);
            if (A01[2].charAt(2) == 't') {
                throw new RuntimeException();
            }
            A01[1] = "rXJd0uQKTdLTB";
            if (pairA09 != null) {
                sampleRate = ((Integer) pairA09.first).intValue();
                if (drmInitData2 == null) {
                    drmInitData2 = null;
                } else {
                    drmInitData2 = drmInitData2.A02(((CI) pairA09.second).A02);
                }
                c0535Bz.A03[i14] = (CI) pairA09.second;
            }
            c0655Hc.A0Y(channelCount);
        }
        String strA0I = null;
        if (sampleRate == AbstractC0532Bw.A05) {
            strA0I = A0I(426, 9, 14);
        } else if (sampleRate == AbstractC0532Bw.A0N) {
            strA0I = A0I(457, 10, ShapeTypes.ACCENT_BORDER_CALLOUT_1);
        } else if (sampleRate == AbstractC0532Bw.A0J) {
            strA0I = A0I(501, 13, ShapeTypes.RIBBON_2);
        } else if (sampleRate == AbstractC0532Bw.A0L || sampleRate == AbstractC0532Bw.A0M) {
            strA0I = A0I(514, 16, 48);
        } else if (sampleRate == AbstractC0532Bw.A0K) {
            strA0I = A0I(530, 28, 108);
        } else if (sampleRate == AbstractC0532Bw.A0w) {
            strA0I = A0I(416, 10, 48);
        } else if (sampleRate == AbstractC0532Bw.A0x) {
            strA0I = A0I(445, 12, 8);
        } else if (sampleRate == AbstractC0532Bw.A0b || sampleRate == AbstractC0532Bw.A15) {
            strA0I = A0I(492, 9, 73);
        } else if (sampleRate == AbstractC0532Bw.A04) {
            strA0I = A0I(482, 10, 95);
        } else {
            int atomType = AbstractC0532Bw.A06;
            int atomType2 = A01[7].length();
            if (atomType2 == 14) {
                throw new RuntimeException();
            }
            A01[1] = "HdbKXAaE1rDpPSyLEE9ktT";
            if (sampleRate == atomType) {
                strA0I = A0I(435, 10, 105);
            }
        }
        byte[] bArr = null;
        int atomType3 = A01[4].charAt(24);
        if (atomType3 != 105) {
            throw new RuntimeException();
        }
        A01[6] = "QyfbMcdO26pfDQU6rlymYH0CLTjMRKBW";
        while (channelCount - i11 < i12) {
            c0655Hc.A0Y(channelCount);
            int childAtomSize = c0655Hc.A08();
            HD.A05(childAtomSize > 0, A0I(574, 32, 87));
            int atomType4 = c0655Hc.A08();
            int childPosition3 = AbstractC0532Bw.A0T;
            if (atomType4 == childPosition3) {
                childPosition = AbstractC0532Bw.A0T;
                if (atomType4 == childPosition) {
                    childPosition2 = channelCount;
                } else {
                    childPosition2 = A03(c0655Hc, channelCount, childAtomSize);
                }
                if (childPosition2 != -1) {
                    Pair<String, byte[]> pairA07 = A07(c0655Hc, childPosition2);
                    strA0I = (String) pairA07.first;
                    bArr = (byte[]) pairA07.second;
                    if (A0I(467, 15, 17).equals(strA0I)) {
                        Pair<Integer, Integer> pairA03 = HH.A03(bArr);
                        iA0F = ((Integer) pairA03.first).intValue();
                        iA0I = ((Integer) pairA03.second).intValue();
                    }
                }
            } else {
                if (z10) {
                    int childPosition4 = AbstractC0532Bw.A1W;
                    if (atomType4 == childPosition4) {
                        childPosition = AbstractC0532Bw.A0T;
                        if (atomType4 == childPosition) {
                            childPosition2 = channelCount;
                        } else {
                            childPosition2 = A03(c0655Hc, channelCount, childAtomSize);
                        }
                        if (childPosition2 != -1) {
                            Pair<String, byte[]> pairA08 = A07(c0655Hc, childPosition2);
                            strA0I = (String) pairA08.first;
                            bArr = (byte[]) pairA08.second;
                            if (A0I(467, 15, 17).equals(strA0I)) {
                                Pair<Integer, Integer> pairA04 = HH.A03(bArr);
                                iA0F = ((Integer) pairA04.first).intValue();
                                iA0I = ((Integer) pairA04.second).intValue();
                            }
                        }
                    }
                }
                int i15 = AbstractC0532Bw.A0F;
                if (A01[2].charAt(2) == 't') {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[0] = "Q";
                strArr[5] = "M";
                if (atomType4 == i15) {
                    int childPosition5 = channelCount + 8;
                    c0655Hc.A0Y(childPosition5);
                    c0535Bz.A02 = A3.A07(c0655Hc, Integer.toString(i13), str, drmInitData2);
                } else {
                    int childPosition6 = AbstractC0532Bw.A0I;
                    if (atomType4 == childPosition6) {
                        int childPosition7 = channelCount + 8;
                        c0655Hc.A0Y(childPosition7);
                        c0535Bz.A02 = A3.A08(c0655Hc, Integer.toString(i13), str, drmInitData2);
                    } else {
                        int childPosition8 = AbstractC0532Bw.A0H;
                        if (atomType4 == childPosition8) {
                            c0535Bz.A02 = Format.A07(Integer.toString(i13), strA0I, null, -1, -1, iA0I, iA0F, null, drmInitData2, 0, str);
                        } else {
                            int childPosition9 = AbstractC0532Bw.A06;
                            if (atomType4 == childPosition9) {
                                bArr = new byte[childAtomSize];
                                c0655Hc.A0Y(channelCount);
                                c0655Hc.A0c(bArr, 0, childAtomSize);
                            }
                        }
                    }
                }
            }
            channelCount += childAtomSize;
        }
        if (c0535Bz.A02 != null || strA0I == null) {
            return;
        }
        int atomType5 = A0I(492, 9, 73).equals(strA0I) ? 2 : -1;
        c0535Bz.A02 = Format.A06(Integer.toString(i13), strA0I, null, -1, -1, iA0I, iA0F, atomType5, bArr != null ? Collections.singletonList(bArr) : null, drmInitData2, 0, str);
    }

    public static boolean A0N(long[] jArr, long j10, long j11, long j12) {
        int length = jArr.length - 1;
        int latestDelayIndex = C0671Hs.A06(3, 0, length);
        int lastIndex = jArr.length;
        return jArr[0] <= j11 && j11 < jArr[latestDelayIndex] && jArr[C0671Hs.A06(lastIndex - 3, 0, length)] < j12 && j12 <= j10;
    }

    public static byte[] A0O(C0655Hc c0655Hc, int i10, int i11) {
        int i12 = i10 + 8;
        while (true) {
            int i13 = i12 - i10;
            String[] strArr = A01;
            String str = strArr[0];
            String str2 = strArr[5];
            int length = str.length();
            int childPosition = str2.length();
            if (length != childPosition) {
                break;
            }
            A01[2] = "hiyhCkw83qioTZht4ycME2aPtqNlSya0";
            if (i13 >= i11) {
                if (A01[4].charAt(24) != 'i') {
                    return null;
                }
                A01[6] = "op0Xll27WP2wTMdM3NyEU8fL7oyu7ROp";
                return null;
            }
            c0655Hc.A0Y(i12);
            int iA08 = c0655Hc.A08();
            int iA09 = c0655Hc.A08();
            int i14 = AbstractC0532Bw.A0r;
            int childAtomSize = A01[2].charAt(2);
            if (childAtomSize == 116) {
                break;
            }
            String[] strArr2 = A01;
            strArr2[0] = "K";
            strArr2[5] = "V";
            if (iA09 == i14) {
                int childPosition2 = i12 + iA08;
                return Arrays.copyOfRange(c0655Hc.A00, i12, childPosition2);
            }
            i12 += iA08;
        }
        throw new RuntimeException();
    }
}
