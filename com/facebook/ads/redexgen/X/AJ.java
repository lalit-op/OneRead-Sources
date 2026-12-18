package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class AJ implements Runnable {
    public final /* synthetic */ AL A00;
    public final /* synthetic */ C0507Ap A01;

    public AJ(AL al, C0507Ap c0507Ap) {
        this.A00 = al;
        this.A01 = c0507Ap;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A01.A00();
            this.A00.A01.AAH(this.A01);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
