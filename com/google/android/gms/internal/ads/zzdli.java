package com.google.android.gms.internal.ads;

import xa.k;
import xa.r;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdli extends zzdks implements zzdcc {
    private zzdcc zza;

    public final synchronized void zzi(wa.a aVar, zzbgi zzbgiVar, k kVar, zzbgk zzbgkVar, r rVar, zzdcc zzdccVar) {
        super.zzh(aVar, zzbgiVar, kVar, zzbgkVar, rVar);
        this.zza = zzdccVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final synchronized void zzr() {
        zzdcc zzdccVar = this.zza;
        if (zzdccVar != null) {
            zzdccVar.zzr();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdcc
    public final synchronized void zzs() {
        zzdcc zzdccVar = this.zza;
        if (zzdccVar != null) {
            zzdccVar.zzs();
        }
    }
}
