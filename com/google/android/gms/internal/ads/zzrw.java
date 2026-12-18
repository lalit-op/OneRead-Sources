package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzrw implements zzuj {
    public final zzuj zza;
    final /* synthetic */ zzrx zzb;
    private boolean zzc;

    public zzrw(zzrx zzrxVar, zzuj zzujVar) {
        this.zzb = zzrxVar;
        this.zza = zzujVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    @Override // com.google.android.gms.internal.ads.zzuj
    public final int zza(zzjo zzjoVar, zzgr zzgrVar, int i10) {
        if (this.zzb.zzq()) {
            return -3;
        }
        if (this.zzc) {
            zzgrVar.zzc(4);
            return -4;
        }
        int iZza = this.zza.zza(zzjoVar, zzgrVar, i10);
        if (iZza != -5) {
            zzrx zzrxVar = this.zzb;
            long j10 = zzrxVar.zzb;
            if (j10 == Long.MIN_VALUE || ((iZza != -4 || zzgrVar.zzd < j10) && !(iZza == -3 && zzrxVar.zzb() == Long.MIN_VALUE && !zzgrVar.zzc))) {
                return iZza;
            }
            zzgrVar.zzb();
            zzgrVar.zzc(4);
            this.zzc = true;
            return -4;
        }
        zzaf zzafVar = zzjoVar.zza;
        zzafVar.getClass();
        int i11 = zzafVar.zzC;
        if (i11 != 0) {
            int i12 = this.zzb.zzb == Long.MIN_VALUE ? zzafVar.zzD : 0;
            zzad zzadVarZzb = zzafVar.zzb();
            zzadVarZzb.zzC(i11);
            zzadVarZzb.zzD(i12);
            zzjoVar.zza = zzadVarZzb.zzY();
        } else if (zzafVar.zzD != 0) {
            i11 = 0;
            if (this.zzb.zzb == Long.MIN_VALUE) {
            }
            zzad zzadVarZzb2 = zzafVar.zzb();
            zzadVarZzb2.zzC(i11);
            zzadVarZzb2.zzD(i12);
            zzjoVar.zza = zzadVarZzb2.zzY();
        }
        return -5;
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final int zzb(long j10) {
        if (this.zzb.zzq()) {
            return -3;
        }
        return this.zza.zzb(j10);
    }

    public final void zzc() {
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final void zzd() {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final boolean zze() {
        return !this.zzb.zzq() && this.zza.zze();
    }
}
