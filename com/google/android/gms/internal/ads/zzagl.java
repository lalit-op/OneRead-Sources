package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzagl implements zzaax {
    final /* synthetic */ zzagm zza;

    public /* synthetic */ zzagl(zzagm zzagmVar, zzagk zzagkVar) {
        this.zza = zzagmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        zzagm zzagmVar = this.zza;
        return zzagmVar.zzd.zzf(zzagmVar.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        zzagm zzagmVar = this.zza;
        zzaay zzaayVar = new zzaay(j10, zzew.zzr(((((zzagmVar.zzc - zzagmVar.zzb) * zzagmVar.zzd.zzg(j10)) / zzagmVar.zzf) + zzagmVar.zzb) - 30000, zzagmVar.zzb, zzagmVar.zzc - 1));
        return new zzaav(zzaayVar, zzaayVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return true;
    }
}
