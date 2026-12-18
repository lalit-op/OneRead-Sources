package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgh implements zzbhp {
    private final zzbgi zza;

    public zzbgh(zzbgi zzbgiVar) {
        this.zza = zzbgiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        if (this.zza == null) {
            return;
        }
        String str = (String) map.get("name");
        if (str == null) {
            zzbza.zzi("Ad metadata with no name parameter.");
            str = "";
        }
        Bundle bundleA = null;
        if (map.containsKey("info")) {
            try {
                bundleA = i0.a(new JSONObject((String) map.get("info")));
            } catch (JSONException e4) {
                zzbza.zzh("Failed to convert ad metadata to JSON.", e4);
            }
        }
        if (bundleA == null) {
            zzbza.zzg("Failed to convert ad metadata to Bundle.");
        } else {
            this.zza.zza(str, bundleA);
        }
    }
}
