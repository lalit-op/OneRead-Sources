package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class MD implements View.OnClickListener {
    public final /* synthetic */ MG A00;

    public MD(MG mg2) {
        this.A00 = mg2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (this.A00.A05) {
                this.A00.A04.A45();
            } else {
                this.A00.A04.A46();
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
