package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzm implements zzcg {
    protected final zzcm zza = new zzcm();

    public abstract void zza(int i10, long j10, int i11, boolean z10);

    @Override // com.google.android.gms.internal.ads.zzcg
    public final boolean zzb() {
        zzcn zzcnVarZzq = zzq();
        return !zzcnVarZzq.zzo() && zzcnVarZzq.zze(zzg(), this.zza, 0L).zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final boolean zzc() {
        zzcn zzcnVarZzq = zzq();
        return !zzcnVarZzq.zzo() && zzcnVarZzq.zze(zzg(), this.zza, 0L).zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzcg
    public final boolean zzd() {
        zzcn zzcnVarZzq = zzq();
        return !zzcnVarZzq.zzo() && zzcnVarZzq.zze(zzg(), this.zza, 0L).zzh;
    }
}
