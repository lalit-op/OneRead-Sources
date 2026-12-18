package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzacl extends zzaai {
    private final long zza;

    public zzacl(zzzv zzzvVar, long j10) {
        super(zzzvVar);
        zzdl.zzd(zzzvVar.zzf() >= j10);
        this.zza = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzaai, com.google.android.gms.internal.ads.zzzv
    public final long zzd() {
        return super.zzd() - this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaai, com.google.android.gms.internal.ads.zzzv
    public final long zze() {
        return super.zze() - this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaai, com.google.android.gms.internal.ads.zzzv
    public final long zzf() {
        return super.zzf() - this.zza;
    }
}
