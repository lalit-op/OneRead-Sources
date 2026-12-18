package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdjo {
    private final Executor zza;
    private final zzdjj zzb;

    public zzdjo(Executor executor, zzdjj zzdjjVar) {
        this.zza = executor;
        this.zzb = zzdjjVar;
    }

    public final zzfut zza(JSONObject jSONObject, String str) {
        final String strOptString;
        zzfut zzfutVarZzl;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray == null) {
            return zzfuj.zzh(Collections.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            zzdjn zzdjnVar = null;
            if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("name")) == null) {
                zzfutVarZzl = zzfuj.zzh(zzdjnVar);
            } else {
                String strOptString2 = jSONObjectOptJSONObject.optString("type");
                if ("string".equals(strOptString2)) {
                    zzdjnVar = new zzdjn(strOptString, jSONObjectOptJSONObject.optString("string_value"));
                } else if ("image".equals(strOptString2)) {
                    zzfutVarZzl = zzfuj.zzl(this.zzb.zze(jSONObjectOptJSONObject, "image_value"), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzdjl
                        @Override // com.google.android.gms.internal.ads.zzfnj
                        public final Object apply(Object obj) {
                            return new zzdjn(strOptString, (zzbdj) obj);
                        }
                    }, this.zza);
                }
                zzfutVarZzl = zzfuj.zzh(zzdjnVar);
            }
            arrayList.add(zzfutVarZzl);
        }
        return zzfuj.zzl(zzfuj.zzd(arrayList), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzdjm
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                ArrayList arrayList2 = new ArrayList();
                for (zzdjn zzdjnVar2 : (List) obj) {
                    if (zzdjnVar2 != null) {
                        arrayList2.add(zzdjnVar2);
                    }
                }
                return arrayList2;
            }
        }, this.zza);
    }
}
