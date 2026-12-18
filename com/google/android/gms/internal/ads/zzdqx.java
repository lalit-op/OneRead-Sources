package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdqx implements zzdqh {
    private final long zza;
    private final zzdqm zzb;
    private final zzext zzc;

    public zzdqx(long j10, Context context, zzdqm zzdqmVar, zzcgd zzcgdVar, String str) {
        this.zza = j10;
        this.zzb = zzdqmVar;
        zzexv zzexvVarZzu = zzcgdVar.zzu();
        zzexvVarZzu.zzb(context);
        zzexvVarZzu.zza(str);
        this.zzc = zzexvVarZzu.zzc().zza();
    }

    @Override // com.google.android.gms.internal.ads.zzdqh
    public final void zza() {
    }

    @Override // com.google.android.gms.internal.ads.zzdqh
    public final void zzb(z3 z3Var) {
        try {
            this.zzc.zzf(z3Var, new zzdqv(this));
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdqh
    public final void zzc() {
        try {
            this.zzc.zzk(new zzdqw(this));
            this.zzc.zzm(new sb.b(null));
        } catch (RemoteException e4) {
            zzbza.zzl("#007 Could not call remote method.", e4);
        }
    }
}
