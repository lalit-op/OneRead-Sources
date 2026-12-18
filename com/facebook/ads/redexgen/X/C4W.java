package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4W, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C4W {
    @Deprecated
    private final void A00(Rect rect, int i10, E9 e10) {
        rect.set(0, 0, 0, 0);
    }

    public final void A01(Rect rect, View view, E9 e10, C03624o c03624o) {
        A00(rect, ((C03494a) view.getLayoutParams()).A00(), e10);
    }
}
