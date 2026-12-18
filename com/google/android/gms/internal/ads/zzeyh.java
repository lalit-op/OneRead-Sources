package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import org.json.JSONObject;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeyh {
    public final String zza;
    public final String zzb;
    public final JSONObject zzc;
    public final JSONObject zzd;

    public zzeyh(JsonReader jsonReader) {
        JSONObject jSONObjectF = i0.f(jsonReader);
        this.zzd = jSONObjectF;
        this.zza = jSONObjectF.optString("ad_html", null);
        this.zzb = jSONObjectF.optString("ad_base_url", null);
        this.zzc = jSONObjectF.optJSONObject("ad_json");
    }
}
