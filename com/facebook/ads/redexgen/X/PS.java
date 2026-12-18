package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PS implements PI {
    public final View A00;
    public final C1059Xc A01;

    public PS(C1059Xc c1059Xc, View view) {
        this.A01 = c1059Xc;
        this.A00 = view;
    }

    @Override // com.facebook.ads.redexgen.X.PI
    public final double A82() {
        QB result = QA.A0E(this.A00, 0, this.A01);
        return result.A00();
    }
}
