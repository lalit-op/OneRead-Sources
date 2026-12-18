package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC1185b1 implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1184b0 A01;

    public RunnableC1185b1(C1184b0 c1184b0, int i10) {
        this.A01 = c1184b0;
        this.A00 = i10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (this.A01.A01) {
                this.A01.A04(this.A01.A05.A9v());
                this.A01.A04.postDelayed(this.A01.A09, this.A00);
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
