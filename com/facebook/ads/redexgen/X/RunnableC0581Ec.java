package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class RunnableC0581Ec implements Runnable {
    public final /* synthetic */ C0583Ee A00;
    public final /* synthetic */ C0585Eg A01;
    public final /* synthetic */ InterfaceC0586Eh A02;

    public RunnableC0581Ec(C0583Ee c0583Ee, InterfaceC0586Eh interfaceC0586Eh, C0585Eg c0585Eg) {
        this.A00 = c0583Ee;
        this.A02 = interfaceC0586Eh;
        this.A01 = c0585Eg;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A02.AAm(this.A00.A00, this.A00.A01, this.A01);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
