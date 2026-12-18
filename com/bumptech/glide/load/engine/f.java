package com.bumptech.glide.load.engine;

import a.m;
import c7.l;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.SingleRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class f<R> implements DecodeJob.b<R>, x7.a.d {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final c f5497z = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f5498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x7.d.a f5499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g.a f5500c;
    public final m4.d<f<?>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f5501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c7.g f5502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f7.a f5503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f7.a f5504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f7.a f5505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f7.a f5506j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f5507k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a7.b f5508l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f5509m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5510n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5511o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5512p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public l<?> f5513q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DataSource f5514r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5515s;
    public GlideException t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5516u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public g<?> f5517v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public DecodeJob<R> f5518w;
    public volatile boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5519y;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s7.e f5520a;

        public a(s7.e eVar) {
            this.f5520a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SingleRequest singleRequest = (SingleRequest) this.f5520a;
            singleRequest.f5594b.a();
            synchronized (singleRequest.f5595c) {
                synchronized (f.this) {
                    e eVar = f.this.f5498a;
                    s7.e eVar2 = this.f5520a;
                    eVar.getClass();
                    if (eVar.f5526a.contains(new d(eVar2, w7.e.f17564b))) {
                        f fVar = f.this;
                        s7.e eVar3 = this.f5520a;
                        fVar.getClass();
                        try {
                            ((SingleRequest) eVar3).l(fVar.t, 5);
                        } catch (Throwable th2) {
                            throw new CallbackException(th2);
                        }
                    }
                    f.this.c();
                }
            }
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s7.e f5522a;

        public b(s7.e eVar) {
            this.f5522a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SingleRequest singleRequest = (SingleRequest) this.f5522a;
            singleRequest.f5594b.a();
            synchronized (singleRequest.f5595c) {
                synchronized (f.this) {
                    e eVar = f.this.f5498a;
                    s7.e eVar2 = this.f5522a;
                    eVar.getClass();
                    if (eVar.f5526a.contains(new d(eVar2, w7.e.f17564b))) {
                        f.this.f5517v.a();
                        f fVar = f.this;
                        s7.e eVar3 = this.f5522a;
                        fVar.getClass();
                        try {
                            ((SingleRequest) eVar3).m(fVar.f5517v, fVar.f5514r, fVar.f5519y);
                            f.this.j(this.f5522a);
                        } catch (Throwable th2) {
                            throw new CallbackException(th2);
                        }
                    }
                    f.this.c();
                }
            }
        }
    }

    public static class c {
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s7.e f5524a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Executor f5525b;

        public d(s7.e eVar, Executor executor) {
            this.f5524a = eVar;
            this.f5525b = executor;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f5524a.equals(((d) obj).f5524a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f5524a.hashCode();
        }
    }

    public static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<d> f5526a;

        public e(ArrayList arrayList) {
            this.f5526a = arrayList;
        }

        @Override // java.lang.Iterable
        public final Iterator<d> iterator() {
            return this.f5526a.iterator();
        }
    }

    public f() {
        throw null;
    }

    public f(f7.a aVar, f7.a aVar2, f7.a aVar3, f7.a aVar4, c7.g gVar, g.a aVar5, x7.a.c cVar) {
        c cVar2 = f5497z;
        this.f5498a = new e(new ArrayList(2));
        this.f5499b = new x7.d.a();
        this.f5507k = new AtomicInteger();
        this.f5503g = aVar;
        this.f5504h = aVar2;
        this.f5505i = aVar3;
        this.f5506j = aVar4;
        this.f5502f = gVar;
        this.f5500c = aVar5;
        this.d = cVar;
        this.f5501e = cVar2;
    }

    public final synchronized void a(s7.e eVar, Executor executor) {
        Runnable aVar;
        this.f5499b.a();
        e eVar2 = this.f5498a;
        eVar2.getClass();
        eVar2.f5526a.add(new d(eVar, executor));
        boolean z10 = true;
        if (this.f5515s) {
            d(1);
            aVar = new b(eVar);
        } else if (this.f5516u) {
            d(1);
            aVar = new a(eVar);
        } else {
            if (this.x) {
                z10 = false;
            }
            m.p("Cannot add callbacks to a cancelled EngineJob", z10);
        }
        executor.execute(aVar);
    }

    public final void b() {
        if (f()) {
            return;
        }
        this.x = true;
        DecodeJob<R> decodeJob = this.f5518w;
        decodeJob.E = true;
        com.bumptech.glide.load.engine.c cVar = decodeJob.C;
        if (cVar != null) {
            cVar.cancel();
        }
        c7.g gVar = this.f5502f;
        a7.b bVar = this.f5508l;
        com.bumptech.glide.load.engine.e eVar = (com.bumptech.glide.load.engine.e) gVar;
        synchronized (eVar) {
            t1.b bVar2 = eVar.f5475a;
            bVar2.getClass();
            Map map = (Map) (this.f5512p ? bVar2.f16148b : bVar2.f16149c);
            if (equals(map.get(bVar))) {
                map.remove(bVar);
            }
        }
    }

    public final void c() {
        g<?> gVar;
        synchronized (this) {
            this.f5499b.a();
            m.p("Not yet complete!", f());
            int iDecrementAndGet = this.f5507k.decrementAndGet();
            m.p("Can't decrement below 0", iDecrementAndGet >= 0);
            if (iDecrementAndGet == 0) {
                gVar = this.f5517v;
                i();
            } else {
                gVar = null;
            }
        }
        if (gVar != null) {
            gVar.d();
        }
    }

    public final synchronized void d(int i10) {
        g<?> gVar;
        m.p("Not yet complete!", f());
        if (this.f5507k.getAndAdd(i10) == 0 && (gVar = this.f5517v) != null) {
            gVar.a();
        }
    }

    @Override // x7.a.d
    public final x7.d.a e() {
        return this.f5499b;
    }

    public final boolean f() {
        return this.f5516u || this.f5515s || this.x;
    }

    public final void g() {
        synchronized (this) {
            this.f5499b.a();
            if (this.x) {
                i();
                return;
            }
            if (this.f5498a.f5526a.isEmpty()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            if (this.f5516u) {
                throw new IllegalStateException("Already failed once");
            }
            this.f5516u = true;
            a7.b bVar = this.f5508l;
            e eVar = this.f5498a;
            eVar.getClass();
            ArrayList<d> arrayList = new ArrayList(eVar.f5526a);
            d(arrayList.size() + 1);
            ((com.bumptech.glide.load.engine.e) this.f5502f).f(this, bVar, null);
            for (d dVar : arrayList) {
                dVar.f5525b.execute(new a(dVar.f5524a));
            }
            c();
        }
    }

    public final void h() {
        synchronized (this) {
            this.f5499b.a();
            if (this.x) {
                this.f5513q.b();
                i();
                return;
            }
            if (this.f5498a.f5526a.isEmpty()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
            if (this.f5515s) {
                throw new IllegalStateException("Already have resource");
            }
            c cVar = this.f5501e;
            l<?> lVar = this.f5513q;
            boolean z10 = this.f5509m;
            a7.b bVar = this.f5508l;
            g.a aVar = this.f5500c;
            cVar.getClass();
            this.f5517v = new g<>(lVar, z10, true, bVar, aVar);
            this.f5515s = true;
            e eVar = this.f5498a;
            eVar.getClass();
            ArrayList<d> arrayList = new ArrayList(eVar.f5526a);
            d(arrayList.size() + 1);
            ((com.bumptech.glide.load.engine.e) this.f5502f).f(this, this.f5508l, this.f5517v);
            for (d dVar : arrayList) {
                dVar.f5525b.execute(new b(dVar.f5524a));
            }
            c();
        }
    }

    public final synchronized void i() {
        if (this.f5508l == null) {
            throw new IllegalArgumentException();
        }
        this.f5498a.f5526a.clear();
        this.f5508l = null;
        this.f5517v = null;
        this.f5513q = null;
        this.f5516u = false;
        this.x = false;
        this.f5515s = false;
        this.f5519y = false;
        this.f5518w.n();
        this.f5518w = null;
        this.t = null;
        this.f5514r = null;
        this.d.a(this);
    }

    public final synchronized void j(s7.e eVar) {
        this.f5499b.a();
        this.f5498a.f5526a.remove(new d(eVar, w7.e.f17564b));
        if (this.f5498a.f5526a.isEmpty()) {
            b();
            if ((this.f5515s || this.f5516u) && this.f5507k.get() == 0) {
                i();
            }
        }
    }

    public final synchronized void k(DecodeJob<R> decodeJob) {
        f7.a aVar;
        this.f5518w = decodeJob;
        DecodeJob.Stage stageI = decodeJob.i(DecodeJob.Stage.INITIALIZE);
        if (stageI == DecodeJob.Stage.RESOURCE_CACHE || stageI == DecodeJob.Stage.DATA_CACHE) {
            aVar = this.f5503g;
        } else if (this.f5510n) {
            aVar = this.f5505i;
        } else {
            aVar = this.f5511o ? this.f5506j : this.f5504h;
        }
        aVar.execute(decodeJob);
    }
}
