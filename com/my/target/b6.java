package com.my.target;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b6 extends q.a {
    public static b6 b() {
        return new b6();
    }

    @Override // com.my.target.q.a
    public int a(j jVar, Context context) {
        return z6.a(context).c();
    }

    @Override // com.my.target.q.a
    public Map<String, String> b(j jVar, Context context) {
        Map<String, String> mapB = super.b(jVar, context);
        Map<String, String> mapSnapshot = a6.d().snapshot();
        if (mapSnapshot != null && mapSnapshot.size() > 0) {
            StringBuilder sb2 = new StringBuilder();
            boolean z10 = false;
            for (String str : mapSnapshot.keySet()) {
                if (z10) {
                    sb2.append(",");
                } else {
                    z10 = true;
                }
                sb2.append(str);
            }
            String string = sb2.toString();
            mapB.put("exb", string);
            c9.a("NativeAdServiceBuilder: Exclude list - " + string);
        }
        return mapB;
    }
}
