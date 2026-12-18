package com.google.android.gms.internal.ads;

import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbvj extends zzbvc {
    private final fb.d zza;
    private final fb.c zzb;

    public zzbvj(fb.d dVar, fb.c cVar) {
        this.zza = dVar;
        this.zzb = cVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbvd
    public final void zze(int i10) {
    }

    @Override // com.google.android.gms.internal.ads.zzbvd
    public final void zzf(r2 r2Var) {
        if (this.zza != null) {
            this.zza.onAdFailedToLoad(r2Var.t());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvd
    public final void zzg() {
        fb.d dVar = this.zza;
        if (dVar != null) {
            dVar.onAdLoaded(this.zzb);
        }
    }
}
