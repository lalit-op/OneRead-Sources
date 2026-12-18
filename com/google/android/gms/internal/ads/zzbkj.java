package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wa.s;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class zzbkj {
    public static void zza(zzbkk zzbkkVar, String str, Map map) {
        try {
            zzbkkVar.zze(str, s.f17771f.f17772a.zzj(map));
        } catch (JSONException unused) {
            zzbza.zzj("Could not convert parameters to JSON.");
        }
    }

    public static void zzb(zzbkk zzbkkVar, String str, JSONObject jSONObject) {
        StringBuilder sbL = a.a.l("(window.AFMA_ReceiveMessage || function() {})('", str, "',", jSONObject.toString(), ");");
        zzbza.zze("Dispatching AFMA event: ".concat(sbL.toString()));
        zzbkkVar.zza(sbL.toString());
    }

    public static void zzc(zzbkk zzbkkVar, String str, String str2) {
        zzbkkVar.zza(str + "(" + str2 + ");");
    }

    public static void zzd(zzbkk zzbkkVar, String str, JSONObject jSONObject) {
        zzbkkVar.zzb(str, jSONObject.toString());
    }
}
