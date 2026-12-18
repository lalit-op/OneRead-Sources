package com.google.android.gms.internal.ads;

import android.os.Binder;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdtj {
    private final zzfuu zza;
    private final zzfuu zzb;
    private final zzdur zzc;
    private final zzgws zzd;

    public zzdtj(zzfuu zzfuuVar, zzfuu zzfuuVar2, zzdur zzdurVar, zzgws zzgwsVar) {
        this.zza = zzfuuVar;
        this.zzb = zzfuuVar2;
        this.zzc = zzdurVar;
        this.zzd = zzgwsVar;
    }

    public final /* synthetic */ zzfut zza(zzbtn zzbtnVar, int i10, zzdvi zzdviVar) {
        return ((zzdxp) this.zzd.zzb()).zzc(zzbtnVar, i10);
    }

    public final zzfut zzb(final zzbtn zzbtnVar) {
        String str = zzbtnVar.zzd;
        h1 h1Var = q.B.f17160c;
        zzfut zzfutVarZzg = h1.I(str) ? zzfuj.zzg(new zzdvi(1)) : zzfuj.zzf(this.zza.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdtg
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzc(zzbtnVar);
            }
        }), ExecutionException.class, new zzftq() { // from class: com.google.android.gms.internal.ads.zzdth
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return zzfuj.zzg(((ExecutionException) obj).getCause());
            }
        }, this.zzb);
        final int callingUid = Binder.getCallingUid();
        return zzfuj.zzf(zzfutVarZzg, zzdvi.class, new zzftq() { // from class: com.google.android.gms.internal.ads.zzdti
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return this.zza.zza(zzbtnVar, callingUid, (zzdvi) obj);
            }
        }, this.zzb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InputStream zzc(zzbtn zzbtnVar) {
        zzbzs zzbzsVar;
        final zzdur zzdurVar = this.zzc;
        synchronized (zzdurVar.zzb) {
            if (zzdurVar.zzc) {
                zzbzsVar = zzdurVar.zza;
            } else {
                zzdurVar.zzc = true;
                zzdurVar.zze = zzbtnVar;
                zzdurVar.zzf.checkAvailabilityAndConnect();
                zzdurVar.zza.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzduq
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzdurVar.zza();
                    }
                }, zzbzn.zzf);
                zzbzsVar = zzdurVar.zza;
            }
        }
        return (InputStream) zzbzsVar.get(((Integer) u.d.f17802c.zzb(zzbar.zzfc)).intValue(), TimeUnit.SECONDS);
    }
}
