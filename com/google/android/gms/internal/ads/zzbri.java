package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbri {
    public final boolean zza;
    public final String zzb;

    public zzbri(boolean z10, String str) {
        this.zza = z10;
        this.zzb = str;
    }

    public static zzbri zza(JSONObject jSONObject) {
        return new zzbri(jSONObject.optBoolean("enable_prewarming", false), jSONObject.optString("prefetch_url", ""));
    }
}
