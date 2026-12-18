package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class MX implements View.OnClickListener {
    public final /* synthetic */ MZ A00;

    public MX(MZ mz) {
        this.A00 = mz;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A02.A86();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
