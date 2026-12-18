package com.google.android.exoplayer2.drm;

import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.common.collect.ImmutableMap;
import ja.p;
import ja.s;
import ja.w;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class i implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f6076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f6077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6078c;
    public final HashMap d;

    public i(String str, boolean z10, p.a aVar) {
        ka.a.c((z10 && TextUtils.isEmpty(str)) ? false : true);
        this.f6076a = aVar;
        this.f6077b = str;
        this.f6078c = z10;
        this.d = new HashMap();
    }

    public static byte[] b(s sVar, String str, byte[] bArr, Map<String, String> map) throws MediaDrmCallbackException {
        Map<String, List<String>> map2;
        List<String> list;
        p.a aVar = (p.a) sVar;
        w wVar = new w(new p(aVar.f13110b, aVar.f13111c, aVar.d, aVar.f13109a));
        Collections.emptyMap();
        Uri uri = Uri.parse(str);
        if (uri == null) {
            throw new IllegalStateException("The uri must be set.");
        }
        ja.j jVar = new ja.j(uri, 0L, 2, bArr, map, 0L, -1L, null, 1, null);
        int i10 = 0;
        ja.j jVar2 = jVar;
        int i11 = 0;
        while (true) {
            try {
                ja.i iVar = new ja.i(wVar, jVar2);
                try {
                    try {
                        int i12 = z.f13456a;
                        byte[] bArr2 = new byte[4096];
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            int i13 = iVar.read(bArr2);
                            if (i13 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, i10, i13);
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        int i14 = z.f13456a;
                        try {
                            iVar.close();
                        } catch (IOException unused) {
                        }
                        return byteArray;
                    } catch (Throwable th2) {
                        int i15 = z.f13456a;
                        try {
                            iVar.close();
                        } catch (IOException unused2) {
                        }
                        throw th2;
                    }
                } catch (HttpDataSource$InvalidResponseCodeException e4) {
                    int i16 = e4.responseCode;
                    String str2 = (!((i16 == 307 || i16 == 308) && i11 < 5) || (map2 = e4.headerFields) == null || (list = map2.get("Location")) == null || list.isEmpty()) ? null : list.get(i10);
                    if (str2 == null) {
                        throw e4;
                    }
                    int i17 = i11 + 1;
                    long j10 = jVar2.f13050b;
                    int i18 = jVar2.f13051c;
                    byte[] bArr3 = jVar2.d;
                    Map<String, String> map3 = jVar2.f13052e;
                    long j11 = jVar2.f13053f;
                    long j12 = jVar2.f13054g;
                    String str3 = jVar2.f13055h;
                    int i19 = jVar2.f13056i;
                    Object obj = jVar2.f13057j;
                    Uri uri2 = Uri.parse(str2);
                    if (uri2 == null) {
                        throw new IllegalStateException("The uri must be set.");
                    }
                    ja.j jVar3 = new ja.j(uri2, j10, i18, bArr3, map3, j11, j12, str3, i19, obj);
                    int i20 = z.f13456a;
                    try {
                        iVar.close();
                    } catch (IOException unused3) {
                    }
                    i11 = i17;
                    jVar2 = jVar3;
                    i10 = 0;
                }
            } catch (Exception e10) {
                Uri uri3 = wVar.f13130c;
                uri3.getClass();
                throw new MediaDrmCallbackException(jVar, uri3, wVar.h(), wVar.f13129b, e10);
            }
        }
    }

    public final byte[] a(UUID uuid, g.a aVar) {
        String str;
        String str2 = aVar.f6070b;
        if (this.f6078c || TextUtils.isEmpty(str2)) {
            str2 = this.f6077b;
        }
        if (TextUtils.isEmpty(str2)) {
            Map mapEmptyMap = Collections.emptyMap();
            Uri uri = Uri.EMPTY;
            if (uri != null) {
                throw new MediaDrmCallbackException(new ja.j(uri, 0L, 1, null, mapEmptyMap, 0L, -1L, null, 0, null), Uri.EMPTY, ImmutableMap.of(), 0L, new IllegalStateException("No license URL"));
            }
            throw new IllegalStateException("The uri must be set.");
        }
        HashMap map = new HashMap();
        UUID uuid2 = com.google.android.exoplayer2.i.f6154e;
        if (uuid2.equals(uuid)) {
            str = ContentTypes.XML;
        } else {
            str = com.google.android.exoplayer2.i.f6153c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.d) {
            map.putAll(this.d);
        }
        return b(this.f6076a, str2, aVar.f6069a, map);
    }

    public final byte[] c(g.d dVar) {
        String str = dVar.f6072b;
        int i10 = z.f13456a;
        String str2 = new String(dVar.f6071a, com.google.common.base.b.f8160c);
        return b(this.f6076a, a.i.f(str2.length() + a.j.f(str, 15), str, "&signedRequest=", str2), null, Collections.emptyMap());
    }
}
