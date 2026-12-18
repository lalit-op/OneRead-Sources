package com.google.android.gms.internal.ads;

import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzfyq extends zzgct {
    final /* synthetic */ zzfyr zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfyq(zzfyr zzfyrVar, Class cls) {
        super(cls);
        this.zza = zzfyrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgct
    public final /* bridge */ /* synthetic */ zzgrw zza(zzgrw zzgrwVar) {
        zzgic zzgicVarZzc = zzgid.zzc();
        zzgicVarZzc.zza(zzgpe.zzv(zzgoe.zza(((zzgig) zzgrwVar).zza())));
        zzgicVarZzc.zzb(0);
        return (zzgid) zzgicVarZzc.zzal();
    }

    @Override // com.google.android.gms.internal.ads.zzgct
    public final /* synthetic */ zzgrw zzb(zzgpe zzgpeVar) {
        return zzgig.zze(zzgpeVar, zzgpy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgct
    public final Map zzc() {
        HashMap map = new HashMap();
        map.put("AES128_GCM", zzfyr.zzg(16, 1));
        map.put("AES128_GCM_RAW", zzfyr.zzg(16, 3));
        map.put("AES256_GCM", zzfyr.zzg(32, 1));
        map.put("AES256_GCM_RAW", zzfyr.zzg(32, 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.ads.zzgct
    public final /* synthetic */ void zzd(zzgrw zzgrwVar) throws InvalidAlgorithmParameterException {
        zzgog.zza(((zzgig) zzgrwVar).zza());
    }
}
