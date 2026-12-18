package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import ya.i0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzere implements zzepm {
    final String zza;
    final int zzb;

    public zzere(String str, int i10) {
        this.zza = str;
        this.zzb = i10;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (TextUtils.isEmpty(this.zza) || this.zzb == -1) {
            return;
        }
        try {
            JSONObject jSONObjectE = i0.e(jSONObject, "pii");
            jSONObjectE.put("pvid", this.zza);
            jSONObjectE.put("pvid_s", this.zzb);
        } catch (JSONException e4) {
            x0.b("Failed putting gms core app set ID info.", e4);
        }
    }
}
