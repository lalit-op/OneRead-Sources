package com.google.android.gms.ads.mediation.customevent;

import ab.f;
import android.content.Context;
import android.os.Bundle;
import bb.a;
import bb.c;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface CustomEventInterstitial extends a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, c cVar, String str, f fVar, Bundle bundle);

    void showInterstitial();
}
