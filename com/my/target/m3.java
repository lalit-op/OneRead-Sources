package com.my.target;

import android.content.Context;
import com.my.target.common.models.VideoData;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m3 extends m<o3> implements v4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9423a;

    public static m<o3> a() {
        return new m3();
    }

    public static void b(JSONObject jSONObject, p pVar, j jVar, Context context) {
        p pVarA = v.a(pVar, jVar, context).a(jSONObject);
        if (pVarA != null) {
            pVar.a(pVarA);
        }
    }

    public final o3 a(o3 o3Var, f9<VideoData> f9Var, p pVar) {
        if (o3Var == null) {
            o3Var = o3.d();
        }
        k4<VideoData> k4Var = (k4) f9Var.c().get(0);
        j3 j3VarNewBanner = j3.newBanner();
        j3VarNewBanner.setCtaText(k4Var.getCtaText());
        j3VarNewBanner.setVideoBanner(k4Var);
        j3VarNewBanner.setStyle(1);
        j3VarNewBanner.setTrackingLink(k4Var.getTrackingLink());
        j3VarNewBanner.setAdChoices(pVar.a());
        Boolean boolD = pVar.d();
        if (boolD != null) {
            k4Var.setAllowClose(boolD.booleanValue());
        }
        Boolean boolF = pVar.f();
        if (boolF != null) {
            k4Var.setAllowPause(boolF.booleanValue());
        }
        Boolean boolG = pVar.g();
        if (boolG != null) {
            k4Var.setAllowReplay(boolG.booleanValue());
        }
        Boolean boolQ = pVar.q();
        if (boolQ != null) {
            j3VarNewBanner.setDirectLink(boolQ.booleanValue());
        }
        Boolean boolX = pVar.x();
        if (boolX != null) {
            j3VarNewBanner.setOpenInBrowser(boolX.booleanValue());
        }
        float fE = pVar.e();
        if (fE >= 0.0f) {
            k4Var.setAllowCloseDelay(fE);
        }
        Iterator<w8> it = k4Var.getStatHolder().b("click").iterator();
        while (it.hasNext()) {
            j3VarNewBanner.getStatHolder().a(it.next());
        }
        o3Var.a(j3VarNewBanner);
        if (j3VarNewBanner.getOmData() == null) {
            j3VarNewBanner.setOmData(k4Var.getOmData());
        }
        for (z0 z0Var : k4Var.getCompanionBanners()) {
            z2 z2VarFromCompanion = z0Var.getHtmlResource() != null ? e3.fromCompanion(z0Var) : z0Var.getStaticResource() != null ? g3.fromCompanion(z0Var) : null;
            if (z2VarFromCompanion != null) {
                j3VarNewBanner.setEndCard(z2VarFromCompanion);
                break;
            }
        }
        return o3Var;
    }

    public final o3 a(String str, p pVar, j jVar, o3 o3Var) {
        f9<VideoData> f9VarA = f9.a(jVar, pVar);
        f9VarA.c(str);
        return !f9VarA.c().isEmpty() ? a(o3Var, f9VarA, pVar) : o3Var;
    }

    public final o3 a(String str, p pVar, o3 o3Var, j jVar, y4.a aVar, y4 y4Var, List<String> list, Context context) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        o4 o4VarB;
        JSONObject jSONObjectA = m.a(str, aVar, y4Var, list);
        if (jSONObjectA == null) {
            return o3Var;
        }
        if (o3Var == null) {
            o3Var = o3.d();
        }
        this.f9423a = jSONObjectA.optString("mraid.js");
        JSONObject jSONObjectA2 = a(jSONObjectA, jVar.getFormat());
        if (jSONObjectA2 == null) {
            if (jVar.isMediationEnabled() && (jSONObjectOptJSONObject2 = jSONObjectA.optJSONObject("mediation")) != null && (o4VarB = v4.a(this, pVar, jVar, context).b(jSONObjectOptJSONObject2)) != null) {
                o3Var.a(o4VarB);
            }
            return o3Var;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectA2.optJSONArray("banners");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
            if ("additionalData".equals(jSONObjectOptJSONObject.optString("type", ""))) {
                b(jSONObjectOptJSONObject, pVar, jVar, context);
            } else {
                z2 z2VarA = a3.a(pVar, jVar, context).a(jSONObjectOptJSONObject, this.f9423a);
                if (z2VarA != null) {
                    o3Var.a(z2VarA);
                }
            }
        }
        return o3Var;
    }

    @Override // com.my.target.v4.a
    public o a(JSONObject jSONObject, p pVar, j jVar, Context context) {
        z2 z2VarA = a3.a(pVar, jVar, context).a(jSONObject, this.f9423a);
        if (z2VarA == null) {
            return null;
        }
        o3 o3VarD = o3.d();
        o3VarD.a(z2VarA);
        return o3VarD;
    }

    public final JSONObject a(JSONObject jSONObject, String str) {
        if (!"fullscreen".equals(str) && !"rewarded".equals(str)) {
            return jSONObject.optJSONObject(str);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("fullscreen");
        return jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject : jSONObject.optJSONObject("rewarded");
    }

    @Override // com.my.target.m
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o3 a(String str, p pVar, o3 o3Var, j jVar, y4.a aVar, y4 y4Var, List<String> list, Context context) {
        return m.isVast(str) ? a(str, pVar, jVar, o3Var) : a(str, pVar, o3Var, jVar, aVar, y4Var, list, context);
    }
}
