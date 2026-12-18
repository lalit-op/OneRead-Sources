package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ar, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0509Ar extends Thread {
    public final /* synthetic */ AbstractC1035We A00;

    public C0509Ar(AbstractC1035We abstractC1035We) {
        this.A00 = abstractC1035We;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A0M();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
