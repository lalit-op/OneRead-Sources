package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: loaded from: classes2.dex */
final class zzaez implements zzafe {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;

    private zzaez(long[] jArr, long[] jArr2, long j10) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j10 == -9223372036854775807L ? zzew.zzv(jArr2[jArr2.length - 1]) : j10;
    }

    public static zzaez zza(long j10, zzadt zzadtVar, long j11) {
        int length = zzadtVar.zzd.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (zzadtVar.zzb + zzadtVar.zzd[i12]);
            j12 += (long) (zzadtVar.zzc + zzadtVar.zze[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new zzaez(jArr, jArr2, j11);
    }

    private static Pair zzd(long j10, long[] jArr, long[] jArr2) {
        Long lValueOf;
        Long lValueOf2;
        int iZzd = zzew.zzd(jArr, j10, true, true);
        long j11 = jArr[iZzd];
        long j12 = jArr2[iZzd];
        int i10 = iZzd + 1;
        if (i10 == jArr.length) {
            lValueOf = Long.valueOf(j11);
            lValueOf2 = Long.valueOf(j12);
        } else {
            long j13 = jArr[i10];
            long j14 = jArr2[i10];
            double d = j13 == j11 ? 0.0d : (j10 - j11) / (j13 - j11);
            lValueOf = Long.valueOf(j10);
            lValueOf2 = Long.valueOf(((long) (d * (j14 - j12))) + j12);
        }
        return Pair.create(lValueOf, lValueOf2);
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final long zzb() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzafe
    public final long zzc(long j10) {
        return zzew.zzv(((Long) zzd(j10, this.zza, this.zzb).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        Pair pairZzd = zzd(zzew.zzz(zzew.zzr(j10, 0L, this.zzc)), this.zzb, this.zza);
        zzaay zzaayVar = new zzaay(zzew.zzv(((Long) pairZzd.first).longValue()), ((Long) pairZzd.second).longValue());
        return new zzaav(zzaayVar, zzaayVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return true;
    }
}
