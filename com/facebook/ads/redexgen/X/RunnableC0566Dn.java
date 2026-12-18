package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0566Dn implements Runnable {
    public final /* synthetic */ RunnableC0569Dq A00;

    public RunnableC0566Dn(RunnableC0569Dq runnableC0569Dq) {
        this.A00 = runnableC0569Dq;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A0F(5, 3);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
