package com.my.target;

import android.content.Context;
import android.os.Build;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class u1 extends t1<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9915f;

    public static u1 d() {
        return new u1();
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.String] */
    public final String a(HttpURLConnection httpURLConnection) {
        if (this.f9915f <= 10) {
            try {
                ?? string = httpURLConnection.getURL().toURI().resolve(new URI(httpURLConnection.getHeaderField("Location"))).toString();
                boolean z10 = Build.VERSION.SDK_INT < 28 || e9.c(string);
                if (!e9.d(string) && z10) {
                    return string;
                }
                this.d = string;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str, Context context) {
        HttpURLConnection httpURLConnection;
        this.d = str;
        c9.a("HttpStatRequest: Send stat request - " + str);
        h5 h5VarA = h5.a(context);
        String strA = null;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(Constants.CP_MAC_ROMAN);
                httpURLConnection.setConnectTimeout(Constants.CP_MAC_ROMAN);
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.addRequestProperty("User-Agent", System.getProperty("http.agent"));
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setRequestProperty("connection", "close");
                h5VarA.b(httpURLConnection);
                this.f9866c = httpURLConnection.getResponseCode();
                InputStream inputStream = httpURLConnection.getInputStream();
                if (inputStream != null) {
                    inputStream.close();
                }
                int i10 = this.f9866c;
                if (i10 == 200 || i10 == 204 || i10 == 404 || i10 == 403) {
                    h5VarA.a(httpURLConnection);
                } else if (i10 == 302 || i10 == 301 || i10 == 303) {
                    this.f9915f++;
                    strA = a(httpURLConnection);
                }
            } catch (Throwable th2) {
                th = th2;
                this.f9864a = false;
                this.f9867e = th.getMessage();
                c9.a("HttpStatRequest: Stat request error - " + this.f9867e);
            }
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection = null;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        if (strA != null) {
            c9.a("HttpStatRequest: Redirected to - ".concat(strA));
            a(strA, context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.my.target.t1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String a(String str, String str2, Map<String, String> map, Context context) {
        this.f9915f = 0;
        a(str, context);
        return (String) this.d;
    }
}
