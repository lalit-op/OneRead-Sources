package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class IB implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ IF A02;

    public IB(IF r3, int i10, long j10) {
        this.A02 = r3;
        this.A00 = i10;
        this.A01 = j10;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A02.A01.AAr(this.A00, this.A01);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
