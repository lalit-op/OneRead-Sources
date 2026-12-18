package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzabl implements zzaax {
    final /* synthetic */ zzabo zza;
    private final long zzb;

    public zzabl(zzabo zzaboVar, long j10) {
        this.zza = zzaboVar;
        this.zzb = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        zzaav zzaavVarZza = this.zza.zzg[0].zza(j10);
        int i10 = 1;
        while (true) {
            zzabo zzaboVar = this.zza;
            if (i10 >= zzaboVar.zzg.length) {
                return zzaavVarZza;
            }
            zzaav zzaavVarZza2 = zzaboVar.zzg[i10].zza(j10);
            if (zzaavVarZza2.zza.zzc < zzaavVarZza.zza.zzc) {
                zzaavVarZza = zzaavVarZza2;
            }
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return true;
    }
}
