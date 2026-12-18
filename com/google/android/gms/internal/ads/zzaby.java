package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzaby extends zzzg {
    public zzaby(final zzaah zzaahVar, int i10, long j10, long j11) {
        long j12;
        zzzd zzzdVar = new zzzd() { // from class: com.google.android.gms.internal.ads.zzabv
            @Override // com.google.android.gms.internal.ads.zzzd
            public final long zza(long j13) {
                return zzaahVar.zzb(j13);
            }
        };
        zzabx zzabxVar = new zzabx(zzaahVar, i10, null);
        long jZza = zzaahVar.zza();
        long j13 = zzaahVar.zzj;
        int i11 = zzaahVar.zzd;
        if (i11 > 0) {
            j12 = ((((long) i11) + ((long) zzaahVar.zzc)) / 2) + 1;
        } else {
            int i12 = zzaahVar.zza;
            long j14 = 4096;
            if (i12 == zzaahVar.zzb && i12 > 0) {
                j14 = i12;
            }
            j12 = (((j14 * ((long) zzaahVar.zzg)) * ((long) zzaahVar.zzh)) / 8) + 64;
        }
        super(zzzdVar, zzabxVar, jZza, 0L, j13, j10, j11, j12, Math.max(6, zzaahVar.zzc));
    }
}
