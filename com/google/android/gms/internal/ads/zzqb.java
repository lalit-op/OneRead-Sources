package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqb {
    public static final boolean zza;

    static {
        boolean z10 = false;
        if ("Amazon".equals(zzew.zzc)) {
            String str = zzew.zzd;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z10 = true;
            }
        }
        zza = z10;
    }
}
