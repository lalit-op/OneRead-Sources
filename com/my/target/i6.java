package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i6 extends m<k6> {
    public static m<k6> a() {
        return new i6();
    }

    public k6 a(String str, p pVar, k6 k6Var, j jVar, y4.a aVar, y4 y4Var, List<String> list, Context context) {
        JSONArray jSONArrayNames;
        JSONObject jSONObjectA = m.a(str, aVar, y4Var, list);
        if (jSONObjectA == null || (jSONArrayNames = jSONObjectA.names()) == null) {
            return null;
        }
        l6 l6VarA = l6.a(pVar, jVar, context);
        boolean z10 = false;
        k6 k6VarA = k6Var;
        for (int i10 = 0; i10 < jSONArrayNames.length(); i10++) {
            String strOptString = jSONArrayNames.optString(i10);
            if (("appwall".equals(strOptString) || "showcaseApps".equals(strOptString) || "showcaseGames".equals(strOptString) || "showcase".equals(strOptString)) && (k6VarA = a(strOptString, jSONObjectA, l6VarA, pVar, jVar, context)) != null && !k6VarA.c().isEmpty()) {
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return null;
        }
        k6VarA.a(pVar.E());
        k6VarA.a(jSONObjectA);
        return k6VarA;
    }

    public final k6 a(String str, JSONObject jSONObject, l6 l6Var, p pVar, j jVar, Context context) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners")) == null || jSONArrayOptJSONArray.length() <= 0) {
            return null;
        }
        k6 k6VarB = k6.b(str);
        l6Var.a(jSONObjectOptJSONObject, k6VarB);
        f6 f6VarA = f6.a(k6VarB, pVar, jVar, context);
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject2 != null) {
                e6 e6VarNewBanner = e6.newBanner();
                f6VarA.a(jSONObjectOptJSONObject2, e6VarNewBanner);
                String bundleId = e6VarNewBanner.getBundleId();
                if (!TextUtils.isEmpty(bundleId)) {
                    e6VarNewBanner.setAppInstalled(a(context, bundleId));
                }
                k6VarB.a(e6VarNewBanner);
            }
        }
        return k6VarB;
    }

    @Override // com.my.target.m
    public /* bridge */ /* synthetic */ o a(String str, p pVar, o oVar, j jVar, y4.a aVar, y4 y4Var, List list, Context context) {
        return a(str, pVar, (k6) oVar, jVar, aVar, y4Var, (List<String>) list, context);
    }

    public final boolean a(Context context, String str) {
        List<ResolveInfo> listQueryIntentActivities;
        PackageManager packageManager = context.getPackageManager();
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return false;
        }
        try {
            listQueryIntentActivities = packageManager.queryIntentActivities(launchIntentForPackage, 65536);
        } catch (Throwable unused) {
            listQueryIntentActivities = null;
        }
        return (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }
}
