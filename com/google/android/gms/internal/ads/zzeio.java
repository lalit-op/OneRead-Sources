package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import wa.a0;
import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeio {
    private final zzdgt zza;
    private final zzeib zzb;
    private final zzcur zzc;

    public zzeio(zzdgt zzdgtVar, zzfdk zzfdkVar) {
        this.zza = zzdgtVar;
        final zzeib zzeibVar = new zzeib(zzfdkVar);
        this.zzb = zzeibVar;
        final zzbkg zzbkgVarZzg = zzdgtVar.zzg();
        this.zzc = new zzcur() { // from class: com.google.android.gms.internal.ads.zzein
            @Override // com.google.android.gms.internal.ads.zzcur
            public final void zza(r2 r2Var) {
                zzeib zzeibVar2 = zzeibVar;
                zzbkg zzbkgVar = zzbkgVarZzg;
                zzeibVar2.zza(r2Var);
                if (zzbkgVar != null) {
                    try {
                        zzbkgVar.zzf(r2Var);
                    } catch (RemoteException e4) {
                        zzbza.zzl("#007 Could not call remote method.", e4);
                    }
                }
                if (zzbkgVar != null) {
                    try {
                        zzbkgVar.zze(r2Var.f17767a);
                    } catch (RemoteException e10) {
                        zzbza.zzl("#007 Could not call remote method.", e10);
                    }
                }
            }
        };
    }

    public final zzcur zza() {
        return this.zzc;
    }

    public final zzcwc zzb() {
        return this.zzb;
    }

    public final zzden zzc() {
        return new zzden(this.zza, this.zzb.zzc());
    }

    public final zzeib zzd() {
        return this.zzb;
    }

    public final void zze(a0 a0Var) {
        this.zzb.zze(a0Var);
    }
}
