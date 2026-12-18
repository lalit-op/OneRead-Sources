package com.iab.omid.library.corpmailru.b;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.corpmailru.walking.TreeWalker;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class f implements com.iab.omid.library.corpmailru.a.c, b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static f f8684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f8685b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.iab.omid.library.corpmailru.a.e f8686c;
    private final com.iab.omid.library.corpmailru.a.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.corpmailru.a.d f8687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f8688f;

    public f(com.iab.omid.library.corpmailru.a.e eVar, com.iab.omid.library.corpmailru.a.b bVar) {
        this.f8686c = eVar;
        this.d = bVar;
    }

    public static f a() {
        if (f8684a == null) {
            f8684a = new f(new com.iab.omid.library.corpmailru.a.e(), new com.iab.omid.library.corpmailru.a.b());
        }
        return f8684a;
    }

    private a e() {
        if (this.f8688f == null) {
            this.f8688f = a.a();
        }
        return this.f8688f;
    }

    @Override // com.iab.omid.library.corpmailru.a.c
    public void a(float f10) {
        this.f8685b = f10;
        Iterator<com.iab.omid.library.corpmailru.adsession.a> it = e().c().iterator();
        while (it.hasNext()) {
            it.next().getAdSessionStatePublisher().a(f10);
        }
    }

    public void a(Context context) {
        this.f8687e = this.f8686c.a(new Handler(), context, this.d.a(), this);
    }

    @Override // com.iab.omid.library.corpmailru.b.b.a
    public void a(boolean z10) {
        if (z10) {
            TreeWalker.getInstance().a();
        } else {
            TreeWalker.getInstance().c();
        }
    }

    public void b() {
        b.a().a(this);
        b.a().b();
        TreeWalker.getInstance().a();
        this.f8687e.a();
    }

    public void c() {
        TreeWalker.getInstance().b();
        b.a().c();
        this.f8687e.b();
    }

    public float d() {
        return this.f8685b;
    }
}
