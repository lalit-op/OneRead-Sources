package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqr extends zzbfk {
    private final db.a.c zza;

    public zzbqr(db.a.c cVar) {
        this.zza = cVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbfl
    public final void zze(zzbfu zzbfuVar) {
        this.zza.onNativeAdLoaded(new zzbqk(zzbfuVar));
    }
}
