package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class M5 implements View.OnClickListener {
    public final /* synthetic */ C0955Sy A00;

    public M5(C0955Sy c0955Sy) {
        this.A00 = c0955Sy;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A07.AB1();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
