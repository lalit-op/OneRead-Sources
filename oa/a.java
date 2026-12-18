package oa;

import org.json.JSONException;
import org.json.JSONObject;
import wa.r2;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15028c;
    public final a d;

    public a(int i10, String str, String str2, a aVar) {
        this.f15026a = i10;
        this.f15027b = str;
        this.f15028c = str2;
        this.d = aVar;
    }

    public final r2 a() {
        a aVar = this.d;
        return new r2(this.f15026a, this.f15027b, this.f15028c, aVar == null ? null : new r2(aVar.f15026a, aVar.f15027b, aVar.f15028c, null, null), null);
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Code", this.f15026a);
        jSONObject.put("Message", this.f15027b);
        jSONObject.put("Domain", this.f15028c);
        a aVar = this.d;
        jSONObject.put("Cause", aVar == null ? "null" : aVar.b());
        return jSONObject;
    }

    public String toString() {
        try {
            return b().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
