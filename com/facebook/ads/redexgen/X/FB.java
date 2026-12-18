package com.facebook.ads.redexgen.X;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FB extends AbstractC1154aM {
    public static byte[] A02;
    public static final String A03;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{122, Field.ADDRESSBLOCK, Field.DOCPROPERTY, 80, Field.AUTOTEXTLIST, Field.HYPERLINK, Field.NUMCHARS, Field.NOTEREF, Field.FORMDROPDOWN, Field.NUMCHARS, Field.FORMDROPDOWN, 76, Field.AUTOTEXTLIST, 82, Field.NUMCHARS, 80, Field.DOCPROPERTY, 82, Field.CONTROL, Field.NUMCHARS, Field.TOA, 78, 80, 6, Field.NUMCHARS, 43, Field.DDEAUTO, 41, 44};
    }

    static {
        A01();
        A03 = FB.class.getSimpleName();
    }

    public FB(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, Uri uri, Map<String, String> mExtraData, @Nullable C02590m c02590m, boolean z10) {
        super(c1059Xc, interfaceC0677Ia, str, c02590m, z10);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC02530f
    @Nullable
    public final EnumC02520e A0A() {
        try {
            KS.A09(new KS(), ((AbstractC02530f) this).A00, KT.A00(this.A00.getQueryParameter(A00(25, 4, 8))), ((AbstractC02530f) this).A02);
            return null;
        } catch (Exception unused) {
            String str = A00(0, 25, ShapeTypes.ACCENT_BORDER_CALLOUT_2) + this.A00.toString();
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
