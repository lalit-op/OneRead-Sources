package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.ads.mediation.mytarget.MyTargetNativeAdapter;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f9943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9945c;
    public final z8 d;

    public v(p pVar, j jVar, Context context) {
        this.f9943a = pVar;
        this.f9944b = jVar;
        this.f9945c = context;
        this.d = z8.a(pVar, jVar, context);
    }

    public static v a(p pVar, j jVar, Context context) {
        return new v(pVar, jVar, context);
    }

    public p a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        w8 w8VarA;
        int iB = this.f9943a.B();
        Boolean boolValueOf = null;
        if (iB >= 5) {
            c9.a("AdditionalDataParser: Got additional data, but max redirects limit exceeded");
            return null;
        }
        int iOptInt = jSONObject.optInt(FacebookMediationAdapter.KEY_ID, this.f9943a.s());
        String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString)) {
            a("Required field", "No url in additionalData Id = " + iOptInt);
            return null;
        }
        p pVarB = p.b(strOptString);
        pVarB.e(iB + 1);
        pVarB.c(iOptInt);
        pVarB.b(jSONObject.optBoolean("doAfter", pVarB.F()));
        pVarB.b(jSONObject.optInt("doOnEmptyResponseFromId", pVarB.r()));
        pVarB.c(jSONObject.optBoolean("isMidrollPoint", pVarB.H()));
        float fE = this.f9943a.e();
        if (fE < 0.0f) {
            fE = (float) jSONObject.optDouble("allowCloseDelay", pVarB.e());
        }
        pVarB.a(fE);
        Boolean boolD = this.f9943a.d();
        if (boolD == null) {
            boolD = jSONObject.has("allowClose") ? Boolean.valueOf(jSONObject.optBoolean("allowClose")) : null;
        }
        pVarB.b(boolD);
        Boolean boolF = this.f9943a.f();
        if (boolF == null) {
            boolF = jSONObject.has("hasPause") ? Boolean.valueOf(jSONObject.optBoolean("hasPause")) : null;
        }
        pVarB.c(boolF);
        Boolean boolH = this.f9943a.h();
        if (boolH == null) {
            boolH = jSONObject.has("allowSeek") ? Boolean.valueOf(jSONObject.optBoolean("allowSeek")) : null;
        }
        pVarB.e(boolH);
        Boolean boolI = this.f9943a.i();
        if (boolI == null) {
            boolI = jSONObject.has("allowSkip") ? Boolean.valueOf(jSONObject.optBoolean("allowSkip")) : null;
        }
        pVarB.f(boolI);
        Boolean boolJ = this.f9943a.j();
        if (boolJ == null) {
            boolJ = jSONObject.has("allowTrackChange") ? Boolean.valueOf(jSONObject.optBoolean("allowTrackChange")) : null;
        }
        pVarB.g(boolJ);
        Boolean boolX = this.f9943a.x();
        if (boolX == null) {
            boolX = jSONObject.has("openInBrowser") ? Boolean.valueOf(jSONObject.optBoolean("openInBrowser")) : null;
        }
        pVarB.l(boolX);
        Boolean boolQ = this.f9943a.q();
        if (boolQ == null) {
            boolQ = jSONObject.has("directLink") ? Boolean.valueOf(jSONObject.optBoolean("directLink")) : null;
        }
        pVarB.j(boolQ);
        Boolean boolG = this.f9943a.g();
        if (boolG == null) {
            boolG = jSONObject.has("allowReplay") ? Boolean.valueOf(jSONObject.optBoolean("allowReplay")) : null;
        }
        pVarB.d(boolG);
        Boolean boolC = this.f9943a.c();
        if (boolC == null) {
            boolC = jSONObject.has("allowBackButton") ? Boolean.valueOf(jSONObject.optBoolean("allowBackButton")) : null;
        }
        pVarB.a(boolC);
        Boolean boolK = this.f9943a.k();
        if (boolK == null) {
            boolK = jSONObject.has("automute") ? Boolean.valueOf(jSONObject.optBoolean("automute")) : null;
        }
        pVarB.h(boolK);
        Boolean boolL = this.f9943a.l();
        if (boolL == null) {
            boolL = jSONObject.has("autoplay") ? Boolean.valueOf(jSONObject.optBoolean("autoplay")) : null;
        }
        pVarB.i(boolL);
        int iC = this.f9943a.C();
        if (iC < 0) {
            iC = jSONObject.optInt("style", pVarB.C());
        }
        pVarB.f(iC);
        int iN = this.f9943a.n();
        if (iN < 0) {
            iN = jSONObject.optInt("clickArea", pVarB.n());
        }
        pVarB.a(iN);
        Boolean boolG2 = this.f9943a.G();
        if (boolG2 != null) {
            boolValueOf = boolG2;
        } else if (jSONObject.has("logErrors")) {
            boolValueOf = Boolean.valueOf(jSONObject.optBoolean("logErrors"));
        }
        pVarB.k(boolValueOf);
        float fY = this.f9943a.y();
        if (fY < 0.0f && jSONObject.has("point")) {
            fY = (float) jSONObject.optDouble("point");
            if (fY < 0.0f) {
                a("Bad value", "Wrong value -1.0 for point in additionalData object");
                fY = -1.0f;
            }
        }
        pVarB.b(fY);
        float fZ = this.f9943a.z();
        if (fZ < 0.0f && jSONObject.has("pointP")) {
            fZ = (float) jSONObject.optDouble("pointP");
            if (fZ < 0.0f || fZ > 100.0f) {
                a("Bad value", "Wrong value -1.0 for pointP in additionalData object");
                fZ = -1.0f;
            }
        }
        pVarB.c(fZ);
        pVarB.a(this.f9943a.t());
        pVarB.a(a(this.f9943a.v(), jSONObject.optJSONObject("omdata")));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("serviceStatistics");
        if (jSONArrayOptJSONArray != null) {
            for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject2 != null && (w8VarA = this.d.a(jSONObjectOptJSONObject2, -1.0f)) != null) {
                    pVarB.a(w8VarA);
                }
            }
        }
        this.d.a(pVarB.m(), jSONObject, String.valueOf(pVarB.s()), -1.0f);
        c cVarA = this.f9943a.a();
        if (cVarA == null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("adChoices")) != null) {
            cVarA = h.a().a(jSONObjectOptJSONObject, null, pVarB.f9563a, this.f9944b.getSlotId(), boolValueOf != null ? boolValueOf.booleanValue() : true, this.f9945c);
        }
        pVarB.a(cVarA);
        String strB = this.f9943a.b();
        if (strB == null && jSONObject.has(MyTargetNativeAdapter.EXTRA_KEY_ADVERTISING_LABEL)) {
            strB = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_ADVERTISING_LABEL);
        }
        pVarB.c(strB);
        return pVarB;
    }

    public final s6 a(s6 s6Var, JSONObject jSONObject) {
        return jSONObject == null ? s6Var : t6.a(this.f9944b, this.f9943a.f9564b, true, this.f9945c).a(s6Var, jSONObject);
    }

    public final void a(String str, String str2) {
        String str3 = this.f9943a.f9563a;
        i4 i4VarA = i4.a(str).e(str2).a(this.f9944b.getSlotId());
        if (str3 == null) {
            str3 = this.f9943a.f9564b;
        }
        i4VarA.b(str3).b(this.f9945c);
    }
}
