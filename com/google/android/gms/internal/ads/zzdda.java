package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdda implements zzgwy {
    private final zzdcz zza;
    private final zzgxl zzb;

    public zzdda(zzdcz zzdczVar, zzgxl zzgxlVar) {
        this.zza = zzdczVar;
        this.zzb = zzgxlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final /* bridge */ /* synthetic */ Object zzb() {
        Set setSingleton = Collections.singleton(new zzdbu((zzctm) this.zzb.zzb(), zzbzn.zzf));
        zzgxg.zzb(setSingleton);
        return setSingleton;
    }
}
