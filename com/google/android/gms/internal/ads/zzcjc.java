package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzcjc implements zzdqj {
    private final Long zza;
    private final String zzb;
    private final zzchy zzc;
    private final zzcjg zzd;
    private final zzcjc zze = this;

    public /* synthetic */ zzcjc(zzchy zzchyVar, zzcjg zzcjgVar, Long l10, String str, zzcjb zzcjbVar) {
        this.zzc = zzchyVar;
        this.zzd = zzcjgVar;
        this.zza = l10;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzdqj
    public final zzdqt zza() {
        long jLongValue = this.zza.longValue();
        zzcjg zzcjgVar = this.zzd;
        return zzdqu.zza(jLongValue, zzcjgVar.zza, zzdqn.zzc(zzcjgVar.zzb), this.zzc, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzdqj
    public final zzdqx zzb() {
        long jLongValue = this.zza.longValue();
        zzcjg zzcjgVar = this.zzd;
        return zzdqy.zza(jLongValue, zzcjgVar.zza, zzdqn.zzc(zzcjgVar.zzb), this.zzc, this.zzb);
    }
}
