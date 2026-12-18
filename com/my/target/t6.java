package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class t6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9904c;
    public final Context d;

    public t6(j jVar, String str, boolean z10, Context context) {
        this.f9903b = jVar;
        this.f9904c = str;
        this.f9902a = z10;
        this.d = context;
    }

    public static t6 a(j jVar, String str, boolean z10, Context context) {
        return new t6(jVar, str, z10, context);
    }

    public s6 a(s6 s6Var, JSONObject jSONObject) {
        if (s6Var == null) {
            String strOptString = jSONObject.optString("customReferenceData", null);
            if (strOptString != null && strOptString.length() > 256) {
                a("Bad value", "customReferenceData more then 256 symbols");
                strOptString = null;
            }
            s6Var = s6.a(jSONObject.optString("contentUrl", null), strOptString);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        if (jSONArrayOptJSONArray != null) {
            a(jSONArrayOptJSONArray, s6Var);
        }
        return s6Var;
    }

    public final void a(String str, String str2) {
        if (this.f9902a) {
            i4.a(str).e(str2).a(this.f9903b.getSlotId()).b(this.f9904c).b(this.d);
        }
    }

    public final void a(JSONArray jSONArray, s6 s6Var) {
        g9 g9VarA;
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                if (jSONObjectOptJSONObject.has("url")) {
                    String strOptString = jSONObjectOptJSONObject.optString("url");
                    if (jSONObjectOptJSONObject.has("vendorKey") && jSONObjectOptJSONObject.has("params")) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("vendorKey");
                        String strOptString3 = jSONObjectOptJSONObject.optString("params");
                        if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                            c9.a("VerificationScriptResource has empty param: vendorKey=" + strOptString2 + ", verificationParameters=" + strOptString3);
                        } else {
                            g9VarA = g9.a(strOptString, strOptString2, strOptString3);
                        }
                    } else {
                        g9VarA = g9.a(strOptString);
                    }
                    s6Var.f9818c.add(g9VarA);
                } else {
                    a("Required field", "VerificationScriptResource has no url");
                }
            }
        }
    }
}
