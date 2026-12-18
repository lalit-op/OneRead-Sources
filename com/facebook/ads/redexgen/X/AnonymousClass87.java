package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.87, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass87 extends AbstractC0925Ru {

    @Nullable
    public AbstractC0810Ni A00;
    public final ImageView A01;
    public final C5D A02;
    public final AtomicBoolean A03;
    public final AtomicBoolean A04;
    public final AtomicBoolean A05;

    public AnonymousClass87(C1059Xc c1059Xc, MC mc, InterfaceC0677Ia interfaceC0677Ia, AbstractC1124Zs abstractC1124Zs, C6M c6m, InterfaceC0759Lj interfaceC0759Lj) {
        super(c1059Xc, mc, interfaceC0677Ia, abstractC1124Zs, c6m, interfaceC0759Lj);
        this.A02 = new C0920Rp(this);
        this.A04 = new AtomicBoolean(false);
        this.A03 = new AtomicBoolean(false);
        this.A05 = new AtomicBoolean(false);
        this.A01 = new ImageView(getContext());
        this.A01.setScaleType(ImageView.ScaleType.CENTER);
        this.A01.setAdjustViewBounds(true);
        new AsyncTaskC0936Sf(this.A01, super.A03).A05(super.A01.A0h().A0D().A00(), super.A01.A0h().A0D().A01()).A06(new C0919Ro(this)).A07(super.A01.A0h().A0D().A07());
    }

    private AbstractC0810Ni A01(int i10) {
        if (this.A01.getParent() != null) {
            LL.A0J(this.A01);
        }
        return C0811Nj.A00(new C0813Nl(super.A03, super.A04, this.A08, super.A01, this.A01, this.A0A, this.A06).A0E(this.A07.getToolbarHeight()).A0H(this.A07).A0D(i10).A0J(), null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (this.A04.get() && this.A03.get()) {
            A0P();
        }
    }

    private void A06(int i10) {
        LL.A0J(this.A00);
        this.A00 = A01(i10);
        C1L colors = this.A00.getColors();
        AbstractC0810Ni abstractC0810Ni = this.A00;
        LL.A0M(this, colors.A07(abstractC0810Ni != null && (abstractC0810Ni.A0d() || (this.A00 instanceof SR))));
        this.A07.setFullscreen(this.A00.A0d());
        this.A07.A04(colors, ViewOnClickListenerC0931Sa.A08(super.A01));
        addView(this.A00, 0, AbstractC0925Ru.A0D);
        AbstractC0810Ni abstractC0810Ni2 = this.A00;
        setUpFullscreenMode(abstractC0810Ni2 != null && abstractC0810Ni2.A0d());
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0925Ru
    public final void A0Q() {
        LL.A0L(this.A00);
        LL.A0L(this.A07);
        this.A03.set(true);
        A05();
        int iA03 = super.A01.A0h().A0D().A03();
        if (iA03 > 0) {
            AbstractC0810Ni abstractC0810Ni = this.A00;
            if (abstractC0810Ni != null) {
                abstractC0810Ni.A0b();
            }
            A0R(iA03, new C0918Rn(this));
            return;
        }
        this.A05.set(true);
        AbstractC0758Li abstractC0758Li = this.A07;
        int unskippableSeconds = getCloseButtonStyle();
        abstractC0758Li.setToolbarActionMode(unskippableSeconds);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0925Ru
    public final void A0S(C5F c5f) {
        c5f.A0K(this.A02);
        int orientation = c5f.A0H().getResources().getConfiguration().orientation;
        A06(orientation);
        addView(this.A07, new FrameLayout.LayoutParams(-1, this.A07.getToolbarHeight()));
        LL.A0H(this.A00);
        LL.A0H(this.A07);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0925Ru
    public final boolean A0T() {
        AbstractC0810Ni abstractC0810Ni = this.A00;
        return abstractC0810Ni != null && abstractC0810Ni.A0e(false);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ABw(boolean z10) {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void ACM(boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCloseButtonStyle() {
        AbstractC0810Ni abstractC0810Ni = this.A00;
        if (abstractC0810Ni != null) {
            return abstractC0810Ni.getCloseButtonStyle();
        }
        return 0;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0925Ru, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!super.A01.A0h().A0N()) {
            A06(configuration.orientation);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0925Ru, com.facebook.ads.redexgen.X.InterfaceC0760Lk
    public final void onDestroy() {
        if (IK.A1Q(super.A03)) {
            super.A03.A0A().AFe(this.A01);
        }
        AbstractC0810Ni abstractC0810Ni = this.A00;
        if (abstractC0810Ni != null) {
            abstractC0810Ni.A0X();
        }
        super.onDestroy();
    }
}
