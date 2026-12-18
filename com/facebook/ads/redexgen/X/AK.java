package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class AK implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AL A01;

    public AK(AL al, int i10) {
        this.A01 = al;
        this.A00 = i10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A01.A01.AAK(this.A00);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
