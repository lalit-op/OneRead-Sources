package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9o, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C04819o {
    public static final C04819o A01 = new C04819o(0);
    public final int A00;

    public C04819o(int i10) {
        this.A00 = i10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.A00 == ((C04819o) obj).A00;
    }

    public final int hashCode() {
        return this.A00;
    }
}
