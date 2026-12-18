package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class z8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f10074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f10075c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10076e = true;

    public z8(p pVar, j jVar, Context context) {
        this.f10074b = pVar;
        this.f10075c = jVar;
        this.f10073a = context;
    }

    public static z8 a(p pVar, j jVar, Context context) {
        return new z8(pVar, jVar, context);
    }

    public a7 a(JSONObject jSONObject, String str, float f10) {
        a7 a7VarA = a7.a(str);
        if (jSONObject.has("pvalue")) {
            float fOptDouble = (float) jSONObject.optDouble("pvalue", a7VarA.d());
            if (fOptDouble >= 0.0f && fOptDouble <= 100.0f) {
                if (f10 > 0.0f) {
                    a7VarA.b((fOptDouble * f10) / 100.0f);
                } else {
                    a7VarA.a(fOptDouble);
                }
                return a7VarA;
            }
        }
        if (!jSONObject.has("value")) {
            return null;
        }
        float fOptDouble2 = (float) jSONObject.optDouble("value", a7VarA.e());
        if (fOptDouble2 < 0.0f) {
            return null;
        }
        a7VarA.b(fOptDouble2);
        return a7VarA;
    }

    public final v6 a(JSONObject jSONObject, String str) {
        if (jSONObject.has("view")) {
            return v6.b(str, jSONObject.optString("view"));
        }
        return null;
    }

    public w8 a(JSONObject jSONObject, float f10) {
        w8 w8VarA;
        String str;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("url");
        if (!e9.e(strOptString2)) {
            str = "failed to parse stat url: url is empty or broken";
        } else {
            if (!TextUtils.isEmpty(strOptString)) {
                strOptString.getClass();
                switch (strOptString) {
                    case "orientation":
                        w8VarA = a(jSONObject, strOptString2);
                        break;
                    case "playheadViewabilityValue":
                        w8VarA = b(jSONObject, strOptString2, f10);
                        break;
                    case "playheadReachedValue":
                        w8VarA = a(jSONObject, strOptString2, f10);
                        break;
                    default:
                        w8VarA = w8.a(strOptString, strOptString2);
                        break;
                }
                if (w8VarA != null) {
                    w8VarA.a(jSONObject.optBoolean("needDecodeUrl", w8VarA.c()));
                }
                return w8VarA;
            }
            str = "failed to parse stat: no type";
        }
        a("Required field", str);
        return null;
    }

    public void a(x8 x8Var, JSONObject jSONObject, String str, float f10) {
        int length;
        w8 w8VarA;
        x8Var.a(this.f10074b.m(), f10);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("statistics");
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            this.d = str;
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (w8VarA = a(jSONObjectOptJSONObject, f10)) != null) {
                    x8Var.a(w8VarA);
                }
            }
        }
    }

    public void a(Boolean bool) {
        this.f10076e = bool.booleanValue();
    }

    public void a(String str, String str2) {
        if (this.f10076e) {
            String str3 = this.f10074b.f9563a;
            i4 i4VarC = i4.a(str).e(str2).a(this.f10075c.getSlotId()).c(this.d);
            if (str3 == null) {
                str3 = this.f10074b.f9564b;
            }
            i4VarC.b(str3).b(this.f10073a);
        }
    }

    public final w8 b(JSONObject jSONObject, String str, float f10) {
        String str2;
        int iOptInt = jSONObject.optInt("viewablePercent", -1);
        if (iOptInt < 0 || iOptInt > 100) {
            str2 = "failed to parse viewabilityStat: invalid viewable percent value";
        } else {
            if (jSONObject.has("ovv")) {
                w6 w6VarA = w6.a(str, iOptInt);
                w6VarA.b(jSONObject.optBoolean("ovv", false));
                if (jSONObject.has("pvalue")) {
                    float fOptDouble = (float) jSONObject.optDouble("pvalue", w6VarA.d());
                    if (fOptDouble >= 0.0f && fOptDouble <= 100.0f) {
                        if (f10 > 0.0f) {
                            w6VarA.b((fOptDouble * f10) / 100.0f);
                        } else {
                            w6VarA.a(fOptDouble);
                        }
                        return w6VarA;
                    }
                }
                if (jSONObject.has("value")) {
                    float fOptDouble2 = (float) jSONObject.optDouble("value", w6VarA.e());
                    if (fOptDouble2 >= 0.0f) {
                        w6VarA.b(fOptDouble2);
                        return w6VarA;
                    }
                }
            }
            float fOptDouble3 = (float) jSONObject.optDouble("duration", -1.0d);
            if (fOptDouble3 >= 0.0f) {
                return g5.a(str, fOptDouble3, iOptInt, jSONObject.optBoolean("mrc", true));
            }
            str2 = "failed to parse viewabilityStat: no ovv or wrong duration";
        }
        a("Bad value", str2);
        return null;
    }
}
