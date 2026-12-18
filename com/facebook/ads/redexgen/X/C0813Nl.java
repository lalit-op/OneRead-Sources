package com.facebook.ads.redexgen.X;

import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C0813Nl {

    @Nullable
    public View A02;

    @Nullable
    public C0971Tp A03;

    @Nullable
    public AbstractC0758Li A04;

    @Nullable
    public JW A05;

    @Nullable
    public final View A06;
    public final AbstractC1124Zs A07;
    public final C1059Xc A08;
    public final InterfaceC0677Ia A09;
    public final LD A0A;
    public final InterfaceC0759Lj A0B;
    public final QA A0C;
    public int A01 = 0;
    public int A00 = 1;

    public C0813Nl(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, InterfaceC0759Lj interfaceC0759Lj, AbstractC1124Zs abstractC1124Zs, @Nullable View view, QA qa2, LD ld2) {
        this.A08 = c1059Xc;
        this.A09 = interfaceC0677Ia;
        this.A0B = interfaceC0759Lj;
        this.A07 = abstractC1124Zs;
        this.A06 = view;
        this.A0C = qa2;
        this.A0A = ld2;
    }

    public final C0813Nl A0D(int i10) {
        this.A00 = i10;
        return this;
    }

    public final C0813Nl A0E(int i10) {
        this.A01 = i10;
        return this;
    }

    public final C0813Nl A0F(View view) {
        this.A02 = view;
        return this;
    }

    public final C0813Nl A0G(C0971Tp c0971Tp) {
        this.A03 = c0971Tp;
        return this;
    }

    public final C0813Nl A0H(AbstractC0758Li abstractC0758Li) {
        this.A04 = abstractC0758Li;
        return this;
    }

    public final C0813Nl A0I(JW jw) {
        this.A05 = jw;
        return this;
    }

    public final C0814Nm A0J() {
        return new C0814Nm(this);
    }
}
