package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Su, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0951Su extends MH {
    public static final int A03 = (int) (Kk.A02 * 8.0f);
    public final RelativeLayout A00;
    public final C2D A01;
    public final C1059Xc A02;

    public C0951Su(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, String str, C1V c1v, InterfaceC0760Lk interfaceC0760Lk, InterfaceC0759Lj interfaceC0759Lj) {
        super(c1059Xc, interfaceC0677Ia, str, c1v, interfaceC0760Lk, interfaceC0759Lj);
        this.A02 = c1059Xc;
        this.A01 = C2E.A00(c1059Xc.A01());
        this.A00 = new RelativeLayout(getContext());
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        LL.A0M(this.A00, -1728053248);
        this.A00.setOnClickListener(new MM(this));
    }

    public static RelativeLayout.LayoutParams A0B(boolean z10) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, z10 ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private void A0C() {
        if (Build.VERSION.SDK_INT >= 21) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
            LL.A0V(this, transitionSet);
            return;
        }
        LL.A0T(this);
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final void A0L() {
        C2H c2hA0A = this.A01.A0A();
        MW mw = new MW(this.A02);
        mw.setInfo(LT.HIDE_AD, this.A01.A0H(), this.A01.A0G());
        mw.setOnClickListener(new MN(this));
        C2H c2hA0B = this.A01.A0B();
        MW mw2 = new MW(this.A02);
        mw2.setInfo(LT.REPORT_AD, this.A01.A0L(), this.A01.A0K());
        mw2.setOnClickListener(new MO(this));
        MW mw3 = new MW(this.A02);
        mw3.setInfo(LT.AD_CHOICES_ICON, this.A01.A0M(), "");
        mw3.setOnClickListener(new MP(this));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        int i10 = A03;
        linearLayout.setPadding(i10 * 2, i10, i10 * 2, i10);
        LL.A0M(linearLayout, -1);
        if (!c2hA0A.A05().isEmpty()) {
            linearLayout.addView(mw, layoutParams);
        }
        if (!c2hA0B.A05().isEmpty()) {
            linearLayout.addView(mw2, layoutParams);
        }
        linearLayout.addView(mw3, layoutParams);
        A0C();
        this.A00.removeAllViews();
        this.A00.addView(linearLayout, A0B(false));
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final void A0M() {
        LL.A0I(this);
        this.A00.removeAllViews();
        LL.A0J(this);
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final void A0N(C2H c2h, C2F c2f) {
        String strA0E;
        int i10;
        if (c2f == C2F.A04) {
            return;
        }
        boolean z10 = c2f == C2F.A05;
        MF mf2 = new MF(this.A02, this.A0B);
        if (z10) {
            strA0E = this.A01.A0F();
        } else {
            strA0E = this.A01.A0E();
        }
        MF mfA0E = mf2.A0I(strA0E).A0H(this.A01.A0D()).A0F(c2h.A04()).A0E(z10 ? LT.REPORT_AD : LT.HIDE_AD);
        if (z10) {
            i10 = -552389;
        } else {
            i10 = -13272859;
        }
        MG adHiddenView = mfA0E.A0D(i10).A0G(this.A0A != null ? this.A0A.A01() : "").A0M();
        LL.A0M(adHiddenView, -1);
        LL.A0T(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A0B(true));
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final void A0O(C2H c2h, C2F c2f) {
        String strA0H;
        boolean z10 = c2f == C2F.A05;
        C1059Xc c1059Xc = this.A02;
        MJ mj = this.A0B;
        if (z10) {
            strA0H = this.A01.A0L();
        } else {
            strA0H = this.A01.A0H();
        }
        MZ mz = new MZ(c1059Xc, c2h, mj, strA0H, z10 ? LT.REPORT_AD : LT.HIDE_AD);
        mz.setClickable(true);
        LL.A0M(mz, -1);
        int i10 = A03;
        mz.setPadding(i10 * 2, i10, i10 * 2, i10);
        A0C();
        this.A00.removeAllViews();
        this.A00.addView(mz, A0B(false));
    }

    @Override // com.facebook.ads.redexgen.X.MH
    public final boolean A0P() {
        return false;
    }
}
