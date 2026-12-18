package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f9464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9466c;
    public final w0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9467e = true;

    public m8(p pVar, j jVar, Context context) {
        this.f9464a = pVar;
        this.f9465b = jVar;
        this.f9466c = context;
        this.d = w0.a(pVar, jVar, context);
    }

    public static m8 a(p pVar, j jVar, Context context) {
        return new m8(pVar, jVar, context);
    }

    public final void a(String str, String str2, String str3) {
        if (this.f9467e) {
            String str4 = this.f9464a.f9563a;
            i4 i4VarC = i4.a(str).e(str2).a(this.f9465b.getSlotId()).c(str3);
            if (str4 == null) {
                str4 = this.f9464a.f9564b;
            }
            i4VarC.b(str4).b(this.f9466c);
        }
    }

    public boolean a(JSONObject jSONObject, l8 l8Var, String str) {
        this.d.a(jSONObject, l8Var);
        this.f9467e = l8Var.isLogErrors();
        if (!"html".equals(l8Var.getType())) {
            c9.a("StandardAdBannerParser: Standard banner with unsupported type " + l8Var.getType());
            return false;
        }
        if (jSONObject.has("timeout")) {
            int iOptInt = jSONObject.optInt("timeout");
            if (iOptInt >= 5) {
                l8Var.setTimeout(iOptInt);
            } else {
                a("Required field", alldocumentreader.office.viewer.filereader.utils.d.b("Wrong banner timeout: ", iOptInt), l8Var.getId());
            }
        }
        String strA = w0.a(jSONObject);
        if (TextUtils.isEmpty(strA)) {
            a("Required field", "Banner has no source field", l8Var.getId());
            return false;
        }
        if (!TextUtils.isEmpty(str)) {
            l8Var.setMraidJs(str);
            String strA2 = w0.a(str, strA);
            if (strA2 != null) {
                l8Var.setSource(strA2);
                l8Var.setType("mraid");
                strA = strA2;
            }
        }
        if (l8Var.getOmData() != null) {
            strA = u6.a(strA);
        }
        l8Var.setSource(strA);
        return true;
    }
}
