package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class MR implements View.OnClickListener {
    public final /* synthetic */ ML A00;
    public final /* synthetic */ C0950St A01;

    public MR(C0950St c0950St, ML ml) {
        this.A01 = c0950St;
        this.A00 = ml;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0B.ABj(C2F.A03);
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
