package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import org.json.JSONException;
import org.json.JSONObject;
import ya.i0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeqd implements zzepm {
    private final AdvertisingIdClient.Info zza;
    private final String zzb;
    private final zzfks zzc;

    public zzeqd(AdvertisingIdClient.Info info, String str, zzfks zzfksVar) {
        this.zza = info;
        this.zzb = str;
        this.zzc = zzfksVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepm
    public final /* bridge */ /* synthetic */ void zzh(Object obj) {
        try {
            JSONObject jSONObjectE = i0.e((JSONObject) obj, "pii");
            AdvertisingIdClient.Info info = this.zza;
            if (info == null || TextUtils.isEmpty(info.getId())) {
                String str = this.zzb;
                if (str != null) {
                    jSONObjectE.put("pdid", str);
                    jSONObjectE.put("pdidtype", "ssaid");
                    return;
                }
                return;
            }
            jSONObjectE.put("rdid", this.zza.getId());
            jSONObjectE.put("is_lat", this.zza.isLimitAdTrackingEnabled());
            jSONObjectE.put("idtype", "adid");
            zzfks zzfksVar = this.zzc;
            if (zzfksVar.zzc()) {
                jSONObjectE.put("paidv1_id_android_3p", zzfksVar.zzb());
                jSONObjectE.put("paidv1_creation_time_android_3p", this.zzc.zza());
            }
        } catch (JSONException e4) {
            x0.b("Failed putting Ad ID.", e4);
        }
    }
}
