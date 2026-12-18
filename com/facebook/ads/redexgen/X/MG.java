package com.facebook.ads.redexgen.X;

import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class MG extends RelativeLayout {
    public final int A00;
    public final int A01;
    public final C2D A02;
    public final C1059Xc A03;
    public final MJ A04;
    public final boolean A05;
    public static final int A09 = (int) (Kk.A02 * 16.0f);
    public static final int A0A = (int) (Kk.A02 * 8.0f);
    public static final int A0D = (int) (Kk.A02 * 44.0f);
    public static final int A08 = (int) (Kk.A02 * 10.0f);
    public static final int A07 = A09 - A08;
    public static final int A0E = (int) (Kk.A02 * 75.0f);
    public static final int A0B = (int) (Kk.A02 * 25.0f);
    public static final int A0F = (int) (Kk.A02 * 45.0f);
    public static final int A0C = (int) (Kk.A02 * 15.0f);
    public static final int A06 = (int) (Kk.A02 * 16.0f);

    public MG(MF mf2) {
        super(mf2.A0C);
        this.A03 = mf2.A0C;
        this.A02 = C2E.A00(this.A03.A01());
        this.A04 = mf2.A02;
        this.A01 = mf2.A0B ? A0E : A0F;
        this.A00 = mf2.A0B ? A0B : A0C;
        this.A05 = mf2.A07;
        setFocusable(true);
        View viewA01 = A01(mf2);
        View viewA00 = A00(mf2);
        View footerView = getFooterView();
        LL.A0K(viewA01);
        LL.A0K(viewA00);
        LL.A0K(footerView);
        RelativeLayout.LayoutParams footerParams = new RelativeLayout.LayoutParams(-1, -2);
        footerParams.addRule(10);
        RelativeLayout.LayoutParams headerParams = new RelativeLayout.LayoutParams(-1, -1);
        headerParams.addRule(13);
        headerParams.addRule(3, viewA01.getId());
        headerParams.addRule(2, footerView.getId());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        int i10 = A09;
        layoutParams.setMargins(i10, 0, i10, i10);
        addView(viewA01, footerParams);
        addView(viewA00, headerParams);
        addView(footerView, layoutParams);
        footerView.setVisibility(mf2.A08 ? 0 : 8);
    }

    public /* synthetic */ MG(MF mf2, MD md2) {
        this(mf2);
    }

    private View A00(MF mf2) {
        ImageView imageView = new ImageView(getContext());
        int i10 = this.A00;
        imageView.setPadding(i10, i10, i10, i10);
        imageView.setImageBitmap(LU.A01(mf2.A01));
        imageView.setColorFilter(-1);
        int i11 = this.A01;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i11, i11);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(mf2.A00);
        LL.A0S(imageView, gradientDrawable);
        layoutParams.gravity = 17;
        int i12 = A09;
        layoutParams.setMargins(i12, 0, i12, i12);
        TextView textView = new TextView(getContext());
        LL.A0X(textView, true, 20);
        textView.setTextColor(-14934495);
        textView.setText(mf2.A06);
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        int i13 = A09;
        layoutParams2.setMargins(i13, 0, i13, i13);
        TextView textView2 = new TextView(getContext());
        LL.A0X(textView2, false, 16);
        textView2.setTextColor(-10459280);
        textView2.setText(mf2.A05);
        textView2.setGravity(17);
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(-1, -2);
        int i14 = A09;
        subtitleParams.setMargins(i14, 0, i14, i14);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(textView, layoutParams2);
        linearLayout.addView(textView2, subtitleParams);
        if (mf2.A09) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            linearLayout2.setGravity(17);
            if (!TextUtils.isEmpty(mf2.A04)) {
                NU nu = new NU(this.A03);
                int i15 = A0F;
                LinearLayout.LayoutParams subtitleParams2 = new LinearLayout.LayoutParams(i15, i15);
                subtitleParams2.setMargins(0, 0, A0A, 0);
                nu.setFullCircleCorners(true);
                AsyncTaskC0936Sf asyncTaskC0936Sf = new AsyncTaskC0936Sf(nu, this.A03);
                int i16 = A0F;
                asyncTaskC0936Sf.A05(i16, i16).A07(mf2.A04);
                linearLayout2.addView(nu, subtitleParams2);
            }
            ML ml = new ML(this.A03);
            ml.setData(mf2.A03, LT.CHECKMARK);
            ml.setSelected(true);
            linearLayout2.addView(ml, new LinearLayout.LayoutParams(-2, -2));
            linearLayout.addView(linearLayout2);
        }
        return linearLayout;
    }

    private View A01(MF mf2) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        if (mf2.A0A) {
            ImageView imageView = new ImageView(getContext());
            int i10 = A08;
            imageView.setPadding(i10, i10, i10, i10);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setImageBitmap(LU.A01(LT.CROSS));
            imageView.setOnClickListener(new MD(this));
            int i11 = A0D;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i11, i11);
            int i12 = A07;
            layoutParams.setMargins(i12, i12, i12, i12);
            linearLayout.addView(imageView, layoutParams);
        }
        return linearLayout;
    }

    private View getFooterView() {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageBitmap(LU.A01(LT.SETTINGS));
        imageView.setColorFilter(-13272859);
        int i10 = A06;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i10, i10);
        layoutParams.gravity = 17;
        TextView managePrefsText = new TextView(getContext());
        LL.A0X(managePrefsText, false, 16);
        managePrefsText.setTextColor(-13272859);
        int i11 = A0A;
        managePrefsText.setPadding(i11, i11, i11, i11);
        managePrefsText.setText(this.A02.A0J());
        LinearLayout.LayoutParams settingsIconParams = new LinearLayout.LayoutParams(-2, -2);
        settingsIconParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setOnClickListener(new ME(this));
        linearLayout.addView(imageView, layoutParams);
        linearLayout.addView(managePrefsText, settingsIconParams);
        return linearLayout;
    }
}
