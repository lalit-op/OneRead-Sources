package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import ja.h;
import ja.i;
import ja.j;
import ja.w;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class c<T> implements Loader.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f6820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6821c;
    public final w d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a<? extends T> f6822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile T f6823f;

    public interface a<T> {
        Object a(Uri uri, i iVar);
    }

    public c() {
        throw null;
    }

    public c(h hVar, Uri uri, a aVar) {
        Map mapEmptyMap = Collections.emptyMap();
        if (uri == null) {
            throw new IllegalStateException("The uri must be set.");
        }
        j jVar = new j(uri, 0L, 1, null, mapEmptyMap, 0L, -1L, null, 1, null);
        this.d = new w(hVar);
        this.f6820b = jVar;
        this.f6821c = 4;
        this.f6822e = aVar;
        this.f6819a = u9.h.f16578a.getAndIncrement();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.d
    public final void a() {
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.d
    public final void load() {
        this.d.f13129b = 0L;
        i iVar = new i(this.d, this.f6820b);
        try {
            iVar.a();
            Uri uriL = this.d.l();
            uriL.getClass();
            this.f6823f = (T) this.f6822e.a(uriL, iVar);
        } finally {
            int i10 = z.f13456a;
            try {
                iVar.close();
            } catch (IOException unused) {
            }
        }
    }
}
