package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgti extends zzgtg {
    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* synthetic */ int zza(Object obj) {
        return ((zzgth) obj).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* synthetic */ int zzb(Object obj) {
        return ((zzgth) obj).zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* bridge */ /* synthetic */ Object zzc(Object obj) {
        zzgqm zzgqmVar = (zzgqm) obj;
        zzgth zzgthVar = zzgqmVar.zzc;
        if (zzgthVar != zzgth.zzc()) {
            return zzgthVar;
        }
        zzgth zzgthVarZzf = zzgth.zzf();
        zzgqmVar.zzc = zzgthVarZzf;
        return zzgthVarZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* synthetic */ Object zzd(Object obj) {
        return ((zzgqm) obj).zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* bridge */ /* synthetic */ Object zze(Object obj, Object obj2) {
        if (zzgth.zzc().equals(obj2)) {
            return obj;
        }
        zzgth zzgthVar = (zzgth) obj2;
        if (zzgth.zzc().equals(obj)) {
            return zzgth.zze((zzgth) obj, zzgthVar);
        }
        ((zzgth) obj).zzd(zzgthVar);
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* synthetic */ Object zzf() {
        return zzgth.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* synthetic */ Object zzg(Object obj) {
        ((zzgth) obj).zzh();
        return obj;
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* bridge */ /* synthetic */ void zzh(Object obj, int i10, int i11) {
        ((zzgth) obj).zzj((i10 << 3) | 5, Integer.valueOf(i11));
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* bridge */ /* synthetic */ void zzi(Object obj, int i10, long j10) {
        ((zzgth) obj).zzj((i10 << 3) | 1, Long.valueOf(j10));
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* bridge */ /* synthetic */ void zzj(Object obj, int i10, Object obj2) {
        ((zzgth) obj).zzj((i10 << 3) | 3, obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* bridge */ /* synthetic */ void zzk(Object obj, int i10, zzgpe zzgpeVar) {
        ((zzgth) obj).zzj((i10 << 3) | 2, zzgpeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* bridge */ /* synthetic */ void zzl(Object obj, int i10, long j10) {
        ((zzgth) obj).zzj(i10 << 3, Long.valueOf(j10));
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final void zzm(Object obj) {
        ((zzgqm) obj).zzc.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* synthetic */ void zzn(Object obj, Object obj2) {
        ((zzgqm) obj).zzc = (zzgth) obj2;
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* synthetic */ void zzo(Object obj, Object obj2) {
        ((zzgqm) obj).zzc = (zzgth) obj2;
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final boolean zzq(zzgsh zzgshVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgtg
    public final /* synthetic */ void zzr(Object obj, zzgpu zzgpuVar) {
        ((zzgth) obj).zzk(zzgpuVar);
    }
}
