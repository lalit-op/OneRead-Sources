package com.google.android.gms.internal.ads;

import android.content.Context;
import va.q;

/* JADX INFO: loaded from: classes2.dex */
public final class zzchd implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;

    public zzchd(zzgxl zzgxlVar, zzgxl zzgxlVar2) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzbty zzb() {
        Context contextZza = ((zzcgj) this.zza).zza();
        zzfep zzfepVar = (zzfep) this.zzb.zzb();
        q qVar = q.B;
        zzbmf zzbmfVarZzb = qVar.f17172p.zzb(contextZza, zzbzg.zza(), zzfepVar);
        zzblz zzblzVar = zzbmc.zza;
        zzbmfVarZzb.zza("google.afma.request.getAdDictionary", zzblzVar, zzblzVar);
        return new zzbtx(contextZza, qVar.f17172p.zzb(contextZza, zzbzg.zza(), zzfepVar).zza("google.afma.sdkConstants.getSdkConstants", zzblzVar, zzblzVar));
    }
}
