package com.my.target;

import android.content.Context;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class q8 extends m<s8> implements v4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9722a;

    public static m<s8> a() {
        return new q8();
    }

    @Override // com.my.target.m
    public /* bridge */ /* synthetic */ o a(String str, p pVar, o oVar, j jVar, y4.a aVar, y4 y4Var, List list, Context context) {
        return a(str, pVar, (s8) oVar, jVar, aVar, y4Var, (List<String>) list, context);
    }

    @Override // com.my.target.v4.a
    public o a(JSONObject jSONObject, p pVar, j jVar, Context context) {
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("banners", jSONArray);
            new JSONObject().put(jVar.getFormat(), jSONObject2);
            s8 s8VarE = s8.e();
            l8 l8VarB = b(jSONObject, pVar, jVar, context);
            if (l8VarB == null) {
                return null;
            }
            s8VarE.a(l8VarB);
            return s8VarE;
        } catch (Throwable unused) {
            return null;
        }
    }

    public s8 a(String str, p pVar, s8 s8Var, j jVar, y4.a aVar, y4 y4Var, List<String> list, Context context) {
        JSONObject jSONObjectOptJSONObject;
        l8 l8VarB;
        JSONObject jSONObjectOptJSONObject2;
        o4 o4VarB;
        JSONObject jSONObjectA = m.a(str, aVar, y4Var, list);
        if (jSONObjectA == null) {
            return null;
        }
        if (s8Var == null) {
            s8Var = s8.e();
        }
        this.f9722a = jSONObjectA.optString("mraid.js");
        JSONObject jSONObjectA2 = a(jSONObjectA, jVar.getFormat());
        if (jSONObjectA2 == null) {
            if (!jVar.isMediationEnabled() || (jSONObjectOptJSONObject2 = jSONObjectA.optJSONObject("mediation")) == null || (o4VarB = v4.a(this, pVar, jVar, context).b(jSONObjectOptJSONObject2)) == null) {
                return null;
            }
            s8Var.a(o4VarB);
            return s8Var;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectA2.optJSONArray("banners");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            t8.a().a(jSONObjectA2, s8Var);
            if (jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && (l8VarB = b(jSONObjectOptJSONObject, pVar, jVar, context)) != null) {
                s8Var.a(l8VarB);
                return s8Var;
            }
        }
        return null;
    }

    public final JSONObject a(JSONObject jSONObject, String str) {
        str.getClass();
        switch (str) {
            case "standard_320x50":
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("standard");
                return jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject : jSONObject.optJSONObject("standard_320x50");
            case "standard_728x90":
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("standard");
                return jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2 : jSONObject.optJSONObject("standard_728x90");
            case "standard":
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("standard");
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = jSONObject.optJSONObject("standard_320x50");
                }
                return jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3 : jSONObject.optJSONObject("standard_728x90");
            default:
                return jSONObject.optJSONObject(str);
        }
    }

    public final l8 b(JSONObject jSONObject, p pVar, j jVar, Context context) {
        m8 m8VarA = m8.a(pVar, jVar, context);
        l8 l8VarNewBanner = l8.newBanner();
        if (m8VarA.a(jSONObject, l8VarNewBanner, this.f9722a)) {
            return l8VarNewBanner;
        }
        return null;
    }
}
