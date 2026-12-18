package com.my.target;

import android.content.Context;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends t1<String> {
    public static v1 d() {
        return new v1();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00bc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v18, types: [T, java.lang.String] */
    @Override // com.my.target.t1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String a(String str, String str2, Map<String, String> map, Context context) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb2;
        e1 e1VarA = e1.a(context);
        HttpURLConnection httpURLConnection2 = null;
        if (e1VarA == null) {
            c9.a("HttpVideoRequest: Unable to open disk cache and load/save video " + str);
            this.f9864a = false;
            return null;
        }
        ?? C = e1VarA.c(str);
        this.d = C;
        if (C != 0) {
            this.f9865b = true;
            return C;
        }
        try {
            c9.a("HttpVideoRequest: Send video request - " + str);
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(Constants.CP_MAC_ROMAN);
                httpURLConnection.setConnectTimeout(Constants.CP_MAC_ROMAN);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("connection", "close");
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                this.f9866c = responseCode;
                if (responseCode == 200) {
                    File fileB = e1VarA.b(httpURLConnection.getInputStream(), str);
                    if (fileB != null) {
                        this.d = fileB.getAbsolutePath();
                    } else {
                        this.f9864a = false;
                        this.f9867e = "Video request error - can't save video to disk cache";
                        sb2 = new StringBuilder("HttpVideoRequest: ");
                        sb2.append(this.f9867e);
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return (String) this.d;
                }
                this.f9864a = false;
                this.f9867e = "Video request error - response code " + this.f9866c;
                sb2 = new StringBuilder("HttpVideoRequest: ");
                sb2.append(this.f9867e);
                c9.a(sb2.toString());
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                this.f9864a = false;
                this.f9867e = th.getMessage();
                c9.a("HttpVideoRequest: Video request error - " + this.f9867e);
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        return (String) this.d;
    }
}
