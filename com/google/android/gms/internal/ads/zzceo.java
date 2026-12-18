package com.google.android.gms.internal.ads;

import xa.k;

/* JADX INFO: loaded from: classes2.dex */
final class zzceo implements k {
    private final zzcei zza;
    private final k zzb;

    public zzceo(zzcei zzceiVar, k kVar) {
        this.zza = zzceiVar;
        this.zzb = kVar;
    }

    @Override // xa.k
    public final void zzb() {
        k kVar = this.zzb;
        if (kVar != null) {
            kVar.zzb();
        }
        this.zza.zzX();
    }

    @Override // xa.k
    public final void zzbF() {
    }

    @Override // xa.k
    public final void zzbo() {
    }

    @Override // xa.k
    public final void zzby() {
        k kVar = this.zzb;
        if (kVar != null) {
            kVar.zzby();
        }
    }

    @Override // xa.k
    public final void zze() {
        k kVar = this.zzb;
        if (kVar != null) {
            kVar.zze();
        }
    }

    @Override // xa.k
    public final void zzf(int i10) {
        k kVar = this.zzb;
        if (kVar != null) {
            kVar.zzf(i10);
        }
        this.zza.zzV();
    }
}
