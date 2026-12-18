package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import com.facebook.ads.internal.protocol.AdPlacementType;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0s, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02650s {
    public static InterfaceC02600n A00;

    @Nullable
    public final InterfaceC02600n A00(C1059Xc c1059Xc, AdPlacementType adPlacementType) {
        InterfaceC02600n interfaceC02600n = A00;
        if (interfaceC02600n != null) {
            return interfaceC02600n;
        }
        int i10 = C02640r.A00[adPlacementType.ordinal()];
        if (i10 == 1) {
            return new C1142aA();
        }
        if (i10 == 2) {
            return new C1141a9();
        }
        if (i10 == 3) {
            return new C1139a7(c1059Xc);
        }
        if (i10 == 4) {
            return new F9(c1059Xc);
        }
        if (i10 != 5) {
            return null;
        }
        return new F6();
    }
}
