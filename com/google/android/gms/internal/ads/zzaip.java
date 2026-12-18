package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzaip implements zzzf {
    private final zzeu zza;
    private final zzen zzb = new zzen();
    private final int zzc;

    public zzaip(int i10, zzeu zzeuVar, int i11) {
        this.zzc = i10;
        this.zza = zzeuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzzf
    public final zzze zza(zzzv zzzvVar, long j10) {
        int iZza;
        int iZza2;
        long j11;
        long jZzf = zzzvVar.zzf();
        int iMin = (int) Math.min(112800L, zzzvVar.zzd() - jZzf);
        this.zzb.zzC(iMin);
        ((zzzk) zzzvVar).zzm(this.zzb.zzH(), 0, iMin, false);
        zzen zzenVar = this.zzb;
        int iZzd = zzenVar.zzd();
        long j12 = -1;
        long j13 = -9223372036854775807L;
        long j14 = -1;
        while (zzenVar.zza() >= 188 && (iZza2 = (iZza = zzajb.zza(zzenVar.zzH(), zzenVar.zzc(), iZzd)) + 188) <= iZzd) {
            long jZzb = zzajb.zzb(zzenVar, iZza, this.zzc);
            if (jZzb != -9223372036854775807L) {
                long jZzb2 = this.zza.zzb(jZzb);
                if (jZzb2 > j10) {
                    if (j13 == -9223372036854775807L) {
                        return zzze.zzd(jZzb2, jZzf);
                    }
                    j11 = jZzf + j14;
                } else if (100000 + jZzb2 > j10) {
                    j11 = jZzf + ((long) iZza);
                } else {
                    j14 = iZza;
                    j13 = jZzb2;
                }
                return zzze.zze(j11);
            }
            zzenVar.zzF(iZza2);
            j12 = iZza2;
        }
        return j13 != -9223372036854775807L ? zzze.zzf(j13, jZzf + j12) : zzze.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzzf
    public final void zzb() {
        zzen zzenVar = this.zzb;
        byte[] bArr = zzew.zzf;
        int length = bArr.length;
        zzenVar.zzD(bArr, 0);
    }
}
