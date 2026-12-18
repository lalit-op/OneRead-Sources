package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzarr implements Callable {
    private final zzaqx zza;
    private final zzamv zzb;

    public zzarr(zzaqx zzaqxVar, zzamv zzamvVar) {
        this.zza = zzaqxVar;
        this.zzb = zzamvVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws ExecutionException, InterruptedException {
        if (this.zza.zzl() != null) {
            this.zza.zzl().get();
        }
        zzans zzansVarZzc = this.zza.zzc();
        if (zzansVarZzc == null) {
            return null;
        }
        try {
            synchronized (this.zzb) {
                try {
                    zzamv zzamvVar = this.zzb;
                    byte[] bArrZzax = zzansVarZzc.zzax();
                    zzamvVar.zzak(bArrZzax, 0, bArrZzax.length, zzgpy.zza());
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return null;
        } catch (zzgqy | NullPointerException unused) {
            return null;
        }
    }
}
