package com.iab.omid.library.corpmailru.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f8669a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.corpmailru.adsession.a> f8670b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<com.iab.omid.library.corpmailru.adsession.a> f8671c = new ArrayList<>();

    private a() {
    }

    public static a a() {
        return f8669a;
    }

    public void a(com.iab.omid.library.corpmailru.adsession.a aVar) {
        this.f8670b.add(aVar);
    }

    public Collection<com.iab.omid.library.corpmailru.adsession.a> b() {
        return Collections.unmodifiableCollection(this.f8670b);
    }

    public void b(com.iab.omid.library.corpmailru.adsession.a aVar) {
        boolean zD = d();
        this.f8671c.add(aVar);
        if (zD) {
            return;
        }
        f.a().b();
    }

    public Collection<com.iab.omid.library.corpmailru.adsession.a> c() {
        return Collections.unmodifiableCollection(this.f8671c);
    }

    public void c(com.iab.omid.library.corpmailru.adsession.a aVar) {
        boolean zD = d();
        this.f8670b.remove(aVar);
        this.f8671c.remove(aVar);
        if (!zD || d()) {
            return;
        }
        f.a().c();
    }

    public boolean d() {
        return this.f8671c.size() > 0;
    }
}
