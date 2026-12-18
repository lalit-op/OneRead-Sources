package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.my.target.common.models.ShoppableAdsItem;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class g8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f9179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f9180c;

    public g8(p pVar, j jVar, Context context) {
        this.f9179b = pVar;
        this.f9180c = jVar;
        this.f9178a = context;
    }

    public static g8 a(p pVar, j jVar, Context context) {
        return new g8(pVar, jVar, context);
    }

    public ShoppableAdsItem a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("url");
            if (TextUtils.isEmpty(string)) {
                c9.a("ShoppableAdsDataParser: can't parse ShoppableAdsItem – hasn't url");
                return null;
            }
            String string2 = jSONObject.getString(FacebookMediationAdapter.KEY_ID);
            if (TextUtils.isEmpty(string2)) {
                c9.a("ShoppableAdsDataParser: can't parse ShoppableAdsItem – hasn't id");
                return null;
            }
            String string3 = jSONObject.getString("picture");
            if (TextUtils.isEmpty(string3)) {
                c9.a("ShoppableAdsDataParser: can't parse ShoppableAdsItem – hasn't picture");
                return null;
            }
            String string4 = jSONObject.getString("text");
            if (TextUtils.isEmpty(string4)) {
                c9.a("ShoppableAdsDataParser: can't parse ShoppableAdsItem – hasn't text");
                return null;
            }
            return ShoppableAdsItem.newItem(string, string2, string3, string4, jSONObject.has("price") ? jSONObject.getString("price") : null, jSONObject.has("oldPrice") ? jSONObject.getString("oldPrice") : null);
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("ShoppableAdsDataParser: can't parse ShoppableAdsItem – "));
            return null;
        }
    }

    public f8 a(JSONObject jSONObject, String str) {
        String str2;
        String str3;
        x8 x8VarE = x8.e();
        z8.a(this.f9179b, this.f9180c, this.f9178a).a(x8VarE, jSONObject, str, -1.0f);
        if (x8VarE.b("shoppableAdsItemShow").size() == 0) {
            str2 = "ShoppableAdsDataParser: can't parse – hasn't stats'";
        } else {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
            if (jSONArrayOptJSONArray == null) {
                str2 = "ShoppableAdsDataParser: can't parse – ShoppableAdItems'";
            } else {
                int length = jSONArrayOptJSONArray.length();
                if (length == 0) {
                    str2 = "ShoppableAdsDataParser: can't parse – shoppableAdItems size is 0";
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                        if (jSONObjectOptJSONObject == null) {
                            str3 = "ShoppableAdsDataParser: can't parse – hasn't shoppableItemJson";
                        } else {
                            ShoppableAdsItem shoppableAdsItemA = a(jSONObjectOptJSONObject);
                            if (shoppableAdsItemA == null) {
                                str3 = "ShoppableAdsDataParser: can't parse shoppableAdsItem";
                            } else {
                                arrayList.add(shoppableAdsItemA);
                            }
                        }
                        c9.a(str3);
                    }
                    if (arrayList.size() != 0) {
                        return f8.a(arrayList, x8VarE);
                    }
                    str2 = "ShoppableAdsDataParser: can't parse – no one valid shoppableAdItem";
                }
            }
        }
        c9.a(str2);
        return null;
    }
}
