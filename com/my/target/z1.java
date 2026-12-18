package com.my.target;

import android.content.Context;
import android.view.View;
import com.my.target.nativeads.NativeBannerAd;
import com.my.target.nativeads.banners.NativeBanner;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface z1 {
    void a(NativeBannerAd.NativeBannerAdMediaListener nativeBannerAdMediaListener);

    String c();

    float d();

    NativeBanner h();

    void handleAdChoicesClick(Context context);

    void registerView(View view, List<View> list, int i10);

    void unregisterView();
}
