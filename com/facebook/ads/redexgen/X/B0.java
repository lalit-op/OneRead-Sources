package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class B0 implements Runnable {
    public final /* synthetic */ B2 A00;
    public final /* synthetic */ B3 A01;

    public B0(B2 b10, B3 b11) {
        this.A00 = b10;
        this.A01 = b11;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A01.AAo();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
