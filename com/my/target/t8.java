package com.my.target;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class t8 {
    public static t8 a() {
        return new t8();
    }

    public void a(JSONObject jSONObject, s8 s8Var) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            b(jSONObjectOptJSONObject, s8Var);
        }
    }

    public final void b(JSONObject jSONObject, s8 s8Var) {
        s8Var.a(jSONObject.optBoolean("hasAdditionalAds", s8Var.d()));
    }
}
