package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyw extends zzfxk {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzfyu zzd;

    public /* synthetic */ zzfyw(int i10, int i11, int i12, zzfyu zzfyuVar, zzfyv zzfyvVar) {
        this.zza = i10;
        this.zzd = zzfyuVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzfyw)) {
            return false;
        }
        zzfyw zzfywVar = (zzfyw) obj;
        return zzfywVar.zza == this.zza && zzfywVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zza), 12, 16, this.zzd});
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.zzd) + ", 12-byte IV, 16-byte tag, and " + this.zza + "-byte key)";
    }

    public final int zza() {
        return this.zza;
    }

    public final zzfyu zzb() {
        return this.zzd;
    }

    public final boolean zzc() {
        return this.zzd != zzfyu.zzc;
    }
}
