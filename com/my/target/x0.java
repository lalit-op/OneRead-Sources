package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f10008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f10009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f10010c;
    public final w0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10011e = true;

    public x0(p pVar, j jVar, Context context) {
        this.f10008a = pVar;
        this.f10009b = jVar;
        this.f10010c = context;
        this.d = w0.a(pVar, jVar, context);
    }

    public z0 a(JSONObject jSONObject, String str) {
        z0 z0VarNewBanner = z0.newBanner();
        this.d.a(jSONObject, z0VarNewBanner);
        if (z0VarNewBanner.getWidth() == 0 || z0VarNewBanner.getHeight() == 0) {
            a("Required field", "Unable to add companion banner with width " + z0VarNewBanner.getWidth() + " and height " + z0VarNewBanner.getHeight(), str);
            return null;
        }
        z0VarNewBanner.setAssetWidth(jSONObject.optInt("assetWidth"));
        z0VarNewBanner.setAssetHeight(jSONObject.optInt("assetHeight"));
        z0VarNewBanner.setExpandedWidth(jSONObject.optInt("expandedWidth"));
        z0VarNewBanner.setExpandedHeight(jSONObject.optInt("expandedHeight"));
        z0VarNewBanner.setStaticResource(jSONObject.optString("staticResource"));
        z0VarNewBanner.setIframeResource(jSONObject.optString("iframeResource"));
        z0VarNewBanner.setHtmlResource(jSONObject.optString("htmlResource"));
        z0VarNewBanner.setApiFramework(jSONObject.optString("apiFramework"));
        z0VarNewBanner.setAdSlotID(jSONObject.optString("adSlotID"));
        String strOptString = jSONObject.optString("required");
        if (!TextUtils.isEmpty(strOptString)) {
            if ("all".equals(strOptString) || "any".equals(strOptString) || "none".equals(strOptString)) {
                z0VarNewBanner.setRequired(strOptString);
            } else {
                a("Bad value", "Wrong companion required attribute:" + strOptString, str);
            }
        }
        return z0VarNewBanner;
    }

    public void a(String str, String str2, String str3) {
        if (this.f10011e) {
            String str4 = this.f10008a.f9563a;
            i4 i4VarC = i4.a(str).e(str2).a(this.f10009b.getSlotId()).c(str3);
            if (str4 == null) {
                str4 = this.f10008a.f9564b;
            }
            i4VarC.b(str4).b(this.f10010c);
        }
    }

    public void a(JSONObject jSONObject, k4<? extends l4<String>> k4Var) {
        b(jSONObject, k4Var);
        Boolean boolD = this.f10008a.d();
        k4Var.setAllowClose(boolD != null ? boolD.booleanValue() : jSONObject.optBoolean("allowClose", k4Var.isAllowClose()));
        Boolean boolF = this.f10008a.f();
        k4Var.setAllowPause(boolF != null ? boolF.booleanValue() : jSONObject.optBoolean("hasPause", k4Var.isAllowPause()));
        Boolean boolG = this.f10008a.g();
        k4Var.setAllowReplay(boolG != null ? boolG.booleanValue() : jSONObject.optBoolean("allowReplay", k4Var.isAllowReplay()));
        float fE = this.f10008a.e();
        if (fE < 0.0f) {
            fE = (float) jSONObject.optDouble("allowCloseDelay", k4Var.getAllowCloseDelay());
        }
        k4Var.setAllowCloseDelay(fE);
    }

    public void b(JSONObject jSONObject, k4<? extends l4<String>> k4Var) {
        float fY = this.f10008a.y();
        if (fY < 0.0f && jSONObject.has("point")) {
            fY = (float) jSONObject.optDouble("point");
            if (fY < 0.0f) {
                a("Bad value", "Wrong value " + fY + " for point", k4Var.getId());
            }
        }
        float fZ = this.f10008a.z();
        if (fZ < 0.0f && jSONObject.has("pointP")) {
            fZ = (float) jSONObject.optDouble("pointP");
            if (fZ < 0.0f) {
                a("Bad value", "Wrong value " + fZ + " for pointP", k4Var.getId());
            }
        }
        if (fY < 0.0f && fZ < 0.0f) {
            fY = -1.0f;
            fZ = -1.0f;
        }
        k4Var.setPoint(fY);
        k4Var.setPointP(fZ);
    }

    public void c(JSONObject jSONObject, k4<? extends l4<String>> k4Var) {
        z0 z0VarA;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("companionAds");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null && (z0VarA = a(jSONObjectOptJSONObject, k4Var.getId())) != null) {
                k4Var.addCompanion(z0VarA);
            }
        }
    }

    public boolean d(JSONObject jSONObject, k4<? extends l4<String>> k4Var) {
        this.d.a(jSONObject, k4Var);
        this.f10011e = k4Var.isLogErrors();
        if (!"statistics".equals(k4Var.getType())) {
            return false;
        }
        b(jSONObject, k4Var);
        return true;
    }
}
