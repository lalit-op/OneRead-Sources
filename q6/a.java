package q6;

import a.m;
import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import java.util.LinkedHashMap;
import ltd.sd.common.core.service.DownloadService;
import org.json.JSONObject;
import tg.d;
import tg.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends b.a {
    public a() {
        new LinkedHashMap();
    }

    public abstract void O();

    /* JADX WARN: Code duplicated, block: B:45:0x0124 A[Catch: all -> 0x015a, TryCatch #2 {all -> 0x015a, blocks: (B:34:0x00ec, B:36:0x00f7, B:41:0x010b, B:45:0x0124, B:50:0x0130, B:52:0x0142), top: B:64:0x00ec }] */
    @Override // b.a, f8.a, b0.g, androidx.fragment.app.e, androidx.activity.ComponentActivity, d4.g, android.app.Activity
    public void onCreate(Bundle bundle) {
        boolean z10;
        int i10;
        int i11;
        boolean z11;
        String strT = fd.b.t("GnQacBY6dS8xZFZzOm0YbFZkV3MqZyMuCnQILzVsOl8Wbw11CGU0dA9yHWE3ZXI=", "flTVLnfa");
        O();
        Context applicationContext = getApplicationContext();
        m.x = false;
        d dVar = m.f40y;
        if (!strT.equals("")) {
            e.f(applicationContext).edit().putString("server_url", strT).apply();
        }
        e.f(applicationContext).edit().putInt("request_version", 2).apply();
        PackageInfo packageInfo = null;
        e.f(applicationContext).edit().putString("extends_request_data", null).apply();
        try {
            if (e.f(applicationContext).getInt("app_version_code", 0) != 0) {
                e.f(applicationContext).edit().putInt("app_version_code", 0).apply();
                z10 = true;
            } else {
                z10 = false;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            if (System.currentTimeMillis() - ((((long) e.f(applicationContext).getInt("update_interval", 5)) * 86400000) + e.f(applicationContext).getLong("last_post_time", 0L)) > 0 || z10) {
                applicationContext.startService(new Intent(applicationContext, (Class<?>) DownloadService.class));
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        if (applicationContext.getResources().getInteger(R.integer.build_time) == 0) {
            throw new IllegalArgumentException("Please set build_time in app build.gradle.");
        }
        int i12 = e.f(this).getInt("update_later_count", 0);
        if (i12 == 0 || i12 == 6) {
            String string = e.f(this).getString("updateinfoCode", "");
            if (string != null && !string.equals("")) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    if (Build.VERSION.SDK_INT < 30) {
                        String string2 = jSONObject.getString("package");
                        try {
                            packageInfo = getPackageManager().getPackageInfo(string2, 8192);
                        } catch (Throwable unused) {
                        }
                        if (packageInfo == null) {
                            Log.e("AppUtils", "No:" + string2);
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (!z11) {
                            i10 = jSONObject.getInt("type");
                            if ((i10 != 1 || i10 == 3) && (i11 = jSONObject.getInt("update_ver")) > e.f(this).getInt("update_version", 0)) {
                                ug.a.a(this, jSONObject.optString("url_market"), jSONObject.optString("title"), jSONObject.optString("info"), i11, false);
                            }
                        }
                    } else {
                        i10 = jSONObject.getInt("type");
                        if (i10 != 1) {
                            ug.a.a(this, jSONObject.optString("url_market"), jSONObject.optString("title"), jSONObject.optString("info"), i11, false);
                        } else {
                            ug.a.a(this, jSONObject.optString("url_market"), jSONObject.optString("title"), jSONObject.optString("info"), i11, false);
                        }
                    }
                } catch (Throwable th3) {
                    fd.b.C().getClass();
                    fd.b.Q(th3);
                }
            }
        } else if (i12 < 7) {
            e.g(this, i12 + 1);
        }
        super.onCreate(bundle);
    }
}
