package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzrx implements zzsq, zzsp {
    public final zzsq zza;
    long zzb;
    private zzsp zzc;
    private zzrw[] zzd = new zzrw[0];
    private long zze = 0;

    public zzrx(zzsq zzsqVar, boolean z10, long j10, long j11) {
        this.zza = zzsqVar;
        this.zzb = j11;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zza(long j10, zzkq zzkqVar) {
        if (j10 == 0) {
            return 0L;
        }
        long jZzr = zzew.zzr(zzkqVar.zzf, 0L, j10);
        long j11 = zzkqVar.zzg;
        long j12 = this.zzb;
        long jZzr2 = zzew.zzr(j11, 0L, j12 == Long.MIN_VALUE ? Long.MAX_VALUE : j12 - j10);
        if (jZzr != zzkqVar.zzf || jZzr2 != zzkqVar.zzg) {
            zzkqVar = new zzkq(jZzr, jZzr2);
        }
        return this.zza.zza(j10, zzkqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final long zzb() {
        long jZzb = this.zza.zzb();
        if (jZzb != Long.MIN_VALUE) {
            long j10 = this.zzb;
            if (j10 == Long.MIN_VALUE || jZzb < j10) {
                return jZzb;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final long zzc() {
        long jZzc = this.zza.zzc();
        if (jZzc != Long.MIN_VALUE) {
            long j10 = this.zzb;
            if (j10 == Long.MIN_VALUE || jZzc < j10) {
                return jZzc;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zzd() {
        if (zzq()) {
            long j10 = this.zze;
            this.zze = -9223372036854775807L;
            long jZzd = zzd();
            return jZzd != -9223372036854775807L ? jZzd : j10;
        }
        long jZzd2 = this.zza.zzd();
        if (jZzd2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        zzdl.zzf(jZzd2 >= 0);
        long j11 = this.zzb;
        zzdl.zzf(j11 == Long.MIN_VALUE || jZzd2 <= j11);
        return jZzd2;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zze(long j10) {
        this.zze = -9223372036854775807L;
        boolean z10 = false;
        for (zzrw zzrwVar : this.zzd) {
            if (zzrwVar != null) {
                zzrwVar.zzc();
            }
        }
        long jZze = this.zza.zze(j10);
        if (jZze == j10) {
            z10 = true;
        } else if (jZze >= 0) {
            long j11 = this.zzb;
            if (j11 == Long.MIN_VALUE || jZze <= j11) {
                z10 = true;
            }
        }
        zzdl.zzf(z10);
        return jZze;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zzf(zzwe[] zzweVarArr, boolean[] zArr, zzuj[] zzujVarArr, boolean[] zArr2, long j10) {
        int length = zzujVarArr.length;
        this.zzd = new zzrw[length];
        zzuj[] zzujVarArr2 = new zzuj[length];
        int i10 = 0;
        while (true) {
            zzuj zzujVar = null;
            if (i10 >= zzujVarArr.length) {
                break;
            }
            zzrw[] zzrwVarArr = this.zzd;
            zzrw zzrwVar = (zzrw) zzujVarArr[i10];
            zzrwVarArr[i10] = zzrwVar;
            if (zzrwVar != null) {
                zzujVar = zzrwVar.zza;
            }
            zzujVarArr2[i10] = zzujVar;
            i10++;
        }
        long jZzf = this.zza.zzf(zzweVarArr, zArr, zzujVarArr2, zArr2, j10);
        long j11 = (zzq() && j10 == 0) ? 0L : j10;
        this.zze = -9223372036854775807L;
        boolean z10 = true;
        if (jZzf != j11) {
            if (jZzf >= 0) {
                long j12 = this.zzb;
                if (j12 != Long.MIN_VALUE && jZzf > j12) {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
        }
        zzdl.zzf(z10);
        for (int i11 = 0; i11 < zzujVarArr.length; i11++) {
            zzuj zzujVar2 = zzujVarArr2[i11];
            if (zzujVar2 == null) {
                this.zzd[i11] = null;
            } else {
                zzrw[] zzrwVarArr2 = this.zzd;
                zzrw zzrwVar2 = zzrwVarArr2[i11];
                if (zzrwVar2 == null || zzrwVar2.zza != zzujVar2) {
                    zzrwVarArr2[i11] = new zzrw(this, zzujVar2);
                }
            }
            zzujVarArr[i11] = this.zzd[i11];
        }
        return jZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzuk
    public final /* bridge */ /* synthetic */ void zzg(zzul zzulVar) {
        zzsp zzspVar = this.zzc;
        zzspVar.getClass();
        zzspVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final zzur zzh() {
        return this.zza.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzsp
    public final void zzi(zzsq zzsqVar) {
        zzsp zzspVar = this.zzc;
        zzspVar.getClass();
        zzspVar.zzi(this);
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzj(long j10, boolean z10) {
        this.zza.zzj(j10, false);
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzk() {
        this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzl(zzsp zzspVar, long j10) {
        this.zzc = zzspVar;
        this.zza.zzl(this, j10);
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final void zzm(long j10) {
        this.zza.zzm(j10);
    }

    public final void zzn(long j10, long j11) {
        this.zzb = j11;
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final boolean zzo(long j10) {
        return this.zza.zzo(j10);
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final boolean zzp() {
        return this.zza.zzp();
    }

    public final boolean zzq() {
        return this.zze != -9223372036854775807L;
    }
}
