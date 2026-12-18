package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class y7 extends z8 {
    public y7(p pVar, j jVar, Context context) {
        super(pVar, jVar, context);
    }

    public static y7 b(p pVar, j jVar, Context context) {
        return new y7(pVar, jVar, context);
    }

    @Override // com.my.target.z8
    public w8 a(JSONObject jSONObject, float f10) {
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            a("Required field", "failed to parse stat: no type or url");
            return null;
        }
        strOptString.getClass();
        switch (strOptString) {
            case "playheadTimerValue":
                return b(jSONObject, strOptString2);
            case "playheadViewabilityValue":
                return c(jSONObject, strOptString2);
            case "playheadReachedValue":
                a7 a7VarA = super.a(jSONObject, strOptString2, f10);
                if (a7VarA == null || a7VarA.e() < 0.0f) {
                    return null;
                }
                return a7VarA;
            default:
                return super.a(jSONObject, f10);
        }
    }

    public final w8 b(JSONObject jSONObject, String str) {
        if (!str.contains("[CONTENTPLAYHEAD]")) {
            a("Required field", "failed to parse researchTimerStat: no [CONTENTPLAYHEAD] macros");
            return null;
        }
        int iOptInt = jSONObject.optInt("startTimer", 0);
        int iOptInt2 = jSONObject.optInt("endTimer", 0);
        if (iOptInt < 0) {
            a("Bad value", "failed to parse researchTimerStat: wrong start timer " + iOptInt);
            return null;
        }
        if (iOptInt2 < 0) {
            a("Bad value", "failed to parse researchTimerStat: wrong end timer " + iOptInt);
            return null;
        }
        if (iOptInt2 != 0 && iOptInt >= iOptInt2) {
            a("Bad value", a.i.h("failed to parse researchTimerStat: start timer (", iOptInt, ") cannot be less than end timer (", iOptInt, ")"));
            return null;
        }
        z7 z7VarA = z7.a(str);
        z7VarA.b(jSONObject.optInt("rate", 1));
        z7VarA.c(iOptInt);
        z7VarA.a(iOptInt2);
        return z7VarA;
    }

    public final w8 c(JSONObject jSONObject, String str) {
        String string;
        StringBuilder sbJ;
        int iOptInt = jSONObject.optInt("viewablePercent", -1);
        if (iOptInt < 0 || iOptInt > 100) {
            string = "failed to parse viewabilityStat: invalid viewable percent value";
        } else {
            int iOptInt2 = jSONObject.optInt("duration", -1);
            if (iOptInt2 < 0) {
                return null;
            }
            int iOptInt3 = jSONObject.optInt("startTimer", 0);
            int iOptInt4 = jSONObject.optInt("endTimer", 0);
            if (iOptInt3 < 0) {
                sbJ = new StringBuilder("failed to parse viewabilityStat: wrong start timer ");
            } else {
                if (iOptInt4 < 0) {
                    sbJ = new StringBuilder("failed to parse viewabilityStat: wrong end timer ");
                } else {
                    if (iOptInt4 == 0 || iOptInt3 < iOptInt4) {
                        a8 a8VarB = a8.b(str, iOptInt2, iOptInt, jSONObject.optBoolean("mrc", true));
                        a8VarB.b(iOptInt3);
                        a8VarB.a(iOptInt4);
                        return a8VarB;
                    }
                    sbJ = a.a.j("failed to parse viewabilityStat: start timer (", iOptInt3, ") cannot be less than end timer (", iOptInt4, ")");
                }
                string = sbJ.toString();
            }
            sbJ.append(iOptInt3);
            string = sbJ.toString();
        }
        a("Bad value", string);
        return null;
    }
}
