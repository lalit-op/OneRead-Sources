package com.facebook.ads.redexgen.X;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1019Vl implements InterfaceC0536Cb {
    public static byte[] A0E;
    public static String[] A0F = {"NvpEV7R7ZS5uNQ5TFb57EvhjwIZCTQku", "DdUDSiCrGQUoEviiVingxcQFfwNbDa", "hetlnsRY2wqGSQpiRITV", "h6jp2Z", "H3YUjFwBN5I", "HDGGogJPAHFPfOUxVzLcmHcfpTDLo", "fvYnB4Gz7ZvwaQ8Y4EtF6ZMgsdzNJKEV", "DcduA0DmY9P8nwkm6XpLf73k0ckt"};
    public long A00;
    public long A01;
    public InterfaceC0523Bh A02;
    public Cg A03;
    public String A04;
    public boolean A05;
    public final C0543Ck A0B;
    public final boolean[] A0D = new boolean[3];
    public final C0540Ch A0A = new C0540Ch(32, 128);
    public final C0540Ch A08 = new C0540Ch(33, 128);
    public final C0540Ch A06 = new C0540Ch(34, 128);
    public final C0540Ch A07 = new C0540Ch(39, 128);
    public final C0540Ch A09 = new C0540Ch(40, 128);
    public final C0655Hc A0C = new C0655Hc();

    public static String A01(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 41);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        String[] strArr = A0F;
        if (strArr[4].length() == strArr[2].length()) {
            throw new RuntimeException();
        }
        A0F[3] = "YNSDJ1";
        A0E = new byte[]{121, 3, 7, 4, 99, Field.ADVANCE, 80, Field.DOCPROPERTY, Field.ADVANCE, Field.INCLUDEPICTURE, 126, Field.FILESIZE, 78, Field.FORMDROPDOWN, Field.HTMLCONTROL, 78, Field.NOTEREF, Field.SHAPE, 78, Field.AUTOTEXT, 11, 74, Field.HYPERLINK, Field.HTMLCONTROL, 78, Field.NOTEREF, Field.SHAPE, 116, Field.AUTOTEXTLIST, 74, Field.SHAPE, Field.SECTIONPAGES, Field.INCLUDETEXT, 116, Field.SECTIONPAGES, Field.AUTOTEXT, Field.NOTEREF, 11, Field.ADDRESSBLOCK, 74, Field.FORMCHECKBOX, Field.GREETINGLINE, 78, 17, 11, 78, Field.ADDIN, Field.BIDIOUTLINE, Field.ADDRESSBLOCK, Field.CONTROL, 23, 80, Field.ADDRESSBLOCK, 78, Field.HTMLCONTROL};
    }

    static {
        A02();
    }

    public C1019Vl(C0543Ck c0543Ck) {
        this.A0B = c0543Ck;
    }

    public static Format A00(String str, C0540Ch c0540Ch, C0540Ch c0540Ch2, C0540Ch c0540Ch3) {
        byte[] bArr = new byte[c0540Ch.A00 + c0540Ch2.A00 + c0540Ch3.A00];
        System.arraycopy(c0540Ch.A01, 0, bArr, 0, c0540Ch.A00);
        System.arraycopy(c0540Ch2.A01, 0, bArr, c0540Ch.A00, c0540Ch2.A00);
        System.arraycopy(c0540Ch3.A01, 0, bArr, c0540Ch.A00 + c0540Ch2.A00, c0540Ch3.A00);
        C0656Hd c0656Hd = new C0656Hd(c0540Ch2.A01, 0, c0540Ch2.A00);
        c0656Hd.A07(44);
        int i10 = c0656Hd.A05(3);
        c0656Hd.A06();
        c0656Hd.A07(88);
        c0656Hd.A07(8);
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (c0656Hd.A0A()) {
                i11 += 89;
            }
            if (c0656Hd.A0A()) {
                i11 += 8;
            }
        }
        c0656Hd.A07(i11);
        if (i10 > 0) {
            c0656Hd.A07((8 - i10) * 2);
        }
        c0656Hd.A04();
        int chromaFormatIdc = c0656Hd.A04();
        if (chromaFormatIdc == 3) {
            c0656Hd.A06();
        }
        int picHeightInLumaSamples = c0656Hd.A04();
        int confWinLeftOffset = c0656Hd.A04();
        if (A0F[1].length() == 12) {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[4] = "a8PzOvYW3xW";
        strArr[2] = "i4yWj6LgSPQERWLdQfta";
        if (c0656Hd.A0A()) {
            int toSkip = c0656Hd.A04();
            int iA04 = c0656Hd.A04();
            int subHeightC = c0656Hd.A04();
            int iA05 = c0656Hd.A04();
            picHeightInLumaSamples -= (toSkip + iA04) * ((chromaFormatIdc == 1 || chromaFormatIdc == 2) ? 2 : 1);
            confWinLeftOffset -= (subHeightC + iA05) * (chromaFormatIdc == 1 ? 2 : 1);
        }
        c0656Hd.A04();
        c0656Hd.A04();
        int iA06 = c0656Hd.A04();
        for (int i13 = c0656Hd.A0A() ? 0 : i10; i13 <= i10; i13++) {
            c0656Hd.A04();
            c0656Hd.A04();
            c0656Hd.A04();
        }
        c0656Hd.A04();
        c0656Hd.A04();
        c0656Hd.A04();
        c0656Hd.A04();
        c0656Hd.A04();
        c0656Hd.A04();
        if (c0656Hd.A0A() && c0656Hd.A0A()) {
            A05(c0656Hd);
        }
        c0656Hd.A07(2);
        if (c0656Hd.A0A()) {
            c0656Hd.A07(8);
            c0656Hd.A04();
            c0656Hd.A04();
            c0656Hd.A06();
        }
        A06(c0656Hd);
        if (c0656Hd.A0A()) {
            for (int i14 = 0; i14 < c0656Hd.A04(); i14++) {
                c0656Hd.A07(iA06 + 4 + 1);
            }
        }
        c0656Hd.A07(2);
        float f10 = 1.0f;
        if (c0656Hd.A0A() && c0656Hd.A0A()) {
            int log2MaxPicOrderCntLsbMinus4 = c0656Hd.A05(8);
            if (log2MaxPicOrderCntLsbMinus4 == 255) {
                int iA07 = c0656Hd.A05(16);
                int iA08 = c0656Hd.A05(16);
                if (iA07 != 0 && iA08 != 0) {
                    f10 = iA07 / iA08;
                }
            } else {
                float[] fArr = HY.A04;
                String[] strArr2 = A0F;
                if (strArr2[4].length() == strArr2[2].length()) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A0F;
                strArr3[4] = "Mq8kmMTSiz0";
                strArr3[2] = "TBAE07oWZ5Khy7farxDr";
                if (log2MaxPicOrderCntLsbMinus4 < fArr.length) {
                    f10 = HY.A04[log2MaxPicOrderCntLsbMinus4];
                } else {
                    Log.w(A01(0, 10, 24), A01(10, 35, 2) + log2MaxPicOrderCntLsbMinus4);
                }
            }
        }
        List listSingletonList = Collections.singletonList(bArr);
        if (A0F[3].length() != 6) {
            String[] strArr4 = A0F;
            strArr4[7] = "REKIidOCsv4ptzsgivtfnGOww6JG";
            strArr4[5] = "T94vPaWVm7jdMSWQElc8luWGTOlSo";
            return Format.A03(str, A01(45, 10, 17), null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, listSingletonList, -1, f10, null);
        }
        String[] strArr5 = A0F;
        strArr5[7] = "W2GdBlThEFkhmpYhDIzNH9YY1BaI";
        strArr5[5] = "0yDCfDeoWht2juYgXJKTHBbNY9ana";
        return Format.A03(str, A01(45, 10, 17), null, -1, -1, picHeightInLumaSamples, confWinLeftOffset, -1.0f, listSingletonList, -1, f10, null);
    }

    private void A03(long j10, int i10, int i11, long j11) {
        if (this.A05) {
            this.A03.A02(j10, i10);
        } else {
            this.A0A.A04(i11);
            this.A08.A04(i11);
            this.A06.A04(i11);
            if (this.A0A.A03() && this.A08.A03() && this.A06.A03()) {
                this.A02.A5X(A00(this.A04, this.A0A, this.A08, this.A06));
                this.A05 = true;
            }
        }
        if (this.A07.A04(i11)) {
            C0540Ch c0540Ch = this.A07;
            if (A0F[1].length() == 12) {
                throw new RuntimeException();
            }
            A0F[3] = "Yba7mj";
            this.A0C.A0b(this.A07.A01, HY.A02(c0540Ch.A01, this.A07.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j11, this.A0C);
        }
        if (this.A09.A04(i11)) {
            this.A0C.A0b(this.A09.A01, HY.A02(this.A09.A01, this.A09.A00));
            this.A0C.A0Z(5);
            this.A0B.A02(j11, this.A0C);
        }
    }

    private void A04(long j10, int i10, int i11, long j11) {
        if (this.A05) {
            this.A03.A03(j10, i10, i11, j11);
        } else {
            this.A0A.A01(i11);
            this.A08.A01(i11);
            this.A06.A01(i11);
        }
        this.A07.A01(i11);
        this.A09.A01(i11);
    }

    public static void A05(C0656Hd c0656Hd) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                if (!c0656Hd.A0A()) {
                    c0656Hd.A04();
                } else {
                    int sizeId = i10 << 1;
                    int iMin = Math.min(64, 1 << (sizeId + 4));
                    if (i10 > 1) {
                        c0656Hd.A03();
                    }
                    for (int sizeId2 = 0; sizeId2 < iMin; sizeId2++) {
                        c0656Hd.A03();
                    }
                }
                int sizeId3 = 3;
                if (i10 != 3) {
                    sizeId3 = 1;
                }
                i11 += sizeId3;
            }
        }
    }

    public static void A06(C0656Hd c0656Hd) {
        int iA04 = c0656Hd.A04();
        boolean zA0A = false;
        int numNegativePics = 0;
        for (int stRpsIdx = 0; stRpsIdx < iA04; stRpsIdx++) {
            if (stRpsIdx != 0) {
                zA0A = c0656Hd.A0A();
            }
            if (zA0A) {
                c0656Hd.A06();
                c0656Hd.A04();
                for (int i10 = 0; i10 <= numNegativePics; i10++) {
                    if (c0656Hd.A0A()) {
                        c0656Hd.A06();
                    }
                }
            } else {
                int previousNumDeltaPocs = c0656Hd.A04();
                int iA05 = c0656Hd.A04();
                numNegativePics = previousNumDeltaPocs + iA05;
                for (int numShortTermRefPicSets = 0; numShortTermRefPicSets < previousNumDeltaPocs; numShortTermRefPicSets++) {
                    c0656Hd.A04();
                    c0656Hd.A06();
                }
                for (int numShortTermRefPicSets2 = 0; numShortTermRefPicSets2 < iA05; numShortTermRefPicSets2++) {
                    c0656Hd.A04();
                    c0656Hd.A06();
                }
            }
        }
    }

    private void A07(byte[] bArr, int i10, int i11) {
        if (this.A05) {
            this.A03.A04(bArr, i10, i11);
        } else {
            this.A0A.A02(bArr, i10, i11);
            this.A08.A02(bArr, i10, i11);
            this.A06.A02(bArr, i10, i11);
        }
        this.A07.A02(bArr, i10, i11);
        this.A09.A02(bArr, i10, i11);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void A4B(C0655Hc c0655Hc) {
        while (true) {
            int iA04 = c0655Hc.A04();
            if (A0F[1].length() == 12) {
                throw new RuntimeException();
            }
            String[] strArr = A0F;
            strArr[0] = "AvzYB124iDQiX3hdxqfkLksaQ25q0Ga1";
            strArr[6] = "Nv2bR4D3VQ28suo5ivBlL2099SuCEJEb";
            if (iA04 > 0) {
                int iA06 = c0655Hc.A06();
                int iA07 = c0655Hc.A07();
                byte[] bArr = c0655Hc.A00;
                long j10 = this.A01;
                int offset = c0655Hc.A04();
                this.A01 = j10 + ((long) offset);
                InterfaceC0523Bh interfaceC0523Bh = this.A02;
                int offset2 = c0655Hc.A04();
                interfaceC0523Bh.AEX(c0655Hc, offset2);
                while (iA06 < iA07) {
                    int iA05 = HY.A04(bArr, iA06, iA07, this.A0D);
                    if (iA05 == iA07) {
                        A07(bArr, iA06, iA07);
                        return;
                    }
                    int bytesWrittenPastPosition = HY.A00(bArr, iA05);
                    int i10 = iA05 - iA06;
                    if (i10 > 0) {
                        A07(bArr, iA06, iA05);
                    }
                    int i11 = iA07 - iA05;
                    long j11 = this.A01 - ((long) i11);
                    int offset3 = i10 < 0 ? -i10 : 0;
                    A03(j11, i11, offset3, this.A00);
                    long absolutePosition = this.A00;
                    A04(j11, i11, bytesWrittenPastPosition, absolutePosition);
                    iA06 = iA05 + 3;
                }
            } else {
                return;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void A4Y(BX bx, C0547Cp c0547Cp) {
        c0547Cp.A05();
        this.A04 = c0547Cp.A04();
        this.A02 = bx.AFc(c0547Cp.A03(), 2);
        this.A03 = new Cg(this.A02);
        this.A0B.A03(bx, c0547Cp);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void ADM() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void ADN(long j10, boolean z10) {
        this.A00 = j10;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void AEb() {
        HY.A0B(this.A0D);
        this.A0A.A00();
        this.A08.A00();
        this.A06.A00();
        this.A07.A00();
        this.A09.A00();
        this.A03.A01();
        this.A01 = 0L;
    }
}
