package com.google.android.gms.internal.ads;

import android.content.Context;
import wa.e4;
import wa.z3;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdqt implements zzdqh {
    private final long zza;
    private final zzeij zzb;

    public zzdqt(long j10, Context context, zzdqm zzdqmVar, zzcgd zzcgdVar, String str) {
        this.zza = j10;
        zzewh zzewhVarZzt = zzcgdVar.zzt();
        zzewhVarZzt.zzc(context);
        zzewhVarZzt.zza(new e4());
        zzewhVarZzt.zzb(str);
        zzeij zzeijVarZza = zzewhVarZzt.zzd().zza();
        this.zzb = zzeijVarZza;
        zzeijVarZza.zzD(new zzdqs(this, zzdqmVar));
    }

    @Override // com.google.android.gms.internal.ads.zzdqh
    public final void zza() {
        this.zzb.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzdqh
    public final void zzb(z3 z3Var) {
        this.zzb.zzaa(z3Var);
    }

    @Override // com.google.android.gms.internal.ads.zzdqh
    public final void zzc() {
        this.zzb.zzW(new sb.b(null));
    }
}
