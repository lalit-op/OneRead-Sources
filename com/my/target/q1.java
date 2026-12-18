package com.my.target;

import android.content.Context;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class q1 extends t1<String> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f9672f = StandardCharsets.UTF_8;

    public static q1 d() {
        return new q1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14, types: [T, java.lang.String] */
    @Override // com.my.target.t1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String a(String str, String str2, Map<String, String> map, Context context) {
        HttpURLConnection httpURLConnection;
        String str3;
        HttpURLConnection httpURLConnection2 = null;
        try {
            c9.a("HttpAdRequest: Send ad request - " + str);
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setReadTimeout(Constants.CP_MAC_ROMAN);
                httpURLConnection.setConnectTimeout(Constants.CP_MAC_ROMAN);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("connection", "close");
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                if (str2 != null) {
                    str3 = "body - " + str2;
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-mtrgdata-v1");
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(str2.getBytes());
                        outputStream.close();
                    } catch (Throwable th2) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } else {
                    str3 = "url - " + str;
                    httpURLConnection.connect();
                }
                c9.a("HttpAdRequest: Send ad request, " + str3);
                int responseCode = httpURLConnection.getResponseCode();
                this.f9866c = responseCode;
                if (responseCode == 200) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), f9672f));
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                            th = th;
                            httpURLConnection2 = httpURLConnection;
                            this.f9864a = false;
                            this.f9867e = th.getMessage();
                            c9.a("HttpAdRequest: Ad request error - " + this.f9867e);
                            httpURLConnection = httpURLConnection2;
                        }
                        this.d = sb2.toString();
                        bufferedReader.close();
                    } catch (Throwable th4) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                } else if (responseCode != 204) {
                    this.f9864a = false;
                    this.f9867e = "Ad request error - response code " + this.f9866c;
                    c9.a("HttpAdRequest: " + this.f9867e);
                }
            } catch (Throwable th6) {
                th = th6;
                httpURLConnection2 = httpURLConnection;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        return (String) this.d;
    }
}
