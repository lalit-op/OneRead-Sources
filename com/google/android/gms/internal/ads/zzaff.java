package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzaff implements zzafe {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;
    private final long zzd;

    private zzaff(long[] jArr, long[] jArr2, long j10, long j11) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j10;
        this.zzd = j11;
    }

    public static zzaff zza(long j10, long j11, zzaan zzaanVar, zzen zzenVar) {
        int iZzk;
        zzenVar.zzG(10);
        int iZze = zzenVar.zze();
        if (iZze <= 0) {
            return null;
        }
        int i10 = zzaanVar.zzd;
        long jZzw = zzew.zzw(iZze, ((long) (i10 >= 32000 ? 1152 : 576)) * 1000000, i10);
        int iZzo = zzenVar.zzo();
        int iZzo2 = zzenVar.zzo();
        int iZzo3 = zzenVar.zzo();
        zzenVar.zzG(2);
        long j12 = j11 + ((long) zzaanVar.zzc);
        long[] jArr = new long[iZzo];
        long[] jArr2 = new long[iZzo];
        int i11 = 0;
        long j13 = j11;
        while (i11 < iZzo) {
            int i12 = iZzo2;
            long j14 = j12;
            jArr[i11] = (((long) i11) * jZzw) / ((long) iZzo);
            jArr2[i11] = Math.max(j13, j14);
            if (iZzo3 == 1) {
                iZzk = zzenVar.zzk();
            } else if (iZzo3 == 2) {
                iZzk = zzenVar.zzo();
            } else if (iZzo3 == 3) {
                iZzk = zzenVar.zzm();
            } else {
                if (iZzo3 != 4) {
                    return null;
                }
                iZzk = zzenVar.zzn();
            }
            j13 += ((long) iZzk) * ((long) i12);
            i11++;
            j12 = j14;
            iZzo2 = i12;
            iZzo = iZzo;
        }
        if (j10 != -1 && j10 != j13) {
            zzee.zze("VbriSeeker", "VBRI data size mismatch: " + j10 + ", " + j13);
        }
        return new zzaff(jArr, jArr2, jZzw, j13);
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final long zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final long zzc(long j10) {
        return this.zza[zzew.zzd(this.zzb, j10, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        int iZzd = zzew.zzd(this.zza, j10, true, true);
        zzaay zzaayVar = new zzaay(this.zza[iZzd], this.zzb[iZzd]);
        if (zzaayVar.zzb < j10) {
            long[] jArr = this.zza;
            if (iZzd != jArr.length - 1) {
                int i10 = iZzd + 1;
                return new zzaav(zzaayVar, new zzaay(jArr[i10], this.zzb[i10]));
            }
        }
        return new zzaav(zzaayVar, zzaayVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return true;
    }
}
