package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbna {
    public final List zza;
    public final List zzb;
    public final List zzc;
    public final List zzd;
    public final List zze;
    public final List zzf;
    public final String zzg;
    public final String zzh;

    public zzbna(JSONObject jSONObject) throws JSONException {
        if (zzbza.zzm(2)) {
            x0.a("Mediation Response JSON: ".concat(String.valueOf(jSONObject.toString(2))));
        }
        JSONArray jSONArray = jSONObject.getJSONArray("ad_networks");
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int i10 = -1;
        for (int i11 = 0; i11 < jSONArray.length(); i11++) {
            try {
                zzbmz zzbmzVar = new zzbmz(jSONArray.getJSONObject(i11));
                "banner".equalsIgnoreCase(zzbmzVar.zzv);
                arrayList.add(zzbmzVar);
                if (i10 < 0) {
                    Iterator it = zzbmzVar.zzc.iterator();
                    while (it.hasNext()) {
                        if (((String) it.next()).equals("com.google.ads.mediation.admob.AdMobAdapter")) {
                            i10 = i11;
                            break;
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
        jSONArray.length();
        this.zza = Collections.unmodifiableList(arrayList);
        this.zzg = jSONObject.optString("qdata");
        jSONObject.optInt("fs_model_type", -1);
        jSONObject.optLong("timeout_ms", -1L);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject == null) {
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = null;
            this.zzf = null;
            this.zzh = null;
            return;
        }
        jSONObjectOptJSONObject.optLong("ad_network_timeout_millis", -1L);
        q qVar = q.B;
        zzbnb zzbnbVar = qVar.f17176u;
        this.zzb = zzbnb.zza(jSONObjectOptJSONObject, "click_urls");
        zzbnb zzbnbVar2 = qVar.f17176u;
        this.zzc = zzbnb.zza(jSONObjectOptJSONObject, "imp_urls");
        zzbnb zzbnbVar3 = qVar.f17176u;
        this.zzd = zzbnb.zza(jSONObjectOptJSONObject, "downloaded_imp_urls");
        zzbnb zzbnbVar4 = qVar.f17176u;
        this.zze = zzbnb.zza(jSONObjectOptJSONObject, "nofill_urls");
        zzbnb zzbnbVar5 = qVar.f17176u;
        this.zzf = zzbnb.zza(jSONObjectOptJSONObject, "remote_ping_urls");
        jSONObjectOptJSONObject.optBoolean("render_in_browser", false);
        jSONObjectOptJSONObject.optLong("refresh", -1L);
        zzbup zzbupVarZza = zzbup.zza(jSONObjectOptJSONObject.optJSONArray("rewards"));
        this.zzh = zzbupVarZza != null ? zzbupVarZza.zza : null;
        jSONObjectOptJSONObject.optBoolean("use_displayed_impression", false);
        jSONObjectOptJSONObject.optBoolean("allow_pub_rendered_attribution", false);
        jSONObjectOptJSONObject.optBoolean("allow_pub_owned_ad_view", false);
        jSONObjectOptJSONObject.optBoolean("allow_custom_click_gesture", false);
    }
}
