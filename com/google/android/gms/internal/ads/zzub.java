package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzub implements zzwn {
    public long zza;
    public long zzb;
    public zzwm zzc;
    public zzub zzd;

    public zzub(long j10, int i10) {
        zze(j10, 65536);
    }

    public final int zza(long j10) {
        long j11 = j10 - this.zza;
        int i10 = this.zzc.zzb;
        return (int) j11;
    }

    public final zzub zzb() {
        this.zzc = null;
        zzub zzubVar = this.zzd;
        this.zzd = null;
        return zzubVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwn
    public final zzwm zzc() {
        zzwm zzwmVar = this.zzc;
        zzwmVar.getClass();
        return zzwmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzwn
    public final zzwn zzd() {
        zzub zzubVar = this.zzd;
        if (zzubVar == null || zzubVar.zzc == null) {
            return null;
        }
        return zzubVar;
    }

    public final void zze(long j10, int i10) {
        zzdl.zzf(this.zzc == null);
        this.zza = j10;
        this.zzb = j10 + 65536;
    }
}
