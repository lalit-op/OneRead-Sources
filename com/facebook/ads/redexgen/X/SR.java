package com.facebook.ads.redexgen.X;

import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class SR extends AbstractC0810Ni {
    public static byte[] A06;
    public static String[] A07 = {"1qM0UqBuKeNFs4931PZdKXfB5ZchECK5", "3ZSmcCEAG5Dz0dWrJNlp2MNszP7YT25A", "Vrvau7r1HMpQKQXhvyVkTfJZAsfHOW4A", "oVRoE2FdK0le1s2SfNIozg00Kc9sH4MP", "npYoVlwUwM4clRwIxvjz9nauDkw8jySV", "7Yuh663Y", "kkRlGGIMUj7iwn7pYEfT9Vq54HRzcbQk", "UynwTjbvMY6JmtelA"};
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public C0723Jx A00;

    @Nullable
    public JS A01;
    public JP A02;
    public final AbstractC1124Zs A03;
    public final C1C A04;
    public final ND A05;

    public static String A0C(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i10, i10 + i11);
        for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 22);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A06 = new byte[]{9, 5, 7, Field.INCLUDETEXT, 12, 11, 9, 15, 8, 5, 5, 1, Field.INCLUDETEXT, 11, 14, 25, Field.INCLUDETEXT, 3, 4, 30, 15, 24, 25, 30, 3, 30, 3, 11, 6, Field.INCLUDETEXT, 9, 6, 3, 9, 1, 15, 14, Field.BIDIOUTLINE, Field.MERGESEQ, Field.AUTOTEXTLIST, Field.AUTOTEXT, Field.BIDIOUTLINE, 74, Field.MERGESEQ, 74, 113, Field.HYPERLINK, Field.FORMCHECKBOX, 74, Field.MERGESEQ, Field.SECTION};
    }

    static {
        A0D();
        A0B = (int) (Kk.A02 * 48.0f);
        A0F = (int) (Kk.A02 * 16.0f);
        A08 = (int) (Kk.A02 * 4.0f);
        A0E = (int) (Kk.A02 * 44.0f);
        A0C = (int) (Kk.A02 * 8.0f);
        A0D = (int) (Kk.A02 * 12.0f);
        A0H = (int) (Kk.A02 * 12.0f);
        A0G = (int) (Kk.A02 * 26.0f);
        A09 = C02992a.A01(-1, 77);
        A0A = C02992a.A01(A09, 90);
    }

    public SR(C0814Nm c0814Nm, boolean z10) {
        super(c0814Nm, z10);
        this.A03 = c0814Nm.A04();
        this.A04 = this.A03.A0h();
        this.A05 = A0B(c0814Nm);
        AbstractC0758Li abstractC0758LiA08 = c0814Nm.A08();
        if (abstractC0758LiA08 != null) {
            abstractC0758LiA08.setLayoutParams(new RelativeLayout.LayoutParams(-1, abstractC0758LiA08.getToolbarHeight()));
            abstractC0758LiA08.setPageDetailsVisible(false);
        }
    }

    private ND A0B(C0814Nm c0814Nm) {
        String strA0C;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        if (c0814Nm.A04().A0K().equals(A0C(37, 14, 56))) {
            strA0C = PN.A04.A02();
        } else {
            if (A07[3].charAt(14) != '2') {
                throw new RuntimeException();
            }
            A07[5] = "WUaGuSp4tuIpD6iTfwLrbbBI";
            strA0C = A0C(0, 37, ShapeTypes.ELLIPSE_RIBBON);
        }
        SW sw = new SW(c0814Nm.A05(), A0B, this.A04.A0E().A00() == C1H.A05, getColors(), this.A04.A0F().A06(), strA0C, c0814Nm.A06(), c0814Nm.A09(), c0814Nm.A0B(), c0814Nm.A07());
        this.A02 = new JP(sw, 400, 100, 0);
        LL.A0K(sw);
        sw.A0C(c0814Nm.A00());
        if (IK.A0y(c0814Nm.A05())) {
            sw.A0B();
            if (c0814Nm.A08() != null) {
                c0814Nm.A08().setCTAClickListener(getCtaButton());
            }
        }
        addView(sw, layoutParams);
        sw.getCTAButton().A0A(this.A03, c0814Nm.A08());
        return sw;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0810Ni
    public void A0c(C1C c1c, String str, double d, @Nullable Bundle bundle) {
        super.A0c(c1c, str, d, bundle);
        this.A05.setInfo(c1c.A0E(), c1c.A0F(), str, this.A03.A0k().A01(), null);
    }

    public final int A0f(@Nullable AbstractC0758Li abstractC0758Li) {
        return abstractC0758Li == null ? AbstractC0758Li.A00 : abstractC0758Li.getToolbarHeight();
    }

    public void A0g() {
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout != null) {
            this.A00 = new C0723Jx(true);
            JS js = this.A01;
            if (js != null) {
                C0723Jx c0723Jx = this.A00;
                if (A07[0].charAt(30) == 'l') {
                    throw new RuntimeException();
                }
                A07[7] = "KTvg88bTO6HmKn15GgbH1";
                c0723Jx.A0I(js);
            }
            C1L c1lA01 = this.A03.A0g().A01();
            this.A00.A0I(new JQ(getAdDetailsView().getCTAButton(), 300, -1, c1lA01.A09(true)));
            Drawable drawableA08 = LL.A08(A09, A0A, A08);
            Drawable startDrawable = LL.A05(c1lA01.A08(true), A08);
            this.A00.A0I(new JT(getAdDetailsView().getCTAButton(), 300, drawableA08, startDrawable));
            this.A00.A0I(new JR(expandableLayout, ShapeTypes.FLOW_CHART_EXTRACT, false));
            this.A00.A0H(2300);
        }
    }

    public AbstractC1124Zs getAdDataBundle() {
        return this.A03;
    }

    public JP getAdDetailsAnimation() {
        return this.A02;
    }

    public ND getAdDetailsView() {
        return this.A05;
    }

    public C1C getAdInfo() {
        return this.A04;
    }

    public C0723Jx getAnimationPlugin() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC0810Ni, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        getAdDetailsView().A0C(configuration.orientation);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        View expandableLayout = getAdDetailsView().getExpandableLayout();
        if (expandableLayout == null || !z10) {
            return;
        }
        JS js = this.A01;
        if (A07[2].charAt(30) != '4') {
            throw new RuntimeException();
        }
        A07[0] = "AO2Vor543jhYYkt1oYijcT7buZTkR3eI";
        if (js == null) {
            this.A01 = new JS(expandableLayout, 300, expandableLayout.getHeight(), 0);
            this.A00.A0I(this.A01);
            this.A00.A0G();
        }
    }
}
