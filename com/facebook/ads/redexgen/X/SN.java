package com.facebook.ads.redexgen.X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SN extends AbstractC0810Ni {
    public static final int A01 = Resources.getSystem().getDisplayMetrics().widthPixels;
    public final C0826Ny A00;

    public SN(C0814Nm c0814Nm, boolean z10) {
        super(c0814Nm, z10);
        this.A00 = new C0826Ny(c0814Nm.A05(), c0814Nm.A02());
        this.A00.A01(getTitleDescContainer(), z10);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.setMargins(AbstractC0810Ni.A07, AbstractC0810Ni.A07, AbstractC0810Ni.A07, AbstractC0810Ni.A07);
        getCtaButton().setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(c0814Nm.A05());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(2, getCtaButton().getId());
        frameLayout.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 17;
        layoutParams3.setMargins(AbstractC0810Ni.A07, 0, AbstractC0810Ni.A07, 0);
        frameLayout.addView(this.A00, layoutParams3);
        addView(frameLayout);
        addView(getCtaButton());
        getCtaButton().A0A(c0814Nm.A04(), c0814Nm.A08());
        View viewA02 = c0814Nm.A02();
        if (viewA02 != null && IK.A13(getAdContextWrapper())) {
            viewA02.setOnClickListener(new ViewOnClickListenerC0818Nq(this));
        }
        if (IK.A0y(c0814Nm.A05())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            if (c0814Nm.A08() != null) {
                c0814Nm.A08().setCTAClickListener(getCtaButton());
            }
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0810Ni
    public final boolean A02() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0810Ni
    public final boolean A0D() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0810Ni
    public final void A0c(C1C c1c, String str, double d, @Nullable Bundle bundle) {
        super.A0c(c1c, str, d, bundle);
        if (d > 0.0d) {
            int mediaHeight = (int) (((double) (A01 - (AbstractC0810Ni.A07 * 2))) / d);
            this.A00.A00(mediaHeight);
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0810Ni
    public final boolean A0d() {
        return false;
    }
}
