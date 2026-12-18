package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zznq {
    public static final zznq zza = new zznq(new int[]{2}, 8);
    private static final zznq zzb = new zznq(new int[]{2, 5, 6}, 8);
    private static final zzfqn zzc;
    private final int[] zzd;
    private final int zze;

    static {
        zzfqm zzfqmVar = new zzfqm();
        zzfqmVar.zza(5, 6);
        zzfqmVar.zza(17, 6);
        zzfqmVar.zza(7, 6);
        zzfqmVar.zza(18, 6);
        zzfqmVar.zza(6, 8);
        zzfqmVar.zza(8, 8);
        zzfqmVar.zza(14, 8);
        zzc = zzfqmVar.zzc();
    }

    public zznq(int[] iArr, int i10) {
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        this.zzd = iArrCopyOf;
        Arrays.sort(iArrCopyOf);
        this.zze = 8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zznq) && Arrays.equals(this.zzd, ((zznq) obj).zzd);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.zzd) * 31) + 8;
    }

    public final String toString() {
        return androidx.appcompat.widget.wps.fc.codec.a.i("AudioCapabilities[maxChannelCount=8, supportedEncodings=", Arrays.toString(this.zzd), "]");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    public final Pair zza(zzaf zzafVar) {
        String str = zzafVar.zzm;
        str.getClass();
        int iZza = zzbt.zza(str, zzafVar.zzj);
        zzfqn zzfqnVar = zzc;
        if (!zzfqnVar.containsKey(Integer.valueOf(iZza))) {
            return null;
        }
        int i10 = 6;
        if (iZza != 18) {
            if (iZza == 8 && !zzc(8)) {
                iZza = 7;
            }
        } else if (zzc(18)) {
            iZza = 18;
            if (iZza == 8) {
                iZza = 7;
            }
        } else {
            iZza = 6;
        }
        if (!zzc(iZza)) {
            return null;
        }
        int iIntValue = zzafVar.zzz;
        if (iIntValue == -1 || iZza == 18) {
            int i11 = zzafVar.zzA;
            if (i11 == -1) {
                i11 = 48000;
            }
            if (zzew.zza >= 29) {
                iIntValue = zznp.zza(iZza, i11);
            } else {
                Integer num = (Integer) zzfqnVar.getOrDefault(Integer.valueOf(iZza), 0);
                num.getClass();
                iIntValue = num.intValue();
            }
        } else if (iIntValue > 8) {
            return null;
        }
        int i12 = zzew.zza;
        if (i12 > 28) {
            i10 = iIntValue;
        } else if (iIntValue == 7) {
            i10 = 8;
        } else if (iIntValue != 3 && iIntValue != 4 && iIntValue != 5) {
            i10 = iIntValue;
        }
        if (i12 <= 26 && "fugu".equals(zzew.zzb) && i10 == 1) {
            i10 = 2;
        }
        int iZzj = zzew.zzj(i10);
        if (iZzj == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iZza), Integer.valueOf(iZzj));
    }

    public final boolean zzc(int i10) {
        return Arrays.binarySearch(this.zzd, i10) >= 0;
    }
}
