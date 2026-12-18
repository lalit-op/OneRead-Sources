package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzacg {
    protected final zzabb zza;

    public zzacg(zzabb zzabbVar) {
        this.zza = zzabbVar;
    }

    public abstract boolean zza(zzen zzenVar);

    public abstract boolean zzb(zzen zzenVar, long j10);

    public final boolean zzf(zzen zzenVar, long j10) {
        return zza(zzenVar) && zzb(zzenVar, j10);
    }
}
