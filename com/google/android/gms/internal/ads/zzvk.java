package com.google.android.gms.internal.ads;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
final class zzvk extends zzvy implements Comparable {
    private final int zze;
    private final boolean zzf;
    private final String zzg;
    private final zzvq zzh;
    private final boolean zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final int zzo;
    private final boolean zzp;
    private final int zzq;
    private final int zzr;
    private final int zzs;
    private final int zzt;
    private final boolean zzu;
    private final boolean zzv;

    public zzvk(int i10, zzcp zzcpVar, int i11, zzvq zzvqVar, int i12, boolean z10, zzfnv zzfnvVar) {
        int i13;
        int iZza;
        int iZza2;
        boolean z11;
        super(i10, zzcpVar, i11);
        this.zzh = zzvqVar;
        this.zzg = zzwc.zzf(this.zzd.zzd);
        int i14 = 0;
        this.zzi = zzwc.zzm(i12, false);
        int i15 = 0;
        while (true) {
            int size = zzvqVar.zzq.size();
            i13 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            if (i15 >= size) {
                i15 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                iZza = 0;
                break;
            } else {
                iZza = zzwc.zza(this.zzd, (String) zzvqVar.zzq.get(i15), false);
                if (iZza > 0) {
                    break;
                } else {
                    i15++;
                }
            }
        }
        this.zzk = i15;
        this.zzj = iZza;
        int i16 = this.zzd.zzf;
        this.zzl = Integer.bitCount(0);
        zzaf zzafVar = this.zzd;
        int i17 = zzafVar.zzf;
        this.zzm = true;
        this.zzp = 1 == (zzafVar.zze & 1);
        this.zzq = zzafVar.zzz;
        this.zzr = zzafVar.zzA;
        this.zzs = zzafVar.zzi;
        this.zzf = zzfnvVar.zza(zzafVar);
        String[] strArrZzag = zzew.zzag();
        int i18 = 0;
        while (true) {
            if (i18 >= strArrZzag.length) {
                i18 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                iZza2 = 0;
                break;
            } else {
                iZza2 = zzwc.zza(this.zzd, strArrZzag[i18], false);
                if (iZza2 > 0) {
                    break;
                } else {
                    i18++;
                }
            }
        }
        this.zzn = i18;
        this.zzo = iZza2;
        for (int i19 = 0; i19 < zzvqVar.zzu.size(); i19++) {
            String str = this.zzd.zzm;
            if (str != null && str.equals(zzvqVar.zzu.get(i19))) {
                i13 = i19;
                break;
            }
        }
        this.zzt = i13;
        this.zzu = (i12 & 384) == 128;
        this.zzv = (i12 & 64) == 64;
        zzvq zzvqVar2 = this.zzh;
        if (zzwc.zzm(i12, zzvqVar2.zzQ) && ((z11 = this.zzf) || zzvqVar2.zzK)) {
            i14 = (!zzwc.zzm(i12, false) || !z11 || this.zzd.zzi == -1 || (!zzvqVar2.zzS && z10)) ? 1 : 2;
        }
        this.zze = i14;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzvk zzvkVar) {
        zzfrs zzfrsVarZza = (this.zzf && this.zzi) ? zzwc.zzc : zzwc.zzc.zza();
        zzfpz zzfpzVarZzc = zzfpz.zzj().zzd(this.zzi, zzvkVar.zzi).zzc(Integer.valueOf(this.zzk), Integer.valueOf(zzvkVar.zzk), zzfrs.zzc().zza()).zzb(this.zzj, zzvkVar.zzj).zzb(this.zzl, zzvkVar.zzl).zzd(this.zzp, zzvkVar.zzp).zzd(true, true).zzc(Integer.valueOf(this.zzn), Integer.valueOf(zzvkVar.zzn), zzfrs.zzc().zza()).zzb(this.zzo, zzvkVar.zzo).zzd(this.zzf, zzvkVar.zzf).zzc(Integer.valueOf(this.zzt), Integer.valueOf(zzvkVar.zzt), zzfrs.zzc().zza());
        Integer numValueOf = Integer.valueOf(this.zzs);
        Integer numValueOf2 = Integer.valueOf(zzvkVar.zzs);
        boolean z10 = this.zzh.zzz;
        zzfpz zzfpzVarZzc2 = zzfpzVarZzc.zzc(numValueOf, numValueOf2, zzwc.zzd).zzd(this.zzu, zzvkVar.zzu).zzd(this.zzv, zzvkVar.zzv).zzc(Integer.valueOf(this.zzq), Integer.valueOf(zzvkVar.zzq), zzfrsVarZza).zzc(Integer.valueOf(this.zzr), Integer.valueOf(zzvkVar.zzr), zzfrsVarZza);
        Integer numValueOf3 = Integer.valueOf(this.zzs);
        Integer numValueOf4 = Integer.valueOf(zzvkVar.zzs);
        if (!zzew.zzU(this.zzg, zzvkVar.zzg)) {
            zzfrsVarZza = zzwc.zzd;
        }
        return zzfpzVarZzc2.zzc(numValueOf3, numValueOf4, zzfrsVarZza).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final int zzb() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final /* bridge */ /* synthetic */ boolean zzc(zzvy zzvyVar) {
        String str;
        zzvk zzvkVar = (zzvk) zzvyVar;
        boolean z10 = this.zzh.zzN;
        zzaf zzafVar = this.zzd;
        int i10 = zzafVar.zzz;
        if (i10 == -1) {
            return false;
        }
        zzaf zzafVar2 = zzvkVar.zzd;
        if (i10 != zzafVar2.zzz || (str = zzafVar.zzm) == null || !TextUtils.equals(str, zzafVar2.zzm)) {
            return false;
        }
        boolean z11 = this.zzh.zzM;
        int i11 = this.zzd.zzA;
        return i11 != -1 && i11 == zzvkVar.zzd.zzA && this.zzu == zzvkVar.zzu && this.zzv == zzvkVar.zzv;
    }
}
