package com.google.android.gms.internal.ads;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhe {
    private final long zza;
    private final long zzb;
    private long zzc = -9223372036854775807L;
    private long zzd = -9223372036854775807L;
    private long zzf = -9223372036854775807L;
    private long zzg = -9223372036854775807L;
    private float zzj = 0.97f;
    private float zzi = 1.03f;
    private float zzk = 1.0f;
    private long zzl = -9223372036854775807L;
    private long zze = -9223372036854775807L;
    private long zzh = -9223372036854775807L;
    private long zzm = -9223372036854775807L;
    private long zzn = -9223372036854775807L;

    public /* synthetic */ zzhe(float f10, float f11, long j10, float f12, long j11, long j12, float f13, zzhd zzhdVar) {
        this.zza = j11;
        this.zzb = j12;
    }

    private static long zzf(long j10, long j11, float f10) {
        return (long) ((j11 * 9.999871E-4f) + (j10 * 0.999f));
    }

    private final void zzg() {
        long j10 = this.zzc;
        if (j10 != -9223372036854775807L) {
            long j11 = this.zzd;
            if (j11 != -9223372036854775807L) {
                j10 = j11;
            }
            long j12 = this.zzf;
            if (j12 != -9223372036854775807L && j10 < j12) {
                j10 = j12;
            }
            long j13 = this.zzg;
            if (j13 != -9223372036854775807L && j10 > j13) {
                j10 = j13;
            }
        } else {
            j10 = -9223372036854775807L;
        }
        if (this.zze == j10) {
            return;
        }
        this.zze = j10;
        this.zzh = j10;
        this.zzm = -9223372036854775807L;
        this.zzn = -9223372036854775807L;
        this.zzl = -9223372036854775807L;
    }

    public final float zza(long j10, long j11) {
        long jZzf;
        float fZza = 1.0f;
        if (this.zzc != -9223372036854775807L) {
            long j12 = j10 - j11;
            long j13 = this.zzm;
            if (j13 == -9223372036854775807L) {
                this.zzm = j12;
                jZzf = 0;
            } else {
                long jMax = Math.max(j12, zzf(j13, j12, 0.999f));
                this.zzm = jMax;
                jZzf = zzf(this.zzn, Math.abs(j12 - jMax), 0.999f);
            }
            this.zzn = jZzf;
            if (this.zzl != -9223372036854775807L && SystemClock.elapsedRealtime() - this.zzl < 1000) {
                return this.zzk;
            }
            this.zzl = SystemClock.elapsedRealtime();
            long jZzr = (this.zzn * 3) + this.zzm;
            if (this.zzh > jZzr) {
                float fZzv = zzew.zzv(1000L);
                long[] jArr = {jZzr, this.zze, this.zzh - (((long) ((this.zzk - 1.0f) * fZzv)) + ((long) ((this.zzi - 1.0f) * fZzv)))};
                for (int i10 = 1; i10 < 3; i10++) {
                    long j14 = jArr[i10];
                    if (j14 > jZzr) {
                        jZzr = j14;
                    }
                }
                this.zzh = jZzr;
            } else {
                jZzr = zzew.zzr(j10 - ((long) (Math.max(0.0f, this.zzk - 1.0f) / 1.0E-7f)), this.zzh, jZzr);
                this.zzh = jZzr;
                long j15 = this.zzg;
                if (j15 != -9223372036854775807L && jZzr > j15) {
                    this.zzh = j15;
                    jZzr = j15;
                }
            }
            long j16 = j10 - jZzr;
            fZza = Math.abs(j16) >= this.zza ? zzew.zza((j16 * 1.0E-7f) + 1.0f, this.zzj, this.zzi) : 1.0f;
            this.zzk = fZza;
        }
        return fZza;
    }

    public final long zzb() {
        return this.zzh;
    }

    public final void zzc() {
        long j10 = this.zzh;
        if (j10 == -9223372036854775807L) {
            return;
        }
        long j11 = j10 + this.zzb;
        this.zzh = j11;
        long j12 = this.zzg;
        if (j12 != -9223372036854775807L && j11 > j12) {
            this.zzh = j12;
        }
        this.zzl = -9223372036854775807L;
    }

    public final void zzd(zzaw zzawVar) {
        long j10 = zzawVar.zzc;
        this.zzc = zzew.zzv(-9223372036854775807L);
        this.zzf = zzew.zzv(-9223372036854775807L);
        this.zzg = zzew.zzv(-9223372036854775807L);
        this.zzj = 0.97f;
        this.zzi = 1.03f;
        zzg();
    }

    public final void zze(long j10) {
        this.zzd = j10;
        zzg();
    }
}
