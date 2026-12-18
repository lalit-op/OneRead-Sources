package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzesq {
    public static zzepn zza(zzeru zzeruVar, zzenl zzenlVar, ScheduledExecutorService scheduledExecutorService, int i10) {
        return i10 == 0 ? new zzent(zzenlVar, 0L, scheduledExecutorService) : new zzent(zzeruVar, 0L, scheduledExecutorService);
    }

    public static zzepn zzb(zzese zzeseVar, ScheduledExecutorService scheduledExecutorService) {
        return new zzent(zzeseVar, ((Long) u.d.f17802c.zzb(zzbar.zzdG)).longValue(), scheduledExecutorService);
    }

    public static zzepn zzc(zzesz zzeszVar, ScheduledExecutorService scheduledExecutorService) {
        return new zzent(zzeszVar, 0L, scheduledExecutorService);
    }
}
