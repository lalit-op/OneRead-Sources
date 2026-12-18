package com.google.android.gms.internal.ads;

import android.content.Context;
import ya.z0;

/* JADX INFO: loaded from: classes2.dex */
final class zzbwm extends zzbxg {
    private final qb.c zzb;
    private final zzbwm zzc = this;
    private final zzgxl zzd;
    private final zzgxl zze;
    private final zzgxl zzf;
    private final zzgxl zzg;
    private final zzgxl zzh;
    private final zzgxl zzi;
    private final zzgxl zzj;
    private final zzgxl zzk;

    public /* synthetic */ zzbwm(Context context, qb.c cVar, z0 z0Var, zzbxf zzbxfVar, zzbwl zzbwlVar) {
        this.zzb = cVar;
        zzgwy zzgwyVarZza = zzgwz.zza(context);
        this.zzd = zzgwyVarZza;
        zzgwy zzgwyVarZza2 = zzgwz.zza(z0Var);
        this.zze = zzgwyVarZza2;
        zzgwy zzgwyVarZza3 = zzgwz.zza(zzbxfVar);
        this.zzf = zzgwyVarZza3;
        this.zzg = zzgwx.zzc(new zzbwe(zzgwyVarZza, zzgwyVarZza2, zzgwyVarZza3));
        zzgwy zzgwyVarZza4 = zzgwz.zza(cVar);
        this.zzh = zzgwyVarZza4;
        zzgxl zzgxlVarZzc = zzgwx.zzc(new zzbwg(zzgwyVarZza4, zzgwyVarZza2, zzgwyVarZza3));
        this.zzi = zzgxlVarZzc;
        zzbwi zzbwiVar = new zzbwi(zzgwyVarZza4, zzgxlVarZzc);
        this.zzj = zzbwiVar;
        this.zzk = zzgwx.zzc(new zzbxl(zzgwyVarZza, zzbwiVar));
    }

    @Override // com.google.android.gms.internal.ads.zzbxg
    public final zzbwd zza() {
        return (zzbwd) this.zzg.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzbxg
    public final zzbwh zzb() {
        return new zzbwh(this.zzb, (zzbwf) this.zzi.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzbxg
    public final zzbxk zzc() {
        return (zzbxk) this.zzk.zzb();
    }
}
