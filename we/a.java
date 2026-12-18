package we;

import a.m;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.l;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Uri f18633j = Uri.parse("https://firebasestorage.googleapis.com/v0");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final m f18634k = new m();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f18635l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Exception f18636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ve.e f18637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f18638c;
    public Map<String, List<String>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f18640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InputStream f18641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HttpURLConnection f18642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f18643i = new HashMap();

    public a(ve.e eVar, fd.e eVar2) {
        l.h(eVar2);
        this.f18637b = eVar;
        eVar2.a();
        this.f18638c = eVar2.f11351a;
        eVar2.a();
        n("x-firebase-gmpid", eVar2.f11353c.f11363b);
    }

    public final void a(HttpURLConnection httpURLConnection, String str) throws IOException {
        byte[] bArrE;
        int iF;
        String string;
        l.h(httpURLConnection);
        if (TextUtils.isEmpty(null)) {
            Log.w("NetworkRequest", "no auth token for request");
        } else {
            httpURLConnection.setRequestProperty("Authorization", "Firebase null");
        }
        if (TextUtils.isEmpty(str)) {
            Log.w("NetworkRequest", "No App Check token for request.");
        } else {
            httpURLConnection.setRequestProperty("x-firebase-appcheck", str);
        }
        StringBuilder sb2 = new StringBuilder("Android/");
        if (f18635l == null) {
            try {
                f18635l = this.f18638c.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionName;
            } catch (PackageManager.NameNotFoundException e4) {
                Log.e("NetworkRequest", "Unable to find gmscore in package manager", e4);
            }
            if (f18635l == null) {
                f18635l = "[No Gmscore]";
            }
        }
        String str2 = f18635l;
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(str2);
        }
        httpURLConnection.setRequestProperty("X-Firebase-Storage-Version", sb2.toString());
        for (Map.Entry entry : this.f18643i.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        JSONObject jSONObjectD = d();
        if (jSONObjectD != null) {
            bArrE = jSONObjectD.toString().getBytes("UTF-8");
            iF = bArrE.length;
        } else {
            bArrE = e();
            iF = f();
            if (iF == 0 && bArrE != null) {
                iF = bArrE.length;
            }
        }
        if (bArrE == null || bArrE.length <= 0) {
            string = "0";
        } else {
            if (jSONObjectD != null) {
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
            }
            httpURLConnection.setDoOutput(true);
            string = Integer.toString(iF);
        }
        httpURLConnection.setRequestProperty("Content-Length", string);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if (bArrE == null || bArrE.length <= 0) {
            return;
        }
        OutputStream outputStream = httpURLConnection.getOutputStream();
        if (outputStream == null) {
            Log.e("NetworkRequest", "Unable to write to the http request!");
            return;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        try {
            bufferedOutputStream.write(bArrE, 0, iF);
        } finally {
            bufferedOutputStream.close();
        }
    }

    public final HttpURLConnection b() {
        Uri uriJ = j();
        Map<String, String> mapG = g();
        if (mapG != null) {
            Uri.Builder builderBuildUpon = uriJ.buildUpon();
            for (Map.Entry<String, String> entry : mapG.entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            uriJ = builderBuildUpon.build();
        }
        URL url = new URL(uriJ.toString());
        f18634k.getClass();
        return (HttpURLConnection) url.openConnection();
    }

    public abstract void c();

    public JSONObject d() {
        return null;
    }

    public byte[] e() {
        return null;
    }

    public int f() {
        return 0;
    }

    public Map<String, String> g() {
        return null;
    }

    public final JSONObject h() {
        if (TextUtils.isEmpty(this.f18640f)) {
            return new JSONObject();
        }
        try {
            return new JSONObject(this.f18640f);
        } catch (JSONException e4) {
            Log.e("NetworkRequest", "error parsing result into JSON:" + this.f18640f, e4);
            return new JSONObject();
        }
    }

    public final String i(String str) {
        List<String> list;
        Map<String, List<String>> map = this.d;
        if (map == null || (list = map.get(str)) == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public abstract Uri j();

    public final boolean k() {
        int i10 = this.f18639e;
        return i10 >= 200 && i10 < 300;
    }

    public final void l(InputStream inputStream) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        if (inputStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb2.append(line);
                    }
                } catch (Throwable th2) {
                    bufferedReader.close();
                    throw th2;
                }
            }
            bufferedReader.close();
        }
        this.f18640f = sb2.toString();
        if (k()) {
            return;
        }
        this.f18636a = new IOException(this.f18640f);
    }

    public final void m(Context context, String str) {
        boolean z10;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            this.f18636a = new SocketException("Network subsystem is unavailable");
            this.f18639e = -2;
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (this.f18636a != null) {
                this.f18639e = -1;
            } else {
                if (Log.isLoggable("NetworkRequest", 3)) {
                    StringBuilder sb2 = new StringBuilder("sending network request POST ");
                    c();
                    sb2.append(j());
                    Log.d("NetworkRequest", sb2.toString());
                }
                NetworkInfo activeNetworkInfo2 = ((ConnectivityManager) this.f18638c.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo2 == null || !activeNetworkInfo2.isConnected()) {
                    this.f18639e = -2;
                    this.f18636a = new SocketException("Network subsystem is unavailable");
                } else {
                    try {
                        HttpURLConnection httpURLConnectionB = b();
                        this.f18642h = httpURLConnectionB;
                        c();
                        httpURLConnectionB.setRequestMethod("POST");
                        a(this.f18642h, str);
                        HttpURLConnection httpURLConnection = this.f18642h;
                        l.h(httpURLConnection);
                        this.f18639e = httpURLConnection.getResponseCode();
                        this.d = httpURLConnection.getHeaderFields();
                        httpURLConnection.getContentLength();
                        this.f18641g = k() ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                        if (Log.isLoggable("NetworkRequest", 3)) {
                            Log.d("NetworkRequest", "network request result " + this.f18639e);
                        }
                    } catch (IOException e4) {
                        StringBuilder sb3 = new StringBuilder("error sending network request POST ");
                        c();
                        sb3.append(j());
                        Log.w("NetworkRequest", sb3.toString(), e4);
                        this.f18636a = e4;
                        this.f18639e = -2;
                    }
                }
            }
            try {
                if (k()) {
                    l(this.f18641g);
                } else {
                    l(this.f18641g);
                }
            } catch (IOException e10) {
                StringBuilder sb4 = new StringBuilder("error sending network request POST ");
                c();
                sb4.append(j());
                Log.w("NetworkRequest", sb4.toString(), e10);
                this.f18636a = e10;
                this.f18639e = -2;
            }
            HttpURLConnection httpURLConnection2 = this.f18642h;
            if (httpURLConnection2 != null) {
                httpURLConnection2.disconnect();
            }
        }
    }

    public final void n(String str, String str2) {
        this.f18643i.put(str, str2);
    }
}
