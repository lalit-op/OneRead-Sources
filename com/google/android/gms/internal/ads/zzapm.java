package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzapm implements zzfis {
    final /* synthetic */ zzfhp zza;

    public zzapm(zzfhp zzfhpVar) {
        this.zza = zzfhpVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfis
    public final void zza(int i10, long j10) {
        this.zza.zzd(i10, System.currentTimeMillis() - j10);
    }

    @Override // com.google.android.gms.internal.ads.zzfis
    public final void zzb(int i10, long j10, String str) {
        this.zza.zze(i10, System.currentTimeMillis() - j10, str);
    }
}
