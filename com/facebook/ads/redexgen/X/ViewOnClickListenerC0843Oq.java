package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0843Oq implements View.OnClickListener {
    public final /* synthetic */ C0846Ot A00;

    public ViewOnClickListenerC0843Oq(C0846Ot c0846Ot) {
        this.A00 = c0846Ot;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A02.ACi(this.A00.A01);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
