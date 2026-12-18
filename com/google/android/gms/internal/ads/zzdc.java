package com.google.android.gms.internal.ads;

import a.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdc {
    public static final zzdc zza = new zzdc(-1, -1, -1);
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    public zzdc(int i10, int i11, int i12) {
        this.zzb = i10;
        this.zzc = i11;
        this.zzd = i12;
        this.zze = zzew.zzW(i12) ? zzew.zzo(i12, i11) : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdc)) {
            return false;
        }
        zzdc zzdcVar = (zzdc) obj;
        return this.zzb == zzdcVar.zzb && this.zzc == zzdcVar.zzc && this.zzd == zzdcVar.zzd;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd)});
    }

    public final String toString() {
        int i10 = this.zzb;
        int i11 = this.zzc;
        return j.j(a.a.j("AudioFormat[sampleRate=", i10, ", channelCount=", i11, ", encoding="), this.zzd, "]");
    }
}
