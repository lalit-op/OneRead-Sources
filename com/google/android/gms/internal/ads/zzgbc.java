package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgbc extends zzgdy {
    private static final byte[] zza = new byte[0];

    public zzgbc() {
        super(zzgjm.class, zzgjp.class, new zzgba(zzfvv.class));
    }

    public static /* bridge */ /* synthetic */ zzgcs zzh(int i10, int i11, int i12, zzfwh zzfwhVar, byte[] bArr, int i13) {
        zzgme zzgmeVar;
        zzgjf zzgjfVarZza = zzgjg.zza();
        zzgjr zzgjrVarZza = zzgjs.zza();
        zzgjrVarZza.zzb(4);
        zzgjrVarZza.zzc(5);
        zzgjrVarZza.zza(zzgpe.zzv(bArr));
        zzgjs zzgjsVar = (zzgjs) zzgjrVarZza.zzal();
        zzglc zzglcVarZza = zzgld.zza();
        zzglcVarZza.zzb(zzfwhVar.zzb());
        zzglcVarZza.zzc(zzgpe.zzv(zzfwhVar.zzc()));
        int iZzd = zzfwhVar.zzd() - 1;
        if (iZzd == 0) {
            zzgmeVar = zzgme.TINK;
        } else if (iZzd != 1) {
            zzgmeVar = iZzd != 2 ? zzgme.CRUNCHY : zzgme.RAW;
        } else {
            zzgmeVar = zzgme.LEGACY;
        }
        zzglcVarZza.zza(zzgmeVar);
        zzgld zzgldVar = (zzgld) zzglcVarZza.zzal();
        zzgjc zzgjcVarZza = zzgjd.zza();
        zzgjcVarZza.zza(zzgldVar);
        zzgjd zzgjdVar = (zzgjd) zzgjcVarZza.zzal();
        zzgji zzgjiVarZzc = zzgjj.zzc();
        zzgjiVarZzc.zzb(zzgjsVar);
        zzgjiVarZzc.zza(zzgjdVar);
        zzgjiVarZzc.zzc(i12);
        zzgjfVarZza.zza((zzgjj) zzgjiVarZzc.zzal());
        return new zzgcs((zzgjg) zzgjfVarZza.zzal(), i13);
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final zzgct zza() {
        return new zzgbb(this, zzgjg.class);
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final zzgkx zzb() {
        return zzgkx.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final /* synthetic */ zzgrw zzc(zzgpe zzgpeVar) {
        return zzgjm.zze(zzgpeVar, zzgpy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final /* bridge */ /* synthetic */ void zze(zzgrw zzgrwVar) throws GeneralSecurityException {
        zzgjm zzgjmVar = (zzgjm) zzgrwVar;
        if (zzgjmVar.zzg().zzD()) {
            throw new GeneralSecurityException("invalid ECIES private key");
        }
        zzgog.zzb(zzgjmVar.zza(), 0);
        zzgbk.zza(zzgjmVar.zzf().zzc());
    }
}
