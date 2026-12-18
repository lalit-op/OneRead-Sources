package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class IE implements Runnable {
    public final /* synthetic */ C0507Ap A00;
    public final /* synthetic */ IF A01;

    public IE(IF r3, C0507Ap c0507Ap) {
        this.A01 = r3;
        this.A00 = c0507Ap;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A00();
            this.A01.A01.ACx(this.A00);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
