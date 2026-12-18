package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;
import wa.u;
import ya.i0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdgm extends zzdgn {
    private final JSONObject zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final boolean zze;
    private final boolean zzf;
    private final String zzg;
    private final JSONObject zzh;

    public zzdgm(zzeyc zzeycVar, JSONObject jSONObject) {
        super(zzeycVar);
        String[] strArr = {"tracking_urls_and_actions", "active_view"};
        JSONObject jSONObjectK = i0.k(jSONObject, strArr);
        this.zzb = jSONObjectK == null ? null : jSONObjectK.optJSONObject(strArr[1]);
        this.zzc = i0.i(jSONObject, "allow_pub_owned_ad_view");
        this.zzd = i0.i(jSONObject, "attribution", "allow_pub_rendering");
        this.zze = i0.i(jSONObject, "enable_omid");
        String[] strArr2 = {"watermark_overlay_png_base64"};
        JSONObject jSONObjectK2 = i0.k(jSONObject, strArr2);
        this.zzg = jSONObjectK2 != null ? jSONObjectK2.optString(strArr2[0], "") : "";
        this.zzf = jSONObject.optJSONObject("overlay") != null;
        this.zzh = ((Boolean) u.d.f17802c.zzb(zzbar.zzeG)).booleanValue() ? jSONObject.optJSONObject("omid_settings") : null;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final zzeza zza() {
        JSONObject jSONObject = this.zzh;
        return jSONObject != null ? new zzeza(jSONObject) : this.zza.zzW;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final String zzb() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final JSONObject zzc() {
        JSONObject jSONObject = this.zzb;
        if (jSONObject != null) {
            return jSONObject;
        }
        try {
            return new JSONObject(this.zza.zzA);
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final boolean zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final boolean zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final boolean zzf() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzdgn
    public final boolean zzg() {
        return this.zzf;
    }
}
