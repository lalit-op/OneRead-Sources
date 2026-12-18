package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzfuz extends zzfuw implements ScheduledExecutorService {
    final ScheduledExecutorService zza;

    public zzfuz(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        scheduledExecutorService.getClass();
        this.zza = scheduledExecutorService;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        zzfvj zzfvjVarZzf = zzfvj.zzf(runnable, null);
        return new zzfux(zzfvjVarZzf, this.zza.schedule(zzfvjVarZzf, j10, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j10, TimeUnit timeUnit) {
        zzfvj zzfvjVar = new zzfvj(callable);
        return new zzfux(zzfvjVar, this.zza.schedule(zzfvjVar, j10, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        zzfuy zzfuyVar = new zzfuy(runnable);
        return new zzfux(zzfuyVar, this.zza.scheduleAtFixedRate(zzfuyVar, j10, j11, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        zzfuy zzfuyVar = new zzfuy(runnable);
        return new zzfux(zzfuyVar, this.zza.scheduleWithFixedDelay(zzfuyVar, j10, j11, timeUnit));
    }
}
