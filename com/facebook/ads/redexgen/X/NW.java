package com.facebook.ads.redexgen.X;

import android.widget.LinearLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class NW extends LinearLayout {
    public static final int A06 = (int) (Kk.A02 * 4.0f);
    public int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final C1059Xc A04;
    public final NX[] A05;

    public NW(C1059Xc c1059Xc, int i10, int i11, int i12, int i13) {
        super(c1059Xc);
        this.A00 = A06;
        this.A04 = c1059Xc;
        setOrientation(0);
        this.A03 = i10;
        this.A01 = i12;
        this.A02 = i13;
        this.A05 = new NX[i11];
        for (int i14 = 0; i14 < i11; i14++) {
            this.A05[i14] = A00();
            addView(this.A05[i14]);
        }
        A01();
    }

    private NX A00() {
        NX nx = new NX(this.A04, this.A01, this.A02);
        int i10 = this.A03;
        LinearLayout.LayoutParams starRatingViewParams = new LinearLayout.LayoutParams(i10, i10);
        starRatingViewParams.gravity = 16;
        nx.setLayoutParams(starRatingViewParams);
        return nx;
    }

    private void A01() {
        int i10 = 0;
        while (true) {
            NX[] nxArr = this.A05;
            int i11 = nxArr.length;
            if (i10 < i11) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) nxArr[i10].getLayoutParams();
                int i12 = i10 == 0 ? 0 : this.A00;
                layoutParams.leftMargin = i12;
                i10++;
            } else {
                requestLayout();
                return;
            }
        }
    }

    private void A02(float f10) {
        for (int i10 = 0; i10 < i; i10++) {
            float fillRatio = Math.min(1.0f, f10 - i10);
            if (fillRatio < 0.0f) {
                fillRatio = 0.0f;
            }
            this.A05[i10].setFillRatio(fillRatio);
        }
    }

    public void setItemSpacing(int i10) {
        this.A00 = i10;
        A01();
    }

    public void setRating(float f10) {
        A02(f10);
    }
}
