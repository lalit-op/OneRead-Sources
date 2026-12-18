package com.google.firebase.remoteconfig.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import fd.e;
import fd.f;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ne.d;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int[] f8567p = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Pattern f8568q = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set<te.c> f8569a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8571c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ScheduledExecutorService f8573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConfigFetchHandler f8574g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f8575h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f8576i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ue.e f8577j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f8578k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.google.firebase.remoteconfig.internal.b f8582o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8570b = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Random f8580m = new Random();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final qb.e f8581n = qb.e.f15528a;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f8579l = "firebase";
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8572e = false;

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Code duplicated, block: B:67:0x0136  */
        /* JADX WARN: Code duplicated, block: B:69:0x0139  */
        /* JADX WARN: Code duplicated, block: B:77:0x0179  */
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            boolean z10;
            FirebaseRemoteConfigServerException firebaseRemoteConfigServerException;
            c cVar = c.this;
            if (cVar.a()) {
                com.google.firebase.remoteconfig.internal.b.C0092b c0092bB = cVar.f8582o.b();
                cVar.f8581n.getClass();
                if (!new Date(System.currentTimeMillis()).before(c0092bB.f8566b)) {
                    cVar.i(true);
                    HttpURLConnection httpURLConnection = null;
                    Integer num = null;
                    httpURLConnection = null;
                    try {
                        HttpURLConnection httpURLConnectionC = cVar.c();
                        try {
                            Integer numValueOf = Integer.valueOf(httpURLConnectionC.getResponseCode());
                            if (numValueOf.intValue() == 200) {
                                synchronized (cVar) {
                                    cVar.f8571c = 8;
                                }
                                cVar.f8582o.e(0, com.google.firebase.remoteconfig.internal.b.f8559f);
                                cVar.j(httpURLConnectionC).c();
                            }
                            c.b(httpURLConnectionC);
                            cVar.i(false);
                            boolean zD = c.d(numValueOf.intValue());
                            if (zD) {
                                cVar.f8581n.getClass();
                                cVar.k(new Date(System.currentTimeMillis()));
                            }
                            if (!zD && numValueOf.intValue() != 200) {
                                String strF = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                                if (numValueOf.intValue() == 403) {
                                    strF = c.f(httpURLConnectionC.getErrorStream());
                                }
                                firebaseRemoteConfigServerException = new FirebaseRemoteConfigServerException(numValueOf.intValue(), strF, FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR);
                                cVar.g(firebaseRemoteConfigServerException);
                                return;
                            }
                        } catch (IOException e4) {
                            e = e4;
                            httpURLConnection = httpURLConnectionC;
                            try {
                                Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                                c.b(httpURLConnection);
                                cVar.i(false);
                                boolean z11 = httpURLConnection == 0 || c.d(httpURLConnection.intValue());
                                if (z11) {
                                    cVar.f8581n.getClass();
                                    cVar.k(new Date(System.currentTimeMillis()));
                                }
                                if (!z11 && httpURLConnection.intValue() != 200) {
                                    String strF2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", httpURLConnection);
                                    if (httpURLConnection.intValue() == 403) {
                                        strF2 = c.f(httpURLConnection.getErrorStream());
                                    }
                                    firebaseRemoteConfigServerException = new FirebaseRemoteConfigServerException(httpURLConnection.intValue(), strF2, FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR);
                                }
                                cVar.h();
                            } catch (Throwable th2) {
                                th = th2;
                                c.b(httpURLConnection);
                                cVar.i(false);
                                if (num != null || c.d(num.intValue())) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    cVar.f8581n.getClass();
                                    cVar.k(new Date(System.currentTimeMillis()));
                                }
                                if (!z10 || num.intValue() == 200) {
                                    cVar.h();
                                } else {
                                    String strF3 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", num);
                                    if (num.intValue() == 403) {
                                        strF3 = c.f(httpURLConnection.getErrorStream());
                                    }
                                    cVar.g(new FirebaseRemoteConfigServerException(num.intValue(), strF3, FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR));
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            num = null;
                            httpURLConnection = httpURLConnectionC;
                            c.b(httpURLConnection);
                            cVar.i(false);
                            if (num != null) {
                                z10 = true;
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                cVar.f8581n.getClass();
                                cVar.k(new Date(System.currentTimeMillis()));
                            }
                            if (z10) {
                                cVar.h();
                            } else {
                                cVar.h();
                            }
                            throw th;
                        }
                    } catch (IOException e10) {
                        e = e10;
                    } catch (Throwable th4) {
                        th = th4;
                        num = null;
                    }
                }
                cVar.h();
            }
        }
    }

    public class b implements te.c {
        public b() {
        }

        @Override // te.c
        public final void a(FirebaseRemoteConfigException firebaseRemoteConfigException) {
            c cVar = c.this;
            synchronized (cVar) {
                cVar.d = true;
            }
            c.this.g(firebaseRemoteConfigException);
        }

        @Override // te.c
        public final void b() {
        }
    }

    public c(e eVar, d dVar, ConfigFetchHandler configFetchHandler, ue.e eVar2, Context context, LinkedHashSet linkedHashSet, com.google.firebase.remoteconfig.internal.b bVar, ScheduledExecutorService scheduledExecutorService) {
        this.f8569a = linkedHashSet;
        this.f8573f = scheduledExecutorService;
        this.f8571c = Math.max(8 - bVar.b().f8565a, 1);
        this.f8575h = eVar;
        this.f8574g = configFetchHandler;
        this.f8576i = dVar;
        this.f8577j = eVar2;
        this.f8578k = context;
        this.f8582o = bVar;
    }

    public static void b(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            try {
                httpURLConnection.getInputStream().close();
                if (httpURLConnection.getErrorStream() != null) {
                    httpURLConnection.getErrorStream().close();
                }
            } catch (IOException unused) {
            }
        }
    }

    public static boolean d(int i10) {
        return i10 == 408 || i10 == 429 || i10 == 502 || i10 == 503 || i10 == 504;
    }

    public static String f(InputStream inputStream) {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
        } catch (IOException unused) {
            if (sb2.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb2.toString();
    }

    public final synchronized boolean a() {
        return (this.f8569a.isEmpty() || this.f8570b || this.d || this.f8572e) ? false : true;
    }

    @SuppressLint({"VisibleForTests"})
    public final HttpURLConnection c() throws IOException {
        URL url;
        String strL;
        Pattern pattern = f8568q;
        String str = this.f8579l;
        e eVar = this.f8575h;
        try {
            Object[] objArr = new Object[2];
            eVar.a();
            Matcher matcher = pattern.matcher(eVar.f11353c.f11363b);
            objArr[0] = matcher.matches() ? matcher.group(1) : null;
            objArr[1] = str;
            url = new URL(String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", objArr));
        } catch (MalformedURLException unused) {
            Log.e("FirebaseRemoteConfig", "URL is malformed");
            url = null;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        this.f8576i.a().p(this.f8573f, new alldocumentreader.office.viewer.filereader.pages.d(httpURLConnection, 8));
        eVar.a();
        f fVar = eVar.f11353c;
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", fVar.f11362a);
        Context context = this.f8578k;
        httpURLConnection.setRequestProperty("X-Android-Package", context.getPackageName());
        try {
            byte[] bArrA = qb.a.a(context, context.getPackageName());
            if (bArrA == null) {
                Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + context.getPackageName());
                strL = null;
            } else {
                strL = a0.a.l(bArrA);
            }
        } catch (PackageManager.NameNotFoundException unused2) {
            Log.i("FirebaseRemoteConfig", "No such package: " + context.getPackageName());
        }
        httpURLConnection.setRequestProperty("X-Android-Cert", strL);
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestMethod("POST");
        HashMap map = new HashMap();
        eVar.a();
        Matcher matcher2 = pattern.matcher(fVar.f11363b);
        map.put("project", matcher2.matches() ? matcher2.group(1) : null);
        map.put("namespace", str);
        map.put("lastKnownVersionNumber", Long.toString(this.f8574g.f8536g.f8560a.getLong("last_template_version", 0L)));
        eVar.a();
        map.put("appId", fVar.f11363b);
        map.put("sdkVersion", "21.3.0");
        byte[] bytes = new JSONObject(map).toString().getBytes("utf-8");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
        return httpURLConnection;
    }

    public final synchronized void e(long j10) {
        if (a()) {
            int i10 = this.f8571c;
            if (i10 > 0) {
                this.f8571c = i10 - 1;
                this.f8573f.schedule(new a(), j10, TimeUnit.MILLISECONDS);
            } else if (!this.f8572e) {
                g(new FirebaseRemoteConfigClientException("Unable to connect to the server. Check your connection and try again.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR));
            }
        }
    }

    public final synchronized void g(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator<te.c> it = this.f8569a.iterator();
        while (it.hasNext()) {
            it.next().a(firebaseRemoteConfigException);
        }
    }

    @SuppressLint({"VisibleForTests"})
    public final synchronized void h() {
        this.f8581n.getClass();
        e(Math.max(0L, this.f8582o.b().f8566b.getTime() - new Date(System.currentTimeMillis()).getTime()));
    }

    public final synchronized void i(boolean z10) {
        this.f8570b = z10;
    }

    @SuppressLint({"VisibleForTests"})
    public final synchronized com.google.firebase.remoteconfig.internal.a j(HttpURLConnection httpURLConnection) {
        return new com.google.firebase.remoteconfig.internal.a(httpURLConnection, this.f8574g, this.f8577j, this.f8569a, new b(), this.f8573f);
    }

    public final void k(Date date) {
        com.google.firebase.remoteconfig.internal.b bVar = this.f8582o;
        int i10 = bVar.b().f8565a + 1;
        long millis = TimeUnit.MINUTES.toMillis(f8567p[(i10 < 8 ? i10 : 8) - 1]);
        bVar.e(i10, new Date(date.getTime() + (millis / 2) + ((long) this.f8580m.nextInt((int) millis))));
    }
}
