package oa;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f15056e;

    public j(int i10, String str, String str2, a aVar, q qVar) {
        super(i10, str, str2, aVar);
        this.f15056e = qVar;
    }

    @Override // oa.a
    public final JSONObject b() throws JSONException {
        JSONObject jSONObjectB = super.b();
        q qVar = this.f15056e;
        jSONObjectB.put("Response Info", qVar == null ? "null" : qVar.b());
        return jSONObjectB;
    }

    @Override // oa.a
    public final String toString() {
        try {
            return b().toString(2);
        } catch (JSONException unused) {
            return "Error forming toString output.";
        }
    }
}
