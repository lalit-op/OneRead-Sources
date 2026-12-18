package com.google.android.gms.internal.ads;

import a.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyf extends zzfxk {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzfyd zzd;

    public /* synthetic */ zzfyf(int i10, int i11, int i12, zzfyd zzfydVar, zzfye zzfyeVar) {
        this.zza = i10;
        this.zzb = i11;
        this.zzd = zzfydVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzfyf)) {
            return false;
        }
        zzfyf zzfyfVar = (zzfyf) obj;
        return zzfyfVar.zza == this.zza && zzfyfVar.zzb == this.zzb && zzfyfVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        int i10 = this.zzb;
        int i11 = this.zza;
        StringBuilder sb2 = new StringBuilder("AesEax Parameters (variant: ");
        sb2.append(strValueOf);
        sb2.append(", ");
        sb2.append(i10);
        sb2.append("-byte IV, 16-byte tag, and ");
        return j.j(sb2, i11, "-byte key)");
    }

    public final int zza() {
        return this.zza;
    }

    public final zzfyd zzb() {
        return this.zzd;
    }

    public final boolean zzc() {
        return this.zzd != zzfyd.zzc;
    }
}
