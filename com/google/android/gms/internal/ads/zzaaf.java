package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaaf implements zzaax {
    private final zzaah zza;
    private final long zzb;

    public zzaaf(zzaah zzaahVar, long j10) {
        this.zza = zzaahVar;
        this.zzb = j10;
    }

    private final zzaay zza(long j10, long j11) {
        return new zzaay((j10 * 1000000) / ((long) this.zza.zze), this.zzb + j11);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        zzdl.zzb(this.zza.zzk);
        zzaah zzaahVar = this.zza;
        zzaag zzaagVar = zzaahVar.zzk;
        long[] jArr = zzaagVar.zza;
        long[] jArr2 = zzaagVar.zzb;
        int iZzd = zzew.zzd(jArr, zzaahVar.zzb(j10), true, false);
        zzaay zzaayVarZza = zza(iZzd == -1 ? 0L : jArr[iZzd], iZzd != -1 ? jArr2[iZzd] : 0L);
        if (zzaayVarZza.zzb == j10 || iZzd == jArr.length - 1) {
            return new zzaav(zzaayVarZza, zzaayVarZza);
        }
        int i10 = iZzd + 1;
        return new zzaav(zzaayVarZza, zza(jArr[i10], jArr2[i10]));
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return true;
    }
}
