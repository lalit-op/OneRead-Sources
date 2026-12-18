package com.google.android.exoplayer2.drm;

import android.net.Uri;
import com.google.android.exoplayer2.n0;
import com.google.common.collect.i0;
import com.google.common.primitives.Ints;
import ja.p;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6052a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n0.d f6053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DefaultDrmSessionManager f6054c;

    public static DefaultDrmSessionManager a(n0.d dVar) {
        p.a aVar = new p.a();
        aVar.f13110b = null;
        Uri uri = dVar.f6366b;
        i iVar = new i(uri == null ? null : uri.toString(), dVar.f6369f, aVar);
        i0<Map.Entry<String, String>> it = dVar.f6367c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            String value = next.getValue();
            key.getClass();
            value.getClass();
            synchronized (iVar.d) {
                iVar.d.put(key, value);
            }
        }
        HashMap map = new HashMap();
        UUID uuid = com.google.android.exoplayer2.i.f6151a;
        com.google.android.exoplayer2.upstream.a aVar2 = new com.google.android.exoplayer2.upstream.a();
        UUID uuid2 = dVar.f6365a;
        androidx.appcompat.widget.wps.fc.codec.a aVar3 = h.d;
        uuid2.getClass();
        boolean z10 = dVar.d;
        boolean z11 = dVar.f6368e;
        int[] iArrK = Ints.K(dVar.f6370g);
        for (int i10 : iArrK) {
            boolean z12 = true;
            if (i10 != 2 && i10 != 1) {
                z12 = false;
            }
            ka.a.c(z12);
        }
        DefaultDrmSessionManager defaultDrmSessionManager = new DefaultDrmSessionManager(uuid2, aVar3, iVar, map, z10, (int[]) iArrK.clone(), z11, aVar2, 300000L);
        byte[] bArr = dVar.f6371h;
        byte[] bArrCopyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        ka.a.e(defaultDrmSessionManager.f6033m.isEmpty());
        defaultDrmSessionManager.f6041v = 0;
        defaultDrmSessionManager.f6042w = bArrCopyOf;
        return defaultDrmSessionManager;
    }

    public final d b(n0 n0Var) {
        DefaultDrmSessionManager defaultDrmSessionManager;
        n0Var.f6346b.getClass();
        n0.d dVar = n0Var.f6346b.f6386c;
        if (dVar == null || z.f13456a < 18) {
            return d.f6067a;
        }
        synchronized (this.f6052a) {
            if (!z.a(dVar, this.f6053b)) {
                this.f6053b = dVar;
                this.f6054c = a(dVar);
            }
            defaultDrmSessionManager = this.f6054c;
            defaultDrmSessionManager.getClass();
        }
        return defaultDrmSessionManager;
    }
}
