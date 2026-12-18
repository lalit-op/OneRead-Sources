package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 extends g0 implements x {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13554f = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "_queue");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13555g = AtomicReferenceFieldUpdater.newUpdater(f0.class, Object.class, "_delayed");
    private volatile /* synthetic */ Object _queue = null;
    private volatile /* synthetic */ Object _delayed = null;
    private volatile /* synthetic */ int _isCompleted = 0;

    public final class a extends b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final f<eh.d> f13556c;

        public a(long j10, g gVar) {
            super(j10);
            this.f13556c = gVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f13556c.c(f0.this, eh.d.f10775a);
        }

        @Override // kotlinx.coroutines.f0.b
        public final String toString() {
            return super.toString() + this.f13556c;
        }
    }

    public static abstract class b implements Runnable, Comparable<b>, b0, kotlinx.coroutines.internal.p {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f13557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13558b = -1;

        public b(long j10) {
            this.f13557a = j10;
        }

        @Override // kotlinx.coroutines.internal.p
        public final kotlinx.coroutines.internal.o<?> a() {
            Object obj = this._heap;
            if (obj instanceof kotlinx.coroutines.internal.o) {
                return (kotlinx.coroutines.internal.o) obj;
            }
            return null;
        }

        @Override // kotlinx.coroutines.internal.p
        public final void c(c cVar) {
            if (!(this._heap != fd.b.f11335i)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            this._heap = cVar;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            long j10 = this.f13557a - bVar.f13557a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0039 A[Catch: all -> 0x0013, PHI: r9
  0x0039: PHI (r9v3 long) = (r9v0 long), (r9v7 long) binds: [B:22:0x0024, B:29:0x0037] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0013, blocks: (B:9:0x000b, B:11:0x0010, B:15:0x0016, B:24:0x0027, B:28:0x0031, B:31:0x003b, B:33:0x0044, B:34:0x0046, B:30:0x0039), top: B:43:0x000b, outer: #1 }] */
        public final synchronized int d(long j10, c cVar, f0 f0Var) {
            if (this._heap == fd.b.f11335i) {
                return 2;
            }
            synchronized (cVar) {
                try {
                    Object[] objArr = cVar.f13599a;
                    b bVar = (b) (objArr != null ? objArr[0] : null);
                    if (f0.e0(f0Var)) {
                        return 1;
                    }
                    if (bVar == null) {
                        cVar.f13559b = j10;
                    } else {
                        long j11 = bVar.f13557a;
                        if (j11 - j10 < 0) {
                            j10 = j11;
                        }
                        if (j10 - cVar.f13559b > 0) {
                            cVar.f13559b = j10;
                        }
                    }
                    long j12 = this.f13557a;
                    long j13 = cVar.f13559b;
                    if (j12 - j13 < 0) {
                        this.f13557a = j13;
                    }
                    cVar.a(this);
                    return 0;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // kotlinx.coroutines.b0
        public final synchronized void dispose() {
            Object obj = this._heap;
            xg.b bVar = fd.b.f11335i;
            if (obj == bVar) {
                return;
            }
            c cVar = obj instanceof c ? (c) obj : null;
            if (cVar != null) {
                cVar.d(this);
            }
            this._heap = bVar;
        }

        @Override // kotlinx.coroutines.internal.p
        public final int getIndex() {
            return this.f13558b;
        }

        @Override // kotlinx.coroutines.internal.p
        public final void setIndex(int i10) {
            this.f13558b = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f13557a + ']';
        }
    }

    public static final class c extends kotlinx.coroutines.internal.o<b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f13559b;

        public c(long j10) {
            this.f13559b = j10;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    public static final boolean e0(f0 f0Var) {
        return f0Var._isCompleted;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void W(CoroutineContext coroutineContext, Runnable runnable) {
        f0(runnable);
    }

    public void f0(Runnable runnable) {
        if (!g0(runnable)) {
            v.f13665h.f0(runnable);
            return;
        }
        Thread threadC0 = c0();
        if (Thread.currentThread() != threadC0) {
            LockSupport.unpark(threadC0);
        }
    }

    public final boolean g0(Runnable runnable) {
        while (true) {
            Object obj = this._queue;
            boolean z10 = false;
            if (this._isCompleted != 0) {
                return false;
            }
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13554f;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                        z10 = true;
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
                if (z10) {
                    return true;
                }
            } else if (obj instanceof kotlinx.coroutines.internal.g) {
                kotlinx.coroutines.internal.g gVar = (kotlinx.coroutines.internal.g) obj;
                int iA = gVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13554f;
                    kotlinx.coroutines.internal.g gVarE = gVar.e();
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, gVarE) && atomicReferenceFieldUpdater2.get(this) == obj) {
                    }
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == fd.b.f11336j) {
                    return false;
                }
                kotlinx.coroutines.internal.g gVar2 = new kotlinx.coroutines.internal.g(8, true);
                gVar2.a((Runnable) obj);
                gVar2.a(runnable);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = f13554f;
                do {
                    if (atomicReferenceFieldUpdater3.compareAndSet(this, obj, gVar2)) {
                        z10 = true;
                        break;
                    }
                } while (atomicReferenceFieldUpdater3.get(this) == obj);
                if (z10) {
                    return true;
                }
            }
        }
    }

    public final boolean h0() {
        f3.o0 o0Var = this.f13553e;
        if (!(o0Var == null || o0Var.f10927b == o0Var.f10928c)) {
            return false;
        }
        c cVar = (c) this._delayed;
        if (cVar != null && !cVar.b()) {
            return false;
        }
        Object obj = this._queue;
        if (obj != null) {
            if (obj instanceof kotlinx.coroutines.internal.g) {
                return ((kotlinx.coroutines.internal.g) obj).d();
            }
            if (obj != fd.b.f11336j) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:98:0x00ea  */
    public final long i0() {
        long j10;
        c cVar;
        b bVarC;
        long jNanoTime;
        boolean z10;
        b bVarE;
        if (b0()) {
            return 0L;
        }
        c cVar2 = (c) this._delayed;
        Runnable runnable = null;
        if (cVar2 != null && !cVar2.b()) {
            long jNanoTime2 = System.nanoTime();
            do {
                synchronized (cVar2) {
                    Object[] objArr = cVar2.f13599a;
                    Object obj = objArr != null ? objArr[0] : null;
                    if (obj == null) {
                        bVarE = null;
                    } else {
                        b bVar = (b) obj;
                        bVarE = ((jNanoTime2 - bVar.f13557a) > 0L ? 1 : ((jNanoTime2 - bVar.f13557a) == 0L ? 0 : -1)) >= 0 ? g0(bVar) : false ? cVar2.e(0) : null;
                    }
                }
            } while (bVarE != null);
        }
        while (true) {
            Object obj2 = this._queue;
            if (obj2 == null) {
                break;
            }
            if (obj2 instanceof kotlinx.coroutines.internal.g) {
                kotlinx.coroutines.internal.g gVar = (kotlinx.coroutines.internal.g) obj2;
                Object objF = gVar.f();
                if (objF != kotlinx.coroutines.internal.g.f13590g) {
                    runnable = (Runnable) objF;
                    break;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13554f;
                kotlinx.coroutines.internal.g gVarE = gVar.e();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, gVarE) && atomicReferenceFieldUpdater.get(this) == obj2) {
                }
            } else {
                if (obj2 == fd.b.f11336j) {
                    break;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13554f;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, null)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    runnable = (Runnable) obj2;
                    break;
                }
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        f3.o0 o0Var = this.f13553e;
        if (o0Var != null) {
            if (o0Var.f10927b == o0Var.f10928c) {
                j10 = Long.MAX_VALUE;
            } else {
                j10 = 0;
            }
        } else {
            j10 = Long.MAX_VALUE;
        }
        if (j10 == 0) {
            return 0L;
        }
        Object obj3 = this._queue;
        if (obj3 == null) {
            cVar = (c) this._delayed;
            if (cVar != null && (bVarC = cVar.c()) != null) {
                jNanoTime = bVarC.f13557a - System.nanoTime();
                if (jNanoTime < 0) {
                    return 0L;
                }
                return jNanoTime;
            }
        } else if (obj3 instanceof kotlinx.coroutines.internal.g) {
            if (!((kotlinx.coroutines.internal.g) obj3).d()) {
                return 0L;
            }
            cVar = (c) this._delayed;
            if (cVar != null) {
                jNanoTime = bVarC.f13557a - System.nanoTime();
                if (jNanoTime < 0) {
                    return 0L;
                }
                return jNanoTime;
            }
        } else if (obj3 != fd.b.f11336j) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    public final void j0() {
        this._queue = null;
        this._delayed = null;
    }

    public final void k0(long j10, b bVar) {
        int iD;
        Thread threadC0;
        if (this._isCompleted != 0) {
            iD = 1;
        } else {
            c cVar = (c) this._delayed;
            if (cVar == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13555g;
                c cVar2 = new c(j10);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, cVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = this._delayed;
                kotlin.jvm.internal.f.c(obj);
                cVar = (c) obj;
            }
            iD = bVar.d(j10, cVar, this);
        }
        if (iD != 0) {
            if (iD == 1) {
                d0(j10, bVar);
                return;
            } else {
                if (iD != 2) {
                    throw new IllegalStateException("unexpected result".toString());
                }
                return;
            }
        }
        c cVar3 = (c) this._delayed;
        if (!((cVar3 != null ? cVar3.c() : null) == bVar) || Thread.currentThread() == (threadC0 = c0())) {
            return;
        }
        LockSupport.unpark(threadC0);
    }

    @Override // kotlinx.coroutines.x
    public final void r(long j10, g gVar) {
        long j11 = 0;
        if (j10 > 0) {
            j11 = j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10;
        }
        if (j11 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            a aVar = new a(j11 + jNanoTime, gVar);
            k0(jNanoTime, aVar);
            gVar.p(new c0(aVar));
        }
    }

    @Override // kotlinx.coroutines.e0
    public void shutdown() {
        b bVarF;
        ThreadLocal<e0> threadLocal = c1.f13549a;
        c1.f13549a.set(null);
        this._isCompleted = 1;
        while (true) {
            Object obj = this._queue;
            xg.b bVar = fd.b.f11336j;
            boolean z10 = false;
            if (obj == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13554f;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, bVar)) {
                        z10 = true;
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
                if (z10) {
                    break;
                }
            } else {
                if (obj instanceof kotlinx.coroutines.internal.g) {
                    ((kotlinx.coroutines.internal.g) obj).b();
                    break;
                }
                if (obj == bVar) {
                    break;
                }
                kotlinx.coroutines.internal.g gVar = new kotlinx.coroutines.internal.g(8, true);
                gVar.a((Runnable) obj);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13554f;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, gVar)) {
                        z10 = true;
                        break;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
                if (z10) {
                    break;
                }
            }
        }
        while (i0() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            c cVar = (c) this._delayed;
            if (cVar == null || (bVarF = cVar.f()) == null) {
                return;
            } else {
                d0(jNanoTime, bVarF);
            }
        }
    }
}
