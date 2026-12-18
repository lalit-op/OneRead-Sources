package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zztt {
    public final int zza;
    public final boolean zzb;

    public zztt(int i10, boolean z10) {
        this.zza = i10;
        this.zzb = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zztt.class == obj.getClass()) {
            zztt zzttVar = (zztt) obj;
            if (this.zza == zzttVar.zza && this.zzb == zzttVar.zzb) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza * 31) + (this.zzb ? 1 : 0);
    }
}
