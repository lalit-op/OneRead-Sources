package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzesw implements zzepm {
    private final String zza;

    public zzesw(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            if (TextUtils.isEmpty(this.zza)) {
                return;
            }
            i0.e(jSONObject, "pii").put("adsid", this.zza);
        } catch (JSONException e4) {
            zzbza.zzk("Failed putting trustless token.", e4);
        }
    }
}
