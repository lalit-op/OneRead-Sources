package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import ya.i0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzerk implements zzepm {
    private final String zza;

    public zzerk(String str) {
        this.zza = str;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        try {
            JSONObject jSONObjectE = i0.e((JSONObject) obj, "pii");
            if (TextUtils.isEmpty(this.zza)) {
                return;
            }
            jSONObjectE.put("attok", this.zza);
        } catch (JSONException e4) {
            x0.b("Failed putting attestation token.", e4);
        }
    }
}
