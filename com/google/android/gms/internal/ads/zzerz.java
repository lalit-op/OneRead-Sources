package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzerz implements zzepm {
    private final List zza;

    public zzerz(List list) {
        this.zza = list;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        try {
            ((JSONObject) obj).put("eid", TextUtils.join(",", this.zza));
        } catch (JSONException unused) {
            x0.a("Failed putting experiment ids.");
        }
    }
}
