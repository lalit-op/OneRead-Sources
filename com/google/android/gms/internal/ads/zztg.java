package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zztg implements zzsq, zzsp {
    private final zzsq zza;
    private final long zzb;
    private zzsp zzc;

    public zztg(zzsq zzsqVar, long j10) {
        this.zza = zzsqVar;
        this.zzb = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zza(long j10, zzkq zzkqVar) {
        return this.zza.zza(j10 - this.zzb, zzkqVar) + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final long zzb() {
        long jZzb = this.zza.zzb();
        if (jZzb == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZzb + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final long zzc() {
        long jZzc = this.zza.zzc();
        if (jZzc == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jZzc + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zzd() {
        long jZzd = this.zza.zzd();
        if (jZzd == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jZzd + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zze(long j10) {
        return this.zza.zze(j10 - this.zzb) + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zzf(zzwe[] zzweVarArr, boolean[] zArr, zzuj[] zzujVarArr, boolean[] zArr2, long j10) {
        zzuj[] zzujVarArr2 = new zzuj[zzujVarArr.length];
        int i10 = 0;
        while (true) {
            zzuj zzujVarZzc = null;
            if (i10 >= zzujVarArr.length) {
                break;
            }
            zzth zzthVar = (zzth) zzujVarArr[i10];
            if (zzthVar != null) {
                zzujVarZzc = zzthVar.zzc();
            }
            zzujVarArr2[i10] = zzujVarZzc;
            i10++;
        }
        long jZzf = this.zza.zzf(zzweVarArr, zArr, zzujVarArr2, zArr2, j10 - this.zzb);
        for (int i11 = 0; i11 < zzujVarArr.length; i11++) {
            zzuj zzujVar = zzujVarArr2[i11];
            if (zzujVar == null) {
                zzujVarArr[i11] = null;
            } else {
                zzuj zzujVar2 = zzujVarArr[i11];
                if (zzujVar2 == null || ((zzth) zzujVar2).zzc() != zzujVar) {
                    zzujVarArr[i11] = new zzth(zzujVar, this.zzb);
                }
            }
        }
        return jZzf + this.zzb;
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
        this.zza.zzj(j10 - this.zzb, false);
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzk() {
        this.zza.zzk();
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzl(zzsp zzspVar, long j10) {
        this.zzc = zzspVar;
        this.zza.zzl(this, j10 - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final void zzm(long j10) {
        this.zza.zzm(j10 - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final boolean zzo(long j10) {
        return this.zza.zzo(j10 - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final boolean zzp() {
        return this.zza.zzp();
    }
}
