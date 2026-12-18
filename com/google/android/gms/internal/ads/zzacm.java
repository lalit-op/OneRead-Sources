package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzacm implements zzaax {
    final /* synthetic */ zzaax zza;
    final /* synthetic */ zzacn zzb;

    public zzacm(zzacn zzacnVar, zzaax zzaaxVar) {
        this.zzb = zzacnVar;
        this.zza = zzaaxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final long zze() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final zzaav zzg(long j10) {
        zzaav zzaavVarZzg = this.zza.zzg(j10);
        zzaay zzaayVar = zzaavVarZzg.zza;
        zzaay zzaayVar2 = new zzaay(zzaayVar.zzb, this.zzb.zzb + zzaayVar.zzc);
        zzaay zzaayVar3 = zzaavVarZzg.zzb;
        return new zzaav(zzaayVar2, new zzaay(zzaayVar3.zzb, this.zzb.zzb + zzaayVar3.zzc));
    }

    @Override // com.google.android.gms.internal.ads.zzaax
    public final boolean zzh() {
        return this.zza.zzh();
    }
}
