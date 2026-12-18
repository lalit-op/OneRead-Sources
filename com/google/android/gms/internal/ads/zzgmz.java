package com.google.android.gms.internal.ads;

import java.security.interfaces.ECPrivateKey;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgmz implements zzfvv {
    private final ECPrivateKey zza;
    private final zzgnb zzb;
    private final String zzc;
    private final byte[] zzd;
    private final zzgmy zze;

    public zzgmz(ECPrivateKey eCPrivateKey, byte[] bArr, String str, int i10, zzgmy zzgmyVar) {
        this.zza = eCPrivateKey;
        this.zzb = new zzgnb(eCPrivateKey);
        this.zzd = bArr;
        this.zzc = str;
        this.zze = zzgmyVar;
    }
}
