package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzth implements zzuj {
    private final zzuj zza;
    private final long zzb;

    public zzth(zzuj zzujVar, long j10) {
        this.zza = zzujVar;
        this.zzb = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final int zza(zzjo zzjoVar, zzgr zzgrVar, int i10) {
        int iZza = this.zza.zza(zzjoVar, zzgrVar, i10);
        if (iZza != -4) {
            return iZza;
        }
        zzgrVar.zzd = Math.max(0L, zzgrVar.zzd + this.zzb);
        return -4;
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final int zzb(long j10) {
        return this.zza.zzb(j10 - this.zzb);
    }

    public final zzuj zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final void zzd() {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final boolean zze() {
        return this.zza.zze();
    }
}
