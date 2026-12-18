package com.google.android.gms.internal.ads;

import android.content.Context;
import wa.e4;

/* JADX INFO: loaded from: classes2.dex */
final class zzcis implements zzeur {
    private final Context zza;
    private final e4 zzb;
    private final String zzc;
    private final zzchy zzd;
    private final zzcis zze = this;
    private final zzgxl zzf;
    private final zzgxl zzg;
    private final zzgxl zzh;
    private final zzgxl zzi;
    private final zzgxl zzj;
    private final zzgxl zzk;

    public /* synthetic */ zzcis(zzchy zzchyVar, Context context, String str, e4 e4Var, zzcir zzcirVar) {
        this.zzd = zzchyVar;
        this.zza = context;
        this.zzb = e4Var;
        this.zzc = str;
        zzgwy zzgwyVarZza = zzgwz.zza(context);
        this.zzf = zzgwyVarZza;
        zzgwy zzgwyVarZza2 = zzgwz.zza(e4Var);
        this.zzg = zzgwyVarZza2;
        zzgxl zzgxlVarZzc = zzgwx.zzc(new zzeic(zzchyVar.zzo));
        this.zzh = zzgxlVarZzc;
        zzgxl zzgxlVarZzc2 = zzgwx.zzc(zzeih.zza());
        this.zzi = zzgxlVarZzc2;
        zzgxl zzgxlVarZzc3 = zzgwx.zzc(zzczm.zza());
        this.zzj = zzgxlVarZzc3;
        this.zzk = zzgwx.zzc(new zzeup(zzgwyVarZza, zzchyVar.zzp, zzgwyVarZza2, zzchyVar.zzU, zzgxlVarZzc, zzgxlVarZzc2, zzeyz.zza(), zzgxlVarZzc3));
    }

    @Override // com.google.android.gms.internal.ads.zzeur
    public final zzehh zza() {
        Context context = this.zza;
        e4 e4Var = this.zzb;
        String str = this.zzc;
        zzeuo zzeuoVar = (zzeuo) this.zzk.zzb();
        zzeib zzeibVar = (zzeib) this.zzh.zzb();
        zzbzg zzbzgVarZzd = this.zzd.zza.zzd();
        zzgxg.zzb(zzbzgVarZzd);
        return new zzehh(context, e4Var, str, zzeuoVar, zzeibVar, zzbzgVarZzd);
    }
}
