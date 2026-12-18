package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1020Vo implements InterfaceC0536Cb {
    public static byte[] A06;
    public static String[] A07 = {"c0KpkRjZorNQD76", "v", "0d4inMg3wDkuo1aYYl0ssqqGC", "DDXERfdvXnPt4luj6e7N9DVUtx6ZaQcR", "MB0SdpAzdDPGS5LRihVQgeZ9YJgSZ4OW", "1ftUnjVA0zWQWzcI2VyXZGsvfHTse3XE", "DWX3euW52jSmR8J8g1ui9PfHl", "CNcDYli8yhj93EfpNTcuq0KbKbZRyRug"};
    public int A00;
    public int A01;
    public long A02;
    public boolean A03;
    public final List<C0544Cm> A04;
    public final InterfaceC0523Bh[] A05;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 85);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A06 = new byte[]{Field.AUTONUMOUT, Field.INCLUDEPICTURE, Field.INCLUDEPICTURE, Field.BARCODE, 60, Field.AUTONUM, Field.AUTONUMOUT, Field.FORMCHECKBOX, 60, Field.SECTIONPAGES, Field.SECTION, 2, Field.IMPORT, Field.TOA, Field.AUTONUMLGL, Field.FORMTEXT, Field.NOTEREF, Field.AUTONUMLGL, Field.FORMTEXT};
    }

    static {
        A01();
    }

    public C1020Vo(List<C0544Cm> list) {
        this.A04 = list;
        this.A05 = new InterfaceC0523Bh[list.size()];
    }

    private boolean A02(C0655Hc c0655Hc, int i10) {
        if (c0655Hc.A04() == 0) {
            return false;
        }
        if (c0655Hc.A0E() != i10) {
            this.A03 = false;
        }
        this.A00--;
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void A4B(C0655Hc c0655Hc) {
        if (this.A03) {
            if (this.A00 == 2 && !A02(c0655Hc, 32)) {
                return;
            }
            if (this.A00 == 1 && !A02(c0655Hc, 0)) {
                return;
            }
            int iA06 = c0655Hc.A06();
            if (A07[5].charAt(6) != 'V') {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[2] = "JHIe8W9CfwFDjJjaFpf1hCiFr";
            strArr[6] = "vBjglJY7hKXluELD1o7ad0wQv";
            int iA04 = c0655Hc.A04();
            for (InterfaceC0523Bh interfaceC0523Bh : this.A05) {
                c0655Hc.A0Y(iA06);
                interfaceC0523Bh.AEX(c0655Hc, iA04);
            }
            int dataPosition = this.A01;
            this.A01 = dataPosition + iA04;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void A4Y(BX bx, C0547Cp c0547Cp) {
        for (int i10 = 0; i10 < i; i10++) {
            C0544Cm c0544Cm = this.A04.get(i10);
            c0547Cp.A05();
            InterfaceC0523Bh output = bx.AFc(c0547Cp.A03(), 3);
            output.A5X(Format.A0A(c0547Cp.A04(), A00(0, 19, ShapeTypes.LEFT_RIGHT_RIBBON), null, -1, 0, Collections.singletonList(c0544Cm.A02), c0544Cm.A01, null));
            this.A05[i10] = output;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void ADM() {
        if (this.A03) {
            for (InterfaceC0523Bh interfaceC0523Bh : this.A05) {
                interfaceC0523Bh.AEY(this.A02, 1, this.A01, 0, null);
            }
            this.A03 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void ADN(long j10, boolean z10) {
        if (!z10) {
            return;
        }
        this.A03 = true;
        this.A02 = j10;
        this.A01 = 0;
        this.A00 = 2;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0536Cb
    public final void AEb() {
        this.A03 = false;
    }
}
