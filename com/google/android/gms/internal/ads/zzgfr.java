package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgfr {
    public static final zzgfr zza = new zzgfr("SHA1");
    public static final zzgfr zzb = new zzgfr("SHA224");
    public static final zzgfr zzc = new zzgfr("SHA256");
    public static final zzgfr zzd = new zzgfr("SHA384");
    public static final zzgfr zze = new zzgfr("SHA512");
    private final String zzf;

    private zzgfr(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
