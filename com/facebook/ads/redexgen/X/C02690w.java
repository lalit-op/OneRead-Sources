package com.facebook.ads.redexgen.X;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.0w, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C02690w extends C2M implements InterfaceC0699Iw {
    public C04739g A00;

    @Nullable
    public List<C0840On> A01;

    public C02690w(C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A00 = new C04739g(this, 1, null, null, null);
    }

    public final void A23(QA qa2) {
        C04739g c04739g = this.A00;
        if (c04739g != null) {
            c04739g.A0d(qa2);
        }
    }

    public C04739g getCarouselCardBehaviorHelper() {
        return this.A00;
    }

    public void setCardsInfo(ArrayList arrayList) {
        this.A01 = arrayList;
        this.A00.A0e(this.A01);
    }
}
