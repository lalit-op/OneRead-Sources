package com.google.android.gms.internal.ads;

import oa.j;

/* JADX INFO: loaded from: classes2.dex */
final class zzdsu extends fb.d {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzdsz zzc;

    public zzdsu(zzdsz zzdszVar, String str, String str2) {
        this.zzc = zzdszVar;
        this.zza = str;
        this.zzb = str2;
    }

    @Override // oa.c
    public final void onAdFailedToLoad(j jVar) {
        this.zzc.zzl(zzdsz.zzk(jVar), this.zzb);
    }

    @Override // oa.c
    public final /* bridge */ /* synthetic */ void onAdLoaded(fb.c cVar) {
        this.zzc.zzg(this.zza, cVar, this.zzb);
    }
}
