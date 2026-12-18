package com.google.android.gms.internal.ads;

import ra.h;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgf extends zzbfk {
    private final h.a zza;

    public zzbgf(h.a aVar) {
        this.zza = aVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbfl
    public final void zze(zzbfu zzbfuVar) {
        this.zza.onUnifiedNativeAdLoaded(new zzbfv(zzbfuVar));
    }
}
