package com.google.android.gms.internal.ads;

import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
final class zzblj implements zzbzw {
    final /* synthetic */ zzbll zza;

    public zzblj(zzbll zzbllVar) {
        this.zza = zzbllVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbzw
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        x0.a("Releasing engine reference.");
        this.zza.zzb.zzd();
    }
}
