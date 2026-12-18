package com.bumptech.glide.load.engine;

import a.m;
import android.os.SystemClock;
import android.util.Log;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import c7.l;
import c7.n;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.SingleRequest;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class e implements c7.g, e7.h.a, g.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f5474h = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t1.b f5475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0.a f5476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e7.h f5477c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f5478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f5479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.a f5480g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DecodeJob.e f5481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x7.a.c f5482b = x7.a.a(ShapeTypes.FLOW_CHART_EXTRACT, new C0050a());

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5483c;

        /* JADX INFO: renamed from: com.bumptech.glide.load.engine.e$a$a, reason: collision with other inner class name */
        public class C0050a implements x7.a.b<DecodeJob<?>> {
            public C0050a() {
            }

            @Override // x7.a.b
            public final DecodeJob<?> a() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.f5481a, aVar.f5482b);
            }
        }

        public a(c cVar) {
            this.f5481a = cVar;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f7.a f5485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final f7.a f5486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f7.a f5487c;
        public final f7.a d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final c7.g f5488e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final g.a f5489f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final x7.a.c f5490g = x7.a.a(ShapeTypes.FLOW_CHART_EXTRACT, new a());

        public class a implements x7.a.b<f<?>> {
            public a() {
            }

            @Override // x7.a.b
            public final f<?> a() {
                b bVar = b.this;
                return new f<>(bVar.f5485a, bVar.f5486b, bVar.f5487c, bVar.d, bVar.f5488e, bVar.f5489f, bVar.f5490g);
            }
        }

        public b(f7.a aVar, f7.a aVar2, f7.a aVar3, f7.a aVar4, c7.g gVar, g.a aVar5) {
            this.f5485a = aVar;
            this.f5486b = aVar2;
            this.f5487c = aVar3;
            this.d = aVar4;
            this.f5488e = gVar;
            this.f5489f = aVar5;
        }
    }

    public static class c implements DecodeJob.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e7.a.InterfaceC0107a f5492a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile e7.a f5493b;

        public c(e7.a.InterfaceC0107a interfaceC0107a) {
            this.f5492a = interfaceC0107a;
        }

        public final e7.a a() {
            if (this.f5493b == null) {
                synchronized (this) {
                    if (this.f5493b == null) {
                        e7.c cVar = (e7.c) this.f5492a;
                        e7.e eVar = (e7.e) cVar.f10707b;
                        File cacheDir = eVar.f10712a.getCacheDir();
                        e7.d dVar = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else {
                            String str = eVar.f10713b;
                            if (str != null) {
                                cacheDir = new File(cacheDir, str);
                            }
                        }
                        if (cacheDir != null && (cacheDir.isDirectory() || cacheDir.mkdirs())) {
                            dVar = new e7.d(cacheDir, cVar.f10706a);
                        }
                        this.f5493b = dVar;
                    }
                    if (this.f5493b == null) {
                        this.f5493b = new rb.a();
                    }
                }
            }
            return this.f5493b;
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final f<?> f5494a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final s7.e f5495b;

        public d(s7.e eVar, f<?> fVar) {
            this.f5495b = eVar;
            this.f5494a = fVar;
        }
    }

    public e(e7.h hVar, e7.a.InterfaceC0107a interfaceC0107a, f7.a aVar, f7.a aVar2, f7.a aVar3, f7.a aVar4) {
        this.f5477c = hVar;
        c cVar = new c(interfaceC0107a);
        com.bumptech.glide.load.engine.a aVar5 = new com.bumptech.glide.load.engine.a();
        this.f5480g = aVar5;
        synchronized (this) {
            synchronized (aVar5) {
                aVar5.f5445e = this;
            }
        }
        this.f5476b = new a0.a();
        this.f5475a = new t1.b(2);
        this.d = new b(aVar, aVar2, aVar3, aVar4, this, this);
        this.f5479f = new a(cVar);
        this.f5478e = new n();
        ((e7.g) hVar).d = this;
    }

    public static void e(String str, long j10, a7.b bVar) {
        StringBuilder sbK = a.a.k(str, " in ");
        sbK.append(w7.f.a(j10));
        sbK.append("ms, key: ");
        sbK.append(bVar);
        Log.v("Engine", sbK.toString());
    }

    public static void g(l lVar) {
        if (!(lVar instanceof g)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((g) lVar).d();
    }

    @Override // com.bumptech.glide.load.engine.g.a
    public final void a(a7.b bVar, g<?> gVar) {
        com.bumptech.glide.load.engine.a aVar = this.f5480g;
        synchronized (aVar) {
            com.bumptech.glide.load.engine.a.C0049a c0049a = (com.bumptech.glide.load.engine.a.C0049a) aVar.f5444c.remove(bVar);
            if (c0049a != null) {
                c0049a.f5448c = null;
                c0049a.clear();
            }
        }
        if (gVar.f5527a) {
            ((e7.g) this.f5477c).d(bVar, gVar);
        } else {
            this.f5478e.a(gVar, false);
        }
    }

    public final d b(com.bumptech.glide.g gVar, Object obj, a7.b bVar, int i10, int i11, Class cls, Class cls2, Priority priority, c7.f fVar, w7.b bVar2, boolean z10, boolean z11, a7.e eVar, boolean z12, boolean z13, boolean z14, boolean z15, s7.e eVar2, Executor executor) throws Throwable {
        long jElapsedRealtimeNanos;
        if (f5474h) {
            int i12 = w7.f.f17566b;
            jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        } else {
            jElapsedRealtimeNanos = 0;
        }
        long j10 = jElapsedRealtimeNanos;
        this.f5476b.getClass();
        c7.h hVar = new c7.h(obj, bVar, i10, i11, bVar2, cls, cls2, eVar);
        synchronized (this) {
            try {
                g<?> gVarD = d(hVar, z12, j10);
                if (gVarD == null) {
                    return h(gVar, obj, bVar, i10, i11, cls, cls2, priority, fVar, bVar2, z10, z11, eVar, z12, z13, z14, z15, eVar2, executor, hVar, j10);
                }
                ((SingleRequest) eVar2).m(gVarD, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final g<?> c(a7.b bVar) {
        g<?> gVar;
        Object obj;
        e7.g gVar2 = (e7.g) this.f5477c;
        synchronized (gVar2) {
            w7.g.a aVar = (w7.g.a) gVar2.f17567a.remove(bVar);
            gVar = null;
            if (aVar == null) {
                obj = null;
            } else {
                gVar2.f17569c -= (long) aVar.f17571b;
                obj = aVar.f17570a;
            }
        }
        l lVar = (l) obj;
        if (lVar != null) {
            gVar = lVar instanceof g ? (g) lVar : new g<>(lVar, true, true, bVar, this);
        }
        if (gVar != null) {
            gVar.a();
            this.f5480g.a(bVar, gVar);
        }
        return gVar;
    }

    public final g<?> d(c7.h hVar, boolean z10, long j10) {
        g<?> gVar;
        if (!z10) {
            return null;
        }
        com.bumptech.glide.load.engine.a aVar = this.f5480g;
        synchronized (aVar) {
            com.bumptech.glide.load.engine.a.C0049a c0049a = (com.bumptech.glide.load.engine.a.C0049a) aVar.f5444c.get(hVar);
            if (c0049a == null) {
                gVar = null;
            } else {
                gVar = c0049a.get();
                if (gVar == null) {
                    aVar.b(c0049a);
                }
            }
        }
        if (gVar != null) {
            gVar.a();
        }
        if (gVar != null) {
            if (f5474h) {
                e("Loaded resource from active resources", j10, hVar);
            }
            return gVar;
        }
        g<?> gVarC = c(hVar);
        if (gVarC == null) {
            return null;
        }
        if (f5474h) {
            e("Loaded resource from cache", j10, hVar);
        }
        return gVarC;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018 A[Catch: all -> 0x002b, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000c, B:9:0x0015, B:11:0x001a, B:13:0x0026, B:10:0x0018), top: B:19:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x0026 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000c, B:9:0x0015, B:11:0x001a, B:13:0x0026, B:10:0x0018), top: B:19:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0015 A[Catch: all -> 0x002b, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000c, B:9:0x0015, B:11:0x001a, B:13:0x0026, B:10:0x0018), top: B:19:0x0003 }] */
    public final synchronized void f(f<?> fVar, a7.b bVar, g<?> gVar) {
        t1.b bVar2;
        Object obj;
        Map map;
        if (gVar != null) {
            if (gVar.f5527a) {
                this.f5480g.a(bVar, gVar);
            }
            bVar2 = this.f5475a;
            bVar2.getClass();
            if (fVar.f5512p) {
                obj = bVar2.f16148b;
            } else {
                obj = bVar2.f16149c;
            }
            map = (Map) obj;
            if (fVar.equals(map.get(bVar))) {
                map.remove(bVar);
            }
        } else {
            bVar2 = this.f5475a;
            bVar2.getClass();
            if (fVar.f5512p) {
                obj = bVar2.f16148b;
            } else {
                obj = bVar2.f16149c;
            }
            map = (Map) obj;
            if (fVar.equals(map.get(bVar))) {
                map.remove(bVar);
            }
        }
        throw th;
    }

    public final d h(com.bumptech.glide.g gVar, Object obj, a7.b bVar, int i10, int i11, Class cls, Class cls2, Priority priority, c7.f fVar, w7.b bVar2, boolean z10, boolean z11, a7.e eVar, boolean z12, boolean z13, boolean z14, boolean z15, s7.e eVar2, Executor executor, c7.h hVar, long j10) {
        t1.b bVar3 = this.f5475a;
        f fVar2 = (f) ((Map) (z15 ? bVar3.f16148b : bVar3.f16149c)).get(hVar);
        if (fVar2 != null) {
            fVar2.a(eVar2, executor);
            if (f5474h) {
                e("Added to existing load", j10, hVar);
            }
            return new d(eVar2, fVar2);
        }
        f fVar3 = (f) this.d.f5490g.b();
        m.q(fVar3);
        synchronized (fVar3) {
            fVar3.f5508l = hVar;
            fVar3.f5509m = z12;
            fVar3.f5510n = z13;
            fVar3.f5511o = z14;
            fVar3.f5512p = z15;
        }
        a aVar = this.f5479f;
        DecodeJob decodeJob = (DecodeJob) aVar.f5482b.b();
        m.q(decodeJob);
        int i12 = aVar.f5483c;
        aVar.f5483c = i12 + 1;
        com.bumptech.glide.load.engine.d<R> dVar = decodeJob.f5403a;
        dVar.f5459c = gVar;
        dVar.d = obj;
        dVar.f5469n = bVar;
        dVar.f5460e = i10;
        dVar.f5461f = i11;
        dVar.f5471p = fVar;
        dVar.f5462g = cls;
        dVar.f5463h = decodeJob.d;
        dVar.f5466k = cls2;
        dVar.f5470o = priority;
        dVar.f5464i = eVar;
        dVar.f5465j = bVar2;
        dVar.f5472q = z10;
        dVar.f5473r = z11;
        decodeJob.f5409h = gVar;
        decodeJob.f5410i = bVar;
        decodeJob.f5411j = priority;
        decodeJob.f5412k = hVar;
        decodeJob.f5413l = i10;
        decodeJob.f5414m = i11;
        decodeJob.f5415n = fVar;
        decodeJob.f5421u = z15;
        decodeJob.f5416o = eVar;
        decodeJob.f5417p = fVar3;
        decodeJob.f5418q = i12;
        decodeJob.f5420s = DecodeJob.RunReason.INITIALIZE;
        decodeJob.f5422v = obj;
        t1.b bVar4 = this.f5475a;
        bVar4.getClass();
        ((Map) (fVar3.f5512p ? bVar4.f16148b : bVar4.f16149c)).put(hVar, fVar3);
        fVar3.a(eVar2, executor);
        fVar3.k(decodeJob);
        if (f5474h) {
            e("Started new load", j10, hVar);
        }
        return new d(eVar2, fVar3);
    }
}
