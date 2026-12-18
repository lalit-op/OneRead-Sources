package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbid implements zzbhp {
    private final Object zza = new Object();

    @GuardedBy("lock")
    private final Map zzb = new HashMap();

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        String str = (String) map.get(FacebookMediationAdapter.KEY_ID);
        String str2 = (String) map.get("fail");
        String str3 = (String) map.get("fail_reason");
        String str4 = (String) map.get("fail_stack");
        String str5 = (String) map.get("result");
        if (true == TextUtils.isEmpty(str4)) {
            str3 = "Unknown Fail Reason.";
        }
        String strConcat = TextUtils.isEmpty(str4) ? "" : "\n".concat(String.valueOf(str4));
        synchronized (this.zza) {
            zzbic zzbicVar = (zzbic) this.zzb.remove(str);
            if (zzbicVar == null) {
                zzbza.zzj("Received result for unexpected method invocation: " + str);
                return;
            }
            if (!TextUtils.isEmpty(str2)) {
                zzbicVar.zza(str3 + strConcat);
                return;
            }
            if (str5 == null) {
                zzbicVar.zzb(null);
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str5);
                if (x0.c()) {
                    x0.a("Result GMSG: " + jSONObject.toString(2));
                }
                zzbicVar.zzb(jSONObject);
            } catch (JSONException e4) {
                zzbicVar.zza(e4.getMessage());
            }
        }
    }

    public final zzfut zzb(zzbkv zzbkvVar, String str, JSONObject jSONObject) {
        zzbzs zzbzsVar = new zzbzs();
        h1 h1Var = q.B.f17160c;
        String string = UUID.randomUUID().toString();
        zzc(string, new zzbib(this, zzbzsVar));
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(FacebookMediationAdapter.KEY_ID, string);
            jSONObject2.put("args", jSONObject);
            zzbkvVar.zzl(str, jSONObject2);
        } catch (Exception e4) {
            zzbzsVar.zze(e4);
        }
        return zzbzsVar;
    }

    public final void zzc(String str, zzbic zzbicVar) {
        synchronized (this.zza) {
            this.zzb.put(str, zzbicVar);
        }
    }
}
