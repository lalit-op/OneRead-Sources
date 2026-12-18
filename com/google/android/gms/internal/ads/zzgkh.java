package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgkh {
    private static final zzgqp zza = new zzgkg();

    public static /* synthetic */ String zza(int i10) {
        if (i10 == 2) {
            return "KEM_UNKNOWN";
        }
        if (i10 == 3) {
            return "DHKEM_X25519_HKDF_SHA256";
        }
        if (i10 == 4) {
            return "DHKEM_P256_HKDF_SHA256";
        }
        if (i10 != 5) {
            return i10 != 6 ? "UNRECOGNIZED" : "DHKEM_P521_HKDF_SHA512";
        }
        return "DHKEM_P384_HKDF_SHA384";
    }
}
