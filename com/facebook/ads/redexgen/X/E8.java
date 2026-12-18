package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class E8 extends C1086Yd {
    public final /* synthetic */ YO A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E8(YO yo, Context context) {
        super(context);
        this.A00 = yo;
    }

    @Override // com.facebook.ads.redexgen.X.C1086Yd, com.facebook.ads.redexgen.X.AbstractC03604m
    public final void A0I(View view, C03624o c03624o, C03584k c03584k) {
        YO yo = this.A00;
        int[] iArrA0H = yo.A0H(yo.A00.getLayoutManager(), view);
        int time = iArrA0H[0];
        int dy = iArrA0H[1];
        int dx = A0M(Math.max(Math.abs(time), Math.abs(dy)));
        if (dx > 0) {
            c03584k.A04(time, dy, dx, ((C1086Yd) this).A04);
        }
    }

    @Override // com.facebook.ads.redexgen.X.C1086Yd
    public final float A0J(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
