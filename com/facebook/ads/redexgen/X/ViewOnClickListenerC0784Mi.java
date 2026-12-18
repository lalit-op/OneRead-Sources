package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0784Mi implements View.OnClickListener {
    public final /* synthetic */ C0788Mm A00;

    public ViewOnClickListenerC0784Mi(C0788Mm c0788Mm) {
        this.A00 = c0788Mm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A08.canGoBack()) {
                return;
            }
            this.A00.A08.goBack();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
