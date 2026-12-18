package com.google.android.gms.internal.ads;

import java.util.UUID;
import org.json.JSONObject;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdfo implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;

    public zzdfo(zzgxl zzgxlVar, zzgxl zzgxlVar2) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        zzbzg zzbzgVarZza = ((zzcgu) this.zza).zza();
        h1 h1Var = q.B.f17160c;
        return new zzatb(UUID.randomUUID().toString(), zzbzgVarZza, "native", new JSONObject(), false, true);
    }
}
