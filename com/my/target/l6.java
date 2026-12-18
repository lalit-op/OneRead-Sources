package com.my.target;

import android.content.Context;
import android.util.Pair;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class l6 {
    public l6(p pVar, j jVar, Context context) {
    }

    public static l6 a(p pVar, j jVar, Context context) {
        return new l6(pVar, jVar, context);
    }

    public void a(JSONObject jSONObject, k6 k6Var) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            b(jSONObjectOptJSONObject, k6Var);
        }
    }

    public final void b(JSONObject jSONObject, k6 k6Var) {
        k6Var.h(jSONObject.optString("title", k6Var.l()));
        k6Var.e(jSONObject.optString("icon_hd", k6Var.f()));
        k6Var.c(jSONObject.optString("bubble_icon_hd", k6Var.d()));
        k6Var.g(jSONObject.optString("label_icon_hd", k6Var.h()));
        k6Var.d(jSONObject.optString("goto_app_icon_hd", k6Var.e()));
        k6Var.f(jSONObject.optString("item_highlight_icon", k6Var.g()));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("icon_status");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null) {
                    k6Var.k().add(new Pair<>(jSONObjectOptJSONObject.optString("value"), jSONObjectOptJSONObject.optString("icon_hd")));
                }
            }
        }
    }
}
