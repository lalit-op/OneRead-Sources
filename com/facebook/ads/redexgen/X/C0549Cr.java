package com.facebook.ads.redexgen.X;

import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0549Cr {
    public final int A00;
    public final long A01;

    public C0549Cr(int i10, long j10) {
        this.A00 = i10;
        this.A01 = j10;
    }

    public static C0549Cr A00(BW bw, C0655Hc c0655Hc) throws InterruptedException, IOException {
        bw.ADP(c0655Hc.A00, 0, 8);
        c0655Hc.A0Y(0);
        int iA08 = c0655Hc.A08();
        long size = c0655Hc.A0K();
        return new C0549Cr(iA08, size);
    }
}
