package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfyr extends zzgcu {
    public zzfyr() {
        super(zzgid.class, new zzfyp(zzfvo.class));
    }

    public static /* bridge */ /* synthetic */ zzgcs zzg(int i10, int i11) {
        zzgif zzgifVarZzc = zzgig.zzc();
        zzgifVarZzc.zza(i10);
        return new zzgcs((zzgig) zzgifVarZzc.zzal(), i11);
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final zzgct zza() {
        return new zzfyq(this, zzgig.class);
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final zzgkx zzb() {
        return zzgkx.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final /* synthetic */ zzgrw zzc(zzgpe zzgpeVar) {
        return zzgid.zze(zzgpeVar, zzgpy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final /* bridge */ /* synthetic */ void zze(zzgrw zzgrwVar) throws GeneralSecurityException {
        zzgid zzgidVar = (zzgid) zzgrwVar;
        zzgog.zzb(zzgidVar.zza(), 0);
        zzgog.zza(zzgidVar.zzf().zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzgcu
    public final int zzf() {
        return 2;
    }
}
