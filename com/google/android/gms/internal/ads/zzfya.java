package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfya extends zzgcu {
    public zzfya() {
        super(zzghu.class, new zzfxy(zzfvo.class));
    }

    public static /* bridge */ /* synthetic */ zzgcs zzg(int i10, int i11, int i12) {
        zzghw zzghwVarZzc = zzghx.zzc();
        zzghwVarZzc.zza(i10);
        zzghz zzghzVarZzc = zzgia.zzc();
        zzghzVarZzc.zza(16);
        zzghwVarZzc.zzb((zzgia) zzghzVarZzc.zzal());
        return new zzgcs((zzghx) zzghwVarZzc.zzal(), i12);
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final zzgct zza() {
        return new zzfxz(this, zzghx.class);
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final zzgkx zzb() {
        return zzgkx.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final /* synthetic */ zzgrw zzc(zzgpe zzgpeVar) {
        return zzghu.zze(zzgpeVar, zzgpy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final /* bridge */ /* synthetic */ void zze(zzgrw zzgrwVar) throws GeneralSecurityException {
        zzghu zzghuVar = (zzghu) zzgrwVar;
        zzgog.zzb(zzghuVar.zza(), 0);
        zzgog.zza(zzghuVar.zzg().zzd());
        if (zzghuVar.zzf().zza() != 12 && zzghuVar.zzf().zza() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }
}
