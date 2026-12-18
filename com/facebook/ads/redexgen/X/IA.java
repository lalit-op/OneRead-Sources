package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class IA implements Runnable {
    public final /* synthetic */ Format A00;
    public final /* synthetic */ IF A01;

    public IA(IF r3, Format format) {
        this.A01 = r3;
        this.A00 = format;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A01.A01.AD3(this.A00);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
