package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzwt {
    private int zza;
    private int zzb;
    private int zzc = 0;
    private zzwm[] zzd = new zzwm[100];

    public zzwt(boolean z10, int i10) {
    }

    public final synchronized int zza() {
        return this.zzb * 65536;
    }

    public final synchronized zzwm zzb() {
        zzwm zzwmVar;
        this.zzb++;
        int i10 = this.zzc;
        if (i10 > 0) {
            zzwm[] zzwmVarArr = this.zzd;
            int i11 = i10 - 1;
            this.zzc = i11;
            zzwmVar = zzwmVarArr[i11];
            zzwmVar.getClass();
            zzwmVarArr[i11] = null;
        } else {
            zzwmVar = new zzwm(new byte[65536], 0);
            int i12 = this.zzb;
            zzwm[] zzwmVarArr2 = this.zzd;
            int length = zzwmVarArr2.length;
            if (i12 > length) {
                this.zzd = (zzwm[]) Arrays.copyOf(zzwmVarArr2, length + length);
                return zzwmVar;
            }
        }
        return zzwmVar;
    }

    public final synchronized void zzc(zzwm zzwmVar) {
        zzwm[] zzwmVarArr = this.zzd;
        int i10 = this.zzc;
        this.zzc = i10 + 1;
        zzwmVarArr[i10] = zzwmVar;
        this.zzb--;
        notifyAll();
    }

    public final synchronized void zzd(zzwn zzwnVar) {
        while (zzwnVar != null) {
            zzwm[] zzwmVarArr = this.zzd;
            int i10 = this.zzc;
            this.zzc = i10 + 1;
            zzwmVarArr[i10] = zzwnVar.zzc();
            this.zzb--;
            zzwnVar = zzwnVar.zzd();
        }
        notifyAll();
    }

    public final synchronized void zze() {
        zzf(0);
    }

    public final synchronized void zzf(int i10) {
        int i11 = this.zza;
        this.zza = i10;
        if (i10 < i11) {
            zzg();
        }
    }

    public final synchronized void zzg() {
        int iMax = Math.max(0, zzew.zze(this.zza, 65536) - this.zzb);
        int i10 = this.zzc;
        if (iMax >= i10) {
            return;
        }
        Arrays.fill(this.zzd, iMax, i10, (Object) null);
        this.zzc = iMax;
    }
}
