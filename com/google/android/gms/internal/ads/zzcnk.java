package com.google.android.gms.internal.ads;

import java.util.UUID;
import org.json.JSONObject;
import va.q;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcnk implements zzgwy {
    private final zzgxl zza;
    private final zzgxl zzb;
    private final zzgxl zzc;
    private final zzgxl zzd;

    public zzcnk(zzgxl zzgxlVar, zzgxl zzgxlVar2, zzgxl zzgxlVar3, zzgxl zzgxlVar4) {
        this.zza = zzgxlVar;
        this.zzb = zzgxlVar2;
        this.zzc = zzgxlVar3;
        this.zzd = zzgxlVar4;
    }

    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        ((zzcrc) this.zza).zza();
        zzbzg zzbzgVarZza = ((zzcgu) this.zzb).zza();
        JSONObject jSONObject = (JSONObject) this.zzc.zzb();
        String str = (String) this.zzd.zzb();
        boolean zEquals = "native".equals(str);
        h1 h1Var = q.B.f17160c;
        return new zzatb(UUID.randomUUID().toString(), zzbzgVarZza, str, jSONObject, false, zEquals);
    }
}
