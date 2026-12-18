package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.nonagon.signalgeneration.r;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class zzbrs extends zzbxn {
    final /* synthetic */ eb.b zza;

    public zzbrs(zzbrt zzbrtVar, eb.b bVar) {
        this.zza = bVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbxo
    public final void zzb(String str) {
        this.zza.a(str);
    }

    @Override // com.google.android.gms.internal.ads.zzbxo
    public final void zzc(String str, String str2, Bundle bundle) {
        String str3;
        r rVar = (r) this.zza;
        String str4 = rVar.f7183a;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("paw_id", str4);
            jSONObject.put("signal", str);
            str3 = String.format("window.postMessage(%1$s, '*');", jSONObject);
        } catch (JSONException unused) {
            str3 = String.format("window.postMessage({'paw_id': '%1$s', 'signal': '%2$s'}, '*');", str4, str);
        }
        rVar.f7184b.f7090b.evaluateJavascript(str3, null);
    }
}
