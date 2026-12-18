package ja;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$HttpDataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.e0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class p extends e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f13097h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t f13098i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f13099j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f13100k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.google.common.base.g<String> f13101l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f13102m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public HttpURLConnection f13103n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public InputStream f13104o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f13105p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13106q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f13107r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f13108s;

    public static final class a implements s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f13110b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f13109a = new t();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f13111c = 8000;
        public final int d = 8000;

        @Override // ja.h.a
        public final h a() {
            return new p(this.f13110b, this.f13111c, this.d, this.f13109a);
        }
    }

    public static class b extends com.google.common.collect.j<String, List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<String, List<String>> f13112a;

        public b(Map<String, List<String>> map) {
            this.f13112a = map;
        }

        @Override // com.google.common.collect.j, java.util.Map
        public final boolean containsKey(Object obj) {
            return obj != null && super.containsKey(obj);
        }

        @Override // com.google.common.collect.j, java.util.Map
        public final boolean containsValue(Object obj) {
            return super.standardContainsValue(obj);
        }

        @Override // com.google.common.collect.j, com.google.common.collect.k
        public final Object delegate() {
            return this.f13112a;
        }

        @Override // com.google.common.collect.j, com.google.common.collect.k
        public final Map<String, List<String>> delegate() {
            return this.f13112a;
        }

        @Override // com.google.common.collect.j, java.util.Map
        public final Set<Map.Entry<String, List<String>>> entrySet() {
            return e0.b(super.entrySet(), new com.google.common.base.g() { // from class: ja.r
                @Override // com.google.common.base.g
                public final boolean apply(Object obj) {
                    return ((Map.Entry) obj).getKey() != null;
                }
            });
        }

        @Override // com.google.common.collect.j, java.util.Map
        public final boolean equals(Object obj) {
            return obj != null && super.standardEquals(obj);
        }

        @Override // com.google.common.collect.j, java.util.Map
        public final Object get(Object obj) {
            if (obj == null) {
                return null;
            }
            return (List) super.get(obj);
        }

        @Override // com.google.common.collect.j, java.util.Map
        public final int hashCode() {
            return super.standardHashCode();
        }

        @Override // com.google.common.collect.j, java.util.Map
        public final boolean isEmpty() {
            if (super.isEmpty()) {
                return true;
            }
            return super.size() == 1 && super.containsKey(null);
        }

        @Override // com.google.common.collect.j, java.util.Map
        public final Set<String> keySet() {
            return e0.b(super.keySet(), new com.google.common.base.g() { // from class: ja.q
                @Override // com.google.common.base.g
                public final boolean apply(Object obj) {
                    return ((String) obj) != null;
                }
            });
        }

        @Override // com.google.common.collect.j, java.util.Map
        public final int size() {
            return super.size() - (super.containsKey(null) ? 1 : 0);
        }
    }

    public p(String str, int i10, int i11, t tVar) {
        super(true);
        this.f13097h = str;
        this.f13095f = i10;
        this.f13096g = i11;
        this.f13094e = false;
        this.f13098i = tVar;
        this.f13101l = null;
        this.f13099j = new t();
        this.f13100k = false;
    }

    public static void w(HttpURLConnection httpURLConnection, long j10) {
        int i10;
        if (httpURLConnection == null || (i10 = z.f13456a) < 19 || i10 > 20) {
            return;
        }
        try {
            InputStream inputStream = httpURLConnection.getInputStream();
            if (j10 == -1) {
                if (inputStream.read() == -1) {
                    return;
                }
            } else if (j10 <= 2048) {
                return;
            }
            String name = inputStream.getClass().getName();
            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                Class<? super Object> superclass = inputStream.getClass().getSuperclass();
                superclass.getClass();
                Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(inputStream, new Object[0]);
            }
        } catch (Exception unused) {
        }
    }

    @Override // ja.h
    public final void close() {
        try {
            InputStream inputStream = this.f13104o;
            if (inputStream != null) {
                long j10 = this.f13107r;
                long j11 = -1;
                if (j10 != -1) {
                    j11 = j10 - this.f13108s;
                }
                w(this.f13103n, j11);
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    j jVar = this.f13102m;
                    int i10 = z.f13456a;
                    throw new HttpDataSource$HttpDataSourceException(e4, jVar, 2000, 3);
                }
            }
            this.f13104o = null;
            s();
            if (this.f13105p) {
                this.f13105p = false;
                p();
            }
        } catch (Throwable th2) {
            this.f13104o = null;
            s();
            if (this.f13105p) {
                this.f13105p = false;
                p();
            }
            throw th2;
        }
    }

    @Override // ja.e, ja.h
    public final Map<String, List<String>> h() {
        HttpURLConnection httpURLConnection = this.f13103n;
        return httpURLConnection == null ? ImmutableMap.of() : new b(httpURLConnection.getHeaderFields());
    }

    @Override // ja.h
    public final Uri l() {
        HttpURLConnection httpURLConnection = this.f13103n;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX WARN: Code duplicated, block: B:77:0x01ad  */
    @Override // ja.h
    public final long m(final j jVar) throws HttpDataSource$HttpDataSourceException {
        byte[] byteArray;
        boolean z10;
        long j10;
        this.f13102m = jVar;
        this.f13108s = 0L;
        this.f13107r = 0L;
        q(jVar);
        try {
            HttpURLConnection httpURLConnectionU = u(jVar);
            this.f13103n = httpURLConnectionU;
            this.f13106q = httpURLConnectionU.getResponseCode();
            String responseMessage = httpURLConnectionU.getResponseMessage();
            int i10 = this.f13106q;
            long jMax = -1;
            long j11 = jVar.f13053f;
            long j12 = jVar.f13054g;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionU.getHeaderFields();
                if (this.f13106q == 416) {
                    String headerField = httpURLConnectionU.getHeaderField("Content-Range");
                    Pattern pattern = u.f13115a;
                    if (TextUtils.isEmpty(headerField)) {
                        z10 = true;
                        j10 = -1;
                    } else {
                        Matcher matcher = u.f13116b.matcher(headerField);
                        if (matcher.matches()) {
                            z10 = true;
                            String strGroup = matcher.group(1);
                            strGroup.getClass();
                            j10 = Long.parseLong(strGroup);
                        } else {
                            z10 = true;
                            j10 = -1;
                        }
                    }
                    if (j11 == j10) {
                        this.f13105p = z10;
                        r(jVar);
                        if (j12 != -1) {
                            return j12;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionU.getErrorStream();
                try {
                    if (errorStream != null) {
                        int i11 = z.f13456a;
                        byte[] bArr = new byte[4096];
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            int i12 = errorStream.read(bArr);
                            if (i12 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i12);
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                    } else {
                        byteArray = z.f13460f;
                    }
                } catch (IOException unused) {
                    byteArray = z.f13460f;
                }
                s();
                throw new HttpDataSource$InvalidResponseCodeException(this.f13106q, responseMessage, this.f13106q == 416 ? new DataSourceException(2008) : null, headerFields, jVar, byteArray);
            }
            final String contentType = httpURLConnectionU.getContentType();
            com.google.common.base.g<String> gVar = this.f13101l;
            if (gVar != null && !gVar.apply(contentType)) {
                s();
                throw new HttpDataSource$HttpDataSourceException(contentType, jVar) { // from class: com.google.android.exoplayer2.upstream.HttpDataSource$InvalidContentTypeException
                    public final String contentType;

                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        String strValueOf = String.valueOf(contentType);
                        super(strValueOf.length() != 0 ? "Invalid content type: ".concat(strValueOf) : new String("Invalid content type: "), jVar, 2003, 1);
                        this.contentType = contentType;
                    }
                };
            }
            if (this.f13106q != 200 || j11 == 0) {
                j11 = 0;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionU.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase || j12 != -1) {
                this.f13107r = j12;
            } else {
                String headerField2 = httpURLConnectionU.getHeaderField("Content-Length");
                String headerField3 = httpURLConnectionU.getHeaderField("Content-Range");
                Pattern pattern2 = u.f13115a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        jMax = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        StringBuilder sb2 = new StringBuilder(a.j.f(headerField2, 28));
                        sb2.append("Unexpected Content-Length [");
                        sb2.append(headerField2);
                        sb2.append("]");
                        Log.e("HttpUtil", sb2.toString());
                    }
                }
                if (!TextUtils.isEmpty(headerField3)) {
                    Matcher matcher2 = u.f13115a.matcher(headerField3);
                    if (matcher2.matches()) {
                        try {
                            String strGroup2 = matcher2.group(2);
                            strGroup2.getClass();
                            long j13 = Long.parseLong(strGroup2);
                            String strGroup3 = matcher2.group(1);
                            strGroup3.getClass();
                            long j14 = 1 + (j13 - Long.parseLong(strGroup3));
                            if (jMax < 0) {
                                jMax = j14;
                            } else if (jMax != j14) {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(headerField2).length() + 26 + String.valueOf(headerField3).length());
                                sb3.append("Inconsistent headers [");
                                sb3.append(headerField2);
                                sb3.append("] [");
                                sb3.append(headerField3);
                                sb3.append("]");
                                Log.w("HttpUtil", sb3.toString());
                                jMax = Math.max(jMax, j14);
                            }
                        } catch (NumberFormatException unused3) {
                            StringBuilder sb4 = new StringBuilder(a.j.f(headerField3, 27));
                            sb4.append("Unexpected Content-Range [");
                            sb4.append(headerField3);
                            sb4.append("]");
                            Log.e("HttpUtil", sb4.toString());
                        }
                    }
                }
                this.f13107r = jMax != -1 ? jMax - j11 : -1L;
            }
            try {
                this.f13104o = httpURLConnectionU.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.f13104o = new GZIPInputStream(this.f13104o);
                }
                this.f13105p = true;
                r(jVar);
                try {
                    x(j11, jVar);
                    return this.f13107r;
                } catch (IOException e4) {
                    s();
                    if (e4 instanceof HttpDataSource$HttpDataSourceException) {
                        throw ((HttpDataSource$HttpDataSourceException) e4);
                    }
                    throw new HttpDataSource$HttpDataSourceException(e4, jVar, 2000, 1);
                }
            } catch (IOException e10) {
                s();
                throw new HttpDataSource$HttpDataSourceException(e10, jVar, 2000, 1);
            }
        } catch (IOException e11) {
            s();
            throw HttpDataSource$HttpDataSourceException.createForIOException(e11, jVar, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002c A[Catch: IOException -> 0x001e, TRY_LEAVE, TryCatch #0 {IOException -> 0x001e, blocks: (B:4:0x0004, B:6:0x000d, B:9:0x0017, B:12:0x0020, B:15:0x002c), top: B:19:0x0004 }] */
    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) throws HttpDataSource$HttpDataSourceException {
        int i12;
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.f13107r;
            if (j10 != -1) {
                long j11 = j10 - this.f13108s;
                if (j11 != 0) {
                    i11 = (int) Math.min(i11, j11);
                    InputStream inputStream = this.f13104o;
                    int i13 = z.f13456a;
                    i12 = inputStream.read(bArr, i10, i11);
                    if (i12 != -1) {
                        this.f13108s += (long) i12;
                        o(i12);
                        return i12;
                    }
                }
            } else {
                InputStream inputStream2 = this.f13104o;
                int i14 = z.f13456a;
                i12 = inputStream2.read(bArr, i10, i11);
                if (i12 != -1) {
                    this.f13108s += (long) i12;
                    o(i12);
                    return i12;
                }
            }
            return -1;
        } catch (IOException e4) {
            j jVar = this.f13102m;
            int i15 = z.f13456a;
            throw HttpDataSource$HttpDataSourceException.createForIOException(e4, jVar, 2);
        }
    }

    public final void s() {
        HttpURLConnection httpURLConnection = this.f13103n;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e4) {
                ka.a.g("DefaultHttpDataSource", "Unexpected error while disconnecting", e4);
            }
            this.f13103n = null;
        }
    }

    public final URL t(URL url, String str, j jVar) throws HttpDataSource$HttpDataSourceException {
        if (str == null) {
            throw new HttpDataSource$HttpDataSourceException("Null location redirect", jVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                String strValueOf = String.valueOf(protocol);
                throw new HttpDataSource$HttpDataSourceException(strValueOf.length() != 0 ? "Unsupported protocol redirect: ".concat(strValueOf) : new String("Unsupported protocol redirect: "), jVar, 2001, 1);
            }
            if (this.f13094e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            String protocol2 = url.getProtocol();
            StringBuilder sbF = a.a.f(protocol.length() + a.j.f(protocol2, 41), "Disallowed cross-protocol redirect (", protocol2, " to ", protocol);
            sbF.append(")");
            throw new HttpDataSource$HttpDataSourceException(sbF.toString(), jVar, 2001, 1);
        } catch (MalformedURLException e4) {
            throw new HttpDataSource$HttpDataSourceException(e4, jVar, 2001, 1);
        }
    }

    public final HttpURLConnection u(j jVar) throws IOException {
        URL url = new URL(jVar.f13049a.toString());
        int i10 = jVar.f13051c;
        byte[] bArr = jVar.d;
        long j10 = jVar.f13053f;
        long j11 = jVar.f13054g;
        boolean z10 = (jVar.f13056i & 1) == 1;
        boolean z11 = this.f13094e;
        boolean z12 = this.f13100k;
        if (!z11 && !z12) {
            return v(url, i10, bArr, j10, j11, z10, true, jVar.f13052e);
        }
        int i11 = 0;
        URL urlT = url;
        int i12 = i10;
        byte[] bArr2 = bArr;
        while (true) {
            int i13 = i11 + 1;
            if (i11 > 20) {
                throw new HttpDataSource$HttpDataSourceException(new NoRouteToHostException(alldocumentreader.office.viewer.filereader.utils.d.a(31, "Too many redirects: ", i13)), jVar, 2001, 1);
            }
            long j12 = j10;
            long j13 = j10;
            URL url2 = urlT;
            int i14 = i12;
            boolean z13 = z12;
            long j14 = j11;
            HttpURLConnection httpURLConnectionV = v(urlT, i12, bArr2, j12, j11, z10, false, jVar.f13052e);
            int responseCode = httpURLConnectionV.getResponseCode();
            String headerField = httpURLConnectionV.getHeaderField("Location");
            if ((i14 == 1 || i14 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                httpURLConnectionV.disconnect();
                urlT = t(url2, headerField, jVar);
                i12 = i14;
            } else {
                if (i14 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    return httpURLConnectionV;
                }
                httpURLConnectionV.disconnect();
                if (z13 && responseCode == 302) {
                    i12 = i14;
                } else {
                    bArr2 = null;
                    i12 = 1;
                }
                urlT = t(url2, headerField, jVar);
            }
            i11 = i13;
            j10 = j13;
            z12 = z13;
            j11 = j14;
        }
    }

    public final HttpURLConnection v(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) throws IOException {
        Map<String, String> map2;
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f13095f);
        httpURLConnection.setReadTimeout(this.f13096g);
        HashMap map3 = new HashMap();
        t tVar = this.f13098i;
        if (tVar != null) {
            map3.putAll(tVar.a());
        }
        t tVar2 = this.f13099j;
        synchronized (tVar2) {
            if (tVar2.f13114b == null) {
                tVar2.f13114b = Collections.unmodifiableMap(new HashMap(tVar2.f13113a));
            }
            map2 = tVar2.f13114b;
        }
        map3.putAll(map2);
        map3.putAll(map);
        for (Map.Entry entry : map3.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = u.f13115a;
        if (j10 == 0 && j11 == -1) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder("bytes=");
            sb2.append(j10);
            sb2.append("-");
            if (j11 != -1) {
                sb2.append((j10 + j11) - 1);
            }
            string = sb2.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str2 = this.f13097h;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z10 ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z11);
        httpURLConnection.setDoOutput(bArr != null);
        int i11 = j.f13048k;
        if (i10 == 1) {
            str = "GET";
        } else if (i10 == 2) {
            str = "POST";
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr != null) {
            httpURLConnection.setFixedLengthStreamingMode(bArr.length);
            httpURLConnection.connect();
            OutputStream outputStream = httpURLConnection.getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
        } else {
            httpURLConnection.connect();
        }
        return httpURLConnection;
    }

    public final void x(long j10, j jVar) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int iMin = (int) Math.min(j10, 4096);
            InputStream inputStream = this.f13104o;
            int i10 = z.f13456a;
            int i11 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new HttpDataSource$HttpDataSourceException(new InterruptedIOException(), jVar, 2000, 1);
            }
            if (i11 == -1) {
                throw new HttpDataSource$HttpDataSourceException(jVar, 2008, 1);
            }
            j10 -= (long) i11;
            o(i11);
        }
    }
}
