package com.google.android.gms.internal.ads;

import java.util.Arrays;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes2.dex */
public final class zzq {
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final byte[] zzf;
    private int zzk;
    public static final zzq zza = new zzq(1, 2, 3, null);
    private static final String zzg = zzew.zzP(0);
    private static final String zzh = zzew.zzP(1);
    private static final String zzi = zzew.zzP(2);
    private static final String zzj = zzew.zzP(3);
    public static final zzn zzb = new zzn() { // from class: com.google.android.gms.internal.ads.zzp
    };

    @Deprecated
    public zzq(int i10, int i11, int i12, byte[] bArr) {
        this.zzc = i10;
        this.zzd = i11;
        this.zze = i12;
        this.zzf = bArr;
    }

    @Pure
    public static int zza(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    @Pure
    public static int zzb(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzq.class == obj.getClass()) {
            zzq zzqVar = (zzq) obj;
            if (this.zzc == zzqVar.zzc && this.zzd == zzqVar.zzd && this.zze == zzqVar.zze && Arrays.equals(this.zzf, zzqVar.zzf)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzk;
        if (i10 != 0) {
            return i10;
        }
        int i11 = ((((this.zzc + 527) * 31) + this.zzd) * 31) + this.zze;
        int iHashCode = Arrays.hashCode(this.zzf) + (i11 * 31);
        this.zzk = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String str;
        String str2;
        String str3;
        int i10 = this.zzc;
        if (i10 == -1) {
            str = "Unset color space";
        } else if (i10 == 6) {
            str = "BT2020";
        } else if (i10 != 1) {
            str = i10 != 2 ? "Undefined color space" : "BT601";
        } else {
            str = "BT709";
        }
        int i11 = this.zzd;
        if (i11 == -1) {
            str2 = "Unset color range";
        } else if (i11 != 1) {
            str2 = i11 != 2 ? "Undefined color range" : "Limited range";
        } else {
            str2 = "Full range";
        }
        int i12 = this.zze;
        if (i12 == -1) {
            str3 = "Unset color transfer";
        } else if (i12 == 1) {
            str3 = "Linear";
        } else if (i12 == 3) {
            str3 = "SDR SMPTE 170M";
        } else if (i12 != 6) {
            str3 = i12 != 7 ? "Undefined color transfer" : "HLG";
        } else {
            str3 = "ST2084 PQ";
        }
        boolean z10 = this.zzf != null;
        StringBuilder sbL = a.a.l("ColorInfo(", str, ", ", str2, ", ");
        sbL.append(str3);
        sbL.append(", ");
        sbL.append(z10);
        sbL.append(")");
        return sbL.toString();
    }
}
