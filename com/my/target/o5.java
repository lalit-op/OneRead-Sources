package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f9551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9553c;
    public final w0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9555f = true;

    public o5(p pVar, j jVar, Context context) {
        this.f9551a = pVar;
        this.f9552b = jVar;
        this.f9553c = context;
        this.d = w0.a(pVar, jVar, context);
    }

    public static o5 a(p pVar, j jVar, Context context) {
        return new o5(pVar, jVar, context);
    }

    public final void a(String str, String str2) {
        if (this.f9555f) {
            String str3 = this.f9551a.f9563a;
            i4 i4VarC = i4.a(str).e(str2).a(this.f9552b.getSlotId()).c(this.f9554e);
            if (str3 == null) {
                str3 = this.f9551a.f9564b;
            }
            i4VarC.b(str3).b(this.f9553c);
        }
    }

    public void a(JSONObject jSONObject, n5 n5Var) {
        p5 p5VarB;
        this.d.a(jSONObject, n5Var);
        this.f9555f = n5Var.isLogErrors();
        this.f9554e = n5Var.getId();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cards");
        if (jSONArrayOptJSONArray != null && d9.d()) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (p5VarB = b(jSONObjectOptJSONObject, n5Var)) != null) {
                    n5Var.addNativeAdCard(p5VarB);
                }
            }
            return;
        }
        if (jSONObject.has("content")) {
            n5Var.setCtcText(jSONObject.optString("ctcText", n5Var.getCtcText()));
            String strOptString = jSONObject.optString("ctcIconLink");
            if (!TextUtils.isEmpty(strOptString)) {
                n5Var.setCtcIcon(ImageData.newImageData(strOptString));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("content");
            if (jSONObjectOptJSONObject2 != null) {
                n5Var.setContent(c(jSONObjectOptJSONObject2, n5Var));
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject3 != null) {
            k4<VideoData> k4VarNewVideoBanner = k4.newVideoBanner();
            k4VarNewVideoBanner.setId(n5Var.getId());
            k4VarNewVideoBanner.setLogErrors(n5Var.isLogErrors());
            if (y0.a(this.f9551a, this.f9552b, this.f9553c).e(jSONObjectOptJSONObject3, k4VarNewVideoBanner)) {
                n5Var.setVideoBanner(k4VarNewVideoBanner);
            }
        }
    }

    public p5 b(JSONObject jSONObject, n5 n5Var) {
        String str;
        p5 p5VarNewCard = p5.newCard(n5Var);
        this.d.a(jSONObject, p5VarNewCard);
        String strOptString = jSONObject.optString("discount");
        if (TextUtils.isEmpty(strOptString)) {
            c9.a("NativeAdBannerParser: no discount value or the value is empty.");
        } else {
            p5VarNewCard.setDiscount(strOptString);
        }
        if (TextUtils.isEmpty(p5VarNewCard.getTrackingLink())) {
            str = "no tracking link in nativeAdCard";
        } else {
            if (p5VarNewCard.getImage() != null) {
                p5VarNewCard.setId(jSONObject.optString("cardID", p5VarNewCard.getId()));
                return p5VarNewCard;
            }
            str = "no image in nativeAdCard";
        }
        a("Required field", str);
        return null;
    }

    public r5 c(JSONObject jSONObject, n5 n5Var) {
        String strOptString = jSONObject.optString("type");
        if (!"html".equals(strOptString)) {
            c9.a("NativeAdBannerParser: NativeAdContent banner has type " + strOptString);
            return null;
        }
        String strA = w0.a(jSONObject);
        if (TextUtils.isEmpty(strA)) {
            a("Required field", "NativeAdContent has no source field");
            return null;
        }
        r5 r5VarNewContent = r5.newContent(n5Var, strA);
        this.d.a(jSONObject, r5VarNewContent);
        return r5VarNewContent;
    }
}
