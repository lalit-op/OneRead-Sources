package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FC extends AbstractC1154aM {
    public static byte[] A02;
    public static String[] A03 = {"EO73VH", "Qgz5bq7vpM6wgaeZrwJ0N", "K0RixItTLV229tIQ9volfY9Fr2yfBG4Z", "0XJd0xzB9RaoqzSBbOWrwbmO5Qd7B1Hm", "", "cDFQfUnzrKwrnb1BC8KnyL9IHyRAK9fC", "Q7Q0M0vYffDRrtcuJmKxnq", "hygqtGcON2Cep"};
    public static final String A04;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 99);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {14, 41, Field.EQ, Field.AUTONUMOUT, Field.DDE, 44, -24, 60, Field.IMPORT, -24, Field.IMPORT, 56, Field.DDE, Field.AUTONUM, -24, Field.AUTONUMOUT, Field.EQ, Field.AUTONUM, Field.MACROBUTTON, -24, 61, 58, Field.AUTONUMOUT, 2, -24, -14, -17, -12, -15};
        if (A03[0].length() == 23) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[3] = "z2LBMWL3UZ6mgEOfq1wT6wdWGhdUBaxY";
        strArr[2] = "LNV6u0tAGiEAXpu6l5ZCQkq7c5KJBKxy";
        A02 = bArr;
    }

    static {
        A01();
        A04 = FC.class.getSimpleName();
    }

    public FC(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, Uri uri, Map<String, String> mExtraData, @Nullable C02590m c02590m, boolean z10) {
        super(c1059Xc, interfaceC0677Ia, str, c02590m, z10);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02530f
    @Nullable
    public final EnumC02520e A0A() {
        if (A0F(this.A00)) {
            return null;
        }
        try {
            KS.A0A(new KS(), ((AbstractC02530f) this).A00, KT.A00(this.A00.getQueryParameter(A00(25, 4, 35))), ((AbstractC02530f) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, 101) + this.A00.toString();
            return EnumC02520e.A02;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1154aM
    public final void A0D() {
        EnumC02520e enumC02520eA0A = null;
        if (((AbstractC1154aM) this).A02) {
            enumC02520eA0A = A0A();
        }
        A0E(this.A01, enumC02520eA0A);
    }
}
