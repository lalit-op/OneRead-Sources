package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class AI implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ AL A03;

    public AI(AL al, int i10, long j10, long j11) {
        this.A03 = al;
        this.A00 = i10;
        this.A01 = j10;
        this.A02 = j11;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A03.A01.AAL(this.A00, this.A01, this.A02);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
