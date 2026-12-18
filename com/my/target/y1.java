package com.my.target;

import android.content.Context;
import android.view.View;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.views.MediaAdView;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface y1 {
    void a(View view, List<View> list, int i10, MediaAdView mediaAdView);

    void a(NativeAd.NativeAdMediaListener nativeAdMediaListener);

    String c();

    float d();

    NativePromoBanner g();

    void handleAdChoicesClick(Context context);

    void unregisterView();
}
