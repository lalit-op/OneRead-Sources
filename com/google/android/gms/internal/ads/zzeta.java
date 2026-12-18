package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wa.s;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeta implements zzepm {
    private final Map zza;

    public zzeta(Map map) {
        this.zza = map;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final void zzh(Object obj) {
        try {
            ((JSONObject) obj).put("video_decoders", s.f17771f.f17772a.zzj(this.zza));
        } catch (JSONException e4) {
            x0.a("Could not encode video decoder properties: ".concat(String.valueOf(e4.getMessage())));
        }
    }
}
