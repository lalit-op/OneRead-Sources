package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.AdView;
import oa.j;

/* JADX INFO: loaded from: classes2.dex */
final class zzdss extends oa.b {
    final /* synthetic */ String zza;
    final /* synthetic */ AdView zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzdsz zzd;

    public zzdss(zzdsz zzdszVar, String str, AdView adView, String str2) {
        this.zzd = zzdszVar;
        this.zza = str;
        this.zzb = adView;
        this.zzc = str2;
    }

    @Override // oa.b
    public final void onAdFailedToLoad(j jVar) {
        this.zzd.zzl(zzdsz.zzk(jVar), this.zzc);
    }

    @Override // oa.b
    public final void onAdLoaded() {
        this.zzd.zzg(this.zza, this.zzb, this.zzc);
    }
}
