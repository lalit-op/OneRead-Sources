package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import ya.i0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzerv implements zzepm {
    private final String zza;
    private final String zzb;

    public zzerv(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        try {
            JSONObject jSONObjectE = i0.e((JSONObject) obj, "pii");
            jSONObjectE.put("doritos", this.zza);
            jSONObjectE.put("doritos_v2", this.zzb);
        } catch (JSONException unused) {
            x0.a("Failed putting doritos string.");
        }
    }
}
