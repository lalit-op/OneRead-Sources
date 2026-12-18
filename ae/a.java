package ae;

import android.util.Log;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, String> f267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f268c = new HashMap();

    public a(String str, HashMap map) {
        this.f266a = str;
        this.f267b = map;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0063 -> B:5:0x002c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.String a(java.lang.String r7, java.util.Map r8) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
            java.lang.Object r1 = r8.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            java.lang.String r2 = "="
            r0.append(r2)
            java.lang.Object r3 = r1.getValue()
            java.lang.String r4 = "UTF-8"
            java.lang.String r5 = ""
            if (r3 == 0) goto L2c
            goto L55
        L2c:
            r1 = r5
        L2d:
            r0.append(r5)
            boolean r3 = r8.hasNext()
            java.lang.String r5 = "&"
            if (r3 == 0) goto L65
            java.lang.Object r3 = r8.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            r0.append(r5)
            java.lang.Object r5 = r3.getKey()
            java.lang.String r5 = (java.lang.String) r5
            r0.append(r5)
            r0.append(r2)
            java.lang.Object r5 = r3.getValue()
            if (r5 == 0) goto L63
            r5 = r1
            r1 = r3
        L55:
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = java.net.URLEncoder.encode(r1, r4)
            r6 = r5
            r5 = r1
            r1 = r6
            goto L2d
        L63:
            r5 = r1
            goto L2c
        L65:
            java.lang.String r8 = r0.toString()
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L70
            return r7
        L70:
            java.lang.String r0 = "?"
            boolean r1 = r7.contains(r0)
            if (r1 == 0) goto L87
            boolean r0 = r7.endsWith(r5)
            if (r0 != 0) goto L82
            java.lang.String r8 = r5.concat(r8)
        L82:
            java.lang.String r7 = androidx.appcompat.widget.wps.fc.codec.a.h(r7, r8)
            return r7
        L87:
            java.lang.String r7 = alldocumentreader.office.viewer.filereader.utils.d.d(r7, r0, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ae.a.a(java.lang.String, java.util.Map):java.lang.String");
    }

    public final b b() throws Throwable {
        Throwable th2;
        HttpsURLConnection httpsURLConnection;
        InputStream inputStream = null;
        String string = null;
        inputStream = null;
        try {
            String strA = a(this.f266a, this.f267b);
            String str = "GET Request URL: " + strA;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", str, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(strA).openConnection();
            try {
                httpsURLConnection.setReadTimeout(Constants.CP_MAC_ROMAN);
                httpsURLConnection.setConnectTimeout(Constants.CP_MAC_ROMAN);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : this.f268c.entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[8192];
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int i10 = bufferedReader.read(cArr);
                            if (i10 == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, i10);
                        }
                        string = sb2.toString();
                    } catch (Throwable th3) {
                        th2 = th3;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th2;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new b(responseCode, string);
            } catch (Throwable th4) {
                th2 = th4;
            }
        } catch (Throwable th5) {
            th2 = th5;
            httpsURLConnection = null;
        }
    }
}
