package com.my.target;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import com.my.target.common.MyTargetVersion;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i4 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f9236h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f9237i = "https://ad.mail.ru/sdk/log/";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9240c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f9241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f9243g;

    public i4(String str, String str2) {
        this.f9238a = str;
        this.f9239b = str2;
    }

    public static i4 a(String str) {
        return new i4(str, "error");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        String strA = a();
        c9.a("send message to log:\n " + strA);
        if (f9236h) {
            s1.d().a(f9237i, Base64.encodeToString(strA.getBytes(Charset.forName("UTF-8")), 0), context);
        }
    }

    public i4 a(int i10) {
        this.d = i10;
        return this;
    }

    public String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk", "myTarget");
            jSONObject.put("sdkver", MyTargetVersion.VERSION);
            jSONObject.put("os", "Android");
            jSONObject.put("osver", Build.VERSION.RELEASE);
            jSONObject.put("type", this.f9239b);
            jSONObject.put("name", this.f9238a);
            String str = this.f9240c;
            if (str != null) {
                jSONObject.put("message", str);
            }
            int i10 = this.d;
            if (i10 > 0) {
                jSONObject.put("slot", i10);
            }
            String str2 = this.f9241e;
            if (str2 != null) {
                jSONObject.put("url", str2);
            }
            String str3 = this.f9242f;
            if (str3 != null) {
                jSONObject.put("bannerId", str3);
            }
            String str4 = this.f9243g;
            if (str4 != null) {
                jSONObject.put("data", str4);
            }
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public i4 b(String str) {
        this.f9241e = str;
        return this;
    }

    public void b(Context context) {
        z.b(new androidx.appcompat.app.d.a(7, this, context));
    }

    public i4 c(String str) {
        this.f9242f = str;
        return this;
    }

    public i4 d(String str) {
        this.f9243g = str;
        return this;
    }

    public i4 e(String str) {
        this.f9240c = str;
        return this;
    }
}
