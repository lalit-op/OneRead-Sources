package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfpz {
    private static final zzfpz zza = new zzfpx();
    private static final zzfpz zzb = new zzfpy(-1);
    private static final zzfpz zzc = new zzfpy(1);

    public /* synthetic */ zzfpz(zzfpx zzfpxVar) {
    }

    public static zzfpz zzj() {
        return zza;
    }

    public abstract int zza();

    public abstract zzfpz zzb(int i10, int i11);

    public abstract zzfpz zzc(Object obj, Object obj2, Comparator comparator);

    public abstract zzfpz zzd(boolean z10, boolean z11);

    public abstract zzfpz zze(boolean z10, boolean z11);
}
