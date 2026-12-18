package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAd;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class Y0 implements C6E {
    public final List<C1139a7> A00;
    public final /* synthetic */ C1082Xz A01;

    public Y0(C1082Xz c1082Xz, List<C1139a7> list) {
        this.A01 = c1082Xz;
        this.A00 = list;
    }

    private void A00() {
        this.A01.A00.A05(true);
        this.A01.A00.A02();
        this.A01.A00.A03(0);
        Iterator<C1139a7> it = this.A00.iterator();
        while (it.hasNext()) {
            C0971Tp c0971Tp = new C0971Tp(this.A01.A01, it.next(), null, C0971Tp.A0K(), this.A01.A00.A01());
            if (c0971Tp.A0y() != null && c0971Tp.A0y().A0F() != null) {
                ((ZV) c0971Tp.A0y().A0F()).A00(c0971Tp);
            }
            this.A01.A00.A04(new NativeAd(this.A01.A01, c0971Tp));
        }
        C0719Js.A00(new Y1(this));
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAT() {
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.C6E
    public final void AAb() {
        A00();
    }
}
