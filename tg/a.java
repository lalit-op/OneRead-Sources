package tg;

import a.m;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.ads.AdSDKNotificationListener;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f16336g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16337a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16338b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16339c = -1;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16340e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f16341f = true;

    public static synchronized a b() {
        if (f16336g == null) {
            f16336g = new a();
        }
        return f16336g;
    }

    public static void c(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        if (m.x) {
            Log.e("ad_log", str + "-" + str2);
        }
        fd.b.T(context, "ad_android", new String[]{"ad_position", "ad_event"}, new String[]{str, str2});
    }

    public final void a() {
        boolean z10 = this.f16341f;
        this.f16337a = z10 ? 1 : 0;
        this.f16338b = z10 ? 1 : 0;
        this.f16339c = z10 ? 1 : 0;
        this.d = 1;
        this.f16340e = 1;
        String strB = "";
        try {
            strB = d.a().b("ad_analytics", "");
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        if (TextUtils.isEmpty(strB)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strB);
            this.f16337a = jSONObject.optInt("request", this.f16341f ? 1 : 0);
            this.f16338b = jSONObject.optInt("loaded", this.f16341f ? 1 : 0);
            this.f16339c = jSONObject.optInt(AdSDKNotificationListener.IMPRESSION_EVENT, this.f16341f ? 1 : 0);
            this.d = jSONObject.optInt("click", 1);
            this.f16340e = jSONObject.optInt("failed", 1);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }
}
