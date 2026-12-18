package com.google.android.gms.internal.ads;

import android.content.Context;
import va.q;
import wa.u;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcte implements zzcxj {
    private final Context zza;
    private final zzeyx zzb;
    private final zzbzg zzc;
    private final z0 zzd;
    private final zzdrk zze;
    private final zzfep zzf;

    public zzcte(Context context, zzeyx zzeyxVar, zzbzg zzbzgVar, z0 z0Var, zzdrk zzdrkVar, zzfep zzfepVar) {
        this.zza = context;
        this.zzb = zzeyxVar;
        this.zzc = zzbzgVar;
        this.zzd = z0Var;
        this.zze = zzdrkVar;
        this.zzf = zzfepVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcxj
    public final void zzb(zzeyo zzeyoVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzcxj
    public final void zzbA(zzbtn zzbtnVar) {
        String strZzb;
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzdz)).booleanValue()) {
            zzbyd zzbydVarZzh = this.zzd.zzh();
            va.e eVar = q.B.f17167k;
            Context context = this.zza;
            zzbzg zzbzgVar = this.zzc;
            String str = this.zzb.zzf;
            zzfep zzfepVar = this.zzf;
            if (zzbydVarZzh != null) {
                eVar.getClass();
                strZzb = zzbydVarZzh.zzb();
            } else {
                strZzb = null;
            }
            eVar.a(context, zzbzgVar, false, zzbydVarZzh, strZzb, str, null, zzfepVar);
        }
        this.zze.zzr();
    }
}
