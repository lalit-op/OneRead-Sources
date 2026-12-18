package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class MM implements View.OnClickListener {
    public final /* synthetic */ C0951Su A00;

    public MM(C0951Su c0951Su) {
        this.A00 = c0951Su;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.A46();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
