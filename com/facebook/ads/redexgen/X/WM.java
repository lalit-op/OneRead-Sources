package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WM extends AbstractC0524Bj {
    public static byte[] A05;
    public static String[] A06 = {"S6oix22WW3XrOL6PgcbxfAkEtHdPkPhf", "4OWz7hl1Zq8qyI8tM", "clV1g7mDIxTidmwZ1CuuG8s1lTi1VXAM", "4pPGx9", "ltKNubnfMHDxlo41G", "61sVTIAUswj0oFXzD6", "V6Pb0wOPN8cWCdQmqK9dHxyDUr6EkDd0", "qXRSabgl4tCI0bSRqPqCbhaUnodlSpfB"};
    public int A00;
    public int A01;
    public boolean A02;
    public final C0655Hc A03;
    public final C0655Hc A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Field.FORMCHECKBOX, 120, 117, 116, 126, Field.EQ, 119, 126, 99, 124, 112, 101, Field.EQ, 127, 126, 101, Field.EQ, 98, 100, 97, 97, 126, 99, 101, 116, 117, 43, Field.EQ, Field.FILLIN, 56, Field.AUTONUMLGL, Field.AUTONUMOUT, Field.USERADDRESS, 126, 48, Field.FILLIN, Field.GOTOBUTTON};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.AbstractC0524Bj
    public final void A0B(C0655Hc c0655Hc, long j10) throws C9Y {
        int iA0E = c0655Hc.A0E();
        long jA09 = j10 + (((long) c0655Hc.A09()) * 1000);
        if (iA0E == 0 && !this.A02) {
            C0655Hc c0655Hc2 = new C0655Hc(new byte[c0655Hc.A04()]);
            c0655Hc.A0c(c0655Hc2.A00, 0, c0655Hc.A04());
            C0673Hu c0673HuA00 = C0673Hu.A00(c0655Hc2);
            this.A01 = c0673HuA00.A02;
            super.A00.A5X(Format.A03(null, A00(28, 9, 110), null, -1, -1, c0673HuA00.A03, c0673HuA00.A01, -1.0f, c0673HuA00.A04, -1, c0673HuA00.A00, null));
            this.A02 = true;
            return;
        }
        if (iA0E == 1 && this.A02) {
            byte[] bArr = this.A03.A00;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i10 = 4 - this.A01;
            int i11 = 0;
            while (c0655Hc.A04() > 0) {
                c0655Hc.A0c(this.A03.A00, i10, this.A01);
                this.A03.A0Y(0);
                int iA0H = this.A03.A0H();
                this.A04.A0Y(0);
                super.A00.AEX(this.A04, 4);
                super.A00.AEX(c0655Hc, iA0H);
                i11 = i11 + 4 + iA0H;
            }
            super.A00.AEY(jA09, this.A00 != 1 ? 0 : 1, i11, 0, null);
        }
    }

    static {
        A01();
    }

    public WM(InterfaceC0523Bh interfaceC0523Bh) {
        super(interfaceC0523Bh);
        this.A04 = new C0655Hc(HY.A03);
        this.A03 = new C0655Hc(4);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0524Bj
    public final boolean A0C(C0655Hc c0655Hc) throws WN {
        int frameType = c0655Hc.A0E();
        int header = frameType >> 4;
        int i10 = header & 15;
        int i11 = frameType & 15;
        if (i11 == 7) {
            this.A00 = i10;
            if (A06[2].charAt(25) == 118) {
                throw new RuntimeException();
            }
            A06[5] = "9goNtADcrLhK1amHV7";
            return i10 != 5;
        }
        throw new WN(A00(0, 28, 46) + i11);
    }
}
