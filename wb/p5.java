package wb;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class p5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URL f18257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q5 f18258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k2.c f18259c;

    public p5(q5 q5Var, String str, URL url, k2.c cVar) {
        this.f18258b = q5Var;
        com.google.android.gms.common.internal.l.e(str);
        this.f18257a = url;
        this.f18259c = cVar;
    }

    public final void a(final int i10, final IOException iOException, final byte[] bArr, final Map map) {
        k4 k4Var = this.f18258b.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.k(new Runnable(i10, iOException, bArr, map) { // from class: wb.o5

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f18243b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ Exception f18244c;
            public final /* synthetic */ byte[] d;

            /* JADX WARN: Code duplicated, block: B:10:0x0028  */
            @Override // java.lang.Runnable
            public final void run() {
                byte[] bArr2;
                l4 l4Var = (l4) this.f18242a.f18259c.f13208a;
                k7 k7Var = l4Var.f18134l;
                int i11 = this.f18243b;
                Exception exc = this.f18244c;
                i3 i3Var = l4Var.f18131i;
                if (i11 == 200 || i11 == 204) {
                    if (exc == null) {
                        w3 w3Var = l4Var.f18130h;
                        l4.e(w3Var);
                        w3Var.f18434r.a(true);
                        bArr2 = this.d;
                        if (bArr2 != null || bArr2.length == 0) {
                            l4.g(i3Var);
                            i3Var.f18042m.a("Deferred Deep Link response empty.");
                            return;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject(new String(bArr2));
                            String strOptString = jSONObject.optString("deeplink", "");
                            String strOptString2 = jSONObject.optString("gclid", "");
                            double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                            if (TextUtils.isEmpty(strOptString)) {
                                l4.g(i3Var);
                                i3Var.f18042m.a("Deferred Deep Link is empty.");
                            } else {
                                l4.e(k7Var);
                                l4 l4Var2 = k7Var.f18367a;
                                if (!TextUtils.isEmpty(strOptString)) {
                                    Context context = l4Var2.f18124a;
                                    List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                                    if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("gclid", strOptString2);
                                        bundle.putString("_cis", "ddp");
                                        l4Var.f18138p.j(bundle, "auto", "_cmp");
                                        if (!TextUtils.isEmpty(strOptString)) {
                                            try {
                                                SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                                                editorEdit.putString("deeplink", strOptString);
                                                editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                                                if (editorEdit.commit()) {
                                                    context.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                                }
                                            } catch (RuntimeException e4) {
                                                i3 i3Var2 = l4Var2.f18131i;
                                                l4.g(i3Var2);
                                                i3Var2.f18035f.b(e4, "Failed to persist Deferred Deep Link. exception");
                                            }
                                        }
                                    }
                                }
                                l4.g(i3Var);
                                i3Var.f18038i.c(strOptString2, "Deferred Deep Link validation failed. gclid, deep link", strOptString);
                            }
                            return;
                        } catch (JSONException e10) {
                            l4.g(i3Var);
                            i3Var.f18035f.b(e10, "Failed to parse the Deferred Deep Link response. exception");
                            return;
                        }
                    }
                } else if (i11 == 304) {
                    i11 = 304;
                    if (exc == null) {
                        w3 w3Var2 = l4Var.f18130h;
                        l4.e(w3Var2);
                        w3Var2.f18434r.a(true);
                        bArr2 = this.d;
                        if (bArr2 != null) {
                        }
                        l4.g(i3Var);
                        i3Var.f18042m.a("Deferred Deep Link response empty.");
                        return;
                    }
                }
                l4.g(i3Var);
                i3Var.f18038i.c(Integer.valueOf(i11), "Network Request for Deferred Deep Link failed. response, exception", exc);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [wb.p5] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        ?? r10;
        ?? r11;
        InputStream inputStream;
        q5 q5Var = this.f18258b;
        k4 k4Var = q5Var.f18367a.f18132j;
        l4.g(k4Var);
        k4Var.g();
        l4 l4Var = q5Var.f18367a;
        int i10 = 0;
        try {
            URLConnection uRLConnectionOpenConnection = this.f18257a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            l4Var.getClass();
            ?? r12 = 60000;
            ?? r13 = 60000;
            httpURLConnection.setConnectTimeout(60000);
            l4Var.getClass();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i11 = inputStream.read(bArr);
                                    if (i11 <= 0) {
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        inputStream.close();
                                        httpURLConnection.disconnect();
                                        a(responseCode, null, byteArray, headerFields);
                                        return;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i11);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = null;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        IOException iOException = e;
                        i10 = responseCode;
                        e = iOException;
                        r11 = r13;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        a(i10, e, null, r11);
                    } catch (Throwable th4) {
                        th = th4;
                        Throwable th5 = th;
                        i10 = responseCode;
                        th = th5;
                        r10 = r12;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        a(i10, null, null, r10);
                        throw th;
                    }
                } catch (IOException e10) {
                    e = e10;
                    r13 = 0;
                    IOException iOException2 = e;
                    i10 = responseCode;
                    e = iOException2;
                    r11 = r13;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    a(i10, e, null, r11);
                } catch (Throwable th6) {
                    th = th6;
                    r12 = 0;
                    Throwable th7 = th;
                    i10 = responseCode;
                    th = th7;
                    r10 = r12;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    a(i10, null, null, r10);
                    throw th;
                }
            } catch (IOException e11) {
                e = e11;
                r11 = 0;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                a(i10, e, null, r11);
            } catch (Throwable th8) {
                th = th8;
                r10 = 0;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                a(i10, null, null, r10);
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
            httpURLConnection = null;
        } catch (Throwable th9) {
            th = th9;
            httpURLConnection = null;
        }
    }
}
