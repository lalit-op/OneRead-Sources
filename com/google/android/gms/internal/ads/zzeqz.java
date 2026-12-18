package com.google.android.gms.internal.ads;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import ya.i0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeqz implements zzepm {
    private final JSONObject zza;

    public zzeqz(JSONObject jSONObject) {
        this.zza = jSONObject;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        try {
            JSONObject jSONObjectE = i0.e((JSONObject) obj, "content_info");
            JSONObject jSONObject = this.zza;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObjectE.put(next, jSONObject.get(next));
            }
        } catch (JSONException unused) {
            x0.a("Failed putting app indexing json.");
        }
    }
}
