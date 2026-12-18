package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ng, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0808Ng {
    public static final int A00 = Kk.A03.heightPixels;
    public static final int A01 = Kk.A03.widthPixels;

    public static float A00(C1C c1c) {
        int height = c1c.A0D().A01();
        int width = c1c.A0D().A00();
        if (width > 0) {
            return height / width;
        }
        return -1.0f;
    }

    public static int A01(double d) {
        int availableWidth = (int) (((double) (A01 - (AbstractC0810Ni.A07 * 2))) / d);
        return availableWidth;
    }

    public static int A02(int bottomMargin) {
        int ctaMargin = LL.A01(16);
        int ctaTextHeight = NM.A0A;
        int ctaSpacing = ctaTextHeight * 2;
        int ctaTextHeight2 = AbstractC0810Ni.A07;
        int ctaMargin2 = ctaMargin + ctaSpacing + (ctaTextHeight2 * 2);
        int ctaTextHeight3 = A00;
        return (ctaTextHeight3 - bottomMargin) - ctaMargin2;
    }

    public static View.OnClickListener A03(ViewOnClickListenerC0931Sa viewOnClickListenerC0931Sa, String str) {
        return new ViewOnClickListenerC0807Nf(viewOnClickListenerC0931Sa, str);
    }

    public static boolean A04(double d) {
        return d < 0.9d;
    }

    public static boolean A05(double d, int i10) {
        return A02(i10) < A01(d);
    }

    public static boolean A06(int i10, int i11, double d) {
        return i10 == 2 || A05(d, i11);
    }
}
