package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0806Ne {
    public static final int A00 = LL.A00();

    public static void A00(C1059Xc c1059Xc, ViewGroup viewGroup, String str) {
        new AsyncTaskC0936Sf(viewGroup, c1059Xc).A07(str);
        View view = new View(c1059Xc);
        view.setId(A00);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LL.A0R(view, c1059Xc);
        viewGroup.addView(view, 0);
    }
}
