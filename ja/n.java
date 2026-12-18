package ja;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.upstream.AssetDataSource;
import com.google.android.exoplayer2.upstream.ContentDataSource;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import com.google.android.exoplayer2.upstream.UdpDataSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class n implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f13083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f13084c;
    public FileDataSource d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AssetDataSource f13085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ContentDataSource f13086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h f13087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public UdpDataSource f13088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f13089i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RawResourceDataSource f13090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public h f13091k;

    public n(Context context, h hVar) {
        this.f13082a = context.getApplicationContext();
        hVar.getClass();
        this.f13084c = hVar;
        this.f13083b = new ArrayList();
    }

    public static void q(h hVar, x xVar) {
        if (hVar != null) {
            hVar.b(xVar);
        }
    }

    @Override // ja.h
    public final void b(x xVar) {
        xVar.getClass();
        this.f13084c.b(xVar);
        this.f13083b.add(xVar);
        q(this.d, xVar);
        q(this.f13085e, xVar);
        q(this.f13086f, xVar);
        q(this.f13087g, xVar);
        q(this.f13088h, xVar);
        q(this.f13089i, xVar);
        q(this.f13090j, xVar);
    }

    @Override // ja.h
    public final void close() {
        h hVar = this.f13091k;
        if (hVar != null) {
            try {
                hVar.close();
            } finally {
                this.f13091k = null;
            }
        }
    }

    @Override // ja.h
    public final Map<String, List<String>> h() {
        h hVar = this.f13091k;
        return hVar == null ? Collections.emptyMap() : hVar.h();
    }

    @Override // ja.h
    public final Uri l() {
        h hVar = this.f13091k;
        if (hVar == null) {
            return null;
        }
        return hVar.l();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    @Override // ja.h
    public final long m(j jVar) {
        h hVarP;
        boolean z10 = true;
        ka.a.e(this.f13091k == null);
        String scheme = jVar.f13049a.getScheme();
        int i10 = z.f13456a;
        Uri uri = jVar.f13049a;
        String scheme2 = uri.getScheme();
        if (!TextUtils.isEmpty(scheme2) && !"file".equals(scheme2)) {
            z10 = false;
        }
        if (z10) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.d == null) {
                    FileDataSource fileDataSource = new FileDataSource();
                    this.d = fileDataSource;
                    o(fileDataSource);
                }
                hVarP = this.d;
            } else {
                hVarP = p();
            }
            this.f13091k = hVarP;
        } else {
            if ("asset".equals(scheme)) {
                hVarP = p();
            } else {
                boolean zEquals = "content".equals(scheme);
                Context context = this.f13082a;
                if (zEquals) {
                    if (this.f13086f == null) {
                        ContentDataSource contentDataSource = new ContentDataSource(context);
                        this.f13086f = contentDataSource;
                        o(contentDataSource);
                    }
                    hVarP = this.f13086f;
                } else {
                    boolean zEquals2 = "rtmp".equals(scheme);
                    h hVar = this.f13084c;
                    if (zEquals2) {
                        if (this.f13087g == null) {
                            try {
                                h hVar2 = (h) Class.forName("com.google.android.exoplayer2.ext.rtmp.RtmpDataSource").getConstructor(new Class[0]).newInstance(new Object[0]);
                                this.f13087g = hVar2;
                                o(hVar2);
                            } catch (ClassNotFoundException unused) {
                                Log.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                            } catch (Exception e4) {
                                throw new RuntimeException("Error instantiating RTMP extension", e4);
                            }
                            if (this.f13087g == null) {
                                this.f13087g = hVar;
                            }
                        }
                        hVarP = this.f13087g;
                    } else if ("udp".equals(scheme)) {
                        if (this.f13088h == null) {
                            UdpDataSource udpDataSource = new UdpDataSource();
                            this.f13088h = udpDataSource;
                            o(udpDataSource);
                        }
                        hVarP = this.f13088h;
                    } else if ("data".equals(scheme)) {
                        if (this.f13089i == null) {
                            g gVar = new g();
                            this.f13089i = gVar;
                            o(gVar);
                        }
                        hVarP = this.f13089i;
                    } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                        if (this.f13090j == null) {
                            RawResourceDataSource rawResourceDataSource = new RawResourceDataSource(context);
                            this.f13090j = rawResourceDataSource;
                            o(rawResourceDataSource);
                        }
                        hVarP = this.f13090j;
                    } else {
                        this.f13091k = hVar;
                    }
                }
            }
            this.f13091k = hVarP;
        }
        return this.f13091k.m(jVar);
    }

    public final void o(h hVar) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f13083b;
            if (i10 >= arrayList.size()) {
                return;
            }
            hVar.b((x) arrayList.get(i10));
            i10++;
        }
    }

    public final h p() {
        if (this.f13085e == null) {
            AssetDataSource assetDataSource = new AssetDataSource(this.f13082a);
            this.f13085e = assetDataSource;
            o(assetDataSource);
        }
        return this.f13085e;
    }

    @Override // ja.f
    public final int read(byte[] bArr, int i10, int i11) {
        h hVar = this.f13091k;
        hVar.getClass();
        return hVar.read(bArr, i10, i11);
    }
}
