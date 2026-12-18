package com.google.android.gms.internal.ads;

import a.i;

/* JADX INFO: loaded from: classes2.dex */
final class zzafg implements zzafe {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;
    private final long[] zzf;

    private zzafg(long j10, int i10, long j11, long j12, long[] jArr) {
        this.zza = j10;
        this.zzb = i10;
        this.zzc = j11;
        this.zzf = jArr;
        this.zzd = j12;
        this.zze = j12 != -1 ? j10 + j12 : -1L;
    }

    public static zzafg zza(long j10, long j11, zzaan zzaanVar, zzen zzenVar) {
        int iZzn;
        int i10 = zzaanVar.zzg;
        int i11 = zzaanVar.zzd;
        int iZze = zzenVar.zze();
        if ((iZze & 1) != 1 || (iZzn = zzenVar.zzn()) == 0) {
            return null;
        }
        int i12 = iZze & 6;
        long jZzw = zzew.zzw(iZzn, ((long) i10) * 1000000, i11);
        if (i12 != 6) {
            return new zzafg(j11, zzaanVar.zzc, jZzw, -1L, null);
        }
        long jZzs = zzenVar.zzs();
        long[] jArr = new long[100];
        for (int i13 = 0; i13 < 100; i13++) {
            jArr[i13] = zzenVar.zzk();
        }
        if (j10 != -1) {
            long j12 = j11 + jZzs;
            if (j10 != j12) {
                zzee.zze("XingSeeker", "XING data size mismatch: " + j10 + ", " + j12);
            }
        }
        return new zzafg(j11, zzaanVar.zzc, jZzw, jZzs, jArr);
    }

    private final long zzd(int i10) {
        return (this.zzc * ((long) i10)) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final long zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final long zzc(long j10) {
        long j11 = j10 - this.zza;
        if (!zzh() || j11 <= this.zzb) {
            return 0L;
        }
        long[] jArr = (long[]) zzdl.zzb(this.zzf);
        double d = (j11 * 256.0d) / this.zzd;
        int iZzd = zzew.zzd(jArr, (long) d, true, true);
        long jZzd = zzd(iZzd);
        long j12 = jArr[iZzd];
        int i10 = iZzd + 1;
        long jZzd2 = zzd(i10);
        long j13 = iZzd == 99 ? 256L : jArr[i10];
        return Math.round((j12 == j13 ? 0.0d : (d - j12) / (j13 - j12)) * (jZzd2 - jZzd)) + jZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        if (!zzh()) {
            zzaay zzaayVar = new zzaay(0L, this.zza + ((long) this.zzb));
            return new zzaav(zzaayVar, zzaayVar);
        }
        long jZzr = zzew.zzr(j10, 0L, this.zzc);
        double d = (jZzr * 100.0d) / this.zzc;
        double dA = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                dA = 256.0d;
            } else {
                int i10 = (int) d;
                long[] jArr = (long[]) zzdl.zzb(this.zzf);
                double d10 = jArr[i10];
                dA = i.a(i10 == 99 ? 256.0d : jArr[i10 + 1], d10, d - ((double) i10), d10);
            }
        }
        zzaay zzaayVar2 = new zzaay(jZzr, this.zza + zzew.zzr(Math.round((dA / 256.0d) * this.zzd), this.zzb, this.zzd - 1));
        return new zzaav(zzaayVar2, zzaayVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return this.zzf != null;
    }
}
