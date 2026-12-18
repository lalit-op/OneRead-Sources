package com.bumptech.glide.load.engine;

import a.m;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import c7.j;
import c7.k;
import c7.l;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class DecodeJob<R> implements com.bumptech.glide.load.engine.c.a, Runnable, Comparable<DecodeJob<?>>, x7.a.d {
    public DataSource A;
    public com.bumptech.glide.load.data.d<?> B;
    public volatile com.bumptech.glide.load.engine.c C;
    public volatile boolean D;
    public volatile boolean E;
    public boolean F;
    public final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m4.d<DecodeJob<?>> f5406e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.g f5409h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a7.b f5410i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Priority f5411j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c7.h f5412k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f5413l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c7.f f5415n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a7.e f5416o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public b<R> f5417p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5418q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Stage f5419r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public RunReason f5420s;
    public long t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5421u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Object f5422v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Thread f5423w;
    public a7.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public a7.b f5424y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Object f5425z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.d<R> f5403a = new com.bumptech.glide.load.engine.d<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f5404b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x7.d.a f5405c = new x7.d.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d<?> f5407f = new d<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f5408g = new f();

    public enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    public enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f5429b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f5430c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            f5430c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5430c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            f5429b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5429b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5429b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5429b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5429b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            f5428a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5428a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5428a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public interface b<R> {
    }

    public final class c<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final DataSource f5431a;

        public c(DataSource dataSource) {
            this.f5431a = dataSource;
        }
    }

    public static class d<Z> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a7.b f5433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a7.g<Z> f5434b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public k<Z> f5435c;
    }

    public interface e {
    }

    public static class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5436a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5437b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5438c;

        public final boolean a() {
            return (this.f5438c || this.f5437b) && this.f5436a;
        }
    }

    public DecodeJob(e eVar, x7.a.c cVar) {
        this.d = eVar;
        this.f5406e = cVar;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void a(a7.b bVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        f7.a aVar;
        dVar.b();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(bVar, dataSource, dVar.a());
        this.f5404b.add(glideException);
        if (Thread.currentThread() == this.f5423w) {
            p();
            return;
        }
        this.f5420s = RunReason.SWITCH_TO_SOURCE_SERVICE;
        com.bumptech.glide.load.engine.f fVar = (com.bumptech.glide.load.engine.f) this.f5417p;
        if (fVar.f5510n) {
            aVar = fVar.f5505i;
        } else {
            aVar = fVar.f5511o ? fVar.f5506j : fVar.f5504h;
        }
        aVar.execute(this);
    }

    public final <Data> l<R> b(com.bumptech.glide.load.data.d<?> dVar, Data data, DataSource dataSource) {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            int i10 = w7.f.f17566b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            l<R> lVarF = f(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                j("Decoded result " + lVarF, null, jElapsedRealtimeNanos);
            }
            return lVarF;
        } finally {
            dVar.b();
        }
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void c() {
        f7.a aVar;
        this.f5420s = RunReason.SWITCH_TO_SOURCE_SERVICE;
        com.bumptech.glide.load.engine.f fVar = (com.bumptech.glide.load.engine.f) this.f5417p;
        if (fVar.f5510n) {
            aVar = fVar.f5505i;
        } else {
            aVar = fVar.f5511o ? fVar.f5506j : fVar.f5504h;
        }
        aVar.execute(this);
    }

    @Override // java.lang.Comparable
    public final int compareTo(DecodeJob<?> decodeJob) {
        DecodeJob<?> decodeJob2 = decodeJob;
        int iOrdinal = this.f5411j.ordinal() - decodeJob2.f5411j.ordinal();
        return iOrdinal == 0 ? this.f5418q - decodeJob2.f5418q : iOrdinal;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void d(a7.b bVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, a7.b bVar2) {
        f7.a aVar;
        this.x = bVar;
        this.f5425z = obj;
        this.B = dVar;
        this.A = dataSource;
        this.f5424y = bVar2;
        this.F = bVar != this.f5403a.a().get(0);
        if (Thread.currentThread() == this.f5423w) {
            g();
            return;
        }
        this.f5420s = RunReason.DECODE_DATA;
        com.bumptech.glide.load.engine.f fVar = (com.bumptech.glide.load.engine.f) this.f5417p;
        if (fVar.f5510n) {
            aVar = fVar.f5505i;
        } else {
            aVar = fVar.f5511o ? fVar.f5506j : fVar.f5504h;
        }
        aVar.execute(this);
    }

    @Override // x7.a.d
    public final x7.d.a e() {
        return this.f5405c;
    }

    public final <Data> l<R> f(Data data, DataSource dataSource) {
        com.bumptech.glide.load.data.e eVarB;
        j<Data, ?, R> jVarC = this.f5403a.c(data.getClass());
        a7.e eVar = this.f5416o;
        if (Build.VERSION.SDK_INT >= 26) {
            boolean z10 = dataSource == DataSource.RESOURCE_DISK_CACHE || this.f5403a.f5473r;
            a7.d<Boolean> dVar = com.bumptech.glide.load.resource.bitmap.a.f5573i;
            Boolean bool = (Boolean) eVar.c(dVar);
            if (bool == null || (bool.booleanValue() && !z10)) {
                eVar = new a7.e();
                eVar.f173b.i(this.f5416o.f173b);
                eVar.f173b.put(dVar, Boolean.valueOf(z10));
            }
        }
        a7.e eVar2 = eVar;
        com.bumptech.glide.load.data.f fVar = this.f5409h.f5351b.f5334e;
        synchronized (fVar) {
            com.bumptech.glide.load.data.e.a aVar = (com.bumptech.glide.load.data.e.a) fVar.f5389a.get(data.getClass());
            if (aVar == null) {
                for (com.bumptech.glide.load.data.e.a aVar2 : fVar.f5389a.values()) {
                    if (aVar2.a().isAssignableFrom(data.getClass())) {
                        aVar = aVar2;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = com.bumptech.glide.load.data.f.f5388b;
            }
            eVarB = aVar.b(data);
        }
        try {
            return jVarC.a(this.f5413l, this.f5414m, eVar2, eVarB, new c(dataSource));
        } finally {
            eVarB.b();
        }
    }

    public final void g() {
        k kVarB;
        if (Log.isLoggable("DecodeJob", 2)) {
            j("Retrieved data", "data: " + this.f5425z + ", cache key: " + this.x + ", fetcher: " + this.B, this.t);
        }
        k kVar = null;
        try {
            kVarB = b(this.B, this.f5425z, this.A);
        } catch (GlideException e4) {
            e4.setLoggingDetails(this.f5424y, this.A);
            this.f5404b.add(e4);
            kVarB = null;
        }
        if (kVarB == null) {
            p();
            return;
        }
        DataSource dataSource = this.A;
        boolean z10 = this.F;
        if (kVarB instanceof c7.i) {
            ((c7.i) kVarB).initialize();
        }
        boolean z11 = true;
        if (this.f5407f.f5435c != null) {
            kVar = (k) k.f5037e.b();
            m.q(kVar);
            kVar.d = false;
            kVar.f5040c = true;
            kVar.f5039b = kVarB;
            kVarB = kVar;
        }
        r();
        com.bumptech.glide.load.engine.f fVar = (com.bumptech.glide.load.engine.f) this.f5417p;
        synchronized (fVar) {
            fVar.f5513q = kVarB;
            fVar.f5514r = dataSource;
            fVar.f5519y = z10;
        }
        fVar.h();
        this.f5419r = Stage.ENCODE;
        try {
            d<?> dVar = this.f5407f;
            if (dVar.f5435c == null) {
                z11 = false;
            }
            if (z11) {
                e eVar = this.d;
                a7.e eVar2 = this.f5416o;
                dVar.getClass();
                try {
                    ((com.bumptech.glide.load.engine.e.c) eVar).a().d(dVar.f5433a, new c7.d(dVar.f5434b, dVar.f5435c, eVar2));
                    dVar.f5435c.a();
                } catch (Throwable th2) {
                    dVar.f5435c.a();
                    throw th2;
                }
            }
            if (kVar != null) {
                kVar.a();
            }
            l();
        } catch (Throwable th3) {
            if (kVar != null) {
                kVar.a();
            }
            throw th3;
        }
    }

    public final com.bumptech.glide.load.engine.c h() {
        int i10 = a.f5429b[this.f5419r.ordinal()];
        com.bumptech.glide.load.engine.d<R> dVar = this.f5403a;
        if (i10 == 1) {
            return new h(dVar, this);
        }
        if (i10 == 2) {
            return new com.bumptech.glide.load.engine.b(dVar.a(), dVar, this);
        }
        if (i10 == 3) {
            return new i(dVar, this);
        }
        if (i10 == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.f5419r);
    }

    public final Stage i(Stage stage) {
        int i10 = a.f5429b[stage.ordinal()];
        if (i10 == 1) {
            return this.f5415n.a() ? Stage.DATA_CACHE : i(Stage.DATA_CACHE);
        }
        if (i10 == 2) {
            return this.f5421u ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i10 == 3 || i10 == 4) {
            return Stage.FINISHED;
        }
        if (i10 == 5) {
            return this.f5415n.b() ? Stage.RESOURCE_CACHE : i(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    public final void j(String str, String str2, long j10) {
        StringBuilder sbK = a.a.k(str, " in ");
        sbK.append(w7.f.a(j10));
        sbK.append(", load key: ");
        sbK.append(this.f5412k);
        sbK.append(str2 != null ? ", ".concat(str2) : "");
        sbK.append(", thread: ");
        sbK.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sbK.toString());
    }

    public final void k() {
        r();
        GlideException glideException = new GlideException("Failed to load resource", new ArrayList(this.f5404b));
        com.bumptech.glide.load.engine.f fVar = (com.bumptech.glide.load.engine.f) this.f5417p;
        synchronized (fVar) {
            fVar.t = glideException;
        }
        fVar.g();
        m();
    }

    public final void l() {
        boolean zA;
        f fVar = this.f5408g;
        synchronized (fVar) {
            fVar.f5437b = true;
            zA = fVar.a();
        }
        if (zA) {
            o();
        }
    }

    public final void m() {
        boolean zA;
        f fVar = this.f5408g;
        synchronized (fVar) {
            fVar.f5438c = true;
            zA = fVar.a();
        }
        if (zA) {
            o();
        }
    }

    public final void n() {
        boolean zA;
        f fVar = this.f5408g;
        synchronized (fVar) {
            fVar.f5436a = true;
            zA = fVar.a();
        }
        if (zA) {
            o();
        }
    }

    public final void o() {
        f fVar = this.f5408g;
        synchronized (fVar) {
            fVar.f5437b = false;
            fVar.f5436a = false;
            fVar.f5438c = false;
        }
        d<?> dVar = this.f5407f;
        dVar.f5433a = null;
        dVar.f5434b = null;
        dVar.f5435c = null;
        com.bumptech.glide.load.engine.d<R> dVar2 = this.f5403a;
        dVar2.f5459c = null;
        dVar2.d = null;
        dVar2.f5469n = null;
        dVar2.f5462g = null;
        dVar2.f5466k = null;
        dVar2.f5464i = null;
        dVar2.f5470o = null;
        dVar2.f5465j = null;
        dVar2.f5471p = null;
        dVar2.f5457a.clear();
        dVar2.f5467l = false;
        dVar2.f5458b.clear();
        dVar2.f5468m = false;
        this.D = false;
        this.f5409h = null;
        this.f5410i = null;
        this.f5416o = null;
        this.f5411j = null;
        this.f5412k = null;
        this.f5417p = null;
        this.f5419r = null;
        this.C = null;
        this.f5423w = null;
        this.x = null;
        this.f5425z = null;
        this.A = null;
        this.B = null;
        this.t = 0L;
        this.E = false;
        this.f5422v = null;
        this.f5404b.clear();
        this.f5406e.a(this);
    }

    public final void p() {
        this.f5423w = Thread.currentThread();
        int i10 = w7.f.f17566b;
        this.t = SystemClock.elapsedRealtimeNanos();
        boolean zB = false;
        while (!this.E && this.C != null && !(zB = this.C.b())) {
            this.f5419r = i(this.f5419r);
            this.C = h();
            if (this.f5419r == Stage.SOURCE) {
                c();
                return;
            }
        }
        if ((this.f5419r == Stage.FINISHED || this.E) && !zB) {
            k();
        }
    }

    public final void q() {
        int i10 = a.f5428a[this.f5420s.ordinal()];
        if (i10 == 1) {
            this.f5419r = i(Stage.INITIALIZE);
            this.C = h();
        } else if (i10 != 2) {
            if (i10 == 3) {
                g();
                return;
            } else {
                throw new IllegalStateException("Unrecognized run reason: " + this.f5420s);
            }
        }
        p();
    }

    public final void r() {
        Throwable th2;
        this.f5405c.a();
        if (!this.D) {
            this.D = true;
            return;
        }
        if (this.f5404b.isEmpty()) {
            th2 = null;
        } else {
            ArrayList arrayList = this.f5404b;
            th2 = (Throwable) arrayList.get(arrayList.size() - 1);
        }
        throw new IllegalStateException("Already notified", th2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.load.data.d<?> dVar = this.B;
        try {
            try {
                try {
                    if (this.E) {
                        k();
                        if (dVar != null) {
                            dVar.b();
                            return;
                        }
                        return;
                    }
                    q();
                    if (dVar != null) {
                        dVar.b();
                    }
                } catch (Throwable th2) {
                    if (Log.isLoggable("DecodeJob", 3)) {
                        Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.E + ", stage: " + this.f5419r, th2);
                    }
                    if (this.f5419r != Stage.ENCODE) {
                        this.f5404b.add(th2);
                        k();
                    }
                    if (!this.E) {
                        throw th2;
                    }
                    throw th2;
                }
            } catch (CallbackException e4) {
                throw e4;
            }
        } catch (Throwable th3) {
            if (dVar != null) {
                dVar.b();
            }
            throw th3;
        }
    }
}
