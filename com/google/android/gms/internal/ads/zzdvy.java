package com.google.android.gms.internal.ads;

import android.os.Binder;
import java.util.concurrent.ExecutionException;
import va.q;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdvy {
    private final zzfuu zza;
    private final zzfuu zzb;
    private final zzdwt zzc;
    private final zzgws zzd;

    public zzdvy(zzfuu zzfuuVar, zzfuu zzfuuVar2, zzdwt zzdwtVar, zzgws zzgwsVar) {
        this.zza = zzfuuVar;
        this.zzb = zzfuuVar2;
        this.zzc = zzdwtVar;
        this.zzd = zzgwsVar;
    }

    public final zzfut zza(zzbsv zzbsvVar) {
        return this.zzc.zza(zzbsvVar, ((Long) u.d.f17802c.zzb(zzbar.zzjI)).longValue());
    }

    public final /* synthetic */ zzfut zzb(zzbsv zzbsvVar, int i10, zzdvi zzdviVar) {
        return ((zzdxz) this.zzd.zzb()).zzb(zzbsvVar, i10);
    }

    public final zzfut zzc(final zzbsv zzbsvVar) {
        String str = zzbsvVar.zzf;
        h1 h1Var = q.B.f17160c;
        zzfut zzfutVarZzg = h1.I(str) ? zzfuj.zzg(new zzdvi(1, "Ads service proxy force local")) : zzfuj.zzf(zzfuj.zzk(new zzftp() { // from class: com.google.android.gms.internal.ads.zzdvv
            @Override // com.google.android.gms.internal.ads.zzftp
            public final zzfut zza() {
                return this.zza.zza(zzbsvVar);
            }
        }, this.zza), ExecutionException.class, new zzftq() { // from class: com.google.android.gms.internal.ads.zzdvw
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                Throwable cause = (ExecutionException) obj;
                if (cause.getCause() != null) {
                    cause = cause.getCause();
                }
                return zzfuj.zzg(cause);
            }
        }, this.zzb);
        final int callingUid = Binder.getCallingUid();
        return zzfuj.zzf(zzfutVarZzg, zzdvi.class, new zzftq() { // from class: com.google.android.gms.internal.ads.zzdvx
            @Override // com.google.android.gms.internal.ads.zzftq
            public final zzfut zza(Object obj) {
                return this.zza.zzb(zzbsvVar, callingUid, (zzdvi) obj);
            }
        }, this.zzb);
    }
}
