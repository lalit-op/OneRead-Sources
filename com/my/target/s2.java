package com.my.target;

import com.my.target.common.models.AudioData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class s2 {
    public static s2 a() {
        return new s2();
    }

    public final void a(JSONObject jSONObject, m4 m4Var) {
        m4Var.a(jSONObject.optInt("connectionTimeout", m4Var.e()));
        int iOptInt = jSONObject.optInt("maxBannersShow", m4Var.f());
        if (iOptInt == 0) {
            iOptInt = -1;
        }
        m4Var.b(iOptInt);
    }

    public void a(JSONObject jSONObject, r2 r2Var) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            for (m4<AudioData> m4Var : r2Var.c()) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(m4Var.h());
                if (jSONObjectOptJSONObject2 != null) {
                    a(jSONObjectOptJSONObject2, m4Var);
                }
            }
        }
    }
}
