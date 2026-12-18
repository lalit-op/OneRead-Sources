package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class LZ {

    @Nullable
    public static LZ A02;
    public final TL A00;
    public final C0751Lb A01;

    public LZ(C1059Xc c1059Xc, Executor executor, C8A c8a) {
        this.A01 = new C0751Lb(c1059Xc);
        this.A00 = new TL(executor, c8a, c1059Xc);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C1059Xc c1059Xc, Executor executor, C8A c8a) {
        if (!IK.A17(c1059Xc)) {
            return;
        }
        LZ lz = A02;
        if (lz == null) {
            A02 = new LZ(c1059Xc, executor, c8a);
            A02.A00();
        } else {
            lz.A02(c8a);
        }
    }

    private void A02(C8A c8a) {
        this.A00.A07(c8a);
    }
}
