package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzze {
    public static final zzze zza = new zzze(-3, -9223372036854775807L, -1);
    private final int zzb;
    private final long zzc;
    private final long zzd;

    private zzze(int i10, long j10, long j11) {
        this.zzb = i10;
        this.zzc = j10;
        this.zzd = j11;
    }

    public static zzze zzd(long j10, long j11) {
        return new zzze(-1, j10, j11);
    }

    public static zzze zze(long j10) {
        return new zzze(0, -9223372036854775807L, j10);
    }

    public static zzze zzf(long j10, long j11) {
        return new zzze(-2, j10, j11);
    }
}
