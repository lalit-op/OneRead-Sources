package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f9981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f9982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f9983c;
    public final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z8 f9984e;

    public interface a {
        o a(JSONObject jSONObject, p pVar, j jVar, Context context);
    }

    public v4(a aVar, p pVar, j jVar, Context context) {
        this.f9981a = aVar;
        this.f9982b = pVar;
        this.f9983c = jVar;
        this.d = context;
        this.f9984e = z8.a(pVar, jVar, context);
    }

    public static v4 a(a aVar, p pVar, j jVar, Context context) {
        return new v4(aVar, pVar, jVar, context);
    }

    public final p4 a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        StringBuilder sb2;
        String string;
        String strOptString = jSONObject.optString("name");
        if (TextUtils.isEmpty(strOptString)) {
            string = "no name in mediationAdNetwork";
        } else {
            String strOptString2 = jSONObject.optString("placementId");
            if (TextUtils.isEmpty(strOptString2)) {
                sb2 = new StringBuilder("no placementId for ");
            } else {
                String strOptString3 = jSONObject.optString("adapter");
                if (!TextUtils.isEmpty(strOptString3)) {
                    p4 p4VarA = p4.a(strOptString, strOptString2, strOptString3);
                    if ("myTarget".equals(strOptString) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("banner")) != null) {
                        p4VarA.a(this.f9981a.a(jSONObjectOptJSONObject, this.f9982b, this.f9983c, this.d));
                    }
                    String strOptString4 = jSONObject.optString("payload");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        p4VarA.a(strOptString4);
                    }
                    int iOptInt = jSONObject.optInt("timeout", p4VarA.i());
                    if (iOptInt > 0) {
                        p4VarA.a(iOptInt);
                    } else {
                        a("Bad value", "timeout <= 0 for " + strOptString + " mediationAdNetwork");
                    }
                    p4VarA.a((float) jSONObject.optDouble("priority", p4VarA.f()));
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("params");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!TextUtils.isEmpty(next)) {
                                p4VarA.a(next, jSONObjectOptJSONObject2.optString(next));
                            }
                        }
                    }
                    this.f9984e.a(p4VarA.h(), jSONObject, strOptString, -1.0f);
                    return p4VarA;
                }
                sb2 = new StringBuilder("no adapter for ");
            }
            sb2.append(strOptString);
            sb2.append(" mediationAdNetwork");
            string = sb2.toString();
        }
        a("Required field", string);
        return null;
    }

    public final void a(String str, String str2) {
        String str3 = this.f9982b.f9563a;
        i4 i4VarA = i4.a(str).e(str2).a(this.f9983c.getSlotId());
        if (str3 == null) {
            str3 = this.f9982b.f9564b;
        }
        i4VarA.b(str3).b(this.d);
    }

    public o4 b(JSONObject jSONObject) {
        p4 p4VarA;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("networks");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        o4 o4VarC = o4.c();
        int iOptInt = jSONObject.optInt("refreshTimeout", o4VarC.a());
        if (iOptInt >= 0) {
            o4VarC.a(iOptInt);
        } else {
            a("Bad value", "refreshTimeout < 0");
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null && (p4VarA = a(jSONObjectOptJSONObject)) != null) {
                o4VarC.a(p4VarA);
            }
        }
        if (o4VarC.b()) {
            return o4VarC;
        }
        return null;
    }
}
