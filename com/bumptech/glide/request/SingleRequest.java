package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import c7.l;
import com.bumptech.glide.Priority;
import com.bumptech.glide.g;
import com.bumptech.glide.i;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import g7.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import s7.c;
import s7.e;
import w7.f;
import w7.j;
import x7.d;

/* JADX INFO: loaded from: classes.dex */
public final class SingleRequest<R> implements s7.b, t7.b, e {
    public static final boolean D = Log.isLoggable("Request", 2);
    public int A;
    public boolean B;
    public final RuntimeException C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d.a f5594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f5595c;
    public final c<R> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RequestCoordinator f5596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f5597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final g f5598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f5599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Class<R> f5600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s7.a<?> f5601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Priority f5604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t7.c<R> f5605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List<c<R>> f5606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final u7.b<? super R> f5607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Executor f5608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public l<R> f5609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.bumptech.glide.load.engine.e.d f5610s;
    public long t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile com.bumptech.glide.load.engine.e f5611u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Status f5612v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Drawable f5613w;
    public Drawable x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Drawable f5614y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5615z;

    public enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public SingleRequest(Context context, g gVar, Object obj, Object obj2, Class cls, i iVar, int i10, int i11, Priority priority, t7.a aVar, ArrayList arrayList, RequestCoordinator requestCoordinator, com.bumptech.glide.load.engine.e eVar, u7.a.C0203a c0203a) {
        w7.e.a aVar2 = w7.e.f17563a;
        this.f5593a = D ? String.valueOf(hashCode()) : null;
        this.f5594b = new d.a();
        this.f5595c = obj;
        this.f5597f = context;
        this.f5598g = gVar;
        this.f5599h = obj2;
        this.f5600i = cls;
        this.f5601j = iVar;
        this.f5602k = i10;
        this.f5603l = i11;
        this.f5604m = priority;
        this.f5605n = aVar;
        this.d = null;
        this.f5606o = arrayList;
        this.f5596e = requestCoordinator;
        this.f5611u = eVar;
        this.f5607p = c0203a;
        this.f5608q = aVar2;
        this.f5612v = Status.PENDING;
        if (this.C == null && gVar.f5355g.f5358a.containsKey(com.bumptech.glide.e.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    @Override // s7.b
    public final boolean a() {
        boolean z10;
        synchronized (this.f5595c) {
            z10 = this.f5612v == Status.COMPLETE;
        }
        return z10;
    }

    @Override // s7.b
    public final boolean b() {
        boolean z10;
        synchronized (this.f5595c) {
            z10 = this.f5612v == Status.COMPLETE;
        }
        return z10;
    }

    public final void c() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
        this.f5594b.a();
        this.f5605n.c();
        com.bumptech.glide.load.engine.e.d dVar = this.f5610s;
        if (dVar != null) {
            synchronized (com.bumptech.glide.load.engine.e.this) {
                dVar.f5494a.j(dVar.f5495b);
            }
            this.f5610s = null;
        }
    }

    @Override // s7.b
    public final void clear() {
        synchronized (this.f5595c) {
            if (this.B) {
                throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
            }
            this.f5594b.a();
            Status status = this.f5612v;
            Status status2 = Status.CLEARED;
            if (status == status2) {
                return;
            }
            c();
            l<R> lVar = this.f5609r;
            if (lVar != null) {
                this.f5609r = null;
            } else {
                lVar = null;
            }
            RequestCoordinator requestCoordinator = this.f5596e;
            if (requestCoordinator == null || requestCoordinator.h(this)) {
                t7.c<R> cVar = this.f5605n;
                f();
                cVar.h();
            }
            this.f5612v = status2;
            if (lVar != null) {
                this.f5611u.getClass();
                com.bumptech.glide.load.engine.e.g(lVar);
            }
        }
    }

    @Override // s7.b
    public final void d() {
        synchronized (this.f5595c) {
            if (isRunning()) {
                clear();
            }
        }
    }

    @Override // s7.b
    public final boolean e(s7.b bVar) {
        int i10;
        int i11;
        Object obj;
        Class<R> cls;
        s7.a<?> aVar;
        Priority priority;
        int size;
        int i12;
        int i13;
        Object obj2;
        Class<R> cls2;
        s7.a<?> aVar2;
        Priority priority2;
        int size2;
        boolean zA;
        if (!(bVar instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f5595c) {
            i10 = this.f5602k;
            i11 = this.f5603l;
            obj = this.f5599h;
            cls = this.f5600i;
            aVar = this.f5601j;
            priority = this.f5604m;
            List<c<R>> list = this.f5606o;
            size = list != null ? list.size() : 0;
        }
        SingleRequest singleRequest = (SingleRequest) bVar;
        synchronized (singleRequest.f5595c) {
            i12 = singleRequest.f5602k;
            i13 = singleRequest.f5603l;
            obj2 = singleRequest.f5599h;
            cls2 = singleRequest.f5600i;
            aVar2 = singleRequest.f5601j;
            priority2 = singleRequest.f5604m;
            List<c<R>> list2 = singleRequest.f5606o;
            size2 = list2 != null ? list2.size() : 0;
        }
        if (i10 == i12 && i11 == i13) {
            char[] cArr = j.f17576a;
            if (obj == null) {
                zA = obj2 == null;
            } else {
                zA = obj instanceof k ? ((k) obj).a() : obj.equals(obj2);
            }
            if (zA && cls.equals(cls2) && aVar.equals(aVar2) && priority == priority2 && size == size2) {
                return true;
            }
        }
        return false;
    }

    public final Drawable f() {
        int i10;
        if (this.x == null) {
            s7.a<?> aVar = this.f5601j;
            Drawable drawable = aVar.f16025g;
            this.x = drawable;
            if (drawable == null && (i10 = aVar.f16026h) > 0) {
                this.x = h(i10);
            }
        }
        return this.x;
    }

    public final boolean g() {
        RequestCoordinator requestCoordinator = this.f5596e;
        return requestCoordinator == null || !requestCoordinator.getRoot().a();
    }

    public final Drawable h(int i10) {
        Resources.Theme theme = this.f5601j.f16038u;
        if (theme == null) {
            theme = this.f5597f.getTheme();
        }
        g gVar = this.f5598g;
        return l7.a.a(gVar, gVar, i10, theme);
    }

    @Override // s7.b
    public final boolean i() {
        boolean z10;
        synchronized (this.f5595c) {
            z10 = this.f5612v == Status.CLEARED;
        }
        return z10;
    }

    @Override // s7.b
    public final boolean isRunning() {
        boolean z10;
        synchronized (this.f5595c) {
            Status status = this.f5612v;
            z10 = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
        }
        return z10;
    }

    @Override // s7.b
    public final void j() {
        int i10;
        synchronized (this.f5595c) {
            try {
                if (this.B) {
                    throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
                }
                this.f5594b.a();
                int i11 = f.f17566b;
                this.t = SystemClock.elapsedRealtimeNanos();
                if (this.f5599h == null) {
                    if (j.h(this.f5602k, this.f5603l)) {
                        this.f5615z = this.f5602k;
                        this.A = this.f5603l;
                    }
                    if (this.f5614y == null) {
                        s7.a<?> aVar = this.f5601j;
                        Drawable drawable = aVar.f16033o;
                        this.f5614y = drawable;
                        if (drawable == null && (i10 = aVar.f16034p) > 0) {
                            this.f5614y = h(i10);
                        }
                    }
                    l(new GlideException("Received null model"), this.f5614y == null ? 5 : 3);
                    return;
                }
                Status status = this.f5612v;
                Status status2 = Status.RUNNING;
                if (status == status2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (status == Status.COMPLETE) {
                    m(this.f5609r, DataSource.MEMORY_CACHE, false);
                    return;
                }
                Status status3 = Status.WAITING_FOR_SIZE;
                this.f5612v = status3;
                if (j.h(this.f5602k, this.f5603l)) {
                    o(this.f5602k, this.f5603l);
                } else {
                    this.f5605n.d(this);
                }
                Status status4 = this.f5612v;
                if (status4 == status2 || status4 == status3) {
                    RequestCoordinator requestCoordinator = this.f5596e;
                    if (requestCoordinator == null || requestCoordinator.k(this)) {
                        t7.c<R> cVar = this.f5605n;
                        f();
                        cVar.b();
                    }
                }
                if (D) {
                    k("finished run method in " + f.a(this.t));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void k(String str) {
        StringBuilder sbK = a.a.k(str, " this: ");
        sbK.append(this.f5593a);
        Log.v("Request", sbK.toString());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    public final void l(GlideException glideException, int i10) {
        boolean zA;
        boolean z10;
        int i11;
        int i12;
        this.f5594b.a();
        synchronized (this.f5595c) {
            glideException.setOrigin(this.C);
            int i13 = this.f5598g.f5356h;
            if (i13 <= i10) {
                Log.w("Glide", "Load failed for " + this.f5599h + " with size [" + this.f5615z + "x" + this.A + "]", glideException);
                if (i13 <= 4) {
                    glideException.logRootCauses("Glide");
                }
            }
            Drawable drawable = null;
            this.f5610s = null;
            this.f5612v = Status.FAILED;
            boolean z11 = true;
            this.B = true;
            try {
                List<c<R>> list = this.f5606o;
                if (list != null) {
                    zA = false;
                    for (c<R> cVar : list) {
                        g();
                        zA |= cVar.a();
                    }
                } else {
                    zA = false;
                }
                c<R> cVar2 = this.d;
                if (cVar2 != null) {
                    g();
                    if (cVar2.a()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
                if (!(z10 | zA)) {
                    RequestCoordinator requestCoordinator = this.f5596e;
                    if (requestCoordinator != null && !requestCoordinator.k(this)) {
                        z11 = false;
                    }
                    if (z11) {
                        if (this.f5599h == null) {
                            if (this.f5614y == null) {
                                s7.a<?> aVar = this.f5601j;
                                Drawable drawable2 = aVar.f16033o;
                                this.f5614y = drawable2;
                                if (drawable2 == null && (i12 = aVar.f16034p) > 0) {
                                    this.f5614y = h(i12);
                                }
                            }
                            drawable = this.f5614y;
                        }
                        if (drawable == null) {
                            if (this.f5613w == null) {
                                s7.a<?> aVar2 = this.f5601j;
                                Drawable drawable3 = aVar2.f16023e;
                                this.f5613w = drawable3;
                                if (drawable3 == null && (i11 = aVar2.f16024f) > 0) {
                                    this.f5613w = h(i11);
                                }
                            }
                            drawable = this.f5613w;
                        }
                        if (drawable == null) {
                            f();
                        }
                        this.f5605n.a();
                    }
                }
                this.B = false;
                RequestCoordinator requestCoordinator2 = this.f5596e;
                if (requestCoordinator2 != null) {
                    requestCoordinator2.c(this);
                }
            } catch (Throwable th2) {
                this.B = false;
                throw th2;
            }
        }
    }

    public final void m(l<?> lVar, DataSource dataSource, boolean z10) throws Throwable {
        SingleRequest<R> singleRequest;
        Throwable th2;
        this.f5594b.a();
        l<?> lVar2 = null;
        try {
            synchronized (this.f5595c) {
                try {
                    this.f5610s = null;
                    if (lVar == null) {
                        l(new GlideException("Expected to receive a Resource<R> with an object of " + this.f5600i + " inside, but instead got null."), 5);
                        return;
                    }
                    Object obj = lVar.get();
                    try {
                        if (obj == null || !this.f5600i.isAssignableFrom(obj.getClass())) {
                            this.f5609r = null;
                            StringBuilder sb2 = new StringBuilder("Expected to receive an object of ");
                            sb2.append(this.f5600i);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(lVar);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            l(new GlideException(sb2.toString()), 5);
                        } else {
                            RequestCoordinator requestCoordinator = this.f5596e;
                            if (requestCoordinator == null || requestCoordinator.g(this)) {
                                n(lVar, obj, dataSource);
                                return;
                            } else {
                                this.f5609r = null;
                                this.f5612v = Status.COMPLETE;
                            }
                        }
                        this.f5611u.getClass();
                        com.bumptech.glide.load.engine.e.g(lVar);
                    } catch (Throwable th3) {
                        th2 = th3;
                        lVar2 = lVar;
                        singleRequest = this;
                        while (true) {
                            try {
                                try {
                                    throw th2;
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (lVar2 != null) {
                                        singleRequest.f5611u.getClass();
                                        com.bumptech.glide.load.engine.e.g(lVar2);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th2 = th5;
                                singleRequest = singleRequest;
                            }
                            th2 = th5;
                            singleRequest = singleRequest;
                        }
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                    singleRequest = this;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            singleRequest = this;
        }
    }

    public final void n(l lVar, Object obj, DataSource dataSource) {
        boolean zB;
        g();
        this.f5612v = Status.COMPLETE;
        this.f5609r = lVar;
        if (this.f5598g.f5356h <= 3) {
            Log.d("Glide", "Finished loading " + obj.getClass().getSimpleName() + " from " + dataSource + " for " + this.f5599h + " with size [" + this.f5615z + "x" + this.A + "] in " + f.a(this.t) + " ms");
        }
        boolean z10 = true;
        this.B = true;
        try {
            List<c<R>> list = this.f5606o;
            if (list != null) {
                Iterator<c<R>> it = list.iterator();
                zB = false;
                while (it.hasNext()) {
                    zB |= it.next().b();
                }
            } else {
                zB = false;
            }
            c<R> cVar = this.d;
            if (cVar == null || !cVar.b()) {
                z10 = false;
            }
            if (!(z10 | zB)) {
                this.f5607p.getClass();
                this.f5605n.e(obj);
            }
            this.B = false;
            RequestCoordinator requestCoordinator = this.f5596e;
            if (requestCoordinator != null) {
                requestCoordinator.f(this);
            }
        } catch (Throwable th2) {
            this.B = false;
            throw th2;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0101 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r26, int r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.SingleRequest.o(int, int):void");
    }
}
