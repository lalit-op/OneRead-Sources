package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7M, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7M {
    public static final AtomicReference<C1058Xb> A00 = new AtomicReference<>();

    @Nullable
    public static C1058Xb A00() {
        return A00.get();
    }

    public static void A01(C1058Xb c1058Xb) {
        if (c1058Xb == null) {
            return;
        }
        A00.compareAndSet(null, c1058Xb);
    }
}
