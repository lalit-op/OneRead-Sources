package com.google.firebase.storage;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fd.e f8585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final me.b<pd.a> f8586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final me.b<nd.a> f8587c;
    public final String d;

    public b(String str, fd.e eVar, me.b<pd.a> bVar, me.b<nd.a> bVar2) {
        this.d = str;
        this.f8585a = eVar;
        this.f8586b = bVar;
        this.f8587c = bVar2;
        if (bVar2 == null || bVar2.get() == null) {
            return;
        }
        bVar2.get().b();
    }

    public static b a(fd.e eVar, Uri uri) {
        b bVar;
        String host = uri != null ? uri.getHost() : null;
        if (uri != null && !TextUtils.isEmpty(uri.getPath())) {
            throw new IllegalArgumentException("The storage Uri cannot contain a path element.");
        }
        eVar.a();
        c cVar = (c) eVar.d.a(c.class);
        com.google.android.gms.common.internal.l.i(cVar, "Firebase Storage component is not present.");
        synchronized (cVar) {
            bVar = (b) cVar.f8588a.get(host);
            if (bVar == null) {
                bVar = new b(host, cVar.f8589b, cVar.f8590c, cVar.d);
                cVar.f8588a.put(host, bVar);
            }
        }
        return bVar;
    }
}
