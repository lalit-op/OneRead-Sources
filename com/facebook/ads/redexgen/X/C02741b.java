package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1b, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02741b implements Serializable {
    public static final long serialVersionUID = 42;

    @Nullable
    public final String A00;

    @Nullable
    public final String A01;
    public final String A02;
    public final String A03;

    public C02741b(C02731a c02731a) {
        this.A02 = c02731a.A02;
        this.A03 = c02731a.A03;
        this.A01 = c02731a.A01;
        this.A00 = c02731a.A00;
    }

    @Nullable
    public final String A00() {
        return this.A00;
    }

    @Nullable
    public final String A01() {
        return this.A01;
    }

    public final String A02() {
        return this.A02;
    }
}
