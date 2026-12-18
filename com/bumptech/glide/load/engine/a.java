package com.bumptech.glide.load.engine;

import a.m;
import c7.l;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f5443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f5444c;
    public final ReferenceQueue<g<?>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g.a f5445e;

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.a$a, reason: collision with other inner class name */
    public static final class C0049a extends WeakReference<g<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a7.b f5446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f5447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l<?> f5448c;

        public C0049a(a7.b bVar, g<?> gVar, ReferenceQueue<? super g<?>> referenceQueue, boolean z10) {
            l<?> lVar;
            super(gVar, referenceQueue);
            m.q(bVar);
            this.f5446a = bVar;
            if (gVar.f5527a && z10) {
                lVar = gVar.f5529c;
                m.q(lVar);
            } else {
                lVar = null;
            }
            this.f5448c = lVar;
            this.f5447b = gVar.f5527a;
        }
    }

    public a() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new c7.a());
        this.f5444c = new HashMap();
        this.d = new ReferenceQueue<>();
        this.f5442a = false;
        this.f5443b = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new c7.b(this));
    }

    public final synchronized void a(a7.b bVar, g<?> gVar) {
        C0049a c0049a = (C0049a) this.f5444c.put(bVar, new C0049a(bVar, gVar, this.d, this.f5442a));
        if (c0049a != null) {
            c0049a.f5448c = null;
            c0049a.clear();
        }
    }

    public final void b(C0049a c0049a) {
        l<?> lVar;
        synchronized (this) {
            this.f5444c.remove(c0049a.f5446a);
            if (c0049a.f5447b && (lVar = c0049a.f5448c) != null) {
                this.f5445e.a(c0049a.f5446a, new g<>(lVar, true, false, c0049a.f5446a, this.f5445e));
            }
        }
    }
}
