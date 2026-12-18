package com.google.android.gms.internal.ads;

import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbvp extends zzbvc {
    private final gb.b zza;
    private final zzbvq zzb;

    public zzbvp(gb.b bVar, zzbvq zzbvqVar) {
        this.zza = bVar;
        this.zzb = zzbvqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbvd
    public final void zze(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzbvd
    public final void zzf(r2 r2Var) {
        gb.b bVar = this.zza;
        if (bVar != null) {
            bVar.onAdFailedToLoad(r2Var.t());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvd
    public final void zzg() {
        zzbvq zzbvqVar;
        gb.b bVar = this.zza;
        if (bVar == null || (zzbvqVar = this.zzb) == null) {
            return;
        }
        bVar.onAdLoaded(zzbvqVar);
    }
}
