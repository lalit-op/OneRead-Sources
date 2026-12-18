package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzagr {
    private final zzags zza = new zzags();
    private final zzen zzb = new zzen(new byte[65025], 0);
    private int zzc = -1;
    private int zzd;
    private boolean zze;

    private final int zzf(int i10) {
        int i11;
        int i12 = 0;
        this.zzd = 0;
        do {
            int i13 = this.zzd;
            int i14 = i10 + i13;
            zzags zzagsVar = this.zza;
            if (i14 >= zzagsVar.zzc) {
                break;
            }
            int[] iArr = zzagsVar.zzf;
            this.zzd = i13 + 1;
            i11 = iArr[i14];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public final zzen zza() {
        return this.zzb;
    }

    public final zzags zzb() {
        return this.zza;
    }

    public final void zzc() {
        this.zza.zza();
        this.zzb.zzC(0);
        this.zzc = -1;
        this.zze = false;
    }

    public final void zzd() {
        zzen zzenVar = this.zzb;
        if (zzenVar.zzH().length == 65025) {
            return;
        }
        zzenVar.zzD(Arrays.copyOf(zzenVar.zzH(), Math.max(65025, zzenVar.zzd())), this.zzb.zzd());
    }

    public final boolean zze(zzzv zzzvVar) {
        if (this.zze) {
            this.zze = false;
            this.zzb.zzC(0);
        }
        while (true) {
            if (this.zze) {
                return true;
            }
            int i10 = this.zzc;
            if (i10 < 0) {
                if (!this.zza.zzc(zzzvVar, -1L) || !this.zza.zzb(zzzvVar, true)) {
                    return false;
                }
                zzags zzagsVar = this.zza;
                int iZzf = zzagsVar.zzd;
                if ((zzagsVar.zza & 1) == 1 && this.zzb.zzd() == 0) {
                    iZzf += zzf(0);
                    i10 = this.zzd;
                } else {
                    i10 = 0;
                }
                if (!zzzy.zze(zzzvVar, iZzf)) {
                    return false;
                }
                this.zzc = i10;
            }
            int iZzf2 = zzf(i10);
            int i11 = this.zzc + this.zzd;
            if (iZzf2 > 0) {
                zzen zzenVar = this.zzb;
                zzenVar.zzz(zzenVar.zzd() + iZzf2);
                zzen zzenVar2 = this.zzb;
                if (!zzzy.zzd(zzzvVar, zzenVar2.zzH(), zzenVar2.zzd(), iZzf2)) {
                    return false;
                }
                zzen zzenVar3 = this.zzb;
                zzenVar3.zzE(zzenVar3.zzd() + iZzf2);
                this.zze = this.zza.zzf[i11 + (-1)] != 255;
            }
            if (i11 == this.zza.zzc) {
                i11 = -1;
            }
            this.zzc = i11;
        }
    }
}
