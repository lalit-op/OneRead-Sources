package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ux, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C1005Ux implements FR {
    public static final C1005Ux A01 = new C1005Ux();
    public final List<FQ> A00;

    public C1005Ux() {
        this.A00 = Collections.emptyList();
    }

    public C1005Ux(FQ fq) {
        this.A00 = Collections.singletonList(fq);
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final List<FQ> A6H(long j10) {
        return j10 >= 0 ? this.A00 : Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final long A6i(int i10) {
        HD.A03(i10 == 0);
        return 0L;
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A6j() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.FR
    public final int A7A(long j10) {
        return j10 < 0 ? 0 : -1;
    }
}
