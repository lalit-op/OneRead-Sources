package com.google.android.gms.ads.mediation.customevent;

import ab.z;
import android.content.Context;
import android.os.Bundle;
import bb.a;
import bb.d;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface CustomEventNative extends a {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestNativeAd(Context context, d dVar, String str, z zVar, Bundle bundle);
}
