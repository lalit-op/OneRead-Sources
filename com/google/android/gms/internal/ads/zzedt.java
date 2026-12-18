package com.google.android.gms.internal.ads;

import wa.r2;

/* JADX INFO: loaded from: classes2.dex */
final class zzedt extends zzbov {
    final /* synthetic */ zzedu zza;
    private final zzeaw zzb;

    public /* synthetic */ zzedt(zzedu zzeduVar, zzeaw zzeawVar, zzeds zzedsVar) {
        this.zza = zzeduVar;
        this.zzb = zzeawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbow
    public final void zze(String str) {
        ((zzecq) this.zzb.zzc).zzi(0, str);
    }

    @Override // com.google.android.gms.internal.ads.zzbow
    public final void zzf(r2 r2Var) {
        ((zzecq) this.zzb.zzc).zzh(r2Var);
    }

    @Override // com.google.android.gms.internal.ads.zzbow
    public final void zzg(zzbnu zzbnuVar) {
        this.zza.zzc = zzbnuVar;
        ((zzecq) this.zzb.zzc).zzo();
    }
}
