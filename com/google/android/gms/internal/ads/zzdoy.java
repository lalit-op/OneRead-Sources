package com.google.android.gms.internal.ads;

import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdoy implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;
    private final zzgxl zzc;

    public zzdoy(zzgxl zzgxlVar, zzgxl zzgxlVar2, zzgxl zzgxlVar3) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
        this.zzc = zzgxlVar3;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        zzdpl zzdplVar = (zzdpl) this.zza.zzb();
        zzfuu zzfuuVar = zzbzn.zza;
        zzgxg.zzb(zzfuuVar);
        return ((Boolean) u.d.f17802c.zzb(zzbar.zzhS)).booleanValue() ? new zzdbu((zzdys) this.zzc.zzb(), zzfuuVar) : new zzdbu(zzdplVar, zzfuuVar);
    }
}
