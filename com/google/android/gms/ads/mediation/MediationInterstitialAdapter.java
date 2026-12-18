package com.google.android.gms.ads.mediation;

import ab.f;
import ab.g;
import ab.s;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface MediationInterstitialAdapter extends g {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, s sVar, Bundle bundle, f fVar, Bundle bundle2);

    void showInterstitial();
}
