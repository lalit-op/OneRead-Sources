package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0841Oo implements View.OnClickListener {
    public final /* synthetic */ C0842Op A00;

    public ViewOnClickListenerC0841Oo(C0842Op c0842Op) {
        this.A00 = c0842Op;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A05.performClick();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
