package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class v2 extends m<w2> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9958a;

    public v2(int i10) {
        this.f9958a = i10;
    }

    public static m<w2> a(int i10) {
        return new v2(i10);
    }

    @Override // com.my.target.m
    public /* bridge */ /* synthetic */ o a(String str, p pVar, o oVar, j jVar, y4.a aVar, y4 y4Var, List list, Context context) {
        return a(str, pVar, (w2) oVar, jVar, aVar, y4Var, (List<String>) list, context);
    }

    public w2 a(String str, p pVar, w2 w2Var, j jVar, y4.a aVar, y4 y4Var, List<String> list, Context context) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectA = m.a(str, aVar, y4Var, list);
        if (jSONObjectA == null || (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(jVar.getFormat())) == null || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("banners")) == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
            return null;
        }
        t2 t2VarNewBanner = t2.newBanner();
        String strOptString = jSONObjectOptJSONObject2.optString(FacebookMediationAdapter.KEY_ID);
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = jSONObjectOptJSONObject2.optString("bannerID", t2VarNewBanner.getId());
        }
        t2VarNewBanner.setId(strOptString);
        String strOptString2 = jSONObjectOptJSONObject2.optString("type");
        if (!TextUtils.isEmpty(strOptString2)) {
            t2VarNewBanner.setType(strOptString2);
        }
        if (jSONObjectOptJSONObject2.optJSONArray("statistics") != null) {
            y7.b(pVar, jVar, context).a(t2VarNewBanner.getStatHolder(), jSONObjectOptJSONObject2, strOptString, this.f9958a);
        }
        if (!t2VarNewBanner.getStatHolder().d()) {
            return null;
        }
        w2 w2VarD = w2.d();
        w2VarD.a(t2VarNewBanner);
        return w2VarD;
    }
}
