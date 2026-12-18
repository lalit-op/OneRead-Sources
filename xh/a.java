package xh;

import android.content.Context;
import android.text.TextUtils;
import ltd.sd.common.core.service.DownloadService;
import org.json.JSONObject;
import tg.e;
import wg.c;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f18814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DownloadService f18815b;

    public a(DownloadService downloadService, Context context) {
        this.f18815b = downloadService;
        this.f18814a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DownloadService downloadService = this.f18815b;
        Context context = this.f18814a;
        try {
            if (c.a(context)) {
                e.f(context).edit().putLong("last_post_time", System.currentTimeMillis()).apply();
                String strB = new wg.a(context).b();
                if (!strB.equals("") && !strB.equals("[]")) {
                    JSONObject jSONObject = new JSONObject(strB);
                    if (jSONObject.optInt("version") < e.f(context).getInt("version", 0)) {
                        downloadService.f14251a.sendEmptyMessage(0);
                        return;
                    }
                    e.f(context).edit().putInt("version", jSONObject.optInt("version")).apply();
                    e.f(context).edit().putInt("update_interval", jSONObject.optInt("update_interval", 5)).apply();
                    String strOptString = jSONObject.optString("textad", "");
                    if (!strOptString.equals("")) {
                        e.f(context).edit().putString("textadCode", strOptString).apply();
                    }
                    String strOptString2 = jSONObject.optString("update", "");
                    if (!strOptString2.equals("")) {
                        e.f(context).edit().putString("updateinfoCode", strOptString2).apply();
                    }
                    String strOptString3 = jSONObject.optString("exitad", "");
                    if (!strOptString3.equals("")) {
                        e.f(context).edit().putString("exitadCode", strOptString3).apply();
                    }
                    e.f(context).edit().putString("self_ads", jSONObject.optString("self_ads", "")).apply();
                    e.f(context).edit().putString("self_spread", jSONObject.optString("self_spread", "")).apply();
                    e.f(context).edit().putString("extends_data", jSONObject.optString("extends_data", "")).apply();
                    String strE = e.e(context);
                    if (!TextUtils.isEmpty(strE)) {
                        wg.b.c().getClass();
                        if (wg.b.d(strE) > 20.0f) {
                            downloadService.getClass();
                            new Thread(new b(downloadService, context)).start();
                            return;
                        }
                    }
                }
                downloadService.f14251a.sendEmptyMessage(0);
                return;
            }
            downloadService.f14251a.sendEmptyMessage(0);
        } catch (Error e4) {
            e = e4;
            downloadService.f14251a.sendEmptyMessage(0);
            e.printStackTrace();
        } catch (Exception e10) {
            e = e10;
            downloadService.f14251a.sendEmptyMessage(0);
            e.printStackTrace();
        }
    }
}
