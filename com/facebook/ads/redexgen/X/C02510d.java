package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.RequiresApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0d, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@RequiresApi(19)
public class C02510d extends C02791g {
    @Override // com.facebook.ads.redexgen.X.EI, com.facebook.ads.redexgen.X.C3D
    public final void A0C(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    @Override // com.facebook.ads.redexgen.X.C3D
    public final boolean A0J(View view) {
        return view.isAttachedToWindow();
    }
}
