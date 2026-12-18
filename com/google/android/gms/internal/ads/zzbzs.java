package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public class zzbzs implements zzfut {
    private final zzfvc zza = zzfvc.zzf();

    private static final boolean zza(boolean z10) {
        if (!z10) {
            q.B.f17163g.zzt(new IllegalStateException("Provided SettableFuture with multiple values."), "SettableFuture");
        }
        return z10;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.zza.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.zza.get();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return this.zza.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.zza.isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzfut
    public final void zzc(Runnable runnable, Executor executor) {
        this.zza.zzc(runnable, executor);
    }

    public final boolean zzd(Object obj) {
        boolean zZzd = this.zza.zzd(obj);
        zza(zZzd);
        return zZzd;
    }

    public final boolean zze(Throwable th2) {
        boolean zZze = this.zza.zze(th2);
        zza(zZze);
        return zZze;
    }
}
