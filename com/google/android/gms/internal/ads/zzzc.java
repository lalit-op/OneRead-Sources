package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzzc {
    private final long zza;
    private final long zzb;
    private final long zzc;
    private long zzd = 0;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    public zzzc(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
        this.zza = j10;
        this.zzb = j11;
        this.zze = j13;
        this.zzf = j14;
        this.zzg = j15;
        this.zzc = j16;
        this.zzh = zzf(j11, 0L, j13, j14, j15, j16);
    }

    public static long zzf(long j10, long j11, long j12, long j13, long j14, long j15) {
        if (j13 + 1 >= j14 || 1 + j11 >= j12) {
            return j13;
        }
        long j16 = (long) (((j14 - j13) / (j12 - j11)) * (j10 - j11));
        return zzew.zzr(((j13 + j16) - j15) - (j16 / 20), j13, j14 - 1);
    }

    public static /* bridge */ /* synthetic */ void zzg(zzzc zzzcVar, long j10, long j11) {
        zzzcVar.zze = j10;
        zzzcVar.zzg = j11;
        zzzcVar.zzi();
    }

    public static /* bridge */ /* synthetic */ void zzh(zzzc zzzcVar, long j10, long j11) {
        zzzcVar.zzd = j10;
        zzzcVar.zzf = j11;
        zzzcVar.zzi();
    }

    private final void zzi() {
        this.zzh = zzf(this.zzb, this.zzd, this.zze, this.zzf, this.zzg, this.zzc);
    }
}
