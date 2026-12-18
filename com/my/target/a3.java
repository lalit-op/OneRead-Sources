package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f8753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f8754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f8755c;
    public final w0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8756e = true;

    public a3(p pVar, j jVar, Context context) {
        this.f8753a = pVar;
        this.f8754b = jVar;
        this.f8755c = context;
        this.d = w0.a(pVar, jVar, context);
    }

    public static a3 a(p pVar, j jVar, Context context) {
        return new a3(pVar, jVar, context);
    }

    public z2 a(JSONObject jSONObject, String str) {
        String strOptString = jSONObject.optString("type", "");
        strOptString.getClass();
        switch (strOptString) {
            case "banner":
            case "fullscreen":
                g3 g3VarNewBanner = g3.newBanner();
                if (a(jSONObject, g3VarNewBanner)) {
                    return g3VarNewBanner;
                }
                return null;
            case "html":
                e3 e3VarNewBanner = e3.newBanner();
                if (a(jSONObject, e3VarNewBanner, str)) {
                    return e3VarNewBanner;
                }
                return null;
            case "promo":
                j3 j3VarNewBanner = j3.newBanner();
                if (a(jSONObject, j3VarNewBanner, str)) {
                    return j3VarNewBanner;
                }
                return null;
            default:
                return null;
        }
    }

    public final void a(String str, String str2, String str3) {
        if (this.f8756e) {
            String str4 = this.f8753a.f9563a;
            i4 i4VarC = i4.a(str).e(str2).a(this.f8754b.getSlotId()).c(str3);
            if (str4 == null) {
                str4 = this.f8753a.f9564b;
            }
            i4VarC.b(str4).b(this.f8755c);
        }
    }

    public final void a(JSONObject jSONObject, q7 q7Var) {
        q7Var.c(h4.a(jSONObject, "ctaButtonColor", q7Var.d()));
        q7Var.e(h4.a(jSONObject, "ctaButtonTouchColor", q7Var.f()));
        q7Var.d(h4.a(jSONObject, "ctaButtonTextColor", q7Var.e()));
        q7Var.a(h4.a(jSONObject, "backgroundColor", q7Var.a()));
        q7Var.h(h4.a(jSONObject, "textColor", q7Var.j()));
        q7Var.i(h4.a(jSONObject, "titleTextColor", q7Var.j()));
        q7Var.f(h4.a(jSONObject, "domainTextColor", q7Var.g()));
        q7Var.g(h4.a(jSONObject, "progressBarColor", q7Var.h()));
        q7Var.b(h4.a(jSONObject, "barColor", q7Var.b()));
        float fOptDouble = (float) jSONObject.optDouble("barOverlayAlpha", q7Var.c());
        if (0.0f <= fOptDouble && fOptDouble <= 1.0f) {
            q7Var.a(fOptDouble);
        }
        String strOptString = jSONObject.optString("storeIcon");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        q7Var.a(ImageData.newImageData(strOptString));
    }

    public final void a(JSONObject jSONObject, z2 z2Var) {
        this.d.a(jSONObject, z2Var);
        this.f8756e = z2Var.isLogErrors();
        Boolean boolC = this.f8753a.c();
        z2Var.setAllowBackButton(boolC != null ? boolC.booleanValue() : jSONObject.optBoolean("allowBackButton", z2Var.isAllowBackButton()));
        z2Var.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", z2Var.getAllowCloseDelay()));
        String strOptString = jSONObject.optString("close_icon_hd");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        z2Var.setCloseIcon(ImageData.newImageData(strOptString));
    }

    public boolean a(JSONObject jSONObject, e3 e3Var, String str) {
        String strA;
        a(jSONObject, e3Var);
        String strA2 = w0.a(jSONObject);
        if (TextUtils.isEmpty(strA2)) {
            a("Required field", "Banner with type 'html' has no source field", e3Var.getId());
            return false;
        }
        if (!TextUtils.isEmpty(str) && (strA = w0.a(str, strA2)) != null) {
            e3Var.setType("mraid");
            strA2 = strA;
        }
        if (e3Var.getOmData() != null) {
            strA2 = u6.a(strA2);
        }
        e3Var.setForceMediaPlayback(jSONObject.optBoolean("forceWebMediaPlayback"));
        e3Var.setSource(strA2);
        e3Var.setTimeToReward((float) jSONObject.optDouble("timeToReward", e3Var.getTimeToReward()));
        return true;
    }

    public boolean a(JSONObject jSONObject, g3 g3Var) {
        a(jSONObject, (z2) g3Var);
        return h3.a(this.f8753a, this.f8754b, this.f8755c).a(jSONObject, g3Var);
    }

    public boolean a(JSONObject jSONObject, j3 j3Var, String str) {
        JSONObject jSONObjectOptJSONObject;
        b3 b3VarB;
        a(jSONObject, j3Var);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("styleSettings");
        if (jSONObjectOptJSONObject2 != null) {
            a(jSONObjectOptJSONObject2, j3Var.getPromoStyleSettings());
        }
        int iC = this.f8753a.C();
        if (iC <= 0) {
            iC = jSONObject.optInt("style", j3Var.getStyle());
        }
        j3Var.setStyle(iC);
        j3Var.setCloseOnClick(jSONObject.optBoolean("closeOnClick", j3Var.isCloseOnClick()));
        j3Var.setVideoRequired(jSONObject.optBoolean("videoRequired", j3Var.isVideoRequired()));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cards");
        if (jSONArrayOptJSONArray != null && d9.d()) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject3 != null && (b3VarB = b(jSONObjectOptJSONObject3, j3Var)) != null) {
                    j3Var.addInterstitialAdCard(b3VarB);
                }
            }
        }
        if (j3Var.getInterstitialAdCards().isEmpty() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("video")) != null) {
            k4<VideoData> k4VarNewVideoBanner = k4.newVideoBanner();
            k4VarNewVideoBanner.setId(j3Var.getId());
            k4VarNewVideoBanner.setLogErrors(j3Var.isLogErrors());
            if (y0.a(this.f8753a, this.f8754b, this.f8755c).e(jSONObjectOptJSONObject, k4VarNewVideoBanner)) {
                j3Var.setVideoBanner(k4VarNewVideoBanner);
                if (k4VarNewVideoBanner.isAutoPlay()) {
                    j3Var.setAllowClose(k4VarNewVideoBanner.isAllowClose());
                    j3Var.setAllowCloseDelay(k4VarNewVideoBanner.getAllowCloseDelay());
                }
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("endcard");
            if (jSONObjectOptJSONObject4 != null) {
                z2 z2VarA = a(jSONObjectOptJSONObject4, str);
                if (z2VarA != null && z2VarA.getId().length() == 0) {
                    z2VarA.setId(j3Var.getId());
                }
                j3Var.setEndCard(z2VarA);
            }
        }
        String strOptString = jSONObject.optString("adIconLink");
        if (TextUtils.isEmpty(strOptString)) {
            return true;
        }
        j3Var.setAdIcon(ImageData.newImageData(strOptString));
        j3Var.setAdIconClickLink(jSONObject.optString("adIconClickLink"));
        return true;
    }

    public b3 b(JSONObject jSONObject, z2 z2Var) {
        String id2;
        String str;
        b3 b3VarNewCard = b3.newCard(z2Var);
        b3VarNewCard.setClickArea(z2Var.getClickArea());
        this.d.a(jSONObject, b3VarNewCard);
        if (!jSONObject.has("title")) {
            b3VarNewCard.setImageOnly(true);
        }
        if (TextUtils.isEmpty(b3VarNewCard.getTrackingLink())) {
            id2 = z2Var.getId();
            str = "no tracking link in interstitialAdCard";
        } else {
            if (b3VarNewCard.getImage() != null) {
                b3VarNewCard.setId(jSONObject.optString("cardID", b3VarNewCard.getId()));
                return b3VarNewCard;
            }
            id2 = z2Var.getId();
            str = "no image in interstitialAdCard";
        }
        a("Required field", str, id2);
        return null;
    }
}
