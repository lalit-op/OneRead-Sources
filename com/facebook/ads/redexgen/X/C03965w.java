package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C03965w {
    public final long A00;
    public final EnumC03955v A01;
    public final String A02;
    public final boolean A03;

    public C03965w(String str, boolean z10, EnumC03955v enumC03955v) {
        this(str, z10, enumC03955v, System.currentTimeMillis());
    }

    public C03965w(String str, boolean z10, EnumC03955v enumC03955v, long j10) {
        this.A02 = str;
        this.A03 = z10;
        this.A01 = enumC03955v;
        this.A00 = j10;
    }

    public static C03965w A00() {
        return new C03965w("", true, EnumC03955v.A06, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC03955v A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
