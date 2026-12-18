package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzwb extends zzvy {
    private final boolean zze;
    private final zzvq zzf;
    private final boolean zzg;
    private final boolean zzh;
    private final int zzi;
    private final int zzj;
    private final int zzk;
    private final int zzl;
    private final boolean zzm;
    private final int zzn;
    private final boolean zzo;
    private final boolean zzp;
    private final int zzq;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    public zzwb(int i10, zzcp zzcpVar, int i11, zzvq zzvqVar, int i12, int i13, boolean z10) {
        boolean z11;
        boolean z12;
        int i14;
        byte b10;
        boolean z13;
        zzaf zzafVar;
        int i15;
        int i16;
        int i17;
        super(i10, zzcpVar, i11);
        this.zzf = zzvqVar;
        int i18 = 1;
        int i19 = true != zzvqVar.zzI ? 16 : 24;
        if (z10) {
            zzaf zzafVar2 = this.zzd;
            int i20 = zzafVar2.zzr;
            float f10 = zzafVar2.zzt;
            if (f10 == -1.0f || f10 <= 2.1474836E9f) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        this.zze = z11;
        if (!z10 || (((i15 = (zzafVar = this.zzd).zzr) != -1 && i15 < 0) || ((i16 = zzafVar.zzs) != -1 && i16 < 0))) {
            z12 = false;
        } else {
            float f11 = zzafVar.zzt;
            if ((f11 == -1.0f || f11 >= 0.0f) && ((i17 = zzafVar.zzi) == -1 || i17 >= 0)) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        this.zzg = z12;
        this.zzh = zzwc.zzm(i12, false);
        zzaf zzafVar3 = this.zzd;
        this.zzi = zzafVar3.zzi;
        this.zzj = zzafVar3.zza();
        int i21 = this.zzd.zzf;
        this.zzl = Integer.bitCount(0);
        int i22 = this.zzd.zzf;
        this.zzm = true;
        int i23 = 0;
        while (true) {
            if (i23 >= zzvqVar.zzo.size()) {
                i23 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                break;
            }
            String str = this.zzd.zzm;
            if (str != null && str.equals(zzvqVar.zzo.get(i23))) {
                break;
            } else {
                i23++;
            }
        }
        this.zzk = i23;
        this.zzo = (i12 & 384) == 128;
        this.zzp = (i12 & 64) == 64;
        zzaf zzafVar4 = this.zzd;
        String str2 = zzafVar4.zzm;
        if (str2 == null) {
            i14 = 0;
        } else {
            i14 = 4;
            switch (str2) {
                case "video/dolby-vision":
                    b10 = 0;
                    break;
                case "video/av01":
                    b10 = 1;
                    break;
                case "video/hevc":
                    b10 = 2;
                    break;
                case "video/avc":
                    b10 = 4;
                    break;
                case "video/x-vnd.on2.vp9":
                    b10 = 3;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            if (b10 == 0) {
                i14 = 5;
            } else if (b10 != 1) {
                if (b10 == 2) {
                    i14 = 3;
                } else if (b10 == 3) {
                    i14 = 2;
                } else if (b10 != 4) {
                    i14 = 0;
                } else {
                    i14 = 1;
                }
            }
        }
        this.zzq = i14;
        zzvq zzvqVar2 = this.zzf;
        if (!zzwc.zzm(i12, zzvqVar2.zzQ) || (!(z13 = this.zze) && !zzvqVar2.zzG)) {
            i18 = 0;
        } else if (zzwc.zzm(i12, false) && this.zzg && z13 && zzafVar4.zzi != -1 && (i19 & i12) != 0) {
            i18 = 2;
        }
        this.zzn = i18;
    }

    public static /* synthetic */ int zza(zzwb zzwbVar, zzwb zzwbVar2) {
        zzfrs zzfrsVarZza = (zzwbVar.zze && zzwbVar.zzh) ? zzwc.zzc : zzwc.zzc.zza();
        zzfpz zzfpzVarZzj = zzfpz.zzj();
        Integer numValueOf = Integer.valueOf(zzwbVar.zzi);
        Integer numValueOf2 = Integer.valueOf(zzwbVar2.zzi);
        boolean z10 = zzwbVar.zzf.zzz;
        return zzfpzVarZzj.zzc(numValueOf, numValueOf2, zzwc.zzd).zzc(Integer.valueOf(zzwbVar.zzj), Integer.valueOf(zzwbVar2.zzj), zzfrsVarZza).zzc(Integer.valueOf(zzwbVar.zzi), Integer.valueOf(zzwbVar2.zzi), zzfrsVarZza).zza();
    }

    public static /* synthetic */ int zzd(zzwb zzwbVar, zzwb zzwbVar2) {
        zzfpz zzfpzVarZzc = zzfpz.zzj().zzd(zzwbVar.zzh, zzwbVar2.zzh).zzb(zzwbVar.zzl, zzwbVar2.zzl).zzd(true, true).zzd(zzwbVar.zze, zzwbVar2.zze).zzd(zzwbVar.zzg, zzwbVar2.zzg).zzc(Integer.valueOf(zzwbVar.zzk), Integer.valueOf(zzwbVar2.zzk), zzfrs.zzc().zza());
        boolean z10 = zzwbVar.zzo;
        zzfpz zzfpzVarZzd = zzfpzVarZzc.zzd(z10, zzwbVar2.zzo);
        boolean z11 = zzwbVar.zzp;
        zzfpz zzfpzVarZzd2 = zzfpzVarZzd.zzd(z11, zzwbVar2.zzp);
        if (z10 && z11) {
            zzfpzVarZzd2 = zzfpzVarZzd2.zzb(zzwbVar.zzq, zzwbVar2.zzq);
        }
        return zzfpzVarZzd2.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final int zzb() {
        return this.zzn;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final /* bridge */ /* synthetic */ boolean zzc(zzvy zzvyVar) {
        zzwb zzwbVar = (zzwb) zzvyVar;
        if (!zzew.zzU(this.zzd.zzm, zzwbVar.zzd.zzm)) {
            return false;
        }
        boolean z10 = this.zzf.zzJ;
        return this.zzo == zzwbVar.zzo && this.zzp == zzwbVar.zzp;
    }
}
