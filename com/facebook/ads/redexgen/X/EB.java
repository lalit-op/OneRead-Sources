package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class EB extends C1086Yd {
    public final /* synthetic */ EA A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EB(EA ea2, Context context) {
        super(context);
        this.A00 = ea2;
    }

    @Override // com.facebook.ads.redexgen.X.C1086Yd, com.facebook.ads.redexgen.X.AbstractC03604m
    public final void A0I(View view, C03624o c03624o, C03584k c03584k) {
        EA ea2 = this.A00;
        int[] iArrA0H = ea2.A0H(((YO) ea2).A00.getLayoutManager(), view);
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

    @Override // com.facebook.ads.redexgen.X.C1086Yd
    public final int A0L(int i10) {
        return Math.min(100, super.A0L(i10));
    }
}
