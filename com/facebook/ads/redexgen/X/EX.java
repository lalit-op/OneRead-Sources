package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EX implements Runnable {
    public final /* synthetic */ C0583Ee A00;
    public final /* synthetic */ C0584Ef A01;
    public final /* synthetic */ C0585Eg A02;
    public final /* synthetic */ InterfaceC0586Eh A03;

    public EX(C0583Ee c0583Ee, InterfaceC0586Eh interfaceC0586Eh, C0584Ef c0584Ef, C0585Eg c0585Eg) {
        this.A00 = c0583Ee;
        this.A03 = interfaceC0586Eh;
        this.A01 = c0584Ef;
        this.A02 = c0585Eg;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A03.ABT(this.A00.A00, this.A00.A01, this.A01, this.A02);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
