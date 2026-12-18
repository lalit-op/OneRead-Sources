package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0579Ea implements Runnable {
    public final /* synthetic */ C0583Ee A00;
    public final /* synthetic */ InterfaceC0586Eh A01;

    public RunnableC0579Ea(C0583Ee c0583Ee, InterfaceC0586Eh interfaceC0586Eh) {
        this.A00 = c0583Ee;
        this.A01 = interfaceC0586Eh;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A01.ACH(this.A00.A00, this.A00.A01);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
