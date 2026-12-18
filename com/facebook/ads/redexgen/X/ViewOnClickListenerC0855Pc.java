package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC0855Pc implements View.OnClickListener {
    public final /* synthetic */ C6G A00;

    public ViewOnClickListenerC0855Pc(C6G c6g) {
        this.A00 = c6g;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (C0720Jt.A02(this)) {
            return;
        }
        try {
            if (this.A00.getVideoView() != null) {
                if (this.A00.A02 != null) {
                    this.A00.A02.A04(EnumC0684Ih.A0p, null);
                }
                this.A00.A01.A0E().A2u();
                int i10 = C0856Pd.A00[this.A00.getVideoView().getState().ordinal()];
                if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                    this.A00.getVideoView().A0b(PK.A04, 12);
                } else if (i10 == 5) {
                    this.A00.getVideoView().A0e(true, 8);
                }
            }
        } catch (Throwable th2) {
            C0720Jt.A00(th2, this);
        }
    }
}
