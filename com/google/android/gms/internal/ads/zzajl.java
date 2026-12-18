package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzajl implements zzaax {
    private final zzaji zza;
    private final int zzb;
    private final long zzc;
    private final long zzd;
    private final long zze;

    public zzajl(zzaji zzajiVar, int i10, long j10, long j11) {
        this.zza = zzajiVar;
        this.zzb = i10;
        this.zzc = j10;
        long j12 = (j11 - j10) / ((long) zzajiVar.zzd);
        this.zzd = j12;
        this.zze = zza(j12);
    }

    private final long zza(long j10) {
        return zzew.zzw(j10 * ((long) this.zzb), 1000000L, this.zza.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        long jZzr = zzew.zzr((((long) this.zza.zzc) * j10) / (((long) this.zzb) * 1000000), 0L, this.zzd - 1);
        long j11 = (((long) this.zza.zzd) * jZzr) + this.zzc;
        long jZza = zza(jZzr);
        zzaay zzaayVar = new zzaay(jZza, j11);
        if (jZza >= j10 || jZzr == this.zzd - 1) {
            return new zzaav(zzaayVar, zzaayVar);
        }
        long j12 = jZzr + 1;
        return new zzaav(zzaayVar, new zzaay(zza(j12), (((long) this.zza.zzd) * j12) + this.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return true;
    }
}
