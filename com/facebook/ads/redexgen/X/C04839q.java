package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9q, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C04839q {
    public final long A00;
    public final long A01;
    public static final C04839q A04 = new C04839q(0, 0);
    public static final C04839q A02 = new C04839q(Long.MAX_VALUE, Long.MAX_VALUE);
    public static final C04839q A06 = new C04839q(Long.MAX_VALUE, 0);
    public static final C04839q A05 = new C04839q(0, Long.MAX_VALUE);
    public static final C04839q A03 = A04;

    public C04839q(long j10, long j11) {
        HD.A03(j10 >= 0);
        HD.A03(j11 >= 0);
        this.A01 = j10;
        this.A00 = j11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C04839q c04839q = (C04839q) obj;
        return this.A01 == c04839q.A01 && this.A00 == c04839q.A00;
    }

    public final int hashCode() {
        return (((int) this.A01) * 31) + ((int) this.A00);
    }
}
