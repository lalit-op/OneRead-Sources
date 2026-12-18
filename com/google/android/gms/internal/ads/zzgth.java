package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgth {
    private static final zzgth zza = new zzgth(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzgth() {
        this(0, new int[8], new Object[8], true);
    }

    private zzgth(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.zze = -1;
        this.zzb = i10;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z10;
    }

    public static zzgth zzc() {
        return zza;
    }

    public static zzgth zze(zzgth zzgthVar, zzgth zzgthVar2) {
        int i10 = zzgthVar.zzb + zzgthVar2.zzb;
        int[] iArrCopyOf = Arrays.copyOf(zzgthVar.zzc, i10);
        System.arraycopy(zzgthVar2.zzc, 0, iArrCopyOf, zzgthVar.zzb, zzgthVar2.zzb);
        Object[] objArrCopyOf = Arrays.copyOf(zzgthVar.zzd, i10);
        System.arraycopy(zzgthVar2.zzd, 0, objArrCopyOf, zzgthVar.zzb, zzgthVar2.zzb);
        return new zzgth(i10, iArrCopyOf, objArrCopyOf, true);
    }

    public static zzgth zzf() {
        return new zzgth(0, new int[8], new Object[8], true);
    }

    private final void zzl(int i10) {
        int[] iArr = this.zzc;
        if (i10 > iArr.length) {
            int i11 = this.zzb;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i10);
            this.zzd = Arrays.copyOf(this.zzd, i10);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzgth)) {
            return false;
        }
        zzgth zzgthVar = (zzgth) obj;
        int i10 = this.zzb;
        if (i10 == zzgthVar.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzgthVar.zzc;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.zzd;
            Object[] objArr2 = zzgthVar.zzd;
            int i12 = this.zzb;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zzb;
        int i11 = i10 + 527;
        int[] iArr = this.zzc;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 * 31) + i12;
        Object[] objArr = this.zzd;
        int i15 = this.zzb;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return (i14 * 31) + iHashCode;
    }

    public final int zza() {
        int iZzF;
        int iZzE;
        int iZzE2;
        int i10 = this.zze;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.zzb; i12++) {
            int i13 = this.zzc[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.zzd[i12]).longValue();
                    iZzE2 = zzgpt.zzE(i14 << 3) + 8;
                } else if (i15 == 2) {
                    zzgpe zzgpeVar = (zzgpe) this.zzd[i12];
                    int i16 = zzgpt.zzf;
                    int iZzd = zzgpeVar.zzd();
                    iZzE2 = zzgpt.zzE(i14 << 3) + zzgpt.zzE(iZzd) + iZzd;
                } else if (i15 == 3) {
                    int iZzD = zzgpt.zzD(i14);
                    iZzF = ((zzgth) this.zzd[i12]).zza();
                    iZzE = iZzD + iZzD;
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(zzgqy.zza());
                    }
                    ((Integer) this.zzd[i12]).intValue();
                    iZzE2 = zzgpt.zzE(i14 << 3) + 4;
                }
                i11 += iZzE2;
            } else {
                int i17 = i14 << 3;
                iZzF = zzgpt.zzF(((Long) this.zzd[i12]).longValue());
                iZzE = zzgpt.zzE(i17);
            }
            iZzE2 = iZzE + iZzF;
            i11 += iZzE2;
        }
        this.zze = i11;
        return i11;
    }

    public final int zzb() {
        int i10 = this.zze;
        if (i10 != -1) {
            return i10;
        }
        int iZzE = 0;
        for (int i11 = 0; i11 < this.zzb; i11++) {
            int i12 = this.zzc[i11] >>> 3;
            zzgpe zzgpeVar = (zzgpe) this.zzd[i11];
            int i13 = zzgpt.zzf;
            int iZzd = zzgpeVar.zzd();
            int iZzE2 = zzgpt.zzE(iZzd) + iZzd;
            int iZzE3 = zzgpt.zzE(16);
            int iZzE4 = zzgpt.zzE(i12);
            int iZzE5 = zzgpt.zzE(8);
            int i14 = iZzE3 + iZzE4;
            iZzE += zzgpt.zzE(24) + iZzE2 + i14 + iZzE5 + iZzE5;
        }
        this.zze = iZzE;
        return iZzE;
    }

    public final zzgth zzd(zzgth zzgthVar) {
        if (zzgthVar.equals(zza)) {
            return this;
        }
        zzg();
        int i10 = this.zzb + zzgthVar.zzb;
        zzl(i10);
        System.arraycopy(zzgthVar.zzc, 0, this.zzc, this.zzb, zzgthVar.zzb);
        System.arraycopy(zzgthVar.zzd, 0, this.zzd, this.zzb, zzgthVar.zzb);
        this.zzb = i10;
        return this;
    }

    public final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        this.zzf = false;
    }

    public final void zzi(StringBuilder sb2, int i10) {
        for (int i11 = 0; i11 < this.zzb; i11++) {
            zzgry.zzb(sb2, i10, String.valueOf(this.zzc[i11] >>> 3), this.zzd[i11]);
        }
    }

    public final void zzj(int i10, Object obj) {
        zzg();
        zzl(this.zzb + 1);
        int[] iArr = this.zzc;
        int i11 = this.zzb;
        iArr[i11] = i10;
        this.zzd[i11] = obj;
        this.zzb = i11 + 1;
    }

    public final void zzk(zzgpu zzgpuVar) {
        if (this.zzb != 0) {
            for (int i10 = 0; i10 < this.zzb; i10++) {
                int i11 = this.zzc[i10];
                Object obj = this.zzd[i10];
                int i12 = i11 & 7;
                int i13 = i11 >>> 3;
                if (i12 == 0) {
                    zzgpuVar.zzt(i13, ((Long) obj).longValue());
                } else if (i12 == 1) {
                    zzgpuVar.zzm(i13, ((Long) obj).longValue());
                } else if (i12 == 2) {
                    zzgpuVar.zzd(i13, (zzgpe) obj);
                } else if (i12 == 3) {
                    zzgpuVar.zzE(i13);
                    ((zzgth) obj).zzk(zzgpuVar);
                    zzgpuVar.zzh(i13);
                } else {
                    if (i12 != 5) {
                        throw new RuntimeException(zzgqy.zza());
                    }
                    zzgpuVar.zzk(i13, ((Integer) obj).intValue());
                }
            }
        }
    }
}
