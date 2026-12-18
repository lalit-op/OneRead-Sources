package com.google.android.gms.internal.ads;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
final class zzfxh {
    public static final Charset zza = Charset.forName("UTF-8");

    public static zzglq zza(zzgll zzgllVar) {
        zzgln zzglnVarZza = zzglq.zza();
        zzglnVarZza.zzb(zzgllVar.zzc());
        for (zzglk zzglkVar : zzgllVar.zzi()) {
            zzglo zzgloVarZza = zzglp.zza();
            zzgloVarZza.zzc(zzglkVar.zzc().zzg());
            zzgloVarZza.zzd(zzglkVar.zzk());
            zzgloVarZza.zzb(zzglkVar.zzf());
            zzgloVarZza.zza(zzglkVar.zza());
            zzglnVarZza.zza((zzglp) zzgloVarZza.zzal());
        }
        return (zzglq) zzglnVarZza.zzal();
    }

    public static void zzb(zzgll zzgllVar) {
        int iZzc = zzgllVar.zzc();
        int i10 = 0;
        boolean z10 = false;
        boolean z11 = true;
        for (zzglk zzglkVar : zzgllVar.zzi()) {
            if (zzglkVar.zzk() == 3) {
                if (!zzglkVar.zzj()) {
                    throw new GeneralSecurityException(String.format("key %d has no key data", Integer.valueOf(zzglkVar.zza())));
                }
                if (zzglkVar.zzf() == zzgme.UNKNOWN_PREFIX) {
                    throw new GeneralSecurityException(String.format("key %d has unknown prefix", Integer.valueOf(zzglkVar.zza())));
                }
                if (zzglkVar.zzk() == 2) {
                    throw new GeneralSecurityException(String.format("key %d has unknown status", Integer.valueOf(zzglkVar.zza())));
                }
                if (zzglkVar.zza() == iZzc) {
                    if (z10) {
                        throw new GeneralSecurityException("keyset contains multiple primary keys");
                    }
                    z10 = true;
                }
                z11 &= zzglkVar.zzc().zzc() == zzgkx.ASYMMETRIC_PUBLIC;
                i10++;
            }
        }
        if (i10 == 0) {
            throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
        }
        if (!z10 && !z11) {
            throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
        }
    }
}
