package de;

import kotlinx.coroutines.u;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements d {
    public static b.C0103b b(JSONObject jSONObject) {
        return new b.C0103b(jSONObject.optInt("max_custom_exception_events", 8));
    }

    @Override // de.d
    public final b a(u uVar, JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int iOptInt = jSONObject.optInt("cache_duration", 3600);
        double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int iOptInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        b.C0103b c0103bB = b(jSONObject.has("session") ? jSONObject.getJSONObject("session") : new JSONObject());
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        b.a aVar = new b.a(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j10 = iOptInt;
        if (jSONObject.has("expires_at")) {
            jCurrentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            uVar.getClass();
            jCurrentTimeMillis = (j10 * 1000) + System.currentTimeMillis();
        }
        return new b(jCurrentTimeMillis, c0103bB, aVar, dOptDouble, dOptDouble2, iOptInt2);
    }
}
