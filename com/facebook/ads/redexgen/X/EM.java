package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EM implements Runnable {
    public final /* synthetic */ BR A00;

    public EM(BR br) {
        this.A00 = br;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0G) {
                this.A00.A08.AAc(this.A00);
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
