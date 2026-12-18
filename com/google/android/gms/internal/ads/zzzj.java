package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zzzj implements zzaax {
    private final long zza;
    private final long zzb;
    private final int zzc;
    private final long zzd;
    private final int zze;
    private final long zzf;

    public zzzj(long j10, long j11, int i10, int i11, boolean z10) {
        long jZzb;
        this.zza = j10;
        this.zzb = j11;
        this.zzc = i11 == -1 ? 1 : i11;
        this.zze = i10;
        if (j10 == -1) {
            this.zzd = -1L;
            jZzb = -9223372036854775807L;
        } else {
            this.zzd = j10 - j11;
            jZzb = zzb(j10, j11, i10);
        }
        this.zzf = jZzb;
    }

    private static long zzb(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    public final long zza(long j10) {
        return zzb(j10, this.zzb, this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        long j11 = this.zzd;
        if (j11 == -1) {
            zzaay zzaayVar = new zzaay(0L, this.zzb);
            return new zzaav(zzaayVar, zzaayVar);
        }
        long j12 = ((long) this.zze) * j10;
        long j13 = this.zzc;
        long jMin = ((j12 / 8000000) / j13) * j13;
        if (j11 != -1) {
            jMin = Math.min(jMin, j11 - j13);
        }
        long jMax = this.zzb + Math.max(jMin, 0L);
        long jZza = zza(jMax);
        zzaay zzaayVar2 = new zzaay(jZza, jMax);
        if (this.zzd != -1 && jZza < j10) {
            long j14 = jMax + ((long) this.zzc);
            if (j14 < this.zza) {
                return new zzaav(zzaayVar2, new zzaay(zza(j14), j14));
            }
        }
        return new zzaav(zzaayVar2, zzaayVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return this.zzd != -1;
    }
}
