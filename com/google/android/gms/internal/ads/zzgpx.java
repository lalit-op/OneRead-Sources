package com.google.android.gms.internal.ads;

import androidx.appcompat.widget.wps.fc.hpsf.Variant;

/* JADX INFO: loaded from: classes2.dex */
final class zzgpx {
    private final Object zza;
    private final int zzb;

    public zzgpx(Object obj, int i10) {
        this.zza = obj;
        this.zzb = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgpx)) {
            return false;
        }
        zzgpx zzgpxVar = (zzgpx) obj;
        return this.zza == zzgpxVar.zza && this.zzb == zzgpxVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * Variant.VT_ILLEGAL) + this.zzb;
    }
}
