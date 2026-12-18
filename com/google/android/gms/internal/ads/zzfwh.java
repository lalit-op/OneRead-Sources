package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfwh {
    private final zzgld zza;

    private zzfwh(zzgld zzgldVar) {
        this.zza = zzgldVar;
    }

    public static zzfwh zze(String str, byte[] bArr, int i10) {
        zzgme zzgmeVar;
        zzglc zzglcVarZza = zzgld.zza();
        zzglcVarZza.zzb(str);
        zzglcVarZza.zzc(zzgpe.zzv(bArr));
        int i11 = i10 - 1;
        if (i11 != 0) {
            zzgmeVar = i11 != 1 ? zzgme.RAW : zzgme.LEGACY;
        } else {
            zzgmeVar = zzgme.TINK;
        }
        zzglcVarZza.zza(zzgmeVar);
        return new zzfwh((zzgld) zzglcVarZza.zzal());
    }

    public final zzgld zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zza.zzg();
    }

    public final byte[] zzc() {
        return this.zza.zzf().zzE();
    }

    public final int zzd() {
        zzgme zzgmeVarZze = this.zza.zze();
        zzgme zzgmeVar = zzgme.UNKNOWN_PREFIX;
        int iOrdinal = zzgmeVarZze.ordinal();
        int i10 = 1;
        if (iOrdinal != 1) {
            i10 = 2;
            if (iOrdinal != 2) {
                i10 = 3;
                if (iOrdinal != 3) {
                    if (iOrdinal == 4) {
                        return 4;
                    }
                    throw new IllegalArgumentException("Unknown output prefix type");
                }
            }
        }
        return i10;
    }
}
