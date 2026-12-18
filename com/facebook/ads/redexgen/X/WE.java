package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WE extends AbstractC0532Bw {
    public static byte[] A03;
    public final long A00;
    public final List<WE> A01;
    public final List<WD> A02;

    static {
        A05();
    }

    public static String A04(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 42);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A05() {
        A03 = new byte[]{12, Field.AUTOTEXT, Field.INCLUDEPICTURE, Field.SECTIONPAGES, Field.HYPERLINK, 77, Field.FILESIZE, Field.SECTIONPAGES, Field.TOA, Field.GREETINGLINE, Field.SHAPE, 22, 12, Field.AUTOTEXT, 3, 10, 14, 25, 10, Field.NUMCHARS, Field.DOCPROPERTY, Field.AUTOTEXT};
    }

    public WE(int i10, long j10) {
        super(i10);
        this.A00 = j10;
        this.A02 = new ArrayList();
        this.A01 = new ArrayList();
    }

    public final WE A06(int i10) {
        int size = this.A01.size();
        for (int i11 = 0; i11 < size; i11++) {
            WE we2 = this.A01.get(i11);
            int childrenSize = ((AbstractC0532Bw) we2).A00;
            if (childrenSize == i10) {
                return we2;
            }
        }
        return null;
    }

    public final WD A07(int i10) {
        int size = this.A02.size();
        for (int i11 = 0; i11 < size; i11++) {
            WD wd2 = this.A02.get(i11);
            int childrenSize = ((AbstractC0532Bw) wd2).A00;
            if (childrenSize == i10) {
                return wd2;
            }
        }
        return null;
    }

    public final void A08(WE we2) {
        this.A01.add(we2);
    }

    public final void A09(WD wd2) {
        this.A02.add(wd2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0532Bw
    public final String toString() {
        return AbstractC0532Bw.A02(super.A00) + A04(13, 9, 69) + Arrays.toString(this.A02.toArray()) + A04(0, 13, 6) + Arrays.toString(this.A01.toArray());
    }
}
