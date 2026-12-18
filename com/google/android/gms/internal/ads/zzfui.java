package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfui {
    private final boolean zza;
    private final zzfqk zzb;

    public /* synthetic */ zzfui(boolean z10, zzfqk zzfqkVar, zzfuh zzfuhVar) {
        this.zza = z10;
        this.zzb = zzfqkVar;
    }

    public final zzfut zza(Callable callable, Executor executor) {
        return new zzftw(this.zzb, this.zza, executor, callable);
    }
}
