package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgc {
    private final ra.e.c zza;
    private final ra.e.b zzb;
    private ra.e zzc;

    public zzbgc(ra.e.c cVar, ra.e.b bVar) {
        this.zza = cVar;
        this.zzb = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized ra.e zzf(zzber zzberVar) {
        ra.e eVar = this.zzc;
        if (eVar != null) {
            return eVar;
        }
        zzbes zzbesVar = new zzbes(zzberVar);
        this.zzc = zzbesVar;
        return zzbesVar;
    }

    public final zzbfb zzd() {
        zzbfy zzbfyVar = null;
        if (this.zzb == null) {
            return null;
        }
        return new zzbfz(this, zzbfyVar);
    }

    public final zzbfe zze() {
        return new zzbgb(this, null);
    }
}
