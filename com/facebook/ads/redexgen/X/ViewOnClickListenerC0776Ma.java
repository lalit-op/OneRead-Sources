package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ma, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0776Ma implements View.OnClickListener {
    public final /* synthetic */ C0949Ss A00;

    public ViewOnClickListenerC0776Ma(C0949Ss c0949Ss) {
        this.A00 = c0949Ss;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.A86();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
