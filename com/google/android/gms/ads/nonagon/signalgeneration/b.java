package com.google.android.gms.ads.nonagon.signalgeneration;

import ya.x0;

/* JADX INFO: loaded from: classes.dex */
public final class b extends za.b {
    @Override // oa.c
    public final void onAdFailedToLoad(oa.j jVar) {
        x0.a("Failed to load ad with error code: " + jVar.f15026a);
    }

    @Override // oa.c
    public final /* synthetic */ void onAdLoaded(za.a aVar) {
        x0.a("Ad is loaded.");
    }
}
