package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.facebook.ads.RewardData;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NS extends FrameLayout {
    public static String[] A07 = {"Lu0oG19N", "JNY", "Ev6F9eDhg42RHlCeRuJfEtiFO07AluFn", "qSbaO4FE34QcNqD1YWxCxyT8wr5s9kWw", "hZddA1hSD7Y", "v9TnLSaOxYneacolptRVdRHaZQ0ab06L", "iyW9tyIIQvF7WQz3LOxNHXxa074IcWbN", "vzh"};

    @Nullable
    public AbstractC0758Li A00;
    public final AbstractC1124Zs A01;
    public final C1059Xc A02;
    public final InterfaceC0759Lj A03;
    public final NR A04;

    @Nullable
    public final RA A05;
    public final View[] A06;

    public NS(C0814Nm c0814Nm, AbstractC1124Zs abstractC1124Zs, @Nullable RA ra2, JW jw, ND nd2, InterfaceC0759Lj interfaceC0759Lj, NR nr) {
        this(c0814Nm, abstractC1124Zs, ra2, interfaceC0759Lj, nr, jw, nd2);
    }

    public NS(C0814Nm c0814Nm, AbstractC1124Zs abstractC1124Zs, @Nullable RA ra2, InterfaceC0759Lj interfaceC0759Lj, NR nr, View... viewArr) {
        this(c0814Nm.A05(), c0814Nm.A08(), abstractC1124Zs, ra2, interfaceC0759Lj, nr, viewArr);
    }

    public NS(C1059Xc c1059Xc, @Nullable AbstractC0758Li abstractC0758Li, AbstractC1124Zs abstractC1124Zs, @Nullable RA ra2, InterfaceC0759Lj interfaceC0759Lj, NR nr, View... viewArr) {
        super(c1059Xc);
        this.A02 = c1059Xc;
        this.A00 = abstractC0758Li;
        this.A01 = abstractC1124Zs;
        this.A06 = viewArr;
        this.A03 = interfaceC0759Lj;
        this.A05 = ra2;
        this.A04 = nr;
        A03();
    }

    private void A03() {
        String title;
        RewardData rewardDataA0F = this.A01.A0F();
        if (rewardDataA0F == null) {
            title = this.A01.A0j().A05();
        } else {
            title = this.A01.A0j().A06(rewardDataA0F.getCurrency(), rewardDataA0F.getQuantity());
        }
        C0769Lt c0769Lt = new C0769Lt(this.A02, -1, -16777216, title, null, this.A01.A0j().A04(), this.A01.A0j().A03(), LU.A01(LT.REWARD_ICON));
        c0769Lt.A02.setOnClickListener(new NP(this));
        c0769Lt.A01.setOnClickListener(new NQ(this));
        addView(c0769Lt, new RelativeLayout.LayoutParams(-1, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A04() {
        RA ra2 = this.A05;
        if (ra2 != null) {
            ra2.A0a(PF.A07);
        }
        this.A04.AA9();
        if (!this.A01.A0h().A0O()) {
            this.A01.A0p(this.A03);
        }
    }

    public final void A07(ViewGroup viewGroup) {
        RA ra2 = this.A05;
        if (ra2 != null && !ra2.A0j()) {
            this.A05.A0f(false, false, 11);
            LL.A0N(this.A05, 4);
        }
        AbstractC0758Li abstractC0758Li = this.A00;
        String[] strArr = A07;
        if (strArr[7].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        A07[0] = "vGH3jzSu";
        if (abstractC0758Li != null) {
            LL.A0H(abstractC0758Li);
        }
        for (View view : this.A06) {
            view.clearAnimation();
            LL.A0N(view, 4);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        viewGroup.addView(this, layoutParams);
        this.A04.ABd();
    }
}
