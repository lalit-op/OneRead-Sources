package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import javax.annotation.concurrent.GuardedBy;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcns implements zzaty {
    private final ScheduledExecutorService zza;
    private final qb.c zzb;

    @GuardedBy("this")
    private ScheduledFuture zzc;

    @GuardedBy("this")
    private long zzd = -1;

    @GuardedBy("this")
    private long zze = -1;

    @GuardedBy("this")
    private Runnable zzf = null;

    @GuardedBy("this")
    private boolean zzg = false;

    public zzcns(ScheduledExecutorService scheduledExecutorService, qb.c cVar) {
        this.zza = scheduledExecutorService;
        this.zzb = cVar;
        q.B.f17162f.zzc(this);
    }

    @Override // com.google.android.gms.internal.ads.zzaty
    public final void zza(boolean z10) {
        if (z10) {
            zzc();
        } else {
            zzb();
        }
    }

    public final synchronized void zzb() {
        if (this.zzg) {
            return;
        }
        ScheduledFuture scheduledFuture = this.zzc;
        if (scheduledFuture == null || scheduledFuture.isDone()) {
            this.zze = -1L;
        } else {
            this.zzc.cancel(true);
            this.zze = this.zzd - this.zzb.a();
        }
        this.zzg = true;
    }

    public final synchronized void zzc() {
        ScheduledFuture scheduledFuture;
        if (this.zzg) {
            if (this.zze > 0 && (scheduledFuture = this.zzc) != null && scheduledFuture.isCancelled()) {
                this.zzc = this.zza.schedule(this.zzf, this.zze, TimeUnit.MILLISECONDS);
            }
            this.zzg = false;
        }
    }

    public final synchronized void zzd(int i10, Runnable runnable) {
        this.zzf = runnable;
        long j10 = i10;
        this.zzd = this.zzb.a() + j10;
        this.zzc = this.zza.schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }
}
