package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0708Jg {

    @Nullable
    public final C8A A00;
    public final EnumC0707Jf A01;

    @Nullable
    public final String A02;

    public C0708Jg(EnumC0707Jf enumC0707Jf) {
        this(enumC0707Jf, null, null);
    }

    public C0708Jg(EnumC0707Jf enumC0707Jf, @Nullable C8A c8a, @Nullable String str) {
        this.A01 = enumC0707Jf;
        this.A00 = c8a;
        this.A02 = str;
    }

    @Nullable
    public C8A A00() {
        return this.A00;
    }

    public final EnumC0707Jf A01() {
        return this.A01;
    }

    @Nullable
    public final String A02() {
        return this.A02;
    }
}
