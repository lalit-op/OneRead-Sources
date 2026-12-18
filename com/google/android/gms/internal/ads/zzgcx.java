package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgcx extends zzfwu {
    private final zzgea zza;

    public zzgcx(zzgea zzgeaVar) {
        this.zza = zzgeaVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgcx)) {
            return false;
        }
        zzgea zzgeaVar = ((zzgcx) obj).zza;
        return this.zza.zzb().zze().equals(zzgeaVar.zzb().zze()) && this.zza.zzb().zzg().equals(zzgeaVar.zzb().zzg()) && this.zza.zzb().zzf().equals(zzgeaVar.zzb().zzf());
    }

    public final int hashCode() {
        zzgea zzgeaVar = this.zza;
        return Arrays.hashCode(new Object[]{zzgeaVar.zzb(), zzgeaVar.zzd()});
    }

    public final String toString() {
        String str;
        Object[] objArr = new Object[2];
        objArr[0] = this.zza.zzb().zzg();
        zzgme zzgmeVarZze = this.zza.zzb().zze();
        zzgme zzgmeVar = zzgme.UNKNOWN_PREFIX;
        int iOrdinal = zzgmeVarZze.ordinal();
        if (iOrdinal == 1) {
            str = "TINK";
        } else if (iOrdinal == 2) {
            str = "LEGACY";
        } else if (iOrdinal != 3) {
            str = iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY";
        } else {
            str = "RAW";
        }
        objArr[1] = str;
        return String.format("(typeUrl=%s, outputPrefixType=%s)", objArr);
    }

    public final zzgea zza() {
        return this.zza;
    }
}
