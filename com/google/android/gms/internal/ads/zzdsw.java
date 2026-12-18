package com.google.android.gms.internal.ads;

import oa.j;

/* JADX INFO: loaded from: classes2.dex */
final class zzdsw extends oa.b {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdsz zzb;

    public zzdsw(zzdsz zzdszVar, String str) {
        this.zzb = zzdszVar;
        this.zza = str;
    }

    @Override // oa.b
    public final void onAdFailedToLoad(j jVar) {
        this.zzb.zzl(zzdsz.zzk(jVar), this.zza);
    }
}
