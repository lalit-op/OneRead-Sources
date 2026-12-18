package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes2.dex */
final class zzgfm extends zzgds {
    public zzgfm(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.ads.zzgds
    public final /* bridge */ /* synthetic */ Object zza(zzgrw zzgrwVar) throws GeneralSecurityException {
        zzgjz zzgjzVar = (zzgjz) zzgrwVar;
        int iZzg = zzgjzVar.zzg().zzg();
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzgjzVar.zzh().zzE(), "HMAC");
        int iZza = zzgjzVar.zzg().zza();
        int i10 = iZzg - 2;
        if (i10 == 1) {
            return new zzgoc(new zzgob("HMACSHA1", secretKeySpec), iZza);
        }
        if (i10 == 2) {
            return new zzgoc(new zzgob("HMACSHA384", secretKeySpec), iZza);
        }
        if (i10 == 3) {
            return new zzgoc(new zzgob("HMACSHA256", secretKeySpec), iZza);
        }
        if (i10 == 4) {
            return new zzgoc(new zzgob("HMACSHA512", secretKeySpec), iZza);
        }
        if (i10 == 5) {
            return new zzgoc(new zzgob("HMACSHA224", secretKeySpec), iZza);
        }
        throw new GeneralSecurityException("unknown hash");
    }
}
