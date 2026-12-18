package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class zzft extends zzfa implements zzgd {
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final zzgc zzf;
    private final zzgc zzg;
    private zzfl zzh;
    private HttpURLConnection zzi;
    private InputStream zzj;
    private boolean zzk;
    private int zzl;
    private long zzm;
    private long zzn;

    @Deprecated
    public zzft() {
        this(null, 8000, 8000, false, null, null, false);
    }

    private zzft(String str, int i10, int i11, boolean z10, zzgc zzgcVar, zzfnv zzfnvVar, boolean z11) {
        super(true);
        this.zze = str;
        this.zzc = i10;
        this.zzd = i11;
        this.zzb = z10;
        this.zzf = zzgcVar;
        this.zzg = new zzgc();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0070  */
    private final HttpURLConnection zzk(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map map) throws IOException {
        StringBuilder sb2;
        String string;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.zzc);
        httpURLConnection.setReadTimeout(this.zzd);
        HashMap map2 = new HashMap();
        map2.putAll(this.zzf.zza());
        map2.putAll(this.zzg.zza());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        if (j10 != 0) {
            sb2 = new StringBuilder("bytes=");
            sb2.append(j10);
            sb2.append("-");
            if (j11 != -1) {
                sb2.append((j10 + j11) - 1);
            }
            string = sb2.toString();
        } else if (j11 == -1) {
            string = null;
        } else {
            j10 = 0;
            sb2 = new StringBuilder("bytes=");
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
        String str = this.zze;
        if (str != null) {
            httpURLConnection.setRequestProperty("User-Agent", str);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", true != z10 ? "identity" : "gzip");
        httpURLConnection.setInstanceFollowRedirects(z11);
        httpURLConnection.setDoOutput(false);
        httpURLConnection.setRequestMethod(zzfl.zza(1));
        httpURLConnection.connect();
        return httpURLConnection;
    }

    private final URL zzl(URL url, String str, zzfl zzflVar) throws zzfz {
        if (str == null) {
            throw new zzfz("Null location redirect", zzflVar, 2001, 1);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new zzfz("Unsupported protocol redirect: ".concat(String.valueOf(protocol)), zzflVar, 2001, 1);
            }
            if (this.zzb || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new zzfz("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", zzflVar, 2001, 1);
        } catch (MalformedURLException e4) {
            throw new zzfz(e4, zzflVar, 2001, 1);
        }
    }

    private final void zzm() {
        HttpURLConnection httpURLConnection = this.zzi;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e4) {
                zzee.zzc("DefaultHttpDataSource", "Unexpected error while disconnecting", e4);
            }
            this.zzi = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:13:0x0029 A[Catch: IOException -> 0x0033, TRY_LEAVE, TryCatch #0 {IOException -> 0x0033, blocks: (B:4:0x0004, B:6:0x000d, B:9:0x0018, B:10:0x001e, B:13:0x0029), top: B:18:0x0004 }] */
    @Override // com.google.android.gms.internal.ads.zzr
    public final int zza(byte[] bArr, int i10, int i11) throws zzfz {
        int i12;
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.zzm;
            if (j10 != -1) {
                long j11 = j10 - this.zzn;
                if (j11 != 0) {
                    i11 = (int) Math.min(i11, j11);
                    InputStream inputStream = this.zzj;
                    int i13 = zzew.zza;
                    i12 = inputStream.read(bArr, i10, i11);
                    if (i12 == -1) {
                        this.zzn += (long) i12;
                        zzg(i12);
                        return i12;
                    }
                }
            } else {
                InputStream inputStream2 = this.zzj;
                int i14 = zzew.zza;
                i12 = inputStream2.read(bArr, i10, i11);
                if (i12 == -1) {
                    this.zzn += (long) i12;
                    zzg(i12);
                    return i12;
                }
            }
            return -1;
        } catch (IOException e4) {
            zzfl zzflVar = this.zzh;
            int i15 = zzew.zza;
            throw zzfz.zza(e4, zzflVar, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b2  */
    @Override // com.google.android.gms.internal.ads.zzfg
    public final long zzb(zzfl zzflVar) throws zzfz {
        int i10;
        HttpURLConnection httpURLConnectionZzk;
        byte[] bArrZzac;
        long j10;
        this.zzh = zzflVar;
        this.zzn = 0L;
        this.zzm = 0L;
        zzi(zzflVar);
        try {
            URL url = new URL(zzflVar.zza.toString());
            long j11 = zzflVar.zzf;
            long j12 = zzflVar.zzg;
            boolean zZzb = zzflVar.zzb(1);
            if (this.zzb) {
                URL urlZzl = url;
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    if (i11 > 20) {
                        i10 = 1;
                        throw new zzfz(new NoRouteToHostException("Too many redirects: " + i12), zzflVar, 2001, 1);
                    }
                    long j13 = j12;
                    long j14 = j11;
                    URL url2 = urlZzl;
                    HttpURLConnection httpURLConnectionZzk2 = zzk(urlZzl, 1, null, j11, j12, zZzb, false, zzflVar.zzd);
                    int responseCode = httpURLConnectionZzk2.getResponseCode();
                    String headerField = httpURLConnectionZzk2.getHeaderField("Location");
                    if (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303 && responseCode != 307 && responseCode != 308) {
                        httpURLConnectionZzk = httpURLConnectionZzk2;
                        break;
                    }
                    i10 = 1;
                    try {
                        httpURLConnectionZzk2.disconnect();
                        urlZzl = zzl(url2, headerField, zzflVar);
                        i11 = i12;
                        j12 = j13;
                        j11 = j14;
                    } catch (IOException e4) {
                        e = e4;
                    }
                    e = e4;
                    zzm();
                    throw zzfz.zza(e, zzflVar, i10);
                }
            }
            httpURLConnectionZzk = zzk(url, 1, null, j11, j12, zZzb, true, zzflVar.zzd);
            this.zzi = httpURLConnectionZzk;
            this.zzl = httpURLConnectionZzk.getResponseCode();
            String responseMessage = httpURLConnectionZzk.getResponseMessage();
            int i13 = this.zzl;
            if (i13 < 200 || i13 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionZzk.getHeaderFields();
                if (this.zzl == 416) {
                    if (zzflVar.zzf == zzge.zzb(httpURLConnectionZzk.getHeaderField("Content-Range"))) {
                        this.zzk = true;
                        zzj(zzflVar);
                        long j15 = zzflVar.zzg;
                        if (j15 != -1) {
                            return j15;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionZzk.getErrorStream();
                try {
                    bArrZzac = errorStream != null ? zzew.zzac(errorStream) : zzew.zzf;
                } catch (IOException unused) {
                    bArrZzac = zzew.zzf;
                }
                byte[] bArr = bArrZzac;
                zzm();
                throw new zzgb(this.zzl, responseMessage, this.zzl == 416 ? new zzfh(2008) : null, headerFields, zzflVar, bArr);
            }
            httpURLConnectionZzk.getContentType();
            if (this.zzl == 200) {
                j10 = zzflVar.zzf;
                if (j10 == 0) {
                    j10 = 0;
                }
            } else {
                j10 = 0;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionZzk.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase) {
                this.zzm = zzflVar.zzg;
            } else {
                long j16 = zzflVar.zzg;
                if (j16 != -1) {
                    this.zzm = j16;
                } else {
                    long jZza = zzge.zza(httpURLConnectionZzk.getHeaderField("Content-Length"), httpURLConnectionZzk.getHeaderField("Content-Range"));
                    this.zzm = jZza != -1 ? jZza - j10 : -1L;
                }
            }
            try {
                this.zzj = httpURLConnectionZzk.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.zzj = new GZIPInputStream(this.zzj);
                }
                this.zzk = true;
                zzj(zzflVar);
                if (j10 != 0) {
                    try {
                        byte[] bArr2 = new byte[4096];
                        while (j10 > 0) {
                            int iMin = (int) Math.min(j10, 4096L);
                            InputStream inputStream = this.zzj;
                            int i14 = zzew.zza;
                            int i15 = inputStream.read(bArr2, 0, iMin);
                            if (Thread.currentThread().isInterrupted()) {
                                throw new zzfz(new InterruptedIOException(), zzflVar, 2000, 1);
                            }
                            if (i15 == -1) {
                                throw new zzfz(zzflVar, 2008, 1);
                            }
                            j10 -= (long) i15;
                            zzg(i15);
                        }
                    } catch (IOException e10) {
                        zzm();
                        if (e10 instanceof zzfz) {
                            throw ((zzfz) e10);
                        }
                        throw new zzfz(e10, zzflVar, 2000, 1);
                    }
                }
                return this.zzm;
            } catch (IOException e11) {
                zzm();
                throw new zzfz(e11, zzflVar, 2000, 1);
            }
        } catch (IOException e12) {
            e = e12;
            i10 = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfg
    public final Uri zzc() {
        HttpURLConnection httpURLConnection = this.zzi;
        if (httpURLConnection == null) {
            return null;
        }
        return Uri.parse(httpURLConnection.getURL().toString());
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004d A[Catch: Exception -> 0x0069, all -> 0x008a, TRY_LEAVE, TryCatch #0 {Exception -> 0x0069, blocks: (B:15:0x001e, B:17:0x0026, B:23:0x0035, B:25:0x0045, B:27:0x004d, B:29:0x0058), top: B:45:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0094  */
    @Override // com.google.android.gms.internal.ads.zzfg
    public final void zzd() {
        String name;
        try {
            InputStream inputStream = this.zzj;
            if (inputStream != null) {
                long j10 = this.zzm;
                long j11 = j10 == -1 ? -1L : j10 - this.zzn;
                HttpURLConnection httpURLConnection = this.zzi;
                if (httpURLConnection != null && zzew.zza <= 20) {
                    try {
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        if (j11 == -1) {
                            if (inputStream2.read() != -1) {
                                name = inputStream2.getClass().getName();
                                if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name) || "com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(name)) {
                                    Class<? super Object> superclass = inputStream2.getClass().getSuperclass();
                                    superclass.getClass();
                                    Method declaredMethod = superclass.getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                                    declaredMethod.setAccessible(true);
                                    declaredMethod.invoke(inputStream2, new Object[0]);
                                }
                            }
                            this.zzj = null;
                            zzm();
                            if (this.zzk) {
                                this.zzk = false;
                                zzh();
                            }
                            throw th;
                        }
                        if (j11 > 2048) {
                            name = inputStream2.getClass().getName();
                            if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(name)) {
                                Class<? super Object> superclass2 = inputStream2.getClass().getSuperclass();
                                superclass2.getClass();
                                Method declaredMethod2 = superclass2.getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                                declaredMethod2.setAccessible(true);
                                declaredMethod2.invoke(inputStream2, new Object[0]);
                            } else {
                                Class<? super Object> superclass3 = inputStream2.getClass().getSuperclass();
                                superclass3.getClass();
                                Method declaredMethod3 = superclass3.getDeclaredMethod("unexpectedEndOfInput", new Class[0]);
                                declaredMethod3.setAccessible(true);
                                declaredMethod3.invoke(inputStream2, new Object[0]);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                try {
                    inputStream.close();
                } catch (IOException e4) {
                    zzfl zzflVar = this.zzh;
                    int i10 = zzew.zza;
                    throw new zzfz(e4, zzflVar, 2000, 3);
                }
            }
            this.zzj = null;
            zzm();
            if (this.zzk) {
                this.zzk = false;
                zzh();
            }
        } catch (Throwable th2) {
            this.zzj = null;
            zzm();
            if (this.zzk) {
                this.zzk = false;
                zzh();
            }
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfa, com.google.android.gms.internal.ads.zzfg
    public final Map zze() {
        HttpURLConnection httpURLConnection = this.zzi;
        return httpURLConnection == null ? zzfqn.zzd() : new zzfr(httpURLConnection.getHeaderFields());
    }
}
