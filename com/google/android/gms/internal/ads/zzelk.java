package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzelk implements zzepn {
    private final AtomicReference zza = new AtomicReference();
    private final qb.c zzb;
    private final zzepn zzc;
    private final long zzd;

    public zzelk(zzepn zzepnVar, long j10, qb.c cVar) {
        this.zzb = cVar;
        this.zzc = zzepnVar;
        this.zzd = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 16;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        zzelj zzeljVar = (zzelj) this.zza.get();
        if (zzeljVar == null || zzeljVar.zza()) {
            zzeljVar = new zzelj(this.zzc.zzb(), this.zzd, this.zzb);
            this.zza.set(zzeljVar);
        }
        return zzeljVar.zza;
    }
}
