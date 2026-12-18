package com.google.android.gms.internal.ads;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;
import wa.s;
import ya.i0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzesf implements zzepm {
    private final Bundle zza;

    public zzesf(Bundle bundle) {
        this.zza = bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final void zzh(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        if (this.zza != null) {
            try {
                i0.e(i0.e(jSONObject, "device"), "play_store").put("parental_controls", s.f17771f.f17772a.zzi(this.zza));
            } catch (JSONException unused) {
                x0.a("Failed putting parental controls bundle.");
            }
        }
    }
}
