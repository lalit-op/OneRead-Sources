package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class N1 implements Runnable {
    public final /* synthetic */ N2 A00;
    public final /* synthetic */ N3 A01;

    public N1(N2 n5, N3 n10) {
        this.A00 = n5;
        this.A01 = n10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A01.AAF();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
