package com.google.android.gms.internal.ads;

import a.j;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaan {
    public int zza;
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a1  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x006c, please report this as an issue */
    public final boolean zza(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iD;
        int i17;
        int i18;
        int i19;
        if (!zzaao.zzm(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return false;
        }
        this.zza = i11;
        this.zzb = zzaao.zza[3 - i12];
        int i20 = zzaao.zzb[i14];
        this.zzd = i20;
        if (i11 != 2) {
            if (i11 == 0) {
                i20 /= 4;
            }
            i15 = (i10 >>> 9) & 1;
            this.zzg = zzaao.zzl(i11, i12);
            if (i12 == 3) {
                i18 = i13 - 1;
                if (i11 == 3) {
                    i19 = zzaao.zzc[i18];
                } else {
                    i19 = zzaao.zzd[i18];
                }
                this.zzf = i19;
                iD = (((i19 * 12) / i20) + i15) * 4;
            } else {
                i16 = i13 - 1;
                if (i11 == 3) {
                    if (i12 == 2) {
                        i17 = zzaao.zze[i16];
                    } else {
                        i17 = zzaao.zzf[i16];
                    }
                    this.zzf = i17;
                    iD = j.d(i17, 144, i20, i15);
                } else {
                    int i21 = zzaao.zzg[i16];
                    this.zzf = i21;
                    iD = j.d(i12 == 1 ? 72 : 144, i21, i20, i15);
                }
            }
            this.zzc = iD;
            this.zze = ((i10 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
        i20 /= 2;
        this.zzd = i20;
        i15 = (i10 >>> 9) & 1;
        this.zzg = zzaao.zzl(i11, i12);
        if (i12 == 3) {
            i18 = i13 - 1;
            if (i11 == 3) {
                i19 = zzaao.zzc[i18];
            } else {
                i19 = zzaao.zzd[i18];
            }
            this.zzf = i19;
            iD = (((i19 * 12) / i20) + i15) * 4;
        } else {
            i16 = i13 - 1;
            if (i11 == 3) {
                if (i12 == 2) {
                    i17 = zzaao.zze[i16];
                } else {
                    i17 = zzaao.zzf[i16];
                }
                this.zzf = i17;
                iD = j.d(i17, 144, i20, i15);
            } else {
                int i22 = zzaao.zzg[i16];
                this.zzf = i22;
                iD = j.d(i12 == 1 ? 72 : 144, i22, i20, i15);
            }
        }
        this.zzc = iD;
        this.zze = ((i10 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }
}
