package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0783Mh implements View.OnClickListener {
    public final /* synthetic */ C0788Mm A00;

    public ViewOnClickListenerC0783Mh(C0788Mm c0788Mm) {
        this.A00 = c0788Mm;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (this.A00.A04 == null) {
                return;
            }
            this.A00.A04.AAW();
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
