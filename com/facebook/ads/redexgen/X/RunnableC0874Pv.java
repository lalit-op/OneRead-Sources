package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0874Pv implements Runnable {
    public final /* synthetic */ C0877Py A00;

    public RunnableC0874Pv(C0877Py c0877Py) {
        this.A00 = c0877Py;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A09();
            this.A00.A04.removeCallbacks(this);
            this.A00.A04.postDelayed(this, 250L);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
