package com.my.target;

import com.my.target.common.models.VideoData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class k2 {
    public static k2 a() {
        return new k2();
    }

    public void a(JSONObject jSONObject, j2 j2Var) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            for (m4<VideoData> m4Var : j2Var.c()) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(m4Var.h());
                if (jSONObjectOptJSONObject2 != null) {
                    a(jSONObjectOptJSONObject2, m4Var);
                }
            }
        }
    }

    public final void a(JSONObject jSONObject, m4 m4Var) {
        m4Var.a(jSONObject.optInt("connectionTimeout", m4Var.e()));
        int iOptInt = jSONObject.optInt("maxBannersShow", m4Var.f());
        if (iOptInt == 0) {
            iOptInt = -1;
        }
        m4Var.b(iOptInt);
    }
}
