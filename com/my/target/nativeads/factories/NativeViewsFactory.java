package com.my.target.nativeads.factories;

import android.content.Context;
import com.my.target.nativeads.views.IconAdView;
import com.my.target.nativeads.views.MediaAdView;
import com.my.target.nativeads.views.NativeAdCardView;
import com.my.target.nativeads.views.NativeAdChoicesView;
import com.my.target.nativeads.views.NativeAdView;
import com.my.target.nativeads.views.NativeBannerAdView;
import com.my.target.nativeads.views.PromoCardRecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class NativeViewsFactory {
    public static IconAdView getIconAdView(Context context) {
        return new IconAdView(context);
    }

    public static MediaAdView getMediaAdView(Context context) {
        return new MediaAdView(context);
    }

    public static NativeAdCardView getNativeAdCardView(Context context) {
        return new NativeAdCardView(context);
    }

    public static NativeAdChoicesView getNativeAdChoicesView(Context context) {
        return new NativeAdChoicesView(context);
    }

    public static NativeAdView getNativeAdView(Context context) {
        return new NativeAdView(context, null, 0, false, -1.0f, -1);
    }

    public static NativeAdView getNativeAdViewWithExtendedCards(float f10, int i10, Context context) {
        return new NativeAdView(context, null, 0, true, f10, i10);
    }

    public static NativeAdView getNativeAdViewWithExtendedCards(Context context) {
        return new NativeAdView(context, null, 0, true, -1.0f, -1);
    }

    public static NativeBannerAdView getNativeBannerAdView(Context context) {
        return new NativeBannerAdView(context);
    }

    public static PromoCardRecyclerView getPromoCardRecyclerView(float f10, int i10, Context context) {
        return new PromoCardRecyclerView(context, null, 0, f10, i10);
    }

    public static PromoCardRecyclerView getPromoCardRecyclerView(Context context) {
        return new PromoCardRecyclerView(context);
    }
}
