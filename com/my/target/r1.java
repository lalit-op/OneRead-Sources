package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class r1 extends t1<Bitmap> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f9738f;

    public r1(boolean z10) {
        this.f9738f = z10;
    }

    public static r1 d() {
        return new r1(true);
    }

    public static r1 e() {
        return new r1(false);
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [T, android.graphics.Bitmap] */
    public final void a(e1 e1Var, InputStream inputStream, String str) {
        File fileA = e1Var.a(inputStream, str);
        if (fileA != null) {
            if (this.f9738f) {
                return;
            }
            this.d = BitmapFactory.decodeFile(fileA.getAbsolutePath());
        } else {
            this.f9864a = false;
            this.f9867e = "Image request error - can't save image to disk cache";
            c9.a("HttpImageRequest: Load in cache error - " + this.f9867e);
        }
    }

    public final void a(e1 e1Var, String str) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            c9.a("HttpImageRequest: Send image request - " + str);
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
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (e1Var != null) {
                        a(e1Var, inputStream, str);
                    } else {
                        a(inputStream);
                    }
                } else {
                    this.f9864a = false;
                    this.f9867e = "Image request error - response code " + this.f9866c;
                    c9.a("HttpImageRequest: " + this.f9867e);
                }
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                this.f9864a = false;
                this.f9867e = th.getMessage();
                c9.a("HttpImageRequest: Image request error - " + this.f9867e);
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, android.graphics.Bitmap] */
    public final void a(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 8192);
        this.d = BitmapFactory.decodeStream(bufferedInputStream);
        try {
            bufferedInputStream.close();
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("HttpImageRequest: Load in memory error - "));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, android.graphics.Bitmap] */
    @Override // com.my.target.t1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap a(String str, String str2, Map<String, String> map, Context context) {
        e1 e1VarA = e1.a(context);
        if (e1VarA == null) {
            c9.a("HttpImageRequest: Unable to open disk cache and get image - " + str);
            if (this.f9738f) {
                this.f9864a = false;
                this.f9867e = "Image request (caching only) error - can't cache image";
                c9.a("HttpImageRequest: " + this.f9867e);
                return null;
            }
        } else if (!this.f9738f) {
            ?? A = e1VarA.a(str);
            this.d = A;
            if (A != 0) {
                this.f9865b = true;
                return A;
            }
        } else if (e1VarA.b(str) != null) {
            c9.a("HttpImageRequest: Image request (caching only) - image already cached");
            this.f9865b = true;
            return null;
        }
        a(e1VarA, str);
        return (Bitmap) this.d;
    }
}
