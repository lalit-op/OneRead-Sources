package com.facebook.ads.redexgen.X;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W8 implements BV {
    public static byte[] A0X;
    public static String[] A0Y = {"XdJWu", "FUlE3E4RGCFuY0n1jkLa4sDNStY", "LTfWg4MeBgD", "ea2mTe", "5aN4xnjUR54", "JRDUjTwIRED0cdRjG5ryaKaac6vLzQ8c", "s80pf3iUB", "VFz"};
    public static final BY A0Z;
    public static final int A0a;
    public static final Format A0b;
    public static final byte[] A0c;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public BX A0C;
    public C8 A0D;
    public C0655Hc A0E;
    public boolean A0F;
    public boolean A0G;
    public InterfaceC0523Bh[] A0H;
    public InterfaceC0523Bh[] A0I;
    public final int A0J;
    public final SparseArray<C8> A0K;

    @Nullable
    public final DrmInitData A0L;

    @Nullable
    public final InterfaceC0523Bh A0M;

    @Nullable
    public final CH A0N;
    public final C0655Hc A0O;
    public final C0655Hc A0P;
    public final C0655Hc A0Q;
    public final C0655Hc A0R;

    @Nullable
    public final C0667Ho A0S;
    public final ArrayDeque<WE> A0T;
    public final ArrayDeque<C7> A0U;
    public final List<Format> A0V;
    public final byte[] A0W;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static int A00(C8 c10, int i10, long j10, int i11, C0655Hc c0655Hc, int i12) {
        int iA0H;
        int iA08;
        int i13 = i12;
        long j11 = j10;
        c0655Hc.A0Y(8);
        int iA00 = AbstractC0532Bw.A00(c0655Hc.A08());
        CH ch2 = c10.A05;
        CJ cj = c10.A07;
        C2 c4 = cj.A07;
        cj.A0E[i10] = c0655Hc.A0H();
        cj.A0G[i10] = cj.A05;
        if ((iA00 & 1) != 0) {
            long[] jArr = cj.A0G;
            jArr[i10] = jArr[i10] + ((long) c0655Hc.A08());
        }
        boolean z10 = (iA00 & 4) != 0;
        int iA0H2 = c4.A01;
        if (z10) {
            iA0H2 = c0655Hc.A0H();
        }
        boolean z11 = (iA00 & 256) != 0;
        boolean z12 = (iA00 & 512) != 0;
        boolean z13 = (iA00 & 1024) != 0;
        boolean z14 = (iA00 & 2048) != 0;
        long jA0F = 0;
        if (ch2.A08 != null && ch2.A08.length == 1 && ch2.A08[0] == 0) {
            jA0F = C0671Hs.A0F(ch2.A09[0], 1000L, ch2.A06);
        }
        int[] iArr = cj.A0D;
        int[] iArr2 = cj.A0C;
        long[] jArr2 = cj.A0F;
        boolean[] zArr = cj.A0I;
        boolean z15 = ch2.A03 == 2 && (i11 & 1) != 0;
        int i14 = i13 + cj.A0E[i10];
        long j12 = ch2.A06;
        if (i10 > 0) {
            j11 = cj.A06;
        }
        while (i13 < i14) {
            int iA0H3 = z11 ? c0655Hc.A0H() : c4.A00;
            if (z12) {
                iA0H = c0655Hc.A0H();
            } else {
                iA0H = c4.A03;
                if (A0Y[5].charAt(2) == 'C') {
                    throw new RuntimeException();
                }
                A0Y[6] = "dkwnFPd0";
            }
            if (i13 == 0 && z10) {
                iA08 = iA0H2;
            } else {
                iA08 = z13 ? c0655Hc.A08() : c4.A01;
            }
            if (z14) {
                iArr2[i13] = (int) ((((long) c0655Hc.A08()) * 1000) / j12);
            } else {
                iArr2[i13] = 0;
            }
            jArr2[i13] = C0671Hs.A0F(j11, 1000L, j12) - jA0F;
            iArr[i13] = iA0H;
            zArr[i13] = ((iA08 >> 16) & 1) == 0 && (!z15 || i13 == 0);
            j11 += (long) iA0H3;
            i13++;
        }
        cj.A06 = j11;
        return i14;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Long, WZ> A04(C0655Hc c0655Hc, long j10) throws C9Y {
        long jA0N;
        long jA0N2;
        c0655Hc.A0Y(8);
        int iA01 = AbstractC0532Bw.A01(c0655Hc.A08());
        c0655Hc.A0Z(4);
        long jA0M = c0655Hc.A0M();
        if (iA01 == 0) {
            jA0N = c0655Hc.A0M();
            jA0N2 = j10 + c0655Hc.A0M();
        } else {
            jA0N = c0655Hc.A0N();
            jA0N2 = j10 + c0655Hc.A0N();
        }
        long jA0F = C0671Hs.A0F(jA0N, 1000000L, jA0M);
        c0655Hc.A0Z(2);
        int iA0I = c0655Hc.A0I();
        int[] iArr = new int[iA0I];
        long[] jArr = new long[iA0I];
        long[] jArr2 = new long[iA0I];
        long[] jArr3 = new long[iA0I];
        long jA0F2 = jA0F;
        for (int i10 = 0; i10 < iA0I; i10++) {
            int iA08 = c0655Hc.A08();
            if ((Integer.MIN_VALUE & iA08) != 0) {
                throw new C9Y(A0A(581, 28, ShapeTypes.LEFT_RIGHT_RIBBON));
            }
            long jA0M2 = c0655Hc.A0M();
            iArr[i10] = Integer.MAX_VALUE & iA08;
            jArr[i10] = jA0N2;
            jArr3[i10] = jA0F2;
            jA0N += jA0M2;
            jA0F2 = C0671Hs.A0F(jA0N, 1000000L, jA0M);
            jArr2[i10] = jA0F2 - jArr3[i10];
            c0655Hc.A0Z(4);
            jA0N2 += (long) iArr[i10];
        }
        return Pair.create(Long.valueOf(jA0F), new WZ(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C8 A09(C0655Hc c0655Hc, SparseArray<C8> sparseArray) {
        c0655Hc.A0Y(8);
        int iA00 = AbstractC0532Bw.A00(c0655Hc.A08());
        C8 c8A08 = A08(sparseArray, c0655Hc.A08());
        if (c8A08 == null) {
            return null;
        }
        if ((iA00 & 1) != 0) {
            long jA0N = c0655Hc.A0N();
            c8A08.A07.A05 = jA0N;
            c8A08.A07.A04 = jA0N;
        }
        C2 c4 = c8A08.A04;
        c8A08.A07.A07 = new C2((iA00 & 2) != 0 ? c0655Hc.A0H() - 1 : c4.A02, (iA00 & 8) != 0 ? c0655Hc.A0H() : c4.A00, (iA00 & 16) != 0 ? c0655Hc.A0H() : c4.A03, (iA00 & 32) != 0 ? c0655Hc.A0H() : c4.A01);
        return c8A08;
    }

    public static String A0A(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0X, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 103);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0X = new byte[]{117, 121, Field.ADVANCE, 97, 122, 120, Field.AUTONUMLGL, 102, 124, 111, 112, Field.AUTONUMLGL, 121, 112, 102, 102, Field.AUTONUMLGL, 97, 125, 116, 123, Field.AUTONUMLGL, 125, 112, 116, 113, 112, 103, Field.AUTONUMLGL, 121, 112, 123, 114, 97, 125, Field.AUTONUMLGL, 61, 96, 123, 102, 96, 101, 101, 122, 103, 97, 112, 113, 60, 59, 114, Field.AUTOTEXTLIST, Field.INCLUDEPICTURE, Field.FILESIZE, 78, 23, Field.ADVANCE, Field.HYPERLINK, Field.SECTIONPAGES, Field.AUTOTEXTLIST, Field.INCLUDEPICTURE, 23, Field.GREETINGLINE, Field.AUTOTEXTLIST, 23, Field.INCLUDETEXT, Field.DOCPROPERTY, 80, Field.FORMCHECKBOX, 23, 22, 10, 23, 6, 23, 31, Field.SECTIONPAGES, Field.AUTOTEXTLIST, Field.INCLUDETEXT, Field.SECTIONPAGES, Field.FORMCHECKBOX, Field.FORMCHECKBOX, Field.HYPERLINK, Field.FILESIZE, Field.INCLUDEPICTURE, 82, Field.FORMDROPDOWN, 30, 25, 119, Field.BIDIOUTLINE, Field.FORMTEXT, 64, Field.MERGESEQ, 18, Field.ADDIN, Field.ADDRESSBLOCK, Field.FORMCHECKBOX, Field.BIDIOUTLINE, Field.FORMTEXT, 18, Field.HTMLCONTROL, Field.BIDIOUTLINE, 18, Field.SECTION, Field.DOCPROPERTY, Field.SECTIONPAGES, 86, 18, 19, 15, 18, 3, 18, 26, Field.FORMCHECKBOX, Field.BIDIOUTLINE, Field.SECTION, Field.FORMCHECKBOX, Field.SECTIONPAGES, Field.SECTIONPAGES, Field.ADDRESSBLOCK, 64, Field.FORMTEXT, Field.CONTROL, 86, Field.NUMWORDS, Field.NUMCHARS, Field.SYMBOL, 13, 30, 24, 18, 26, 17, 11, 26, Field.NUMWORDS, Field.GOTOBUTTON, 15, Field.MERGESEQ, 58, 7, 11, 13, 30, Field.NUMCHARS, 11, 16, 13, 0, Field.DDEAUTO, Field.FILLIN, Field.ASK, 59, 32, Field.FILLIN, Field.DDEAUTO, 105, Field.FILLIN, 44, Field.DDEAUTO, Field.DATA, 61, 32, Field.BARCODE, 44, 105, Field.ASK, Field.GLOSSARY, Field.GLOSSARY, 58, 44, 61, 105, 61, Field.ASK, 105, 58, Field.DATA, 36, Field.SYMBOL, Field.PAGEREF, 44, 105, Field.DDE, Field.DATA, 61, Field.DATA, 103, Field.MACROBUTTON, 26, 30, 25, Field.SHAPE, 30, 11, 16, 18, Field.SHAPE, Field.NUMWORDS, 26, 25, 22, 17, 26, 12, Field.SHAPE, 26, 7, 11, 26, 17, Field.NUMWORDS, 26, Field.NUMWORDS, Field.SHAPE, 30, 11, 16, 18, Field.SHAPE, 12, 22, 5, 26, Field.SHAPE, Field.CONTROL, 10, 17, 12, 10, 15, 15, 16, 13, 11, 26, Field.NUMWORDS, 86, Field.ADDIN, 30, Field.IMPORT, Field.MACROBUTTON, Field.AUTONUMOUT, 114, Field.MACROBUTTON, Field.ASK, 61, Field.BARCODE, 114, Field.PAGEREF, 59, Field.ASK, 58, 114, Field.USERADDRESS, Field.IMPORT, 60, Field.AUTONUMLGL, Field.ASK, 58, 114, 108, 114, 96, 99, 102, 101, 102, 106, 97, 100, 102, 101, 114, 122, Field.FILLIN, 60, 33, Field.FILLIN, 34, 34, 61, 32, Field.ASK, Field.IMPORT, Field.AUTONUM, 123, 124, Field.BARCODE, 22, 29, 20, 7, Field.NUMWORDS, Field.FORMDROPDOWN, 30, 26, 0, 30, 18, 7, 16, Field.NUMWORDS, Field.TOA, Field.FORMDROPDOWN, 15, Field.ASK, Field.ASK, Field.MACROBUTTON, Field.PAGEREF, Field.AUTONUMOUT, 96, Field.AUTONUMOUT, Field.GLOSSARY, 96, Field.PAGEREF, Field.DDEAUTO, Field.QUOTE, Field.GOTOBUTTON, Field.SYMBOL, 48, Field.AUTONUMOUT, 41, Field.GLOSSARY, Field.DDEAUTO, 96, 36, 33, Field.AUTONUMOUT, 33, 96, Field.IMPORT, 33, Field.MACROBUTTON, 96, Field.DDEAUTO, Field.PAGEREF, Field.FILLIN, 33, Field.AUTONUMOUT, 41, Field.AUTONUM, Field.PAGEREF, 110, 16, Field.SYMBOL, Field.SYMBOL, 44, 58, 43, 127, 43, 48, 127, 58, Field.EQ, 59, 127, 48, Field.SYMBOL, 127, Field.GOTOBUTTON, 59, Field.USERADDRESS, 43, 127, Field.DATA, Field.USERADDRESS, 44, 127, Field.EQ, 58, 56, Field.USERADDRESS, 43, Field.AUTONUM, 41, 58, 113, 106, Field.FORMDROPDOWN, 64, Field.CONTROL, Field.CONTROL, 76, Field.SECTION, 76, Field.MERGESEQ, Field.SECTIONPAGES, 5, 113, Field.CONTROL, Field.INCLUDETEXT, Field.FORMTEXT, 78, 96, Field.MERGESEQ, Field.FORMTEXT, Field.CONTROL, Field.BIDIOUTLINE, Field.DOCPROPERTY, Field.ADDIN, 76, 74, Field.MERGESEQ, 103, 74, Field.ADDRESSBLOCK, 5, Field.DOCPROPERTY, Field.INCLUDETEXT, Field.CONTROL, Field.INCLUDETEXT, Field.NOTEREF, 64, Field.ADDIN, 64, Field.CONTROL, 86, 5, 76, 86, 5, 80, Field.MERGESEQ, 86, 80, Field.DOCPROPERTY, Field.DOCPROPERTY, 74, Field.CONTROL, Field.ADDIN, 64, Field.SECTION, 11, 14, Field.AUTONUM, Field.AUTONUMOUT, Field.DDE, Field.DDE, 56, Field.SYMBOL, 125, Field.DDE, Field.DDEAUTO, Field.DDEAUTO, Field.AUTONUMLGL, 125, 60, 41, Field.GOTOBUTTON, 48, 125, 117, 59, 60, Field.AUTONUMOUT, Field.EQ, 56, Field.SYMBOL, 125, 41, Field.GOTOBUTTON, 125, 56, Field.PAGEREF, 41, Field.GLOSSARY, 60, Field.USERADDRESS, 41, 125, Field.DATA, Field.DATA, Field.AUTONUMOUT, Field.SYMBOL, 116, Field.AUTONUM, 14, 12, 21, 21, 12, 11, 2, Field.FILESIZE, 4, 17, 10, 8, Field.FILESIZE, 18, 12, 17, 13, Field.FILESIZE, 9, 0, 11, 2, 17, 13, Field.FILESIZE, Field.HTMLCONTROL, Field.FILESIZE, Field.CONTROL, Field.ADVANCE, Field.ADDIN, 82, Field.ADDIN, Field.ADDRESSBLOCK, 86, Field.FORMDROPDOWN, Field.ADDIN, 82, Field.FILESIZE, 77, 16, 11, 22, 16, 21, 21, 10, 23, 17, 0, 1, 76, Field.MERGESEQ, Field.USERADDRESS, 5, 14, 19, Field.NUMWORDS, 14, 8, 31, 14, 15, Field.MERGESEQ, 6, 4, 4, 29, Field.MERGESEQ, 9, 4, 19, Field.FILESIZE, 13, Field.AUTONUM, 61, 32, Field.DATA, 61, 59, 44, 61, 60, 120, 43, Field.SYMBOL, Field.EQ, Field.IMPORT, 120, 61, Field.AUTONUM, 44, 42, 33, 120, 59, Field.IMPORT, Field.DDE, Field.AUTONUM, 44, 98, 120, 76, 119, 113, 120, 119, 125, 117, 124, 125, Field.SYMBOL, 112, 119, 125, 112, 107, 124, 122, 109, Field.SYMBOL, 107, 124, 127, 124, 107, 124, 119, 122, 124, 58, 13, 30, 5, 13, 14, 0, 9, 76, 0, 9, 2, 11, 24, 4, 76, 8, 9, 31, 15, 30, 5, Field.NUMCHARS, 24, 5, 3, 2, 76, 5, 2, 76, 31, 11, Field.NUMCHARS, 8, 76, 10, 3, 25, 2, 8, 76, Field.INCLUDETEXT, 25, 2, 31, 25, Field.NUMCHARS, Field.NUMCHARS, 3, 30, 24, 9, 8, Field.FILESIZE, 31, 14, 14, 18, 23, 29, 31, 10, 23, 17, 16, Field.ADDIN, 6, Field.FORMDROPDOWN, Field.NUMWORDS, 19, 13, 25, 3, 21, 25, 23, 23, 8, 5, 4, 14, 78, 9, 4, 23, 2, 6, 25, 20, 21, 31, Field.SHAPE, 29, 0, Field.INCLUDETEXT};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private void A0K(WE we2) throws C9Y {
        HD.A06(this.A0N == null, A0A(532, 20, 12));
        DrmInitData drmInitDataA05 = this.A0L;
        if (drmInitDataA05 == null) {
            drmInitDataA05 = A05(we2.A02);
        }
        WE weA06 = we2.A06(AbstractC0532Bw.A0n);
        SparseArray<C2> sparseArray = new SparseArray<>();
        long jA01 = -9223372036854775807L;
        int size = weA06.A02.size();
        for (int i10 = 0; i10 < size; i10++) {
            WD wd2 = weA06.A02.get(i10);
            if (((AbstractC0532Bw) wd2).A00 == AbstractC0532Bw.A1N) {
                Pair<Integer, C2> pairA03 = A03(wd2.A00);
                sparseArray.put(((Integer) pairA03.first).intValue(), (C2) pairA03.second);
            } else if (((AbstractC0532Bw) wd2).A00 == AbstractC0532Bw.A0g) {
                jA01 = A01(wd2.A00);
            }
        }
        SparseArray sparseArray2 = new SparseArray();
        int size2 = we2.A01.size();
        for (int i11 = 0; i11 < size2; i11++) {
            WE we3 = we2.A01.get(i11);
            if (((AbstractC0532Bw) we3).A00 == AbstractC0532Bw.A1M) {
                CH chA0C = C1.A0C(we3, we2.A07(AbstractC0532Bw.A0o), jA01, drmInitDataA05, (this.A0J & 16) != 0, false);
                if (chA0C != null) {
                    sparseArray2.put(chA0C.A00, chA0C);
                }
            }
        }
        int size3 = sparseArray2.size();
        if (this.A0K.size() != 0) {
            HD.A04(this.A0K.size() == size3);
            for (int i12 = 0; i12 < size3; i12++) {
                CH ch2 = (CH) sparseArray2.valueAt(i12);
                this.A0K.get(ch2.A00).A07(ch2, A06(sparseArray, ch2.A00));
            }
            return;
        }
        for (int i13 = 0; i13 < size3; i13++) {
            CH ch3 = (CH) sparseArray2.valueAt(i13);
            C8 c10 = new C8(this.A0C.AFc(i13, ch3.A03));
            c10.A07(ch3, A06(sparseArray, ch3.A00));
            this.A0K.put(ch3.A00, c10);
            this.A08 = Math.max(this.A08, ch3.A04);
        }
        A0C();
        this.A0C.A5G();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0M(WE we2, SparseArray<C8> sparseArray, int i10, byte[] bArr) throws C9Y {
        C8 c8A09 = A09(we2.A07(AbstractC0532Bw.A1J).A00, sparseArray);
        if (c8A09 == null) {
            return;
        }
        CJ cj = c8A09.A07;
        long jA02 = cj.A06;
        c8A09.A04();
        if (we2.A07(AbstractC0532Bw.A1I) != null && (i10 & 2) == 0) {
            jA02 = A02(we2.A07(AbstractC0532Bw.A1I).A00);
        }
        A0N(we2, c8A09, jA02, i10);
        CI ciA00 = c8A09.A05.A00(cj.A07.A02);
        WD wdA07 = we2.A07(AbstractC0532Bw.A0v);
        if (wdA07 != null) {
            A0P(ciA00, wdA07.A00, cj);
        }
        WD wdA08 = we2.A07(AbstractC0532Bw.A0u);
        if (wdA08 != null) {
            A0S(wdA08.A00, cj);
        }
        WD wdA09 = we2.A07(AbstractC0532Bw.A11);
        if (wdA09 != null) {
            A0T(wdA09.A00, cj);
        }
        WD wdA010 = we2.A07(AbstractC0532Bw.A0y);
        WD wdA011 = we2.A07(AbstractC0532Bw.A12);
        if (wdA010 != null && wdA011 != null) {
            A0V(wdA010.A00, wdA011.A00, ciA00 != null ? ciA00.A02 : null, cj);
        }
        int size = we2.A02.size();
        for (int i11 = 0; i11 < size; i11++) {
            WD wd2 = we2.A02.get(i11);
            if (A0Y[7].length() != 3) {
                throw new RuntimeException();
            }
            A0Y[7] = "89j";
            WD wd3 = wd2;
            if (((AbstractC0532Bw) wd3).A00 == AbstractC0532Bw.A1R) {
                A0U(wd3.A00, cj, bArr);
            }
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0P(CI ci2, C0655Hc c0655Hc, CJ cj) throws C9Y {
        int i10 = ci2.A00;
        c0655Hc.A0Y(8);
        if ((AbstractC0532Bw.A00(c0655Hc.A08()) & 1) == 1) {
            c0655Hc.A0Z(8);
        }
        int iA0E = c0655Hc.A0E();
        int iA0H = c0655Hc.A0H();
        if (iA0H != cj.A00) {
            throw new C9Y(A0A(290, 17, 20) + iA0H + A0A(0, 2, 62) + cj.A00);
        }
        int i11 = 0;
        if (iA0E == 0) {
            boolean[] zArr = cj.A0H;
            for (int i12 = 0; i12 < iA0H; i12++) {
                int iA0E2 = c0655Hc.A0E();
                i11 += iA0E2;
                zArr[i12] = iA0E2 > i10;
            }
        } else {
            i11 = 0 + (iA0E * iA0H);
            Arrays.fill(cj.A0H, 0, iA0H, iA0E > i10);
        }
        cj.A02(i11);
        if (A0Y[6].length() == 17) {
            throw new RuntimeException();
        }
        String[] strArr = A0Y;
        strArr[2] = "tC3WLCXP6DZ";
        strArr[4] = "0Zxl8CEli3D";
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static void A0V(C0655Hc c0655Hc, C0655Hc c0655Hc2, String str, CJ cj) throws C9Y {
        c0655Hc.A0Y(8);
        int iA08 = c0655Hc.A08();
        if (c0655Hc.A08() != A0a) {
            return;
        }
        if (AbstractC0532Bw.A01(iA08) == 1) {
            c0655Hc.A0Z(4);
        }
        if (c0655Hc.A08() != 1) {
            throw new C9Y(A0A(50, 39, 80));
        }
        c0655Hc2.A0Y(8);
        int iA09 = c0655Hc2.A08();
        if (c0655Hc2.A08() != A0a) {
            return;
        }
        int iA01 = AbstractC0532Bw.A01(iA09);
        if (iA01 == 1) {
            if (c0655Hc2.A0M() == 0) {
                throw new C9Y(A0A(609, 55, 11));
            }
        } else if (iA01 >= 2) {
            c0655Hc2.A0Z(4);
        }
        if (c0655Hc2.A0M() != 1) {
            throw new C9Y(A0A(89, 39, 85));
        }
        c0655Hc2.A0Z(1);
        int iA0E = c0655Hc2.A0E();
        int i10 = (iA0E & 240) >> 4;
        int i11 = iA0E & 15;
        boolean z10 = c0655Hc2.A0E() == 1;
        if (z10) {
            int iA0E2 = c0655Hc2.A0E();
            byte[] bArr = new byte[16];
            c0655Hc2.A0c(bArr, 0, bArr.length);
            byte[] bArr2 = null;
            if (z10 && iA0E2 == 0) {
                int iA0E3 = c0655Hc2.A0E();
                bArr2 = new byte[iA0E3];
                c0655Hc2.A0c(bArr2, 0, iA0E3);
            }
            cj.A0A = true;
            cj.A08 = new CI(z10, str, iA0E2, bArr, i10, i11, bArr2);
        }
    }

    static {
        A0D();
        A0Z = new W9();
        A0a = C0671Hs.A08(A0A(682, 4, 23));
        A0c = new byte[]{-94, Field.SYMBOL, Field.AUTOTEXT, 82, Field.LISTNUM, -101, Field.AUTOTEXT, 20, -94, Field.INCLUDETEXT, 108, Field.SECTIONPAGES, 124, 100, -115, -12};
        A0b = Format.A02(null, A0A(664, 18, 25), Long.MAX_VALUE);
    }

    public W8() {
        this(0);
    }

    public W8(int i10) {
        this(i10, null);
    }

    public W8(int i10, @Nullable C0667Ho c0667Ho) {
        this(i10, c0667Ho, null, null);
    }

    public W8(int i10, @Nullable C0667Ho c0667Ho, @Nullable CH ch2, @Nullable DrmInitData drmInitData) {
        this(i10, c0667Ho, ch2, drmInitData, Collections.emptyList());
    }

    public W8(int i10, @Nullable C0667Ho c0667Ho, @Nullable CH ch2, @Nullable DrmInitData drmInitData, List<Format> closedCaptionFormats) {
        this(i10, c0667Ho, ch2, drmInitData, closedCaptionFormats, null);
    }

    public W8(int i10, @Nullable C0667Ho c0667Ho, @Nullable CH ch2, @Nullable DrmInitData drmInitData, List<Format> closedCaptionFormats, @Nullable InterfaceC0523Bh interfaceC0523Bh) {
        this.A0J = (ch2 != null ? 8 : 0) | i10;
        this.A0S = c0667Ho;
        this.A0N = ch2;
        this.A0L = drmInitData;
        this.A0V = Collections.unmodifiableList(closedCaptionFormats);
        this.A0M = interfaceC0523Bh;
        this.A0O = new C0655Hc(16);
        this.A0R = new C0655Hc(HY.A03);
        this.A0Q = new C0655Hc(5);
        this.A0P = new C0655Hc();
        this.A0W = new byte[16];
        this.A0T = new ArrayDeque<>();
        this.A0U = new ArrayDeque<>();
        this.A0K = new SparseArray<>();
        this.A08 = -9223372036854775807L;
        this.A0A = -9223372036854775807L;
        this.A0B = -9223372036854775807L;
        A0B();
    }

    public static long A01(C0655Hc c0655Hc) {
        c0655Hc.A0Y(8);
        int fullAtom = c0655Hc.A08();
        return AbstractC0532Bw.A01(fullAtom) == 0 ? c0655Hc.A0M() : c0655Hc.A0N();
    }

    public static long A02(C0655Hc c0655Hc) {
        c0655Hc.A0Y(8);
        int fullAtom = c0655Hc.A08();
        int version = AbstractC0532Bw.A01(fullAtom);
        return version == 1 ? c0655Hc.A0N() : c0655Hc.A0M();
    }

    public static Pair<Integer, C2> A03(C0655Hc c0655Hc) {
        c0655Hc.A0Y(12);
        int defaultSampleDescriptionIndex = c0655Hc.A08();
        int trackId = c0655Hc.A0H();
        int defaultSampleFlags = c0655Hc.A0H();
        int defaultSampleSize = c0655Hc.A0H();
        int defaultSampleDuration = c0655Hc.A08();
        return Pair.create(Integer.valueOf(defaultSampleDescriptionIndex), new C2(trackId - 1, defaultSampleFlags, defaultSampleSize, defaultSampleDuration));
    }

    public static DrmInitData A05(List<WD> list) {
        ArrayList arrayList = null;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            WD wd2 = list.get(i10);
            int leafChildrenSize = ((AbstractC0532Bw) wd2).A00;
            if (leafChildrenSize == AbstractC0532Bw.A0s) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = wd2.A00.A00;
                UUID uuidA03 = CE.A03(bArr);
                int leafChildrenSize2 = A0Y[3].length();
                if (leafChildrenSize2 != 6) {
                    throw new RuntimeException();
                }
                A0Y[7] = "tzO";
                if (uuidA03 == null) {
                    Log.w(A0A(128, 22, 24), A0A(437, 42, 58));
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidA03, A0A(696, 9, 23), bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    private C2 A06(SparseArray<C2> sparseArray, int i10) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return (C2) HD.A01(sparseArray.get(i10));
    }

    public static C8 A07(SparseArray<C8> sparseArray) {
        C8 c10 = null;
        long trunOffset = Long.MAX_VALUE;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            C8 c8ValueAt = sparseArray.valueAt(i10);
            int i11 = c8ValueAt.A02;
            if (A0Y[1].length() == 5) {
                throw new RuntimeException();
            }
            A0Y[0] = "VXm0n";
            if (i11 != c8ValueAt.A07.A02) {
                long nextTrackRunOffset = c8ValueAt.A07.A0G[c8ValueAt.A02];
                if (nextTrackRunOffset < trunOffset) {
                    c10 = c8ValueAt;
                    trunOffset = nextTrackRunOffset;
                }
            }
        }
        return c10;
    }

    @Nullable
    public static C8 A08(SparseArray<C8> sparseArray, int i10) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        return sparseArray.get(i10);
    }

    private void A0B() {
        this.A02 = 0;
        this.A00 = 0;
    }

    private void A0C() {
        if (this.A0I == null) {
            this.A0I = new InterfaceC0523Bh[2];
            int i10 = 0;
            InterfaceC0523Bh interfaceC0523Bh = this.A0M;
            if (interfaceC0523Bh != null) {
                int emsgTrackOutputCount = 0 + 1;
                this.A0I[0] = interfaceC0523Bh;
                i10 = emsgTrackOutputCount;
            }
            int emsgTrackOutputCount2 = this.A0J;
            if ((emsgTrackOutputCount2 & 4) != 0) {
                this.A0I[i10] = this.A0C.AFc(this.A0K.size(), 4);
                i10++;
            }
            this.A0I = (InterfaceC0523Bh[]) Arrays.copyOf(this.A0I, i10);
            for (InterfaceC0523Bh interfaceC0523Bh2 : this.A0I) {
                interfaceC0523Bh2.A5X(A0b);
            }
        }
        InterfaceC0523Bh[] interfaceC0523BhArr = this.A0H;
        if (A0Y[6].length() == 17) {
            throw new RuntimeException();
        }
        A0Y[3] = "8HQd7O";
        if (interfaceC0523BhArr == null) {
            this.A0H = new InterfaceC0523Bh[this.A0V.size()];
            for (int i11 = 0; i11 < i; i11++) {
                BX bx = this.A0C;
                int i12 = this.A0K.size();
                InterfaceC0523Bh output = bx.AFc(i12 + 1 + i11, 3);
                output.A5X(this.A0V.get(i11));
                this.A0H[i11] = output;
            }
        }
    }

    private void A0E(long j10) {
        while (!this.A0U.isEmpty()) {
            C7 c7RemoveFirst = this.A0U.removeFirst();
            this.A03 -= c7RemoveFirst.A00;
            long jA06 = j10 + c7RemoveFirst.A01;
            C0667Ho c0667Ho = this.A0S;
            if (c0667Ho != null) {
                jA06 = c0667Ho.A06(jA06);
            }
            InterfaceC0523Bh[] interfaceC0523BhArr = this.A0I;
            if (A0Y[7].length() != 3) {
                throw new RuntimeException();
            }
            A0Y[7] = "ltl";
            for (InterfaceC0523Bh interfaceC0523Bh : interfaceC0523BhArr) {
                interfaceC0523Bh.AEY(jA06, 1, c7RemoveFirst.A00, this.A03, null);
            }
        }
    }

    private void A0F(long j10) throws C9Y {
        while (!this.A0T.isEmpty() && this.A0T.peek().A00 == j10) {
            A0I(this.A0T.pop());
        }
        A0B();
    }

    private void A0G(BW bw) throws InterruptedException, IOException {
        int i10 = ((int) this.A07) - this.A00;
        C0655Hc c0655Hc = this.A0E;
        if (c0655Hc != null) {
            bw.readFully(c0655Hc.A00, 8, i10);
            int atomPayloadSize = this.A01;
            A0O(new WD(atomPayloadSize, this.A0E), bw.A7P());
        } else {
            bw.AFJ(i10);
        }
        A0F(bw.A7P());
        String[] strArr = A0Y;
        String str = strArr[2];
        String str2 = strArr[4];
        int atomPayloadSize2 = str.length();
        if (atomPayloadSize2 != str2.length()) {
            throw new RuntimeException();
        }
        A0Y[1] = "jmSEpbOdW733bHBoDHkBty1cmj";
    }

    private void A0H(BW bw) throws InterruptedException, IOException {
        C8 c8ValueAt = null;
        long j10 = Long.MAX_VALUE;
        int size = this.A0K.size();
        for (int i10 = 0; i10 < size; i10++) {
            C8 nextTrackBundle = this.A0K.valueAt(i10);
            CJ cj = nextTrackBundle.A07;
            if (cj.A0B && cj.A04 < j10) {
                j10 = cj.A04;
                c8ValueAt = this.A0K.valueAt(i10);
            }
        }
        if (c8ValueAt == null) {
            this.A02 = 3;
            return;
        }
        int iA7P = (int) (j10 - bw.A7P());
        if (iA7P >= 0) {
            bw.AFJ(iA7P);
            c8ValueAt.A07.A04(bw);
            return;
        }
        throw new C9Y(A0A(307, 39, 39));
    }

    private void A0I(WE we2) throws C9Y {
        if (((AbstractC0532Bw) we2).A00 == AbstractC0532Bw.A0k) {
            A0K(we2);
            return;
        }
        int i10 = ((AbstractC0532Bw) we2).A00;
        int i11 = AbstractC0532Bw.A0j;
        String[] strArr = A0Y;
        if (strArr[2].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        A0Y[6] = "QeKmRdkmErMZReeQj8";
        if (i10 == i11) {
            A0J(we2);
            return;
        }
        if (this.A0T.isEmpty()) {
            return;
        }
        WE wePeek = this.A0T.peek();
        if (A0Y[6].length() != 17) {
            A0Y[1] = "g8UpS1NyodMZ5eBXtPatKQwsoR";
            wePeek.A08(we2);
        } else {
            A0Y[5] = "mkv5is6F5Mu6y6USr0b4mkDGodGLaqlp";
            wePeek.A08(we2);
        }
    }

    private void A0J(WE we2) throws C9Y {
        DrmInitData drmInitDataA05;
        A0L(we2, this.A0K, this.A0J, this.A0W);
        if (this.A0L != null) {
            drmInitDataA05 = null;
        } else {
            List<WD> list = we2.A02;
            int trackCount = A0Y[3].length();
            if (trackCount != 6) {
                throw new RuntimeException();
            }
            String[] strArr = A0Y;
            strArr[2] = "YTpzURZBrt0";
            strArr[4] = "jDJUPBNch9x";
            drmInitDataA05 = A05(list);
        }
        if (drmInitDataA05 != null) {
            int i10 = this.A0K.size();
            for (int trackCount2 = 0; trackCount2 < i10; trackCount2++) {
                this.A0K.valueAt(trackCount2).A06(drmInitDataA05);
            }
        }
        if (this.A0A != -9223372036854775807L) {
            int size = this.A0K.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.A0K.valueAt(i11).A05(this.A0A);
            }
            this.A0A = -9223372036854775807L;
        }
    }

    public static void A0L(WE we2, SparseArray<C8> sparseArray, int i10, byte[] bArr) throws C9Y {
        int size = we2.A01.size();
        for (int i11 = 0; i11 < size; i11++) {
            WE child = we2.A01.get(i11);
            int i12 = ((AbstractC0532Bw) child).A00;
            int moofContainerChildrenSize = AbstractC0532Bw.A1L;
            if (i12 == moofContainerChildrenSize) {
                A0M(child, sparseArray, i10, bArr);
            }
        }
    }

    public static void A0N(WE we2, C8 c10, long j10, int totalSampleCount) {
        int i10 = 0;
        int i11 = 0;
        List<WD> list = we2.A02;
        int size = list.size();
        for (int trunSampleCount = 0; trunSampleCount < size; trunSampleCount++) {
            WD wd2 = list.get(trunSampleCount);
            if (((AbstractC0532Bw) wd2).A00 == AbstractC0532Bw.A1O) {
                C0655Hc trunData = wd2.A00;
                trunData.A0Y(12);
                int iA0H = trunData.A0H();
                if (iA0H > 0) {
                    i11 += iA0H;
                    i10++;
                }
            }
        }
        c10.A02 = 0;
        c10.A00 = 0;
        c10.A01 = 0;
        c10.A07.A03(i10, i11);
        int i12 = 0;
        int trunStartPosition = 0;
        for (int i13 = 0; i13 < size; i13++) {
            WD wd3 = list.get(i13);
            int trunIndex = ((AbstractC0532Bw) wd3).A00;
            if (trunIndex == AbstractC0532Bw.A1O) {
                trunStartPosition = A00(c10, i12, j10, totalSampleCount, wd3.A00, trunStartPosition);
                i12++;
            }
        }
    }

    private void A0O(WD wd2, long j10) throws C9Y {
        if (!this.A0T.isEmpty()) {
            this.A0T.peek().A09(wd2);
            return;
        }
        if (((AbstractC0532Bw) wd2).A00 == AbstractC0532Bw.A13) {
            Pair<Long, WZ> pairA04 = A04(wd2.A00, j10);
            this.A0B = ((Long) pairA04.first).longValue();
            this.A0C.AEd((InterfaceC0520Be) pairA04.second);
            this.A0F = true;
            return;
        }
        if (((AbstractC0532Bw) wd2).A00 != AbstractC0532Bw.A0Q) {
            return;
        }
        A0Q(wd2.A00);
    }

    private void A0Q(C0655Hc c0655Hc) {
        InterfaceC0523Bh[] interfaceC0523BhArr = this.A0I;
        if (interfaceC0523BhArr == null || interfaceC0523BhArr.length == 0) {
            return;
        }
        c0655Hc.A0Y(12);
        int sampleSize = c0655Hc.A04();
        c0655Hc.A0Q();
        c0655Hc.A0Q();
        long jA0M = c0655Hc.A0M();
        long timescale = c0655Hc.A0M();
        long jA0F = C0671Hs.A0F(timescale, 1000000L, jA0M);
        for (InterfaceC0523Bh interfaceC0523Bh : this.A0I) {
            c0655Hc.A0Y(12);
            interfaceC0523Bh.AEX(c0655Hc, sampleSize);
        }
        long j10 = this.A0B;
        if (j10 != -9223372036854775807L) {
            long jA06 = j10 + jA0F;
            C0667Ho c0667Ho = this.A0S;
            if (c0667Ho != null) {
                jA06 = c0667Ho.A06(jA06);
            }
            for (InterfaceC0523Bh interfaceC0523Bh2 : this.A0I) {
                interfaceC0523Bh2.AEY(jA06, 1, sampleSize, 0, null);
            }
            return;
        }
        this.A0U.addLast(new C7(jA0F, sampleSize));
        this.A03 += sampleSize;
    }

    public static void A0R(C0655Hc c0655Hc, int i10, CJ cj) throws C9Y {
        c0655Hc.A0Y(i10 + 8);
        int fullAtom = c0655Hc.A08();
        int flags = AbstractC0532Bw.A00(fullAtom);
        int fullAtom2 = flags & 1;
        if (fullAtom2 == 0) {
            int fullAtom3 = flags & 2;
            boolean z10 = fullAtom3 != 0;
            int sampleCount = c0655Hc.A0H();
            int fullAtom4 = cj.A00;
            if (sampleCount == fullAtom4) {
                Arrays.fill(cj.A0H, 0, sampleCount, z10);
                int fullAtom5 = c0655Hc.A04();
                cj.A02(fullAtom5);
                cj.A05(c0655Hc);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(A0A(290, 17, 20));
            sb2.append(sampleCount);
            sb2.append(A0A(0, 2, 62));
            int fullAtom6 = cj.A00;
            sb2.append(fullAtom6);
            throw new C9Y(sb2.toString());
        }
        throw new C9Y(A0A(381, 56, 66));
    }

    public static void A0S(C0655Hc c0655Hc, CJ cj) throws C9Y {
        c0655Hc.A0Y(8);
        int flags = c0655Hc.A08();
        int fullAtom = AbstractC0532Bw.A00(flags) & 1;
        if (fullAtom == 1) {
            c0655Hc.A0Z(8);
        }
        int iA0H = c0655Hc.A0H();
        if (iA0H == 1) {
            int entryCount = AbstractC0532Bw.A01(flags);
            cj.A04 += entryCount == 0 ? c0655Hc.A0M() : c0655Hc.A0N();
        } else {
            throw new C9Y(A0A(552, 29, 63) + iA0H);
        }
    }

    public static void A0T(C0655Hc c0655Hc, CJ cj) throws C9Y {
        A0R(c0655Hc, 0, cj);
    }

    public static void A0U(C0655Hc c0655Hc, CJ cj, byte[] bArr) throws C9Y {
        c0655Hc.A0Y(8);
        c0655Hc.A0c(bArr, 0, 16);
        if (!Arrays.equals(bArr, A0c)) {
            return;
        }
        A0R(c0655Hc, 16, cj);
    }

    public static boolean A0W(int i10) {
        return i10 == AbstractC0532Bw.A0k || i10 == AbstractC0532Bw.A1M || i10 == AbstractC0532Bw.A0e || i10 == AbstractC0532Bw.A0i || i10 == AbstractC0532Bw.A17 || i10 == AbstractC0532Bw.A0j || i10 == AbstractC0532Bw.A1L || i10 == AbstractC0532Bw.A0n || i10 == AbstractC0532Bw.A0O;
    }

    public static boolean A0X(int i10) {
        if (i10 != AbstractC0532Bw.A0W && i10 != AbstractC0532Bw.A0d && i10 != AbstractC0532Bw.A0o && i10 != AbstractC0532Bw.A13 && i10 != AbstractC0532Bw.A1B) {
            int i11 = AbstractC0532Bw.A1I;
            if (A0Y[6].length() != 17) {
                A0Y[0] = "0bfDB";
                if (i10 != i11 && i10 != AbstractC0532Bw.A1J && i10 != AbstractC0532Bw.A1K && i10 != AbstractC0532Bw.A1N && i10 != AbstractC0532Bw.A1O && i10 != AbstractC0532Bw.A0s && i10 != AbstractC0532Bw.A0v) {
                    int i12 = AbstractC0532Bw.A0u;
                    if (A0Y[1].length() != 5) {
                        A0Y[5] = "GM1eDi9JpLsxcWxFcWWsCjSZthCJdr4f";
                        if (i10 != i12 && i10 != AbstractC0532Bw.A11 && i10 != AbstractC0532Bw.A1R && i10 != AbstractC0532Bw.A0y && i10 != AbstractC0532Bw.A12 && i10 != AbstractC0532Bw.A0P) {
                            int i13 = AbstractC0532Bw.A0g;
                            if (A0Y[3].length() == 6) {
                                A0Y[7] = "Eu3";
                                if (i10 != i13 && i10 != AbstractC0532Bw.A0Q) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x007c, code lost:
    
        if (r2 >= r8) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007e, code lost:
    
        r2 = r11.A7P() - ((long) r10.A00);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008a, code lost:
    
        if (r10.A01 != com.facebook.ads.redexgen.X.AbstractC0532Bw.A0j) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008c, code lost:
    
        r9 = r10.A0K.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0093, code lost:
    
        if (r8 >= r9) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        r0 = r10.A0K.valueAt(r8).A07;
        r0.A03 = r2;
        r0.A04 = r2;
        r0.A05 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00af, code lost:
    
        if (com.facebook.ads.redexgen.X.W8.A0Y[3].length() == 6) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b1, code lost:
    
        r7 = com.facebook.ads.redexgen.X.W8.A0Y;
        r7[2] = "tKeeSnEBB5V";
        r7[4] = "1ppH9MP2kpM";
        r8 = r8 + 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00c0, code lost:
    
        com.facebook.ads.redexgen.X.W8.A0Y[0] = "GrBVN";
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d4, code lost:
    
        if (r2 >= r8) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x012c, code lost:
    
        if (r10.A01 != com.facebook.ads.redexgen.X.AbstractC0532Bw.A0c) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x012e, code lost:
    
        r10.A0D = null;
        r10.A09 = r10.A07 + r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0137, code lost:
    
        if (r10.A0F != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0139, code lost:
    
        r10.A0C.AEd(new com.facebook.ads.redexgen.X.WU(r10.A08, r2));
        r10.A0F = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0147, code lost:
    
        r10.A02 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x014a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0159, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A0A(2, 48, androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes.ACCENT_BORDER_CALLOUT_1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0163, code lost:
    
        if (A0X(r10.A01) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0165, code lost:
    
        r3 = r10.A00;
        r2 = com.facebook.ads.redexgen.X.W8.A0Y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0177, code lost:
    
        if (r2[2].length() == r2[4].length()) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x017f, code lost:
    
        com.facebook.ads.redexgen.X.W8.A0Y[7] = "6Yw";
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0186, code lost:
    
        if (r3 != 8) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0188, code lost:
    
        r2 = r10.A07;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x018c, code lost:
    
        if (r2 > 2147483647L) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x018e, code lost:
    
        r10.A0E = new com.facebook.ads.redexgen.X.C0655Hc((int) r2);
        java.lang.System.arraycopy(r10.A0O.A00, 0, r10.A0E.A00, 0, 8);
        r10.A02 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01a8, code lost:
    
        if (r10.A07 > 2147483647L) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01aa, code lost:
    
        r10.A0E = null;
        r10.A02 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01b5, code lost:
    
        if (A0W(r10.A01) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01b7, code lost:
    
        r5 = (r11.A7P() + r10.A07) - 8;
        r10.A0T.push(new com.facebook.ads.redexgen.X.WE(r10.A01, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01d4, code lost:
    
        if (r10.A07 != r10.A00) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01d6, code lost:
    
        A0F(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01d9, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01da, code lost:
    
        A0B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01ed, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A0A(241, 49, 53));
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01fd, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A0A(190, 51, 24));
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x020c, code lost:
    
        throw new com.facebook.ads.redexgen.X.C9Y(A0A(479, 53, 2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean A0Y(com.facebook.ads.redexgen.X.BW r11) throws java.lang.InterruptedException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.X.W8.A0Y(com.facebook.ads.redexgen.X.BW):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0109 A[PHI: r0 r1 r5 r7 r8
  0x0109: PHI (r0v80 com.facebook.ads.redexgen.X.Ho) = (r0v9 com.facebook.ads.redexgen.X.Ho), (r0v84 com.facebook.ads.redexgen.X.Ho) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0109: PHI (r1v6 long) = (r1v4 long), (r1v10 long) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0109: PHI (r5v3 com.facebook.ads.redexgen.X.CH) = (r5v0 com.facebook.ads.redexgen.X.CH), (r5v4 com.facebook.ads.redexgen.X.CH) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0109: PHI (r7v3 com.facebook.ads.redexgen.X.Bh) = (r7v0 com.facebook.ads.redexgen.X.Bh), (r7v4 com.facebook.ads.redexgen.X.Bh) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0109: PHI (r8v3 int) = (r8v0 int), (r8v4 int) binds: [B:62:0x020e, B:36:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x018a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0193  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ee  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean A0Z(BW bw) throws InterruptedException, IOException {
        CH ch2;
        InterfaceC0523Bh interfaceC0523Bh;
        int i10;
        long jA00;
        C0667Ho c0667Ho;
        CI ciA00;
        boolean z10;
        int iAEW;
        int i11 = 4;
        int i12 = 1;
        int i13 = 0;
        if (this.A02 == 3) {
            if (this.A0D == null) {
                C8 c8A07 = A07(this.A0K);
                if (c8A07 == null) {
                    int iA7P = (int) (this.A09 - bw.A7P());
                    if (iA7P >= 0) {
                        bw.AFJ(iA7P);
                        A0B();
                        return false;
                    }
                    throw new C9Y(A0A(346, 35, 56));
                }
                int iA7P2 = (int) (c8A07.A07.A0G[c8A07.A02] - bw.A7P());
                if (iA7P2 < 0) {
                    Log.w(A0A(128, 22, 24), A0A(ShapeTypes.FLOW_CHART_EXTRACT, 40, 46));
                    iA7P2 = 0;
                }
                bw.AFJ(iA7P2);
                if (A0Y[6].length() == 17) {
                    throw new RuntimeException();
                }
                A0Y[3] = "TF0FBE";
                this.A0D = c8A07;
            }
            this.A06 = this.A0D.A07.A0D[this.A0D.A01];
            if (this.A0D.A01 < this.A0D.A03) {
                bw.AFJ(this.A06);
                this.A0D.A01();
                if (!this.A0D.A08()) {
                    this.A0D = null;
                }
                this.A02 = 3;
                return true;
            }
            if (this.A0D.A05.A02 == 1) {
                this.A06 -= 8;
                bw.AFJ(8);
            }
            this.A04 = this.A0D.A03();
            this.A06 += this.A04;
            this.A02 = 4;
            this.A05 = 0;
        }
        CJ cj = this.A0D.A07;
        C8 c10 = this.A0D;
        String[] strArr = A0Y;
        if (strArr[2].length() != strArr[4].length()) {
            A0Y[7] = "Pqi";
            ch2 = c10.A05;
            interfaceC0523Bh = this.A0D.A06;
            i10 = this.A0D.A01;
            jA00 = cj.A00(i10) * 1000;
            c0667Ho = this.A0S;
            if (c0667Ho != null) {
                jA00 = c0667Ho.A06(jA00);
            }
        } else {
            A0Y[0] = "M6XHB";
            ch2 = c10.A05;
            interfaceC0523Bh = this.A0D.A06;
            i10 = this.A0D.A01;
            jA00 = cj.A00(i10) * 1000;
            c0667Ho = this.A0S;
            if (c0667Ho != null) {
                jA00 = c0667Ho.A06(jA00);
            }
        }
        if (ch2.A01 == 0) {
            while (true) {
                int i14 = this.A04;
                int i15 = this.A06;
                if (i14 >= i15) {
                    break;
                }
                this.A04 += interfaceC0523Bh.AEW(bw, i15 - i14, false);
            }
        } else {
            byte[] bArr = this.A0Q.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i16 = ch2.A01 + 1;
            int i17 = 4 - ch2.A01;
            while (this.A04 < this.A06) {
                int i18 = this.A05;
                if (A0Y[1].length() != 5) {
                    String[] strArr2 = A0Y;
                    strArr2[2] = "oY9Cfc6NZLH";
                    strArr2[4] = "IHvoiGll8tT";
                    if (i18 == 0) {
                        bw.readFully(bArr, i17, i16);
                        this.A0Q.A0Y(i13);
                        this.A05 = this.A0Q.A0H() - i12;
                        this.A0R.A0Y(i13);
                        interfaceC0523Bh.AEX(this.A0R, i11);
                        interfaceC0523Bh.AEX(this.A0Q, i12);
                        if (this.A0H.length > 0 || !HY.A0C(ch2.A07.A0O, bArr[i11])) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        this.A0G = z10;
                        this.A04 += 5;
                        this.A06 += i17;
                    } else {
                        if (this.A0G) {
                            this.A0P.A0W(i18);
                            bw.readFully(this.A0P.A00, i13, this.A05);
                            interfaceC0523Bh.AEX(this.A0P, this.A05);
                            iAEW = this.A05;
                            int iA02 = HY.A02(this.A0P.A00, this.A0P.A07());
                            this.A0P.A0Y(A0A(686, 10, 6).equals(ch2.A07.A0O) ? 1 : 0);
                            this.A0P.A0X(iA02);
                            C0604Fb.A03(jA00, this.A0P, this.A0H);
                        } else {
                            iAEW = interfaceC0523Bh.AEW(bw, i18, false);
                        }
                        this.A04 += iAEW;
                        this.A05 -= iAEW;
                        i11 = 4;
                        i12 = 1;
                        i13 = 0;
                    }
                } else if (i18 == 0) {
                    bw.readFully(bArr, i17, i16);
                    this.A0Q.A0Y(i13);
                    this.A05 = this.A0Q.A0H() - i12;
                    this.A0R.A0Y(i13);
                    interfaceC0523Bh.AEX(this.A0R, i11);
                    interfaceC0523Bh.AEX(this.A0Q, i12);
                    if (this.A0H.length > 0) {
                        z10 = false;
                    } else {
                        z10 = false;
                    }
                    this.A0G = z10;
                    this.A04 += 5;
                    this.A06 += i17;
                } else {
                    if (this.A0G) {
                        this.A0P.A0W(i18);
                        bw.readFully(this.A0P.A00, i13, this.A05);
                        interfaceC0523Bh.AEX(this.A0P, this.A05);
                        iAEW = this.A05;
                        int iA03 = HY.A02(this.A0P.A00, this.A0P.A07());
                        this.A0P.A0Y(A0A(686, 10, 6).equals(ch2.A07.A0O) ? 1 : 0);
                        this.A0P.A0X(iA03);
                        C0604Fb.A03(jA00, this.A0P, this.A0H);
                    } else {
                        iAEW = interfaceC0523Bh.AEW(bw, i18, false);
                    }
                    this.A04 += iAEW;
                    this.A05 -= iAEW;
                    i11 = 4;
                    i12 = 1;
                    i13 = 0;
                }
            }
        }
        boolean z11 = cj.A0I[i10];
        C0522Bg c0522Bg = null;
        int i19 = z11;
        if (cj.A0A) {
            int i20 = (z11 ? 1 : 0) | 1073741824;
            if (cj.A08 != null) {
                ciA00 = cj.A08;
            } else {
                ciA00 = ch2.A00(cj.A07.A02);
            }
            c0522Bg = ciA00.A01;
            i19 = i20;
        }
        interfaceC0523Bh.AEY(jA00, i19, this.A06, 0, c0522Bg);
        A0E(jA00);
        if (!this.A0D.A08()) {
            this.A0D = null;
        }
        this.A02 = 3;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A0C = bx;
        CH ch2 = this.A0N;
        if (ch2 != null) {
            C8 c10 = new C8(bx.AFc(0, ch2.A03));
            c10.A07(this.A0N, new C2(0, 0, 0, 0));
            this.A0K.put(0, c10);
            A0C();
            this.A0C.A5G();
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        while (true) {
            int i10 = this.A02;
            if (A0Y[6].length() == 17) {
                throw new RuntimeException();
            }
            A0Y[6] = "Adcvl3OLLWBEEjCvRjB7l1tHvWvuGk";
            if (i10 != 0) {
                if (i10 == 1) {
                    A0G(bw);
                } else if (i10 != 2) {
                    if (A0Z(bw)) {
                        return 0;
                    }
                } else {
                    A0H(bw);
                }
            } else if (!A0Y(bw)) {
                return -1;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        int size = this.A0K.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.A0K.valueAt(i10).A04();
        }
        this.A0U.clear();
        this.A03 = 0;
        this.A0A = j11;
        this.A0T.clear();
        A0B();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        return CF.A03(bw);
    }
}
