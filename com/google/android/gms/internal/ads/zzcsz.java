package com.google.android.gms.internal.ads;

import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcsz implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;
    private final zzgxl zzc;

    public zzcsz(zzgxl zzgxlVar, zzgxl zzgxlVar2, zzgxl zzgxlVar3) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
        this.zzc = zzgxlVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        zzdor zzdorVar = (zzdor) this.zza.zzb();
        zzfuu zzfuuVar = zzbzn.zza;
        zzgxg.zzb(zzfuuVar);
        return ((Boolean) u.d.f17802c.zzb(zzbar.zzhS)).booleanValue() ? new zzdbu((zzdyj) this.zzc.zzb(), zzfuuVar) : new zzdbu(zzdorVar, zzfuuVar);
    }
}
