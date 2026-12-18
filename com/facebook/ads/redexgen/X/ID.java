package com.facebook.ads.redexgen.X;

import android.view.Surface;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ID implements Runnable {
    public final /* synthetic */ Surface A00;
    public final /* synthetic */ IF A01;

    public ID(IF r3, Surface surface) {
        this.A01 = r3;
        this.A00 = surface;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A01.A01.ACL(this.A00);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
