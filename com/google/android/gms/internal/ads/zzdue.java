package com.google.android.gms.internal.ads;

import android.os.Binder;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdue {
    private final ScheduledExecutorService zza;
    private final zzfuu zzb;
    private final zzfuu zzc;
    private final zzduv zzd;
    private final zzgws zze;

    public zzdue(ScheduledExecutorService scheduledExecutorService, zzfuu zzfuuVar, zzfuu zzfuuVar2, zzduv zzduvVar, zzgws zzgwsVar) {
        this.zza = scheduledExecutorService;
        this.zzb = zzfuuVar;
        this.zzc = zzfuuVar2;
        this.zzd = zzduvVar;
        this.zze = zzgwsVar;
    }

    public final /* synthetic */ zzfut zza(zzbtn zzbtnVar, int i10, Throwable th2) {
        return ((zzdxp) this.zze.zzb()).zzd(zzbtnVar, i10);
    }

    public final zzfut zzb(final zzbtn zzbtnVar) {
        zzfut zzfutVarZzb;
        String str = zzbtnVar.zzd;
        h1 h1Var = q.B.f17160c;
        if (h1.I(str)) {
            zzfutVarZzb = zzfuj.zzg(new zzdvi(1));
        } else {
            zzfutVarZzb = ((Boolean) u.d.f17802c.zzb(zzbar.zzhc)).booleanValue() ? this.zzc.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzduc
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zzc(zzbtnVar);
                }
            }) : this.zzd.zzb(zzbtnVar);
        }
        final int callingUid = Binder.getCallingUid();
        return zzfuj.zzf((zzfua) zzfuj.zzn(zzfua.zzv(zzfutVarZzb), ((Integer) u.d.f17802c.zzb(zzbar.zzfc)).intValue(), TimeUnit.SECONDS, this.zza), Throwable.class, new zzftq() { // from class: com.google.android.gms.internal.ads.zzdud
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return this.zza.zza(zzbtnVar, callingUid, (Throwable) obj);
            }
        }, this.zzb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InputStream zzc(zzbtn zzbtnVar) {
        return (InputStream) this.zzd.zzb(zzbtnVar).get(((Integer) u.d.f17802c.zzb(zzbar.zzfc)).intValue(), TimeUnit.SECONDS);
    }
}
