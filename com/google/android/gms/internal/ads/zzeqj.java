package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeqj implements zzepm {
    private final String zza;

    public zzeqj(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        try {
            ((JSONObject) obj).put("ms", this.zza);
        } catch (JSONException e4) {
            x0.b("Failed putting Ad ID.", e4);
        }
    }
}
