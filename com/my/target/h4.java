package com.my.target;

import android.graphics.Color;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h4 {
    public static int a(JSONObject jSONObject, String str, int i10) {
        String strOptString = jSONObject.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            return i10;
        }
        try {
            return Color.parseColor(strOptString);
        } catch (Throwable unused) {
            c9.b("JsonParser: Error parsing color " + strOptString);
            return i10;
        }
    }
}
