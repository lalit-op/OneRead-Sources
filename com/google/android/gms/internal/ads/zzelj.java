package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzelj {
    public final zzfut zza;
    private final long zzb;
    private final qb.c zzc;

    public zzelj(zzfut zzfutVar, long j10, qb.c cVar) {
        this.zza = zzfutVar;
        this.zzc = cVar;
        this.zzb = cVar.a() + j10;
    }

    public final boolean zza() {
        return this.zzb < this.zzc.a();
    }
}
