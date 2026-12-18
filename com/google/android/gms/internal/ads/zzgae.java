package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzgae extends zzgct {
    final /* synthetic */ zzgaf zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgae(zzgaf zzgafVar, Class cls) {
        super(cls);
        this.zza = zzgafVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgct
    public final /* bridge */ /* synthetic */ zzgrw zza(zzgrw zzgrwVar) {
        zzgmj zzgmjVarZzc = zzgmk.zzc();
        zzgmjVarZzc.zzb(0);
        zzgmjVarZzc.zza(zzgpe.zzv(zzgoe.zza(32)));
        return (zzgmk) zzgmjVarZzc.zzal();
    }

    @Override // com.google.android.gms.internal.ads.zzgct
    public final /* synthetic */ zzgrw zzb(zzgpe zzgpeVar) {
        return zzgmn.zzd(zzgpeVar, zzgpy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgct
    public final Map zzc() {
        HashMap map = new HashMap();
        map.put("XCHACHA20_POLY1305", new zzgcs(zzgmn.zzc(), 1));
        map.put("XCHACHA20_POLY1305_RAW", new zzgcs(zzgmn.zzc(), 3));
        return Collections.unmodifiableMap(map);
    }

    @Override // com.google.android.gms.internal.ads.zzgct
    public final /* bridge */ /* synthetic */ void zzd(zzgrw zzgrwVar) {
    }
}
