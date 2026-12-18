package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RK extends NV {
    public final ImageView A00;
    public final C1059Xc A01;

    public RK(C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A01 = c1059Xc;
        this.A00 = new ImageView(c1059Xc);
        this.A00.setAdjustViewBounds(true);
        addView(this.A00, new RelativeLayout.LayoutParams(-2, -1));
    }

    public final void A00(String str) {
        AsyncTaskC0936Sf downloadImageTask = new AsyncTaskC0936Sf(this.A00, this.A01);
        downloadImageTask.A04();
        downloadImageTask.A07(str);
    }
}
