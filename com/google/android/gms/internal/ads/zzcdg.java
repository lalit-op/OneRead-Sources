package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcdg implements zzjp {
    private final zzwt zza = new zzwt(true, 65536);
    private long zzb = 15000000;
    private long zzc = 30000000;
    private long zzd = 2500000;
    private long zze = 5000000;
    private int zzf;
    private boolean zzg;

    @Override // com.google.android.gms.internal.ads.zzjp
    public final long zza() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzjp
    public final void zzb() {
        zzj(false);
    }

    @Override // com.google.android.gms.internal.ads.zzjp
    public final void zzc() {
        zzj(true);
    }

    @Override // com.google.android.gms.internal.ads.zzjp
    public final void zzd() {
        zzj(true);
    }

    @Override // com.google.android.gms.internal.ads.zzjp
    public final void zze(zzkn[] zzknVarArr, zzur zzurVar, zzwe[] zzweVarArr) {
        int i10 = 0;
        this.zzf = 0;
        while (true) {
            int length = zzknVarArr.length;
            if (i10 >= 2) {
                this.zza.zzf(this.zzf);
                return;
            } else {
                if (zzweVarArr[i10] != null) {
                    this.zzf += zzknVarArr[i10].zzb() != 1 ? 131072000 : 13107200;
                }
                i10++;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzjp
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzjp
    public final boolean zzg(long j10, long j11, float f10) {
        char c4;
        boolean z10 = true;
        if (j11 > this.zzc) {
            c4 = 0;
        } else {
            c4 = j11 < this.zzb ? (char) 2 : (char) 1;
        }
        int iZza = this.zza.zza();
        int i10 = this.zzf;
        if (c4 != 2 && (c4 != 1 || !this.zzg || iZza >= i10)) {
            z10 = false;
        }
        this.zzg = z10;
        return z10;
    }

    @Override // com.google.android.gms.internal.ads.zzjp
    public final boolean zzh(long j10, float f10, boolean z10, long j11) {
        long j12 = z10 ? this.zze : this.zzd;
        return j12 <= 0 || j10 >= j12;
    }

    @Override // com.google.android.gms.internal.ads.zzjp
    public final zzwt zzi() {
        return this.zza;
    }

    public final void zzj(boolean z10) {
        this.zzf = 0;
        this.zzg = false;
        if (z10) {
            this.zza.zze();
        }
    }

    public final synchronized void zzk(int i10) {
        this.zzd = ((long) i10) * 1000;
    }

    public final synchronized void zzl(int i10) {
        this.zze = ((long) i10) * 1000;
    }

    public final synchronized void zzm(int i10) {
        this.zzc = ((long) i10) * 1000;
    }

    public final synchronized void zzn(int i10) {
        this.zzb = ((long) i10) * 1000;
    }
}
