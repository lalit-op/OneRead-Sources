package com.google.android.gms.internal.ads;

import com.my.target.ads.Reward;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaf {
    public final int zzA;
    public final int zzB;
    public final int zzC;
    public final int zzD;
    public final int zzE;
    public final int zzF;
    private int zzal;
    public final String zzb;
    public final String zzc;
    public final String zzd;
    public final int zze;
    public final int zzf;
    public final int zzg;
    public final int zzh;
    public final int zzi;
    public final String zzj;
    public final zzbq zzk;
    public final String zzl;
    public final String zzm;
    public final int zzn;
    public final List zzo;
    public final zzx zzp;
    public final long zzq;
    public final int zzr;
    public final int zzs;
    public final float zzt;
    public final int zzu;
    public final float zzv;
    public final byte[] zzw;
    public final int zzx;
    public final zzq zzy;
    public final int zzz;
    private static final zzaf zzG = new zzaf(new zzad());
    private static final String zzH = zzew.zzP(0);
    private static final String zzI = zzew.zzP(1);
    private static final String zzJ = zzew.zzP(2);
    private static final String zzK = zzew.zzP(3);
    private static final String zzL = zzew.zzP(4);
    private static final String zzM = zzew.zzP(5);
    private static final String zzN = zzew.zzP(6);
    private static final String zzO = zzew.zzP(7);
    private static final String zzP = zzew.zzP(8);
    private static final String zzQ = zzew.zzP(9);
    private static final String zzR = zzew.zzP(10);
    private static final String zzS = zzew.zzP(11);
    private static final String zzT = zzew.zzP(12);
    private static final String zzU = zzew.zzP(13);
    private static final String zzV = zzew.zzP(14);
    private static final String zzW = zzew.zzP(15);
    private static final String zzX = zzew.zzP(16);
    private static final String zzY = zzew.zzP(17);
    private static final String zzZ = zzew.zzP(18);
    private static final String zzaa = zzew.zzP(19);
    private static final String zzab = zzew.zzP(20);
    private static final String zzac = zzew.zzP(21);
    private static final String zzad = zzew.zzP(22);
    private static final String zzae = zzew.zzP(23);
    private static final String zzaf = zzew.zzP(24);
    private static final String zzag = zzew.zzP(25);
    private static final String zzah = zzew.zzP(26);
    private static final String zzai = zzew.zzP(27);
    private static final String zzaj = zzew.zzP(28);
    private static final String zzak = zzew.zzP(29);
    public static final zzn zza = new zzn() { // from class: com.google.android.gms.internal.ads.zzab
    };

    private zzaf(zzad zzadVar) {
        this.zzb = zzadVar.zza;
        this.zzc = zzadVar.zzb;
        this.zzd = zzew.zzQ(zzadVar.zzc);
        this.zze = zzadVar.zzd;
        this.zzf = 0;
        int i10 = zzadVar.zze;
        this.zzg = i10;
        int i11 = zzadVar.zzf;
        this.zzh = i11;
        this.zzi = i11 != -1 ? i11 : i10;
        this.zzj = zzadVar.zzg;
        this.zzk = zzadVar.zzh;
        this.zzl = zzadVar.zzi;
        this.zzm = zzadVar.zzj;
        this.zzn = zzadVar.zzk;
        this.zzo = zzadVar.zzl == null ? Collections.emptyList() : zzadVar.zzl;
        zzx zzxVar = zzadVar.zzm;
        this.zzp = zzxVar;
        this.zzq = zzadVar.zzn;
        this.zzr = zzadVar.zzo;
        this.zzs = zzadVar.zzp;
        this.zzt = zzadVar.zzq;
        this.zzu = zzadVar.zzr == -1 ? 0 : zzadVar.zzr;
        this.zzv = zzadVar.zzs == -1.0f ? 1.0f : zzadVar.zzs;
        this.zzw = zzadVar.zzt;
        this.zzx = zzadVar.zzu;
        this.zzy = zzadVar.zzv;
        this.zzz = zzadVar.zzw;
        this.zzA = zzadVar.zzx;
        this.zzB = zzadVar.zzy;
        this.zzC = zzadVar.zzz == -1 ? 0 : zzadVar.zzz;
        this.zzD = zzadVar.zzA != -1 ? zzadVar.zzA : 0;
        this.zzE = zzadVar.zzB;
        this.zzF = (zzadVar.zzC != 0 || zzxVar == null) ? zzadVar.zzC : 1;
    }

    public static String zzd(zzaf zzafVar) {
        String strI;
        if (zzafVar == null) {
            return "null";
        }
        StringBuilder sbH = a.a.h("id=");
        sbH.append(zzafVar.zzb);
        sbH.append(", mimeType=");
        sbH.append(zzafVar.zzm);
        if (zzafVar.zzi != -1) {
            sbH.append(", bitrate=");
            sbH.append(zzafVar.zzi);
        }
        if (zzafVar.zzj != null) {
            sbH.append(", codecs=");
            sbH.append(zzafVar.zzj);
        }
        if (zzafVar.zzp != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i10 = 0;
            while (true) {
                zzx zzxVar = zzafVar.zzp;
                if (i10 >= zzxVar.zzb) {
                    break;
                }
                UUID uuid = zzxVar.zza(i10).zza;
                if (uuid.equals(zzo.zzb)) {
                    strI = "cenc";
                } else if (uuid.equals(zzo.zzc)) {
                    strI = "clearkey";
                } else if (uuid.equals(zzo.zze)) {
                    strI = "playready";
                } else if (uuid.equals(zzo.zzd)) {
                    strI = "widevine";
                } else {
                    strI = uuid.equals(zzo.zza) ? "universal" : androidx.appcompat.widget.wps.fc.codec.a.i("unknown (", uuid.toString(), ")");
                }
                linkedHashSet.add(strI);
                i10++;
            }
            sbH.append(", drm=[");
            zzfnk.zzb(sbH, linkedHashSet, ",");
            sbH.append(']');
        }
        if (zzafVar.zzr != -1 && zzafVar.zzs != -1) {
            sbH.append(", res=");
            sbH.append(zzafVar.zzr);
            sbH.append("x");
            sbH.append(zzafVar.zzs);
        }
        if (zzafVar.zzt != -1.0f) {
            sbH.append(", fps=");
            sbH.append(zzafVar.zzt);
        }
        if (zzafVar.zzz != -1) {
            sbH.append(", channels=");
            sbH.append(zzafVar.zzz);
        }
        if (zzafVar.zzA != -1) {
            sbH.append(", sample_rate=");
            sbH.append(zzafVar.zzA);
        }
        if (zzafVar.zzd != null) {
            sbH.append(", language=");
            sbH.append(zzafVar.zzd);
        }
        if (zzafVar.zzc != null) {
            sbH.append(", label=");
            sbH.append(zzafVar.zzc);
        }
        if (zzafVar.zze != 0) {
            ArrayList arrayList = new ArrayList();
            if ((zzafVar.zze & 1) != 0) {
                arrayList.add(Reward.DEFAULT);
            }
            if ((zzafVar.zze & 2) != 0) {
                arrayList.add("forced");
            }
            sbH.append(", selectionFlags=[");
            zzfnk.zzb(sbH, arrayList, ",");
            sbH.append("]");
        }
        return sbH.toString();
    }

    public final boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaf.class == obj.getClass()) {
            zzaf zzafVar = (zzaf) obj;
            int i11 = this.zzal;
            if ((i11 == 0 || (i10 = zzafVar.zzal) == 0 || i11 == i10) && this.zze == zzafVar.zze && this.zzg == zzafVar.zzg && this.zzh == zzafVar.zzh && this.zzn == zzafVar.zzn && this.zzq == zzafVar.zzq && this.zzr == zzafVar.zzr && this.zzs == zzafVar.zzs && this.zzu == zzafVar.zzu && this.zzx == zzafVar.zzx && this.zzz == zzafVar.zzz && this.zzA == zzafVar.zzA && this.zzB == zzafVar.zzB && this.zzC == zzafVar.zzC && this.zzD == zzafVar.zzD && this.zzE == zzafVar.zzE && this.zzF == zzafVar.zzF && Float.compare(this.zzt, zzafVar.zzt) == 0 && Float.compare(this.zzv, zzafVar.zzv) == 0 && zzew.zzU(this.zzb, zzafVar.zzb) && zzew.zzU(this.zzc, zzafVar.zzc) && zzew.zzU(this.zzj, zzafVar.zzj) && zzew.zzU(this.zzl, zzafVar.zzl) && zzew.zzU(this.zzm, zzafVar.zzm) && zzew.zzU(this.zzd, zzafVar.zzd) && Arrays.equals(this.zzw, zzafVar.zzw) && zzew.zzU(this.zzk, zzafVar.zzk) && zzew.zzU(this.zzy, zzafVar.zzy) && zzew.zzU(this.zzp, zzafVar.zzp) && zze(zzafVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzal;
        if (i10 != 0) {
            return i10;
        }
        String str = this.zzb;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzc;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        int i11 = iHashCode + 527;
        String str3 = this.zzd;
        int iHashCode3 = (((((((((i11 * 31) + iHashCode2) * 31) + (str3 == null ? 0 : str3.hashCode())) * 31) + this.zze) * 961) + this.zzg) * 31) + this.zzh;
        String str4 = this.zzj;
        int iHashCode4 = ((iHashCode3 * 31) + (str4 == null ? 0 : str4.hashCode())) * 31;
        zzbq zzbqVar = this.zzk;
        int iHashCode5 = (iHashCode4 + (zzbqVar == null ? 0 : zzbqVar.hashCode())) * 31;
        String str5 = this.zzl;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.zzm;
        int iFloatToIntBits = ((((((((((((((((Float.floatToIntBits(this.zzv) + ((((Float.floatToIntBits(this.zzt) + ((((((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.zzn) * 31) + ((int) this.zzq)) * 31) + this.zzr) * 31) + this.zzs) * 31)) * 31) + this.zzu) * 31)) * 31) + this.zzx) * 31) + this.zzz) * 31) + this.zzA) * 31) + this.zzB) * 31) + this.zzC) * 31) + this.zzD) * 31) + this.zzE) * 31) + this.zzF;
        this.zzal = iFloatToIntBits;
        return iFloatToIntBits;
    }

    public final String toString() {
        String str = this.zzb;
        String str2 = this.zzc;
        String str3 = this.zzl;
        String str4 = this.zzm;
        String str5 = this.zzj;
        int i10 = this.zzi;
        String str6 = this.zzd;
        int i11 = this.zzr;
        int i12 = this.zzs;
        float f10 = this.zzt;
        int i13 = this.zzz;
        int i14 = this.zzA;
        StringBuilder sbL = a.a.l("Format(", str, ", ", str2, ", ");
        sbL.append(str3);
        sbL.append(", ");
        sbL.append(str4);
        sbL.append(", ");
        sbL.append(str5);
        sbL.append(", ");
        sbL.append(i10);
        sbL.append(", ");
        sbL.append(str6);
        sbL.append(", [");
        sbL.append(i11);
        sbL.append(", ");
        sbL.append(i12);
        sbL.append(", ");
        sbL.append(f10);
        sbL.append("], [");
        sbL.append(i13);
        sbL.append(", ");
        sbL.append(i14);
        sbL.append("])");
        return sbL.toString();
    }

    public final int zza() {
        int i10;
        int i11 = this.zzr;
        if (i11 == -1 || (i10 = this.zzs) == -1) {
            return -1;
        }
        return i11 * i10;
    }

    public final zzad zzb() {
        return new zzad(this, null);
    }

    public final zzaf zzc(int i10) {
        zzad zzadVar = new zzad(this, null);
        zzadVar.zzA(i10);
        return new zzaf(zzadVar);
    }

    public final boolean zze(zzaf zzafVar) {
        if (this.zzo.size() != zzafVar.zzo.size()) {
            return false;
        }
        for (int i10 = 0; i10 < this.zzo.size(); i10++) {
            if (!Arrays.equals((byte[]) this.zzo.get(i10), (byte[]) zzafVar.zzo.get(i10))) {
                return false;
            }
        }
        return true;
    }
}
