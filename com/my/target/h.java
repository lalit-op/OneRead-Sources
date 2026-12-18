package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.my.target.ads.Reward;
import com.my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    public static h a() {
        return new h();
    }

    public final c.a a(JSONObject jSONObject, String str, String str2, String str3, int i10, boolean z10, Context context) {
        if (jSONObject == null) {
            a("Bad value", "null adChoices option", str2, str3, i10, z10, context);
            return null;
        }
        if (!jSONObject.has("type")) {
            a("Bad value", "AdChoices option hasn't type", str2, str3, i10, z10, context);
            return null;
        }
        String strOptString = jSONObject.optString("type");
        if (strOptString.equals(Reward.DEFAULT)) {
            return c(jSONObject, str, str2, str3, i10, z10, context);
        }
        if (strOptString.equals("copy")) {
            return b(jSONObject, str, str2, str3, i10, z10, context);
        }
        a("Required field", "Invalid adChoices option type", str2, str3, i10, z10, context);
        return null;
    }

    public c a(JSONObject jSONObject, String str, String str2, int i10, boolean z10, Context context) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("iconLink");
        if (TextUtils.isEmpty(strOptString) || !e9.e(strOptString)) {
            a("Required field", "Invalid iconLink in adChoices", str, str2, i10, z10, context);
            return null;
        }
        String strOptString2 = jSONObject.optString("clickLink");
        List<c.a> listB = b(jSONObject, str, str2, i10, z10, context);
        if (listB == null && (TextUtils.isEmpty(strOptString2) || !e9.e(strOptString2))) {
            a("Required field", "Invalid clickLink in adChoices", str, str2, i10, z10, context);
            return null;
        }
        c cVarA = c.a(ImageData.newImageData(strOptString), strOptString2);
        cVarA.a(listB);
        return cVarA;
    }

    public final String a(JSONObject jSONObject) {
        return jSONObject.optString("clickLink");
    }

    public final String a(JSONObject jSONObject, String str, boolean z10, String str2, String str3, int i10, boolean z11, Context context) {
        String strOptString = jSONObject.optString("url");
        if (e9.e(strOptString)) {
            return strOptString;
        }
        if (!strOptString.isEmpty()) {
            a("Bad value", "Invalid url in adChoices option", str2, str3, i10, z11, context);
        }
        if (str == null || !z10) {
            return null;
        }
        String strConcat = str.concat("&reason=");
        boolean z12 = !jSONObject.isNull(FacebookMediationAdapter.KEY_ID);
        int iOptInt = jSONObject.optInt(FacebookMediationAdapter.KEY_ID);
        if (!z12) {
            return strConcat;
        }
        if (iOptInt < 1) {
            a("Bad value", "Invalid id in adChoices option", str2, str3, i10, z11, context);
            return strConcat;
        }
        return strConcat + iOptInt;
    }

    public final void a(String str, String str2, String str3, String str4, int i10, boolean z10, Context context) {
        if (z10) {
            i4.a(str).e(str2).a(i10).b(str4).c(str3).b(context);
        }
    }

    public final c.a b(JSONObject jSONObject, String str, String str2, String str3, int i10, boolean z10, Context context) {
        String strC = c(jSONObject);
        if (TextUtils.isEmpty(strC)) {
            a("Required field", "Invalid name in adChoices option", str2, str3, i10, z10, context);
            return null;
        }
        boolean zD = d(jSONObject);
        String strA = a(jSONObject, str, zD, str2, str3, i10, z10, context);
        String strB = b(jSONObject);
        if (!TextUtils.isEmpty(strB)) {
            return c.a.a(strC, "copy", strA, null, strB, zD);
        }
        a("Bad value", "AdChoices option hasn't copy text ", str2, str3, i10, z10, context);
        return null;
    }

    public final String b(JSONObject jSONObject) {
        if (jSONObject.has("copyText")) {
            return jSONObject.optString("copyText");
        }
        return null;
    }

    public final List<c.a> b(JSONObject jSONObject, String str, String str2, int i10, boolean z10, Context context) {
        int length;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
        if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) == 0) {
            return null;
        }
        String strOptString = jSONObject.optString("closeUrl");
        if (strOptString.isEmpty()) {
            strOptString = null;
        } else if (!e9.e(strOptString)) {
            a("Bad value", "Invalid closeUrl in adChoices", str, str2, i10, z10, context);
            strOptString = null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < length; i11++) {
            c.a aVarA = a(jSONArrayOptJSONArray.optJSONObject(i11), strOptString, str, str2, i10, z10, context);
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public final c.a c(JSONObject jSONObject, String str, String str2, String str3, int i10, boolean z10, Context context) {
        String strC = c(jSONObject);
        if (TextUtils.isEmpty(strC)) {
            a("Required field", "Invalid name in adChoices option", str2, str3, i10, z10, context);
            return null;
        }
        boolean zD = d(jSONObject);
        String strA = a(jSONObject);
        String strA2 = a(jSONObject, str, zD, str2, str3, i10, z10, context);
        if (!strA.isEmpty() && !e9.e(strA)) {
            a("Bad value", "Invalid clickLink in adChoices option", str2, str3, i10, z10, context);
            if (strA2 == null) {
                return null;
            }
        }
        return c.a.a(strC, Reward.DEFAULT, strA2, strA, null, zD);
    }

    public final String c(JSONObject jSONObject) {
        return jSONObject.optString("name");
    }

    public final boolean d(JSONObject jSONObject) {
        return jSONObject.optBoolean("shouldCloseAd", true);
    }
}
