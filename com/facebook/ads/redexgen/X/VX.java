package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VX implements BV {
    public static byte[] A05;
    public static String[] A06 = {"4UYaWsXN1cGpTlRGsO1EVWVYv3mJMVWU", "hbK8JAe0mxfaYRX1PJWZwY", "A0tXjRJ", "osk77A0r9", "0YYQ7Ec", "0ahCLR5uyRlwKx93emwBc8GJDT750HRT", "YIO", "F1mMZvBQ8EiEftVGCLgPL0zcj9avMacR"};
    public static final BY A07;
    public int A00;
    public int A01;
    public BX A02;
    public InterfaceC0523Bh A03;
    public VW A04;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 98);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{Field.AUTONUMLGL, 78, Field.FORMDROPDOWN, Field.DOCPROPERTY, 80, 80, Field.AUTOTEXT, 82, Field.ADVANCE, Field.FILESIZE, Field.INCLUDETEXT, 0, Field.AUTOTEXT, 82, 0, Field.DOCPROPERTY, 78, 82, Field.FILESIZE, Field.INCLUDEPICTURE, Field.AUTOTEXT, Field.FORMCHECKBOX, 78, Field.TOA, Field.LISTNUM, Field.FILESIZE, Field.INCLUDETEXT, 0, Field.CONTROL, Field.SECTION, 86, 0, Field.NOTEREF, Field.FILESIZE, Field.SECTION, Field.INCLUDETEXT, Field.FILESIZE, 82, 14, Field.AUTONUMOUT, Field.NOTEREF, Field.IMPORT, 60, Field.SECTIONPAGES, 2, Field.FILESIZE, Field.AUTONUMOUT, 74};
    }

    static {
        A01();
        A07 = new VY();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void A8V(BX bx) {
        this.A02 = bx;
        this.A03 = bx.AFc(0, 1);
        this.A04 = null;
        bx.A5G();
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final int ADp(BW bw, C0518Bc c0518Bc) throws InterruptedException, IOException {
        if (this.A04 == null) {
            this.A04 = C0550Cs.A00(bw);
            VW vw = this.A04;
            if (vw != null) {
                this.A03.A5X(Format.A06(null, A00(39, 9, ShapeTypes.BORDER_CALLOUT_3), null, vw.A00(), Variant.VT_RESERVED, this.A04.A03(), this.A04.A04(), this.A04.A02(), null, null, 0, null));
                this.A00 = this.A04.A01();
            } else {
                throw new C9Y(A00(0, 39, ShapeTypes.LEFT_RIGHT_RIBBON));
            }
        }
        VW vw2 = this.A04;
        if (A06[0].charAt(24) != 'v') {
            throw new RuntimeException();
        }
        String[] strArr = A06;
        strArr[6] = "XBd";
        strArr[3] = "hS3DTCCH9";
        if (!vw2.A07()) {
            C0550Cs.A03(bw, this.A04);
            this.A02.AEd(this.A04);
        }
        int iAEW = this.A03.AEW(bw, Variant.VT_RESERVED - this.A01, true);
        if (iAEW != -1) {
            this.A01 += iAEW;
        }
        int i10 = this.A01 / this.A00;
        if (i10 > 0) {
            long jA05 = this.A04.A05(bw.A7P() - ((long) this.A01));
            int i11 = this.A00 * i10;
            this.A01 -= i11;
            this.A03.AEY(jA05, 1, i11, this.A01, null);
        }
        return iAEW == -1 ? -1 : 0;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final void AEc(long j10, long j11) {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.BV
    public final boolean AFL(BW bw) throws InterruptedException, IOException {
        return C0550Cs.A00(bw) != null;
    }
}
