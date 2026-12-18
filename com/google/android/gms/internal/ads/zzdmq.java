package com.google.android.gms.internal.ads;

import android.content.Context;
import wa.e4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdmq {
    private final zzceu zza;
    private final Context zzb;
    private final zzapw zzc;
    private final zzbbt zzd;
    private final zzbzg zze;
    private final va.a zzf;
    private final zzawe zzg;
    private final zzcxd zzh;

    public zzdmq(zzceu zzceuVar, Context context, zzapw zzapwVar, zzbbt zzbbtVar, zzbzg zzbzgVar, va.a aVar, zzawe zzaweVar, zzcxd zzcxdVar) {
        this.zza = zzceuVar;
        this.zzb = context;
        this.zzc = zzapwVar;
        this.zzd = zzbbtVar;
        this.zze = zzbzgVar;
        this.zzf = aVar;
        this.zzg = zzaweVar;
        this.zzh = zzcxdVar;
    }

    public final zzcei zza(e4 e4Var, zzeyc zzeycVar, zzeyf zzeyfVar) {
        return zzceu.zza(this.zzb, zzcfx.zzc(e4Var), e4Var.f17659a, false, false, this.zzc, this.zzd, this.zze, null, new zzdmf(this), this.zzf, this.zzg, zzeycVar, zzeyfVar);
    }
}
