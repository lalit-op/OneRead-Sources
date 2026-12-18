package com.google.android.gms.internal.ads;

import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
final class zzecn implements zzfuf {
    final /* synthetic */ zzeco zza;

    public zzecn(zzeco zzecoVar) {
        this.zza = zzecoVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        r2 r2VarZza = this.zza.zza.zzd().zza(th2);
        this.zza.zzd.zza(r2VarZza);
        zzezr.zzb(r2VarZza.f17767a, th2, "DelayedBannerAd.onFailure");
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final /* synthetic */ void zzb(Object obj) {
        ((zzcok) obj).zzj();
    }
}
