package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class zzfpx extends zzfpz {
    public zzfpx() {
        super(null);
    }

    public static final zzfpz zzf(int i10) {
        if (i10 < 0) {
            return zzfpz.zzb;
        }
        return i10 > 0 ? zzfpz.zzc : zzfpz.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfpz
    public final int zza() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfpz
    public final zzfpz zzb(int i10, int i11) {
        int i12;
        if (i10 < i11) {
            i12 = -1;
        } else {
            i12 = i10 > i11 ? 1 : 0;
        }
        return zzf(i12);
    }

    @Override // com.google.android.gms.internal.ads.zzfpz
    public final zzfpz zzc(Object obj, Object obj2, Comparator comparator) {
        return zzf(comparator.compare(obj, obj2));
    }

    @Override // com.google.android.gms.internal.ads.zzfpz
    public final zzfpz zzd(boolean z10, boolean z11) {
        return zzf(zzfsq.zza(z10, z11));
    }

    @Override // com.google.android.gms.internal.ads.zzfpz
    public final zzfpz zze(boolean z10, boolean z11) {
        return zzf(zzfsq.zza(false, false));
    }
}
