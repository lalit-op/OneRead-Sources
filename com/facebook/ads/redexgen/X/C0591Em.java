package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0591Em {

    @Nullable
    public C0591Em A00;

    @Nullable
    public GO A01;
    public boolean A02;
    public final long A03;
    public final long A04;

    public C0591Em(long j10, int i10) {
        this.A04 = j10;
        this.A03 = ((long) i10) + j10;
    }

    public final int A00(long j10) {
        return ((int) (j10 - this.A04)) + this.A01.A00;
    }

    public final C0591Em A01() {
        this.A01 = null;
        C0591Em c0591Em = this.A00;
        this.A00 = null;
        return c0591Em;
    }

    public final void A02(GO go, C0591Em c0591Em) {
        this.A01 = go;
        this.A00 = c0591Em;
        this.A02 = true;
    }
}
