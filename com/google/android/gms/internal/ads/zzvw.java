package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzvw extends zzvy implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;

    public zzvw(int i10, zzcp zzcpVar, int i11, zzvq zzvqVar, int i12, String str) {
        int iZza;
        super(i10, zzcpVar, i11);
        int i13 = 0;
        this.zzf = zzwc.zzm(i12, false);
        int i14 = this.zzd.zze;
        int i15 = zzvqVar.zzx;
        this.zzg = 1 == (i14 & 1);
        this.zzh = (i14 & 2) != 0;
        zzfqk zzfqkVarZzp = zzvqVar.zzv.isEmpty() ? zzfqk.zzp("") : zzvqVar.zzv;
        int i16 = 0;
        while (true) {
            if (i16 >= zzfqkVarZzp.size()) {
                i16 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                iZza = 0;
                break;
            } else {
                iZza = zzwc.zza(this.zzd, (String) zzfqkVarZzp.get(i16), false);
                if (iZza > 0) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        this.zzi = i16;
        this.zzj = iZza;
        int i17 = this.zzd.zzf;
        int iBitCount = Integer.bitCount(0);
        this.zzk = iBitCount;
        int i18 = this.zzd.zzf;
        this.zzm = false;
        int iZza2 = zzwc.zza(this.zzd, str, zzwc.zzf(str) == null);
        this.zzl = iZza2;
        boolean z10 = iZza > 0 || (zzvqVar.zzv.isEmpty() && iBitCount > 0) || this.zzg || (this.zzh && iZza2 > 0);
        if (zzwc.zzm(i12, zzvqVar.zzQ) && z10) {
            i13 = 1;
        }
        this.zze = i13;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzvw zzvwVar) {
        zzfpz zzfpzVarZzb = zzfpz.zzj().zzd(this.zzf, zzvwVar.zzf).zzc(Integer.valueOf(this.zzi), Integer.valueOf(zzvwVar.zzi), zzfrs.zzc().zza()).zzb(this.zzj, zzvwVar.zzj).zzb(this.zzk, zzvwVar.zzk).zzd(this.zzg, zzvwVar.zzg).zzc(Boolean.valueOf(this.zzh), Boolean.valueOf(zzvwVar.zzh), this.zzj == 0 ? zzfrs.zzc() : zzfrs.zzc().zza()).zzb(this.zzl, zzvwVar.zzl);
        if (this.zzk == 0) {
            zzfpzVarZzb = zzfpzVarZzb.zze(false, false);
        }
        return zzfpzVarZzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final /* bridge */ /* synthetic */ boolean zzc(zzvy zzvyVar) {
        return false;
    }
}
