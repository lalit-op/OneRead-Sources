package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0832Oe extends LinearLayout {

    @Nullable
    public LinearLayout A00;
    public final int A01;
    public final C1059Xc A02;
    public final NU A03;
    public final C0802Na A04;
    public static final int A07 = (int) (Kk.A02 * 16.0f);
    public static final int A08 = (int) (Kk.A02 * 16.0f);
    public static final int A06 = (int) (Kk.A02 * 8.0f);
    public static final int A05 = (int) (Kk.A02 * 72.0f);

    public C0832Oe(C0830Oc c0830Oc) {
        super(c0830Oc.A06);
        this.A02 = c0830Oc.A06;
        this.A03 = new NU(this.A02);
        this.A04 = new C0802Na(this.A02, c0830Oc.A01, true, false, true);
        this.A01 = c0830Oc.A00;
        A03(c0830Oc);
    }

    public /* synthetic */ C0832Oe(C0830Oc c0830Oc, C0916Rl c0916Rl) {
        this(c0830Oc);
    }

    private void A00() {
        A01(this.A03, ShapeTypes.FLOW_CHART_EXTRACT);
        A01(this.A04, ShapeTypes.ACTION_BUTTON_DOCUMENT);
        LinearLayout linearLayout = this.A00;
        if (linearLayout != null) {
            A01(linearLayout, 190);
        }
    }

    private void A01(View view, int i10) {
        view.setTranslationY(i10);
        view.setScaleY(0.75f);
        view.setScaleX(0.75f);
        view.animate().translationYBy(-i10).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    private void A02(C0830Oc c0830Oc) {
        if (!TextUtils.isEmpty(c0830Oc.A03)) {
            this.A00 = new LinearLayout(getContext());
            this.A00.setGravity(17);
            LinearLayout linearLayout = this.A00;
            int i10 = A08;
            linearLayout.setPadding(i10, i10 / 2, i10, i10 / 2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, A08 / 2, 0, 0);
            TextView textView = new TextView(getContext());
            textView.setTextColor(-1);
            LL.A0X(textView, false, 16);
            textView.setText(c0830Oc.A03);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            ImageView imageView = new ImageView(getContext());
            new AsyncTaskC0936Sf(imageView, this.A02).A04().A07(c0830Oc.A02);
            int i11 = A07;
            LinearLayout.LayoutParams informativeTextViewParams = new LinearLayout.LayoutParams(i11, i11);
            informativeTextViewParams.setMargins(0, 0, A08 / 2, 0);
            this.A00.addView(imageView, informativeTextViewParams);
            this.A00.addView(textView, layoutParams2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(100.0f);
            gradientDrawable.setColor(469762047);
            LL.A0S(this.A00, gradientDrawable);
            addView(this.A00, layoutParams);
        }
    }

    private void A03(C0830Oc c0830Oc) {
        LL.A0M(this.A03, 0);
        this.A03.setRadius(50);
        if (c0830Oc.A04.A00() == C1H.A05) {
            this.A03.setFullCircleCorners(true);
        } else {
            this.A03.setRadius(A06);
        }
        new AsyncTaskC0936Sf(this.A03, this.A02).A04().A07(c0830Oc.A05.A01());
        this.A04.A03(c0830Oc.A04.A06(), c0830Oc.A05.A03(), null, false, true);
        this.A04.getDescriptionTextView().setAlpha(0.8f);
        this.A04.setAlignment(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int i10 = A08;
        layoutParams.setMargins(0, i10, 0, i10 / 2);
        View view = this.A03;
        int i11 = A05;
        ViewGroup.LayoutParams titleAndDescriptionParams = new LinearLayout.LayoutParams(i11, i11);
        addView(view, titleAndDescriptionParams);
        addView(this.A04, layoutParams);
        A02(c0830Oc);
        LL.A0M(this, -14473425);
        setGravity(17);
        setOrientation(1);
    }

    public final void A04(InterfaceC0831Od interfaceC0831Od) {
        A00();
        postDelayed(new C0916Rl(this, interfaceC0831Od), this.A01);
    }
}
