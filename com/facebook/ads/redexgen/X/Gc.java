package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Gc implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C0994Um A03;

    public Gc(C0994Um c0994Um, int i10, long j10, long j11) {
        this.A03 = c0994Um;
        this.A00 = i10;
        this.A02 = j10;
        this.A01 = j11;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A03.A07.AAN(this.A00, this.A02, this.A01);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
