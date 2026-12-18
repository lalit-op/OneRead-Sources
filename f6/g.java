package f6;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import c6.q;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.network.FileExtension;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import java.io.BufferedReader;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipInputStream;
import ka.z;
import u9.u;

/* JADX INFO: loaded from: classes.dex */
public final class g implements o7.b, u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f11069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f11071c;

    public /* synthetic */ g(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        this.f11069a = applicationContext;
        this.f11070b = str;
        if (str2 == null) {
            this.f11071c = null;
        } else {
            this.f11071c = new k2.c(applicationContext);
        }
    }

    public /* synthetic */ g(d7.c cVar, o7.a aVar, a.m mVar) {
        this.f11069a = cVar;
        this.f11070b = aVar;
        this.f11071c = mVar;
    }

    public g(List list) {
        this.f11071c = list;
        this.f11069a = new ArrayList(list.size());
        this.f11070b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            ((List) this.f11069a).add(((Mask) list.get(i10)).f5219b.e());
            ((List) this.f11070b).add(((Mask) list.get(i10)).f5220c.e());
        }
    }

    public /* synthetic */ g(y8.l lVar) {
        this.f11069a = lVar;
    }

    public static String c(HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line);
                        sb2.append('\n');
                    } else {
                        try {
                            break;
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th2) {
                    bufferedReader.close();
                    throw th2;
                }
            } catch (Exception e4) {
                throw e4;
            }
            try {
                bufferedReader.close();
            } catch (Exception unused2) {
            }
            throw th2;
        }
        bufferedReader.close();
        return sb2.toString();
    }

    public final q a() throws ProtocolException {
        m6.c.a();
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL((String) this.f11070b).openConnection();
        httpURLConnection.setRequestMethod("GET");
        try {
            httpURLConnection.connect();
            if (httpURLConnection.getErrorStream() == null && httpURLConnection.getResponseCode() == 200) {
                q qVarD = d(httpURLConnection);
                V v10 = qVarD.f5001a;
                m6.c.a();
                return qVarD;
            }
            return new q(new IllegalArgumentException("Unable to fetch " + ((String) this.f11070b) + ". Failed with " + httpURLConnection.getResponseCode() + "\n" + c(httpURLConnection)));
        } catch (Exception e4) {
            return new q(e4);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public final long b() {
        Object obj = this.f11071c;
        if (((y8.i) obj) != null) {
            return ((y8.i) obj).getPosition();
        }
        return -1L;
    }

    public final q d(HttpURLConnection httpURLConnection) {
        FileExtension fileExtension;
        q<c6.e> qVarC;
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = "application/json";
        }
        boolean zContains = contentType.contains("application/zip");
        m6.c.a();
        if (zContains) {
            fileExtension = FileExtension.ZIP;
            k2.c cVar = (k2.c) this.f11071c;
            qVarC = cVar == null ? c6.f.f(new ZipInputStream(httpURLConnection.getInputStream()), null) : c6.f.f(new ZipInputStream(new FileInputStream(cVar.h((String) this.f11070b, httpURLConnection.getInputStream(), fileExtension))), (String) this.f11070b);
        } else {
            fileExtension = FileExtension.JSON;
            k2.c cVar2 = (k2.c) this.f11071c;
            qVarC = cVar2 == null ? c6.f.c(httpURLConnection.getInputStream(), null) : c6.f.c(new FileInputStream(new File(cVar2.h((String) this.f11070b, httpURLConnection.getInputStream(), fileExtension).getAbsolutePath())), (String) this.f11070b);
        }
        k2.c cVar3 = (k2.c) this.f11071c;
        if (cVar3 != null && qVarC.f5001a != null) {
            String str = (String) this.f11070b;
            cVar3.getClass();
            File file = new File(cVar3.g(), k2.c.e(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            m6.c.a();
            if (!zRenameTo) {
                m6.c.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return qVarC;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0068  */
    public final void e(ja.h hVar, Uri uri, Map map, long j10, long j11, y8.j jVar) throws UnrecognizedInputFormatException {
        y8.e eVar = new y8.e(hVar, j10, j11);
        this.f11071c = eVar;
        if (((y8.h) this.f11070b) != null) {
            return;
        }
        y8.h[] hVarArrF = ((y8.l) this.f11069a).f(uri, map);
        boolean z10 = true;
        if (hVarArrF.length == 1) {
            this.f11070b = hVarArrF[0];
        } else {
            for (y8.h hVar2 : hVarArrF) {
                try {
                    if (hVar2.e(eVar)) {
                        this.f11070b = hVar2;
                        eVar.f18992f = 0;
                        break;
                    } else {
                        boolean z11 = ((y8.h) this.f11070b) != null || eVar.d == j10;
                        ka.a.e(z11);
                        eVar.f18992f = 0;
                    }
                } catch (EOFException unused) {
                    if (((y8.h) this.f11070b) != null || eVar.d == j10) {
                    }
                } catch (Throwable th2) {
                    if (((y8.h) this.f11070b) == null && eVar.d != j10) {
                        z10 = false;
                    }
                    ka.a.e(z10);
                    eVar.f18992f = 0;
                    throw th2;
                }
                ka.a.e(z11);
                eVar.f18992f = 0;
            }
            if (((y8.h) this.f11070b) == null) {
                int i10 = z.f13456a;
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = 0; i11 < hVarArrF.length; i11++) {
                    sb2.append(hVarArrF[i11].getClass().getSimpleName());
                    if (i11 < hVarArrF.length - 1) {
                        sb2.append(", ");
                    }
                }
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder(a.j.f(string, 58));
                sb3.append("None of the available extractors (");
                sb3.append(string);
                sb3.append(") could read the stream.");
                String string2 = sb3.toString();
                uri.getClass();
                throw new UnrecognizedInputFormatException(string2, uri);
            }
        }
        ((y8.h) this.f11070b).g(jVar);
    }

    @Override // o7.b
    public final c7.l i(c7.l lVar, a7.e eVar) {
        Drawable drawable = (Drawable) lVar.get();
        if (drawable instanceof BitmapDrawable) {
            return ((o7.b) this.f11070b).i(j7.d.a(((BitmapDrawable) drawable).getBitmap(), (d7.c) this.f11069a), eVar);
        }
        if (drawable instanceof n7.c) {
            return ((o7.b) this.f11071c).i(lVar, eVar);
        }
        return null;
    }
}
