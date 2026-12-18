package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class P3 {

    @Nullable
    public ViewOnClickListenerC0931Sa A00;
    public final AnonymousClass18 A01;
    public final C1J A02;
    public final C1N A03;
    public final C1V A04;
    public final C1059Xc A05;
    public final C0685Ii A06;
    public static String[] A07 = {"67PC1vS7qkP", "IjFo3BG6VwtzNtFBLMxB3hm7uxcMitzp", "CicRHWg02u8tYTVNboa", "Lc1HqPOOGgkkm0o4iF185HVfJQb2Oy4J", "rfUiy7qGv2cTTJD", "veTQu7RBhk0w6DuY7Y8JViB1PkIKs", "nFnk8VxBkehLa6QhTm5QccOE2IAl", "l0nPd7gOfqjUiTZVoVDHfvPfOU4VPF8e"};
    public static final int A0A = (int) (Kk.A02 * 4.0f);
    public static final int A08 = (int) (Kk.A02 * 72.0f);
    public static final int A09 = (int) (Kk.A02 * 8.0f);

    public P3(C1059Xc c1059Xc, InterfaceC0677Ia interfaceC0677Ia, AbstractC1124Zs abstractC1124Zs) {
        this.A05 = c1059Xc;
        this.A06 = new C0685Ii(abstractC1124Zs.A0m(), interfaceC0677Ia);
        this.A01 = abstractC1124Zs.A0g();
        this.A02 = abstractC1124Zs.A0h().A0E();
        this.A04 = abstractC1124Zs.A0k();
        this.A03 = abstractC1124Zs.A0h().A0G();
    }

    private View A00() {
        E9 e10 = new E9(this.A05);
        e10.setLayoutManager(new C1087Ye(this.A05, 0, false));
        e10.setAdapter(new RL(this.A05, this.A03.A01(), A0A, this.A00));
        return e10;
    }

    private View A01(@Nullable ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa) {
        C0802Na c0802Na = new C0802Na(this.A05, this.A01.A01(), true, false, false);
        c0802Na.A03(this.A02.A06(), this.A02.A01(), null, false, true);
        c0802Na.setAlignment(17);
        NU nu = new NU(this.A05);
        LL.A0M(nu, 0);
        nu.setRadius(50);
        new AsyncTaskC0936Sf(nu, this.A05).A04().A07(this.A04.A01());
        LinearLayout linearLayout = new LinearLayout(this.A05);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        int i10 = A08;
        linearLayout.addView(nu, new LinearLayout.LayoutParams(i10, i10));
        LinearLayout.LayoutParams imageParams = new LinearLayout.LayoutParams(-2, -2);
        int i11 = A09;
        imageParams.setMargins(0, i11, 0, i11);
        linearLayout.addView(c0802Na, imageParams);
        if (viewOnClickListenerC0931Sa != null) {
            LL.A0J(viewOnClickListenerC0931Sa);
            linearLayout.addView(viewOnClickListenerC0931Sa, imageParams);
            if (TextUtils.isEmpty(viewOnClickListenerC0931Sa.getText())) {
                LL.A0H(viewOnClickListenerC0931Sa);
            }
        }
        return linearLayout;
    }

    private final P2 A02() {
        if (!this.A03.A01().isEmpty()) {
            return P2.A04;
        }
        P2 p10 = P2.A03;
        String[] strArr = A07;
        if (strArr[3].charAt(8) == strArr[7].charAt(8)) {
            throw new RuntimeException();
        }
        A07[4] = "qwlEjiYhEcV8j1J";
        return p10;
    }

    public final Pair<P2, View> A03(@Nullable ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa) {
        View viewA00;
        this.A00 = viewOnClickListenerC0931Sa;
        P2 p2A02 = A02();
        if (P1.A00[p2A02.ordinal()] != 1) {
            ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa2 = this.A00;
            if (A07[4].length() != 15) {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[3] = "Oe6IO8Uak3tx5GvHWoKp5mKUb4E2rtDt";
            strArr[7] = "t7tx5cDm578ghKblxCWBuUm65hKnqcQl";
            viewA00 = A01(viewOnClickListenerC0931Sa2);
        } else {
            viewA00 = A00();
        }
        C0687Ik.A04(viewA00, this.A06, EnumC0684Ih.A0S);
        return new Pair<>(p2A02, viewA00);
    }
}
