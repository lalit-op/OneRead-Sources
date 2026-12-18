package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Om, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0839Om extends LinearLayout {
    public static final int A04 = (int) (Kk.A02 * 32.0f);
    public static final int A05 = (int) (Kk.A02 * 8.0f);
    public TextView A00;
    public TextView A01;
    public NU A02;
    public final C1059Xc A03;

    public C0839Om(C1059Xc c1059Xc) {
        super(c1059Xc);
        this.A03 = c1059Xc;
        A00(c1059Xc);
    }

    private final void A00(C1059Xc c1059Xc) {
        setGravity(16);
        this.A02 = new NU(c1059Xc);
        this.A02.setFullCircleCorners(true);
        int i10 = A04;
        LinearLayout.LayoutParams pageImageViewParams = new LinearLayout.LayoutParams(i10, i10);
        pageImageViewParams.setMargins(0, 0, A05, 0);
        addView(this.A02, pageImageViewParams);
        LinearLayout pageInfoView = new LinearLayout(c1059Xc);
        pageInfoView.setOrientation(1);
        this.A00 = new TextView(c1059Xc);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        LL.A0X(this.A00, true, 16);
        this.A00.setEllipsize(TextUtils.TruncateAt.END);
        this.A00.setSingleLine(true);
        this.A01 = new TextView(c1059Xc);
        LL.A0X(this.A01, false, 14);
        pageInfoView.addView(this.A00);
        pageInfoView.addView(this.A01);
        addView(pageInfoView, layoutParams);
    }

    public final void A01(int i10, int i11) {
        this.A00.setTextColor(i10);
        this.A01.setTextColor(i11);
    }

    public void setPageDetails(C1V c1v) {
        AsyncTaskC0936Sf asyncTaskC0936Sf = new AsyncTaskC0936Sf(this.A02, this.A03);
        int i10 = A04;
        asyncTaskC0936Sf.A05(i10, i10);
        asyncTaskC0936Sf.A07(c1v.A01());
        this.A00.setText(c1v.A02());
        this.A01.setText(c1v.A03());
    }
}
