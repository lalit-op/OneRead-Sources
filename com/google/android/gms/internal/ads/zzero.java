package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzero implements zzepm {
    private final JSONObject zza;

    public zzero(JSONObject jSONObject) {
        this.zza = jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        try {
            ((JSONObject) obj).put("cache_state", this.zza);
        } catch (JSONException unused) {
            x0.a("Unable to get cache_state");
        }
    }
}
