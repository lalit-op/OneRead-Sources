package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import bb.a;
import bb.b;
import oa.f;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface CustomEventBanner extends a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestBannerAd(Context context, b bVar, String str, f fVar, ab.f fVar2, Bundle bundle);
}
