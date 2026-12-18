package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Dw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C0575Dw extends Y5 {
    public P9 A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A04(NativeAdLayout nativeAdLayout, C1059Xc c1059Xc, NativeAd nativeAd, J0 j10) {
        NU nu = new NU(c1059Xc);
        MediaView mediaView = new MediaView(c1059Xc);
        AdOptionsView adOptionsView = new AdOptionsView(c1059Xc, nativeAd, nativeAdLayout);
        j10.A09(adOptionsView, 28);
        this.A00 = new RG(c1059Xc, nativeAd, j10, C0971Tp.A0L(nativeAd.getInternalNativeAd()).A17(), nu, mediaView, adOptionsView);
        LL.A0M(nativeAdLayout, j10.A00());
        nativeAd.registerViewForInteraction(nativeAdLayout, mediaView, nu, this.A00.getViewsForInteraction());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        nativeAdLayout.addView(this.A00.getView(), layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.C5K, com.facebook.ads.internal.api.AdComponentViewParentApi
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.A00.unregisterView();
    }
}
