package com.google.android.gms.internal.ads;

import org.json.JSONObject;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcma implements zzclt {
    private final zzdsf zza;

    public zzcma(zzdsf zzdsfVar) {
        this.zza = zzdsfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzclt
    public final void zza(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zziv)).booleanValue()) {
                this.zza.zzl(jSONObject);
            }
        }
    }
}
