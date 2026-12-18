package com.facebook.ads.redexgen.X;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class U2 implements InterfaceC0694Ir {
    public WeakReference<C0971Tp> A00;

    public U2(C0971Tp c0971Tp) {
        this.A00 = new WeakReference<>(c0971Tp);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0694Ir
    public final void ABx(boolean z10) {
        if (this.A00.get() != null) {
            this.A00.get().A1c(z10, false);
        }
    }
}
