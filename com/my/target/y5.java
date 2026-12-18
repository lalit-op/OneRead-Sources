package com.my.target;

import android.content.Context;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class y5 extends m<a6> implements v4.a {
    public static m<a6> a() {
        return new y5();
    }

    public a6 a(String str, p pVar, a6 a6Var, j jVar, y4.a aVar, y4 y4Var, List<String> list, Context context) {
        JSONObject jSONObjectOptJSONObject;
        o4 o4VarB;
        JSONObject jSONObjectA = m.a(str, aVar, y4Var, list);
        if (jSONObjectA == null) {
            return null;
        }
        if (a6Var == null) {
            a6Var = a6.f();
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectA.optJSONObject(jVar.getFormat());
        if (jSONObjectOptJSONObject2 == null) {
            if (!jVar.isMediationEnabled() || (jSONObjectOptJSONObject = jSONObjectA.optJSONObject("mediation")) == null || (o4VarB = v4.a(this, pVar, jVar, context).b(jSONObjectOptJSONObject)) == null) {
                return null;
            }
            a6Var.a(o4VarB);
            return a6Var;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("banners");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            o5 o5VarA = o5.a(pVar, jVar, context);
            int bannersCount = jVar.getBannersCount();
            if (bannersCount > 0) {
                int length = jSONArrayOptJSONArray.length();
                if (bannersCount > length) {
                    bannersCount = length;
                }
            } else {
                bannersCount = 1;
            }
            for (int i10 = 0; i10 < bannersCount; i10++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject3 != null) {
                    n5 n5VarNewBanner = n5.newBanner();
                    o5VarA.a(jSONObjectOptJSONObject3, n5VarNewBanner);
                    a6Var.a(n5VarNewBanner);
                }
            }
            if (a6Var.a() > 0) {
                return a6Var;
            }
        }
        return null;
    }

    @Override // com.my.target.m
    public /* bridge */ /* synthetic */ o a(String str, p pVar, o oVar, j jVar, y4.a aVar, y4 y4Var, List list, Context context) {
        return a(str, pVar, (a6) oVar, jVar, aVar, y4Var, (List<String>) list, context);
    }

    @Override // com.my.target.v4.a
    public o a(JSONObject jSONObject, p pVar, j jVar, Context context) {
        a6 a6VarF = a6.f();
        o5 o5VarA = o5.a(pVar, jVar, context);
        n5 n5VarNewBanner = n5.newBanner();
        o5VarA.a(jSONObject, n5VarNewBanner);
        a6VarF.a(n5VarNewBanner);
        return a6VarF;
    }
}
