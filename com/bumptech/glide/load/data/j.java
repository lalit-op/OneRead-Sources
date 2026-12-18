package com.bumptech.glide.load.data;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements d<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g7.f f5394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HttpURLConnection f5396c;
    public InputStream d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f5397e;

    public static class a {
    }

    static {
        new a();
    }

    public j(g7.f fVar, int i10) {
        this.f5394a = fVar;
        this.f5395b = i10;
    }

    public static int c(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e4) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e4);
            return -1;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
        InputStream inputStream = this.d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f5396c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f5396c = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        this.f5397e = true;
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return DataSource.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, d.a<? super InputStream> aVar) {
        StringBuilder sb2;
        g7.f fVar = this.f5394a;
        int i10 = w7.f.f17566b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            aVar.f(f(fVar.d(), 0, null, fVar.f11493b.a()));
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb2 = new StringBuilder("Finished http url fetcher fetch in ");
                sb2.append(w7.f.a(jElapsedRealtimeNanos));
                String string = sb2.toString();
            }
        } catch (IOException e4) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e4);
            }
            aVar.c(e4);
            if (!Log.isLoggable("HttpUrlFetcher", 2)) {
            } else {
                sb2 = new StringBuilder("Finished http url fetcher fetch in ");
            }
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + w7.f.a(jElapsedRealtimeNanos));
            }
        }
    }

    public final InputStream f(URL url, int i10, URL url2, Map<String, String> map) throws HttpException {
        InputStream inputStream;
        if (i10 >= 5) {
            throw new HttpException("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new HttpException("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
            }
            int i11 = this.f5395b;
            httpURLConnection.setConnectTimeout(i11);
            httpURLConnection.setReadTimeout(i11);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f5396c = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.d = this.f5396c.getInputStream();
                if (this.f5397e) {
                    return null;
                }
                int iC = c(this.f5396c);
                int i12 = iC / 100;
                if (i12 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f5396c;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            inputStream = new w7.c(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            inputStream = httpURLConnection2.getInputStream();
                        }
                        this.d = inputStream;
                        return inputStream;
                    } catch (IOException e4) {
                        throw new HttpException("Failed to obtain InputStream", c(httpURLConnection2), e4);
                    }
                }
                if (!(i12 == 3)) {
                    if (iC == -1) {
                        throw new HttpException(iC);
                    }
                    try {
                        throw new HttpException(this.f5396c.getResponseMessage(), iC);
                    } catch (IOException e10) {
                        throw new HttpException("Failed to get a response message", iC, e10);
                    }
                }
                String headerField = this.f5396c.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new HttpException("Received empty or null redirect url", iC);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    b();
                    return f(url3, i10 + 1, url, map);
                } catch (MalformedURLException e11) {
                    throw new HttpException(a.a.d("Bad redirect url: ", headerField), iC, e11);
                }
            } catch (IOException e12) {
                throw new HttpException("Failed to connect or obtain data", c(this.f5396c), e12);
            }
        } catch (IOException e13) {
            throw new HttpException("URL.openConnection threw", 0, e13);
        }
    }
}
