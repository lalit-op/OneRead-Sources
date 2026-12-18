package com.facebook.ads.redexgen.X;

import android.view.ViewGroup;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RL extends C4N<RJ> {
    public final int A00;
    public final C1059Xc A01;

    @Nullable
    public final ViewOnClickListenerC0931Sa A02;
    public final List<String> A03;

    public RL(C1059Xc c1059Xc, List<String> screenshotUrls, int i10, @Nullable ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa) {
        this.A03 = screenshotUrls;
        this.A00 = i10;
        this.A01 = c1059Xc;
        this.A02 = viewOnClickListenerC0931Sa;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A02, reason: merged with bridge method [inline-methods] */
    public final RJ A0C(ViewGroup viewGroup, int i10) {
        RK rk = new RK(this.A01);
        if (IK.A11(this.A01)) {
            rk.setOnClickListener(new P4(this));
        }
        return new RJ(rk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.C4N
    /* JADX INFO: renamed from: A03, reason: merged with bridge method [inline-methods] */
    public final void A0E(RJ rj, int i10) {
        String str = this.A03.get(i10);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        int leftMargin = this.A00;
        int i11 = leftMargin * 4;
        if (i10 == 0) {
            leftMargin = i11;
        }
        marginLayoutParams.setMargins(leftMargin, 0, i10 >= A0D() + (-1) ? this.A00 * 4 : this.A00, 0);
        rj.A0l().setLayoutParams(marginLayoutParams);
        rj.A0l().A00(str);
    }

    @Override // com.facebook.ads.redexgen.X.C4N
    public final int A0D() {
        return this.A03.size();
    }
}
