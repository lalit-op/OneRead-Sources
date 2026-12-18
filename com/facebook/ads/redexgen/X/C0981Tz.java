package com.facebook.ads.redexgen.X;

import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0981Tz extends AbstractC02610o {
    public static byte[] A01;
    public final /* synthetic */ C0971Tp A00;

    static {
        A01();
    }

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 109);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{23, 42, 61, Field.GOTOBUTTON, Field.BARCODE, Field.DDEAUTO, -23, 42, Field.DDE, 60, -23, Field.AUTONUM, 42, Field.IMPORT, 42, 48, Field.DDEAUTO, 59, -23, 61, Field.EQ, Field.DDEAUTO, Field.GOTOBUTTON, 59, -23, 56, 64, Field.IMPORT, -23, Field.GOTOBUTTON, Field.AUTONUM, Field.SYMBOL, 59, Field.DDEAUTO, 60, 60, Field.GOTOBUTTON, 56, Field.IMPORT, 60, -9};
    }

    public C0981Tz(C0971Tp c0971Tp) {
        this.A00 = c0971Tp;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0B(C1139a7 c1139a7) {
        this.A00.A1T(c1139a7);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0C() {
        if (this.A00.A0G != null) {
            this.A00.A0G.AA4();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0D() {
        throw new IllegalStateException(A00(0, 41, 92));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0F(InterfaceC02600n interfaceC02600n) {
        if (this.A00.A0A != null) {
            this.A00.A0A.A0I();
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02610o
    public final void A0G(JA ja2) {
        this.A00.A11().A0E().A2b(LC.A01(this.A00.A00), ja2.A03().getErrorCode(), ja2.A04());
        if (this.A00.A0G != null) {
            this.A00.A0G.AAv(ja2);
        }
    }
}
