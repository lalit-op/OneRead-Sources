package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0830Oc {

    @Nullable
    public String A02;

    @Nullable
    public String A03;
    public final C1J A04;
    public final C1V A05;
    public final C1059Xc A06;
    public C1L A01 = C1L.A01(null);
    public int A00 = 1000;

    public C0830Oc(C1059Xc c1059Xc, C1J c1j, C1V c1v) {
        this.A06 = c1059Xc;
        this.A04 = c1j;
        this.A05 = c1v;
    }

    public final C0830Oc A07(int i10) {
        this.A00 = i10;
        return this;
    }

    public final C0830Oc A08(C1L c1l) {
        this.A01 = c1l;
        return this;
    }

    public final C0830Oc A09(String str) {
        this.A02 = str;
        return this;
    }

    public final C0830Oc A0A(String str) {
        this.A03 = str;
        return this;
    }

    public final C0832Oe A0B() {
        return new C0832Oe(this, null);
    }
}
