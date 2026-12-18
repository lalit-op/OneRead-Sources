package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzts implements zzuj {
    final /* synthetic */ zztv zza;
    private final int zzb;

    public zzts(zztv zztvVar, int i10) {
        this.zza = zztvVar;
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final int zza(zzjo zzjoVar, zzgr zzgrVar, int i10) {
        return this.zza.zzg(this.zzb, zzjoVar, zzgrVar, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final int zzb(long j10) {
        return this.zza.zzi(this.zzb, j10);
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final void zzd() {
        this.zza.zzH(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzuj
    public final boolean zze() {
        return this.zza.zzO(this.zzb);
    }
}
