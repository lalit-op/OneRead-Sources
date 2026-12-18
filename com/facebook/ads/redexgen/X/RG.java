package com.facebook.ads.redexgen.X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import java.util.ArrayList;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class RG extends FrameLayout implements P9 {

    @Nullable
    public TextView A00;

    @Nullable
    public TextView A01;

    @Nullable
    public TextView A02;

    @Nullable
    public TextView A03;
    public final MediaView A04;
    public final NativeAd A05;
    public final PA A06;
    public final ArrayList<View> A07;
    public static String[] A08 = {"LrUXeZd5oXG5wJ7", "S6ePTdxfK6c7yhvbHMQjZqIgQsLDz3QO", "YqVXoEdDoNpK3nL0El5", "Exhg7LXIw6HgSAmcccR052cOKtX3WF", "LN", "59F20xOEewuTmZzPatOKMeF6XI6ZvB1j", "IRBrDKvf2o0dBHWjf99N02m12yrR0Bg7", "KZ90h8EmVWfLUNKv0pT"};
    public static final int A0E = (int) (Kk.A02 * 6.0f);
    public static final int A0D = (int) (Kk.A02 * 8.0f);
    public static final int A0C = (int) (Kk.A02 * 12.0f);
    public static final int A0A = (int) (Kk.A02 * 350.0f);
    public static final int A09 = (int) (Kk.A02 * 250.0f);
    public static final int A0B = (int) (Kk.A02 * 175.0f);

    public RG(C1059Xc c1059Xc, NativeAd nativeAd, J0 j10, J1 j11, NU nu, MediaView mediaView, AdOptionsView adOptionsView) {
        super(c1059Xc);
        this.A07 = new ArrayList<>();
        this.A05 = nativeAd;
        this.A04 = mediaView;
        this.A06 = new PA(c1059Xc, this.A05, j10, nu, adOptionsView);
        PA pa2 = this.A06;
        int i10 = A0C;
        pa2.setPadding(i10, i10, i10, A0E);
        addView(this.A06, new FrameLayout.LayoutParams(-1, -2));
        if (j11 == J1.A09 || j11 == J1.A0B) {
            A07(j10);
        }
        addView(this.A04, new FrameLayout.LayoutParams(-1, -2));
        if (j11 != J1.A0B || this.A05.getAdCreativeType() != NativeAd.AdCreativeType.CAROUSEL) {
            A06(j10);
            A04(j10);
            A05(j10);
        }
        this.A07.add(nu);
        this.A07.add(mediaView);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    private int A00() {
        int measuredHeight;
        int measuredHeight2;
        int measuredHeight3;
        TextView textView = this.A03;
        int titleHeight = 0;
        if (textView != null && textView.getVisibility() == 0) {
            measuredHeight = this.A03.getMeasuredHeight();
        } else {
            measuredHeight = 0;
        }
        TextView textView2 = this.A02;
        if (A08[1].charAt(0) == 'k') {
            throw new RuntimeException();
        }
        String[] strArr = A08;
        strArr[6] = "SrhbzBCrZmwJCsE1GN19GBhRpshhKBl4";
        strArr[5] = "lZXGEU0s5y97LRskCQS4IC0Q6rEMlB8o";
        if (textView2 != null) {
            int linkDescHeight = textView2.getVisibility();
            if (linkDescHeight == 0) {
                measuredHeight2 = this.A02.getMeasuredHeight();
            } else {
                measuredHeight2 = 0;
            }
        } else {
            measuredHeight2 = 0;
        }
        TextView textView3 = this.A00;
        if (textView3 != null) {
            int linkDescHeight2 = textView3.getVisibility();
            if (linkDescHeight2 == 0) {
                measuredHeight3 = this.A00.getMeasuredHeight();
            } else {
                measuredHeight3 = 0;
            }
        } else {
            measuredHeight3 = 0;
        }
        TextView textView4 = this.A01;
        if (A08[1].charAt(0) == 'k') {
            throw new RuntimeException();
        }
        String[] strArr2 = A08;
        strArr2[6] = "nRuc5lutSXPKh9f7kKzdW2kIhLu3nB9m";
        strArr2[5] = "FuxAmHJZMOFMUG38wB3yXnFuBZuRMBRE";
        if (textView4 != null) {
            int linkDescHeight3 = textView4.getVisibility();
            if (linkDescHeight3 == 0) {
                int titleHeight2 = this.A01.getMeasuredHeight();
                int linkDescHeight4 = A0C;
                int titleHeight3 = titleHeight2 + linkDescHeight4;
                int linkDescHeight5 = A0D;
                titleHeight = titleHeight3 + linkDescHeight5;
            }
        }
        int ctaHeight = getMeasuredHeight();
        int linkDescHeight6 = this.A06.getMeasuredHeight();
        return ((((ctaHeight - linkDescHeight6) - measuredHeight) - measuredHeight2) - measuredHeight3) - titleHeight;
    }

    private void A01() {
        TextView textView = this.A03;
        if (textView != null) {
            textView.setLines(1);
        }
        TextView textView2 = this.A02;
        if (textView2 != null) {
            textView2.setLines(1);
        }
        TextView textView3 = this.A00;
        if (textView3 != null) {
            textView3.setLines(1);
        }
    }

    private void A02(int i10) {
        LL.A0N(this.A04, i10 > A0B ? 0 : 8);
        LL.A0N(this.A03, i10 > A0A ? 0 : 8);
        LL.A0N(this.A00, i10 <= A09 ? 8 : 0);
    }

    public static void A03(int i10, int i11, TextView... textViewArr) {
        for (TextView textView : textViewArr) {
            if (textView != null && textView.getVisibility() == 0) {
                int iA04 = LL.A04(textView, i11);
                textView.setLines(iA04 + 1);
                textView.measure(i10, View.MeasureSpec.makeMeasureSpec(textView.getMeasuredHeight() + (textView.getLineHeight() * iA04), 1073741824));
                i11 -= textView.getLineHeight() * iA04;
            }
        }
    }

    private void A04(J0 j10) {
        if (this.A05.getAdBodyText() != null && !this.A05.getAdBodyText().trim().isEmpty()) {
            this.A00 = new TextView(getContext());
            j10.A06(this.A00);
            this.A00.setText(this.A05.getAdBodyText());
            TextView textView = this.A00;
            int i10 = A0C;
            textView.setPadding(i10, 0, i10, 0);
            addView(this.A00, new FrameLayout.LayoutParams(-1, -2));
        }
    }

    private void A05(J0 j10) {
        if (this.A05.hasCallToAction()) {
            this.A01 = new TextView(getContext());
            LL.A0K(this.A01);
            j10.A05(this.A01);
            this.A01.setText(this.A05.getAdCallToAction());
            TextView textView = this.A01;
            int i10 = A0D;
            textView.setPadding(i10, i10, i10, i10);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            int i11 = A0D;
            layoutParams.setMargins(i11, 0, i11, 0);
            addView(this.A01, layoutParams);
            this.A07.add(this.A01);
        }
    }

    private void A06(J0 j10) {
        if (this.A05.getAdHeadline() != null && !this.A05.getAdHeadline().trim().isEmpty()) {
            this.A02 = new TextView(getContext());
            j10.A07(this.A02);
            this.A02.setText(this.A05.getAdHeadline());
            TextView textView = this.A02;
            int i10 = A0C;
            textView.setPadding(i10, A0D, i10, 0);
            addView(this.A02, new FrameLayout.LayoutParams(-1, -2));
        }
    }

    private void A07(J0 j10) {
        if (this.A05.getAdLinkDescription() != null && !this.A05.getAdLinkDescription().trim().isEmpty()) {
            this.A03 = new TextView(getContext());
            j10.A06(this.A03);
            this.A03.setText(this.A05.getAdLinkDescription());
            TextView textView = this.A03;
            int i10 = A0C;
            textView.setPadding(i10, 0, i10, A0D);
            addView(this.A03, new FrameLayout.LayoutParams(-1, -2));
        }
    }

    @Override // com.facebook.ads.redexgen.X.P9
    public View getView() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.P9
    public ArrayList<View> getViewsForInteraction() {
        return this.A07;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        PA pa2 = this.A06;
        int top = pa2.getMeasuredHeight();
        pa2.layout(i10, i11, i12, top + i11);
        int top2 = this.A06.getMeasuredHeight();
        int i14 = i11 + top2;
        TextView textView = this.A03;
        if (textView != null) {
            int top3 = textView.getVisibility();
            if (top3 == 0) {
                int measuredHeight = this.A03.getMeasuredHeight();
                int top4 = i14 + measuredHeight;
                this.A03.layout(i10, i14, i12, top4);
                i14 += measuredHeight;
            }
        }
        MediaView mediaView = this.A04;
        int top5 = mediaView.getMeasuredHeight();
        mediaView.layout(i10, i14, i12, top5 + i14);
        int top6 = this.A04.getMeasuredHeight();
        int i15 = i14 + top6;
        TextView textView2 = this.A02;
        if (textView2 != null) {
            int top7 = textView2.getMeasuredHeight();
            textView2.layout(i10, i15, i12, top7 + i15);
            int top8 = this.A02.getMeasuredHeight();
            i15 += top8;
        }
        TextView textView3 = this.A00;
        if (textView3 != null) {
            int top9 = textView3.getVisibility();
            if (top9 == 0) {
                TextView textView4 = this.A00;
                if (A08[1].charAt(0) == 'k') {
                    throw new RuntimeException();
                }
                A08[3] = "gjv6mmFqHT0";
                int top10 = textView4.getMeasuredHeight();
                textView4.layout(i10, i15, i12, top10 + i15);
            }
        }
        TextView textView5 = this.A01;
        if (textView5 != null) {
            int i16 = A0C + i10;
            int top11 = textView5.getMeasuredHeight();
            int i17 = i13 - top11;
            int top12 = A0C;
            textView5.layout(i16, i17 - top12, i12 - top12, i13 - top12);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int iMin;
        A02(View.MeasureSpec.getSize(i11));
        A01();
        super.onMeasure(i10, i11);
        int requiredHeight = A00();
        int emptySpace = this.A04.getMediaWidth();
        if (emptySpace == 0) {
            iMin = requiredHeight;
        } else {
            int emptySpace2 = this.A04.getMediaHeight();
            if (emptySpace2 == 0 || ((Y6) this.A04.getMediaViewApi()).A0N()) {
                iMin = requiredHeight;
            } else {
                int emptySpace3 = this.A04.getMediaHeight();
                float f10 = emptySpace3;
                int emptySpace4 = this.A04.getMediaWidth();
                float aspectRatio = f10 / emptySpace4;
                int emptySpace5 = this.A04.getMeasuredWidth();
                iMin = Math.min((int) (emptySpace5 * aspectRatio), requiredHeight);
            }
        }
        MediaView mediaView = this.A04;
        int emptySpace6 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        mediaView.measure(i10, emptySpace6);
        if (iMin < requiredHeight) {
            A03(i10, requiredHeight - iMin, this.A02, this.A00, this.A03);
        }
    }

    @Override // com.facebook.ads.redexgen.X.P9
    public final void unregisterView() {
        this.A05.unregisterView();
    }
}
