package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbm {
    public final CharSequence zzc;
    public final CharSequence zzd;
    public final CharSequence zze;
    public final CharSequence zzf;
    public final CharSequence zzg;
    public final byte[] zzh;
    public final Integer zzi;
    public final Integer zzj;
    public final Integer zzk;
    public final Integer zzl;
    public final Boolean zzm;

    @Deprecated
    public final Integer zzn;
    public final Integer zzo;
    public final Integer zzp;
    public final Integer zzq;
    public final Integer zzr;
    public final Integer zzs;
    public final Integer zzt;
    public final CharSequence zzu;
    public final CharSequence zzv;
    public final CharSequence zzw;
    public final CharSequence zzx;
    public final CharSequence zzy;
    public final Integer zzz;
    public static final zzbm zza = new zzbm(new zzbk());
    private static final String zzA = zzew.zzP(0);
    private static final String zzB = zzew.zzP(1);
    private static final String zzC = zzew.zzP(2);
    private static final String zzD = zzew.zzP(3);
    private static final String zzE = zzew.zzP(4);
    private static final String zzF = zzew.zzP(5);
    private static final String zzG = zzew.zzP(6);
    private static final String zzH = zzew.zzP(8);
    private static final String zzI = zzew.zzP(9);
    private static final String zzJ = zzew.zzP(10);
    private static final String zzK = zzew.zzP(11);
    private static final String zzL = zzew.zzP(12);
    private static final String zzM = zzew.zzP(13);
    private static final String zzN = zzew.zzP(14);
    private static final String zzO = zzew.zzP(15);
    private static final String zzP = zzew.zzP(16);
    private static final String zzQ = zzew.zzP(17);
    private static final String zzR = zzew.zzP(18);
    private static final String zzS = zzew.zzP(19);
    private static final String zzT = zzew.zzP(20);
    private static final String zzU = zzew.zzP(21);
    private static final String zzV = zzew.zzP(22);
    private static final String zzW = zzew.zzP(23);
    private static final String zzX = zzew.zzP(24);
    private static final String zzY = zzew.zzP(25);
    private static final String zzZ = zzew.zzP(26);
    private static final String zzaa = zzew.zzP(27);
    private static final String zzab = zzew.zzP(28);
    private static final String zzac = zzew.zzP(29);
    private static final String zzad = zzew.zzP(30);
    private static final String zzae = zzew.zzP(31);
    private static final String zzaf = zzew.zzP(32);
    private static final String zzag = zzew.zzP(1000);
    public static final zzn zzb = new zzn() { // from class: com.google.android.gms.internal.ads.zzbi
    };

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    private zzbm(zzbk zzbkVar) {
        Boolean boolValueOf = zzbkVar.zzk;
        Integer numValueOf = zzbkVar.zzj;
        Integer numValueOf2 = zzbkVar.zzw;
        int i10 = 1;
        int i11 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                            break;
                        case 20:
                        default:
                            i10 = 0;
                            break;
                        case 21:
                            i10 = 2;
                            break;
                        case 22:
                            i10 = 3;
                            break;
                        case 23:
                            i10 = 4;
                            break;
                        case 24:
                            i10 = 5;
                            break;
                        case 25:
                            i10 = 6;
                            break;
                    }
                } else {
                    i10 = 0;
                }
                numValueOf = Integer.valueOf(i10);
            }
        } else if (numValueOf != null) {
            boolValueOf = Boolean.valueOf(numValueOf.intValue() != -1);
            if (boolValueOf.booleanValue() && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i11 = 21;
                        break;
                    case 3:
                        i11 = 22;
                        break;
                    case 4:
                        i11 = 23;
                        break;
                    case 5:
                        i11 = 24;
                        break;
                    case 6:
                        i11 = 25;
                        break;
                    default:
                        i11 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i11);
            }
        }
        this.zzc = zzbkVar.zza;
        this.zzd = zzbkVar.zzb;
        this.zze = zzbkVar.zzc;
        this.zzf = zzbkVar.zzd;
        this.zzg = zzbkVar.zze;
        this.zzh = zzbkVar.zzf;
        this.zzi = zzbkVar.zzg;
        this.zzj = zzbkVar.zzh;
        this.zzk = zzbkVar.zzi;
        this.zzl = numValueOf;
        this.zzm = boolValueOf;
        this.zzn = zzbkVar.zzl;
        this.zzo = zzbkVar.zzl;
        this.zzp = zzbkVar.zzm;
        this.zzq = zzbkVar.zzn;
        this.zzr = zzbkVar.zzo;
        this.zzs = zzbkVar.zzp;
        this.zzt = zzbkVar.zzq;
        this.zzu = zzbkVar.zzr;
        this.zzv = zzbkVar.zzs;
        this.zzw = zzbkVar.zzt;
        this.zzx = zzbkVar.zzu;
        this.zzy = zzbkVar.zzv;
        this.zzz = numValueOf2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzbm.class == obj.getClass()) {
            zzbm zzbmVar = (zzbm) obj;
            if (zzew.zzU(this.zzc, zzbmVar.zzc) && zzew.zzU(this.zzd, zzbmVar.zzd) && zzew.zzU(this.zze, zzbmVar.zze) && zzew.zzU(this.zzf, zzbmVar.zzf) && zzew.zzU(null, null) && zzew.zzU(null, null) && zzew.zzU(this.zzg, zzbmVar.zzg) && zzew.zzU(null, null) && zzew.zzU(null, null) && Arrays.equals(this.zzh, zzbmVar.zzh) && zzew.zzU(this.zzi, zzbmVar.zzi) && zzew.zzU(null, null) && zzew.zzU(this.zzj, zzbmVar.zzj) && zzew.zzU(this.zzk, zzbmVar.zzk) && zzew.zzU(this.zzl, zzbmVar.zzl) && zzew.zzU(this.zzm, zzbmVar.zzm) && zzew.zzU(null, null) && zzew.zzU(this.zzo, zzbmVar.zzo) && zzew.zzU(this.zzp, zzbmVar.zzp) && zzew.zzU(this.zzq, zzbmVar.zzq) && zzew.zzU(this.zzr, zzbmVar.zzr) && zzew.zzU(this.zzs, zzbmVar.zzs) && zzew.zzU(this.zzt, zzbmVar.zzt) && zzew.zzU(this.zzu, zzbmVar.zzu) && zzew.zzU(this.zzv, zzbmVar.zzv) && zzew.zzU(this.zzw, zzbmVar.zzw) && zzew.zzU(null, null) && zzew.zzU(null, null) && zzew.zzU(this.zzx, zzbmVar.zzx) && zzew.zzU(null, null) && zzew.zzU(this.zzy, zzbmVar.zzy) && zzew.zzU(this.zzz, zzbmVar.zzz)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzc, this.zzd, this.zze, this.zzf, null, null, this.zzg, null, null, Integer.valueOf(Arrays.hashCode(this.zzh)), this.zzi, null, this.zzj, this.zzk, this.zzl, this.zzm, null, this.zzo, this.zzp, this.zzq, this.zzr, this.zzs, this.zzt, this.zzu, this.zzv, this.zzw, null, null, this.zzx, null, this.zzy, this.zzz});
    }

    public final zzbk zza() {
        return new zzbk(this, null);
    }
}
