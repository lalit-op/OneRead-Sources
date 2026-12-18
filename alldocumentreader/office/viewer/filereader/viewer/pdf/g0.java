package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.viewer.pdf.guide.ConfirmEditGuideLayout;
import android.util.Log;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import com.google.firebase.encoders.EncodingException;
import com.my.target.a6;
import com.my.target.ads.BaseInterstitialAd;
import com.my.target.g6;
import com.my.target.l2;
import com.my.target.nativeads.NativeBannerAd;
import com.my.target.o3;
import com.my.target.v0;
import com.my.target.v3;
import com.my.target.y6;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g0 implements ConfirmEditGuideLayout.a, p3.a, r8.a.InterfaceC0188a, ka.l.a, u9.u.a, me.a.InterfaceC0164a, zb.a, com.google.firebase.storage.q.a, com.my.target.l.b, com.my.target.s.a, y6.a, v0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1369b;

    public /* synthetic */ g0(Object obj, int i10) {
        this.f1368a = i10;
        this.f1369b = obj;
    }

    @Override // com.my.target.s.a, com.my.target.y6.a
    public final void a() {
        int i10 = this.f1368a;
        Object obj = this.f1369b;
        switch (i10) {
            case 11:
                ((g6) obj).b();
                break;
            default:
                ((l2) obj).h();
                break;
        }
    }

    @Override // com.my.target.l.b
    public final void a(com.my.target.o oVar, String str) {
        int i10 = this.f1368a;
        Object obj = this.f1369b;
        switch (i10) {
            case 10:
                ((BaseInterstitialAd) obj).handleResult((o3) oVar, str);
                break;
            default:
                ((NativeBannerAd) obj).handleResult((a6) oVar, str);
                break;
        }
    }

    @Override // p3.a, q8.p.a
    public final Object apply(Object obj) throws IOException {
        h8.c cVar = (h8.c) this.f1369b;
        h8.c.a aVar = (h8.c.a) obj;
        cVar.getClass();
        URL url = aVar.f11850a;
        String strC = n8.a.c("CctTransportBackend");
        if (Log.isLoggable(strC, 4)) {
            Log.i(strC, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f11850a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(cVar.f11849g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.9"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f11852c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    cVar.f11844a.a(aVar.f11851b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strC2 = n8.a.c("CctTransportBackend");
                    if (Log.isLoggable(strC2, 4)) {
                        Log.i(strC2, String.format("Status Code: %d", numValueOf));
                    }
                    n8.a.a(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    n8.a.a(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new h8.c.b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new h8.c.b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            h8.c.b bVar = new h8.c.b(responseCode, null, i8.j.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f12427a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th2) {
                            if (gZIPInputStream == null) {
                                throw th2;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        if (inputStream == null) {
                            throw th4;
                        }
                        try {
                            inputStream.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                } catch (Throwable th6) {
                    try {
                        gZIPOutputStream.close();
                        throw th6;
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                        throw th6;
                    }
                }
            } catch (Throwable th8) {
                if (outputStream == null) {
                    throw th8;
                }
                try {
                    outputStream.close();
                    throw th8;
                } catch (Throwable th9) {
                    th8.addSuppressed(th9);
                    throw th8;
                }
            }
        } catch (EncodingException e4) {
            e = e4;
            n8.a.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new h8.c.b(400, null, 0L);
        } catch (ConnectException e10) {
            e = e10;
            n8.a.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new h8.c.b(500, null, 0L);
        } catch (UnknownHostException e11) {
            e = e11;
            n8.a.b("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new h8.c.b(500, null, 0L);
        } catch (IOException e12) {
            e = e12;
            n8.a.b("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new h8.c.b(400, null, 0L);
        }
    }

    @Override // com.google.firebase.storage.q.a
    public final void b(Object obj, com.google.firebase.storage.n.a aVar) {
        com.google.firebase.storage.n<?> nVar = (com.google.firebase.storage.n) this.f1369b;
        HashMap<Integer, HashSet<Integer>> map = com.google.firebase.storage.n.f8612j;
        nVar.getClass();
        com.google.firebase.storage.o.f8622c.b(nVar);
        ((zb.e) obj).onSuccess(aVar);
    }

    @Override // r8.a.InterfaceC0188a
    public final Object c() {
        return ((q8.c) this.f1369b).h();
    }

    @Override // com.my.target.v0.a
    public final void d() {
        ((v3) this.f1369b).k();
    }

    @Override // me.a.InterfaceC0164a
    public final void d(me.b bVar) {
        td.b bVar2 = (td.b) this.f1369b;
        bVar2.getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        bVar2.f16302b.set((td.a) bVar.get());
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        x0 x0Var = (x0) this.f1369b;
        z0.c cVar = (z0.c) obj;
        int i10 = com.google.android.exoplayer2.d0.f5956g0;
        cVar.onLoadingChanged(x0Var.f6908g);
        cVar.onIsLoadingChanged(x0Var.f6908g);
    }

    @Override // zb.a
    public final Object then(zb.g gVar) {
        zb.h hVar = (zb.h) this.f1369b;
        ExecutorService executorService = wd.j0.f18581a;
        if (gVar.o()) {
            hVar.d(gVar.l());
            return null;
        }
        if (gVar.k() == null) {
            return null;
        }
        hVar.c(gVar.k());
        return null;
    }
}
