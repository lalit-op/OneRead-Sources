package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes2.dex */
final class zzfuv implements Executor {
    final /* synthetic */ Executor zza;
    final /* synthetic */ zzfsx zzb;

    public zzfuv(Executor executor, zzfsx zzfsxVar) {
        this.zza = executor;
        this.zzb = zzfsxVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.zza.execute(runnable);
        } catch (RejectedExecutionException e4) {
            this.zzb.zze(e4);
        }
    }
}
