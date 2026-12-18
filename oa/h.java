package oa;

import org.json.JSONException;
import org.json.JSONObject;
import wa.i4;
import wa.r2;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i4 f15054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15055b;

    public h(i4 i4Var) {
        this.f15054a = i4Var;
        r2 r2Var = i4Var.f17694c;
        this.f15055b = r2Var == null ? null : r2Var.s();
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        i4 i4Var = this.f15054a;
        jSONObject.put("Adapter", i4Var.f17692a);
        jSONObject.put("Latency", i4Var.f17693b);
        String str = i4Var.f17695e;
        if (str == null) {
            jSONObject.put("Ad Source Name", "null");
        } else {
            jSONObject.put("Ad Source Name", str);
        }
        String str2 = i4Var.f17696f;
        if (str2 == null) {
            jSONObject.put("Ad Source ID", "null");
        } else {
            jSONObject.put("Ad Source ID", str2);
        }
        String str3 = i4Var.f17697g;
        if (str3 == null) {
            jSONObject.put("Ad Source Instance Name", "null");
        } else {
            jSONObject.put("Ad Source Instance Name", str3);
        }
        String str4 = i4Var.f17698h;
        if (str4 == null) {
            jSONObject.put("Ad Source Instance ID", "null");
        } else {
            jSONObject.put("Ad Source Instance ID", str4);
        }
        JSONObject jSONObject2 = new JSONObject();
        for (String str5 : i4Var.d.keySet()) {
            jSONObject2.put(str5, i4Var.d.get(str5));
        }
        jSONObject.put("Credentials", jSONObject2);
        a aVar = this.f15055b;
        if (aVar == null) {
            jSONObject.put("Ad Error", "null");
        } else {
            jSONObject.put("Ad Error", aVar.b());
        }
        return jSONObject;
    }

    public final String toString() {
        try {
            return a().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
