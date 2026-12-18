package com.facebook.ads.redexgen.X;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0498Ag extends C1086Yd {
    public final /* synthetic */ C0495Ad A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.C1086Yd
    public final int A0O(View view, int i10) {
        C4Z c4zA08 = A08();
        if (!c4zA08.A24()) {
            return 0;
        }
        C03494a c03494a = (C03494a) view.getLayoutParams();
        return A0N(c4zA08.A0k(view) - c03494a.leftMargin, c4zA08.A0n(view) + c03494a.rightMargin, c4zA08.A0e(), c4zA08.A0h() - c4zA08.A0f(), i10) + this.A00.A02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0498Ag(C0495Ad c0495Ad, C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A00 = c0495Ad;
    }

    @Override // com.facebook.ads.redexgen.X.C1086Yd
    public final float A0J(DisplayMetrics displayMetrics) {
        return this.A00.A00 / displayMetrics.densityDpi;
    }

    @Override // com.facebook.ads.redexgen.X.C1086Yd
    public final int A0K() {
        return -1;
    }

    @Override // com.facebook.ads.redexgen.X.C1086Yd
    public final PointF A0P(int i10) {
        return this.A00.A48(i10);
    }
}
