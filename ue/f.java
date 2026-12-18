package ue;

import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Date f16753g = new Date(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f16754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JSONObject f16755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Date f16756c;
    public final JSONArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JSONObject f16757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16758f;

    public f(JSONObject jSONObject, Date date, JSONArray jSONArray, JSONObject jSONObject2, long j10) throws JSONException {
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("configs_key", jSONObject);
        jSONObject3.put("fetch_time_key", date.getTime());
        jSONObject3.put("abt_experiments_key", jSONArray);
        jSONObject3.put("personalization_metadata_key", jSONObject2);
        jSONObject3.put("template_version_number_key", j10);
        this.f16755b = jSONObject;
        this.f16756c = date;
        this.d = jSONArray;
        this.f16757e = jSONObject2;
        this.f16758f = j10;
        this.f16754a = jSONObject3;
    }

    public static f a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("personalization_metadata_key");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        return new f(jSONObject.getJSONObject("configs_key"), new Date(jSONObject.getLong("fetch_time_key")), jSONObject.getJSONArray("abt_experiments_key"), jSONObjectOptJSONObject, jSONObject.optLong("template_version_number_key"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            return this.f16754a.toString().equals(((f) obj).toString());
        }
        return false;
    }

    public final int hashCode() {
        return this.f16754a.hashCode();
    }

    public final String toString() {
        return this.f16754a.toString();
    }
}
