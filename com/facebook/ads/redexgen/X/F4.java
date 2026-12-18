package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F4 extends AbstractC1125Zt {
    public final C1059Xc A00;

    public F4(AnonymousClass19 anonymousClass19, List<C0971Tp> list, C1059Xc c1059Xc) {
        super(anonymousClass19, list, c1059Xc);
        this.A00 = c1059Xc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final TF A0C(ViewGroup viewGroup, int i10) {
        return new TF(new C0766Lq(this.A00));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1125Zt, com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A0H */
    public final void A0E(TF tf2, int i10) {
        super.A0E(tf2, i10);
        C0766Lq c0766Lq = (C0766Lq) tf2.A0l();
        M2 imageView = (M2) c0766Lq.getImageCardView();
        imageView.setImageDrawable(null);
        A0F(imageView, i10);
        C0971Tp childAd = ((AbstractC1125Zt) this).A01.get(i10);
        childAd.A11().A0G(this.A00);
        childAd.A1N(c0766Lq, c0766Lq);
    }
}
