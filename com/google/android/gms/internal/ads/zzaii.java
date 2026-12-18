package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzaii {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzeu zza = new zzeu(0);
    private long zzf = -9223372036854775807L;
    private long zzg = -9223372036854775807L;
    private long zzh = -9223372036854775807L;
    private final zzen zzb = new zzen();

    public static long zzc(zzen zzenVar) {
        int iZzc = zzenVar.zzc();
        if (zzenVar.zza() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        zzenVar.zzB(bArr, 0, 9);
        zzenVar.zzF(iZzc);
        byte b10 = bArr[0];
        if ((b10 & 196) == 68) {
            byte b11 = bArr[2];
            if ((b11 & 4) == 4) {
                byte b12 = bArr[4];
                if ((b12 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j10 = b10;
                    long j11 = b11;
                    return ((j11 & 3) << 13) | ((j10 & 3) << 28) | (((56 & j10) >> 3) << 30) | ((bArr[1] & 255) << 20) | (((j11 & 248) >> 3) << 15) | ((255 & ((long) bArr[3])) << 5) | ((((long) b12) & 248) >> 3);
                }
            }
        }
        return -9223372036854775807L;
    }

    private final int zzf(zzzv zzzvVar) {
        zzen zzenVar = this.zzb;
        byte[] bArr = zzew.zzf;
        int length = bArr.length;
        zzenVar.zzD(bArr, 0);
        this.zzc = true;
        zzzvVar.zzj();
        return 0;
    }

    private static final int zzg(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & 255) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
    }

    public final int zza(zzzv zzzvVar, zzaau zzaauVar) {
        long j10 = -9223372036854775807L;
        if (!this.zze) {
            long jZzd = zzzvVar.zzd();
            int iMin = (int) Math.min(20000L, jZzd);
            long j11 = jZzd - ((long) iMin);
            if (zzzvVar.zzf() != j11) {
                zzaauVar.zza = j11;
                return 1;
            }
            this.zzb.zzC(iMin);
            zzzvVar.zzj();
            ((zzzk) zzzvVar).zzm(this.zzb.zzH(), 0, iMin, false);
            zzen zzenVar = this.zzb;
            int iZzc = zzenVar.zzc();
            for (int iZzd = zzenVar.zzd() - 4; iZzd >= iZzc; iZzd--) {
                if (zzg(zzenVar.zzH(), iZzd) == 442) {
                    zzenVar.zzF(iZzd + 4);
                    long jZzc = zzc(zzenVar);
                    if (jZzc != -9223372036854775807L) {
                        j10 = jZzc;
                        break;
                    }
                }
            }
            this.zzg = j10;
            this.zze = true;
            return 0;
        }
        if (this.zzg == -9223372036854775807L) {
            zzf(zzzvVar);
            return 0;
        }
        if (this.zzd) {
            long j12 = this.zzf;
            if (j12 == -9223372036854775807L) {
                zzf(zzzvVar);
                return 0;
            }
            long jZzb = this.zza.zzb(this.zzg) - this.zza.zzb(j12);
            this.zzh = jZzb;
            if (jZzb < 0) {
                zzee.zze("PsDurationReader", "Invalid duration: " + jZzb + ". Using TIME_UNSET instead.");
                this.zzh = -9223372036854775807L;
            }
            zzf(zzzvVar);
            return 0;
        }
        int iMin2 = (int) Math.min(20000L, zzzvVar.zzd());
        if (zzzvVar.zzf() != 0) {
            zzaauVar.zza = 0L;
            return 1;
        }
        this.zzb.zzC(iMin2);
        zzzvVar.zzj();
        ((zzzk) zzzvVar).zzm(this.zzb.zzH(), 0, iMin2, false);
        zzen zzenVar2 = this.zzb;
        int iZzd2 = zzenVar2.zzd();
        for (int iZzc2 = zzenVar2.zzc(); iZzc2 < iZzd2 - 3; iZzc2++) {
            if (zzg(zzenVar2.zzH(), iZzc2) == 442) {
                zzenVar2.zzF(iZzc2 + 4);
                long jZzc2 = zzc(zzenVar2);
                if (jZzc2 != -9223372036854775807L) {
                    j10 = jZzc2;
                    break;
                }
            }
        }
        this.zzf = j10;
        this.zzd = true;
        return 0;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final zzeu zzd() {
        return this.zza;
    }

    public final boolean zze() {
        return this.zzc;
    }
}
