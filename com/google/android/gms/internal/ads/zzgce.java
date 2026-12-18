package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgce implements zzgbv {
    private final zzgoj zza;
    private final zzgoj zzb;

    private zzgce(byte[] bArr, byte[] bArr2) {
        this.zza = zzgoj.zzb(bArr);
        this.zzb = zzgoj.zzb(bArr2);
    }

    public static zzgce zza(byte[] bArr, byte[] bArr2, int i10) throws GeneralSecurityException {
        zzgne.zzc(zzgne.zzg(zzgne.zzh(i10), 1, bArr2), zzgne.zzf(i10, bArr));
        return new zzgce(bArr, bArr2);
    }
}
