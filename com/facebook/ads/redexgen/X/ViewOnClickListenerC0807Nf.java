package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0807Nf implements View.OnClickListener {
    public final /* synthetic */ ViewOnClickListenerC0931Sa A00;
    public final /* synthetic */ String A01;

    public ViewOnClickListenerC0807Nf(ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa, String str) {
        this.A00 = viewOnClickListenerC0931Sa;
        this.A01 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A09(this.A01);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
