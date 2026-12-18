package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class F5 extends AbstractC1125Zt {
    public final C1059Xc A00;
    public final J0 A01;

    public F5(C1059Xc c1059Xc, AnonymousClass19 anonymousClass19, List<C0971Tp> list, @Nullable J0 j10) {
        super(anonymousClass19, list, c1059Xc);
        this.A00 = c1059Xc;
        this.A01 = j10 == null ? new J0() : j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A01, reason: merged with bridge method [inline-methods] */
    public final TF A0C(ViewGroup viewGroup, int i10) {
        return new TF(new C0761Ll(this.A00, this.A01));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1125Zt, com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A0H */
    public final void A0E(TF tf2, int i10) {
        super.A0E(tf2, i10);
        C0761Ll c0761Ll = (C0761Ll) tf2.A0l();
        A0F(c0761Ll.getImageCardView(), i10);
        if (((AbstractC1125Zt) this).A01.get(i10) != null) {
            c0761Ll.setTitle(((AbstractC1125Zt) this).A01.get(i10).getAdHeadline());
            c0761Ll.setSubtitle(((AbstractC1125Zt) this).A01.get(i10).getAdLinkDescription());
            c0761Ll.setButtonText(((AbstractC1125Zt) this).A01.get(i10).getAdCallToAction());
        }
        C0971Tp c0971Tp = ((AbstractC1125Zt) this).A01.get(i10);
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0761Ll);
        c0971Tp.A1O(c0761Ll, c0761Ll, arrayList);
    }
}
