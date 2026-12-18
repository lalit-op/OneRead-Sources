package wb;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class m3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final URL f18161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k3 f18163c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f18164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o3 f18165f;

    public m3(o3 o3Var, String str, URL url, byte[] bArr, Map map, k3 k3Var) {
        this.f18165f = o3Var;
        com.google.android.gms.common.internal.l.e(str);
        this.f18161a = url;
        this.f18162b = bArr;
        this.f18163c = k3Var;
        this.d = str;
        this.f18164e = map;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0125  */
    /* JADX WARN: Code duplicated, block: B:76:0x015b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0110 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x00ec: MOVE (r10 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:237), block:B:41:0x00eb */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        Map map;
        int i10;
        l3 l3Var;
        k4 k4Var;
        Map map2;
        IOException iOException;
        int i11;
        Map map3;
        InputStream inputStream;
        String str = this.d;
        o3 o3Var = this.f18165f;
        k4 k4Var2 = o3Var.f18367a.f18132j;
        l4.g(k4Var2);
        k4Var2.g();
        l4 l4Var = o3Var.f18367a;
        OutputStream outputStream2 = null;
        try {
            URLConnection uRLConnectionOpenConnection = this.f18161a.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            l4Var.getClass();
            httpURLConnection.setConnectTimeout(60000);
            l4Var.getClass();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map map4 = this.f18164e;
                if (map4 != null) {
                    for (Map.Entry entry : map4.entrySet()) {
                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                byte[] bArr = this.f18162b;
                if (bArr != null) {
                    f7 f7Var = o3Var.f18495b.f17931g;
                    d7.D(f7Var);
                    byte[] bArrE = f7Var.E(bArr);
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    g3 g3Var = i3Var.f18043n;
                    int length = bArrE.length;
                    g3Var.b(Integer.valueOf(length), "Uploading data. size");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(length);
                    httpURLConnection.connect();
                    outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(bArrE);
                        outputStream.close();
                    } catch (IOException e4) {
                        e = e4;
                        iOException = e;
                        map2 = null;
                        outputStream2 = outputStream;
                        i11 = 0;
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (IOException e10) {
                                i3 i3Var2 = l4Var.f18131i;
                                l4.g(i3Var2);
                                i3Var2.f18035f.c(i3.l(str), "Error closing HTTP compressed POST connection output stream. appId", e10);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        k4Var = l4Var.f18132j;
                        l4.g(k4Var);
                        l3Var = new l3(this.d, this.f18163c, i11, iOException, null, map2);
                        k4Var.k(l3Var);
                    } catch (Throwable th2) {
                        th = th2;
                        map = null;
                        outputStream2 = outputStream;
                        i10 = 0;
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (IOException e11) {
                                i3 i3Var3 = l4Var.f18131i;
                                l4.g(i3Var3);
                                i3Var3.f18035f.c(i3.l(str), "Error closing HTTP compressed POST connection output stream. appId", e11);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        k4 k4Var3 = l4Var.f18132j;
                        l4.g(k4Var3);
                        k4Var3.k(new l3(this.d, this.f18163c, i10, null, null, map));
                        throw th;
                    }
                }
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr2 = new byte[1024];
                                while (true) {
                                    int i12 = inputStream.read(bArr2);
                                    if (i12 <= 0) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr2, 0, i12);
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                inputStream.close();
                                httpURLConnection.disconnect();
                                k4Var = l4Var.f18132j;
                                l4.g(k4Var);
                                l3Var = new l3(this.d, this.f18163c, responseCode, null, byteArray, headerFields);
                                k4Var.k(l3Var);
                            } catch (Throwable th3) {
                                th = th3;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                        }
                    } catch (IOException e12) {
                        e = e12;
                        iOException = e;
                        i11 = responseCode;
                        map2 = null;
                        if (outputStream2 != null) {
                            outputStream2.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        k4Var = l4Var.f18132j;
                        l4.g(k4Var);
                        l3Var = new l3(this.d, this.f18163c, i11, iOException, null, map2);
                    } catch (Throwable th5) {
                        th = th5;
                        i10 = responseCode;
                        map = map3;
                        if (outputStream2 != null) {
                            outputStream2.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        k4 k4Var4 = l4Var.f18132j;
                        l4.g(k4Var4);
                        k4Var4.k(new l3(this.d, this.f18163c, i10, null, null, map));
                        throw th;
                    }
                } catch (IOException e13) {
                    e = e13;
                    iOException = e;
                    i11 = responseCode;
                    map2 = null;
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    k4Var = l4Var.f18132j;
                    l4.g(k4Var);
                    l3Var = new l3(this.d, this.f18163c, i11, iOException, null, map2);
                } catch (Throwable th6) {
                    th = th6;
                    i10 = responseCode;
                    map = null;
                    if (outputStream2 != null) {
                        outputStream2.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    k4 k4Var5 = l4Var.f18132j;
                    l4.g(k4Var5);
                    k4Var5.k(new l3(this.d, this.f18163c, i10, null, null, map));
                    throw th;
                }
            } catch (IOException e14) {
                e = e14;
                outputStream = null;
            } catch (Throwable th7) {
                th = th7;
                outputStream = null;
            }
        } catch (IOException e15) {
            e = e15;
            httpURLConnection = null;
            outputStream = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            outputStream = null;
        }
    }
}
