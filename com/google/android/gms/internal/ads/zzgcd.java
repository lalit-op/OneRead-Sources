package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: loaded from: classes2.dex */
final class zzgcd implements zzgbt {
    private final zzgbo zza;
    private final int zzb;

    private zzgcd(zzgbo zzgboVar, int i10) {
        this.zza = zzgboVar;
        this.zzb = i10;
    }

    public static zzgcd zzc(int i10) {
        int i11 = i10 - 1;
        if (i11 != 0) {
            return i11 != 1 ? new zzgcd(new zzgbo("HmacSha512"), 3) : new zzgcd(new zzgbo("HmacSha384"), 2);
        }
        return new zzgcd(new zzgbo("HmacSha256"), 1);
    }

    @Override // com.google.android.gms.internal.ads.zzgbt
    public final zzgbu zza(byte[] bArr) throws GeneralSecurityException {
        KeyPair keyPairZzb = zzgne.zzb(zzgne.zzh(this.zzb));
        byte[] bArrZze = zzgne.zze((ECPrivateKey) keyPairZzb.getPrivate(), zzgne.zzg(zzgne.zzh(this.zzb), 1, bArr));
        byte[] bArrZzi = zzgne.zzi(this.zzb, 1, ((ECPublicKey) keyPairZzb.getPublic()).getW());
        byte[] bArrZzb = zzgmv.zzb(bArrZzi, bArr);
        byte[] bArrZzd = zzgcc.zzd(zzb());
        zzgbo zzgboVar = this.zza;
        return new zzgbu(zzgboVar.zzb(null, bArrZze, "eae_prk", bArrZzb, "shared_secret", bArrZzd, zzgboVar.zza()), bArrZzi);
    }

    @Override // com.google.android.gms.internal.ads.zzgbt
    public final byte[] zzb() {
        int i10 = this.zzb - 1;
        if (i10 != 0) {
            return i10 != 1 ? zzgcc.zze : zzgcc.zzd;
        }
        return zzgcc.zzc;
    }
}
