package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f9197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f9198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9199c;
    public boolean d = true;

    public h3(p pVar, j jVar, Context context) {
        this.f9197a = pVar;
        this.f9198b = jVar;
        this.f9199c = context;
    }

    public static h3 a(p pVar, j jVar, Context context) {
        return new h3(pVar, jVar, context);
    }

    public final ImageData a(JSONObject jSONObject, String str) {
        String strC;
        String strOptString = jSONObject.optString("imageLink");
        if (TextUtils.isEmpty(strOptString)) {
            strC = "InterstitialAdImageBanner no imageLink for image";
        } else {
            int iOptInt = jSONObject.optInt("width");
            int iOptInt2 = jSONObject.optInt("height");
            if (iOptInt > 0 && iOptInt2 > 0) {
                return ImageData.newImageData(strOptString, iOptInt, iOptInt2);
            }
            strC = alldocumentreader.office.viewer.filereader.utils.d.c("InterstitialAdImageBanner  image has wrong dimensions, w = ", iOptInt, ", h = ", iOptInt2);
        }
        a(strC, "Required field", str);
        return null;
    }

    public final void a(String str, String str2, String str3) {
        if (this.d) {
            String str4 = this.f9197a.f9563a;
            i4 i4VarC = i4.a(str2).e(str).a(this.f9198b.getSlotId()).c(str3);
            if (str4 == null) {
                str4 = this.f9197a.f9564b;
            }
            i4VarC.b(str4).b(this.f9199c);
        }
    }

    public boolean a(JSONObject jSONObject, g3 g3Var) {
        ImageData imageDataA;
        ImageData imageDataA2;
        this.d = g3Var.isLogErrors();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("portrait");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("landscape");
        if ((jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) && (jSONArrayOptJSONArray2 == null || jSONArrayOptJSONArray2.length() <= 0)) {
            a("No images in InterstitialAdImageBanner", "Required field", g3Var.getId());
            return false;
        }
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
                if (jSONObjectOptJSONObject != null && (imageDataA2 = a(jSONObjectOptJSONObject, g3Var.getId())) != null) {
                    g3Var.addPortraitImage(imageDataA2);
                }
            }
        }
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i11 = 0; i11 < length2; i11++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i11);
                if (jSONObjectOptJSONObject2 != null && (imageDataA = a(jSONObjectOptJSONObject2, g3Var.getId())) != null) {
                    g3Var.addLandscapeImage(imageDataA);
                }
            }
        }
        return (g3Var.getLandscapeImages().isEmpty() && g3Var.getPortraitImages().isEmpty()) ? false : true;
    }
}
