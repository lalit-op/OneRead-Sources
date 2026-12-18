package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzent implements zzepn {
    private final zzepn zza;
    private final long zzb;
    private final ScheduledExecutorService zzc;

    public zzent(zzepn zzepnVar, long j10, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zzepnVar;
        this.zzb = j10;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        zzfut zzfutVarZzb = this.zza.zzb();
        long j10 = this.zzb;
        if (j10 > 0) {
            zzfutVarZzb = zzfuj.zzn(zzfutVarZzb, j10, TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzfuj.zzf(zzfutVarZzb, Throwable.class, new zzftq() { // from class: com.google.android.gms.internal.ads.zzens
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return zzfuj.zzh(null);
            }
        }, zzbzn.zzf);
    }
}
