package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzair {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzeu zza = new zzeu(0);
    private long zzf = -9223372036854775807L;
    private long zzg = -9223372036854775807L;
    private long zzh = -9223372036854775807L;
    private final zzen zzb = new zzen();

    public zzair(int i10) {
    }

    private final int zze(zzzv zzzvVar) {
        zzen zzenVar = this.zzb;
        byte[] bArr = zzew.zzf;
        int length = bArr.length;
        zzenVar.zzD(bArr, 0);
        this.zzc = true;
        zzzvVar.zzj();
        return 0;
    }

    public final int zza(zzzv zzzvVar, zzaau zzaauVar, int i10) {
        if (i10 <= 0) {
            zze(zzzvVar);
            return 0;
        }
        long j10 = -9223372036854775807L;
        if (!this.zze) {
            long jZzd = zzzvVar.zzd();
            int iMin = (int) Math.min(112800L, jZzd);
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
            int iZzd = zzenVar.zzd();
            for (int i11 = iZzd - 188; i11 >= iZzc; i11--) {
                byte[] bArrZzH = zzenVar.zzH();
                int i12 = 0;
                for (int i13 = -4; i13 <= 4; i13++) {
                    int i14 = (i13 * 188) + i11;
                    if (i14 >= iZzc && i14 < iZzd && bArrZzH[i14] == 71) {
                        i12++;
                        if (i12 == 5) {
                            long jZzb = zzajb.zzb(zzenVar, i11, i10);
                            if (jZzb == -9223372036854775807L) {
                                break;
                            }
                            j10 = jZzb;
                            break;
                        }
                    } else {
                        i12 = 0;
                    }
                }
            }
            this.zzg = j10;
            this.zze = true;
            return 0;
        }
        if (this.zzg == -9223372036854775807L) {
            zze(zzzvVar);
            return 0;
        }
        if (this.zzd) {
            long j12 = this.zzf;
            if (j12 == -9223372036854775807L) {
                zze(zzzvVar);
                return 0;
            }
            long jZzb2 = this.zza.zzb(this.zzg) - this.zza.zzb(j12);
            this.zzh = jZzb2;
            if (jZzb2 < 0) {
                zzee.zze("TsDurationReader", "Invalid duration: " + jZzb2 + ". Using TIME_UNSET instead.");
                this.zzh = -9223372036854775807L;
            }
            zze(zzzvVar);
            return 0;
        }
        int iMin2 = (int) Math.min(112800L, zzzvVar.zzd());
        if (zzzvVar.zzf() != 0) {
            zzaauVar.zza = 0L;
            return 1;
        }
        this.zzb.zzC(iMin2);
        zzzvVar.zzj();
        ((zzzk) zzzvVar).zzm(this.zzb.zzH(), 0, iMin2, false);
        zzen zzenVar2 = this.zzb;
        int iZzd2 = zzenVar2.zzd();
        for (int iZzc2 = zzenVar2.zzc(); iZzc2 < iZzd2; iZzc2++) {
            if (zzenVar2.zzH()[iZzc2] == 71) {
                long jZzb3 = zzajb.zzb(zzenVar2, iZzc2, i10);
                if (jZzb3 != -9223372036854775807L) {
                    j10 = jZzb3;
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

    public final zzeu zzc() {
        return this.zza;
    }

    public final boolean zzd() {
        return this.zzc;
    }
}
