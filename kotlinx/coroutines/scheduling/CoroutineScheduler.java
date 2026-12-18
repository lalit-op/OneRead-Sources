package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.random.Random;
import kotlinx.coroutines.u;

/* JADX INFO: loaded from: classes2.dex */
public final class CoroutineScheduler implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13634c;
    volatile /* synthetic */ long controlState;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f13635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f13636f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.internal.l<b> f13637g;
    private volatile /* synthetic */ long parkedWorkersStack;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final xg.b f13631k = new xg.b("NOT_IN_STACK");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f13628h = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f13629i = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13630j = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated");

    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED
    }

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13639a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            iArr[WorkerState.PARKING.ordinal()] = 1;
            iArr[WorkerState.BLOCKING.ordinal()] = 2;
            iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            iArr[WorkerState.DORMANT.ordinal()] = 4;
            iArr[WorkerState.TERMINATED.ordinal()] = 5;
            f13639a = iArr;
        }
    }

    public final class b extends Thread {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f13640h = AtomicIntegerFieldUpdater.newUpdater(b.class, "workerCtl");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l f13641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WorkerState f13642b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f13643c;
        public long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f13644e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f13645f;
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;
        volatile /* synthetic */ int workerCtl;

        public b() {
            throw null;
        }

        public b(int i10) {
            setDaemon(true);
            this.f13641a = new l();
            this.f13642b = WorkerState.DORMANT;
            this.workerCtl = 0;
            this.nextParkedWorker = CoroutineScheduler.f13631k;
            this.f13644e = Random.Default.nextInt();
            f(i10);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x0095  */
        public final f a(boolean z10) {
            boolean z11;
            f fVarD;
            f fVarE;
            f fVarE2;
            boolean z12;
            if (this.f13642b == WorkerState.CPU_ACQUIRED) {
                z11 = true;
            } else {
                CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                while (true) {
                    long j10 = coroutineScheduler.controlState;
                    if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                        z12 = false;
                        break;
                    }
                    if (CoroutineScheduler.f13629i.compareAndSet(coroutineScheduler, j10, j10 - 4398046511104L)) {
                        z12 = true;
                        break;
                    }
                }
                if (z12) {
                    this.f13642b = WorkerState.CPU_ACQUIRED;
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            if (!z11) {
                if (z10) {
                    l lVar = this.f13641a;
                    lVar.getClass();
                    fVarD = (f) l.f13661b.getAndSet(lVar, null);
                    if (fVarD == null) {
                        fVarD = lVar.d();
                    }
                    if (fVarD == null) {
                        fVarD = CoroutineScheduler.this.f13636f.d();
                    }
                } else {
                    fVarD = CoroutineScheduler.this.f13636f.d();
                }
                return fVarD == null ? i(true) : fVarD;
            }
            if (z10) {
                boolean z13 = d(CoroutineScheduler.this.f13632a * 2) == 0;
                if (z13 && (fVarE2 = e()) != null) {
                    return fVarE2;
                }
                l lVar2 = this.f13641a;
                lVar2.getClass();
                f fVar = (f) l.f13661b.getAndSet(lVar2, null);
                f fVarD2 = fVar == null ? lVar2.d() : fVar;
                if (fVarD2 != null) {
                    return fVarD2;
                }
                if (!z13 && (fVarE = e()) != null) {
                    return fVarE;
                }
            } else {
                f fVarE3 = e();
                if (fVarE3 != null) {
                    return fVarE3;
                }
            }
            return i(false);
        }

        public final int b() {
            return this.indexInArray;
        }

        public final Object c() {
            return this.nextParkedWorker;
        }

        public final int d(int i10) {
            int i11 = this.f13644e;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f13644e = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER) % i10;
        }

        public final f e() {
            c cVar;
            int iD = d(2);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            if (iD == 0) {
                f fVarD = coroutineScheduler.f13635e.d();
                if (fVarD != null) {
                    return fVarD;
                }
                cVar = coroutineScheduler.f13636f;
            } else {
                f fVarD2 = coroutineScheduler.f13636f.d();
                if (fVarD2 != null) {
                    return fVarD2;
                }
                cVar = coroutineScheduler.f13635e;
            }
            return cVar.d();
        }

        public final void f(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(CoroutineScheduler.this.d);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void g(Object obj) {
            this.nextParkedWorker = obj;
        }

        public final boolean h(WorkerState workerState) {
            WorkerState workerState2 = this.f13642b;
            boolean z10 = workerState2 == WorkerState.CPU_ACQUIRED;
            if (z10) {
                CoroutineScheduler.f13629i.addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState2 != workerState) {
                this.f13642b = workerState;
            }
            return z10;
        }

        public final f i(boolean z10) {
            long jF;
            int i10 = (int) (CoroutineScheduler.this.controlState & 2097151);
            if (i10 < 2) {
                return null;
            }
            int iD = d(i10);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i11 = 0; i11 < i10; i11++) {
                iD++;
                if (iD > i10) {
                    iD = 1;
                }
                b bVarB = coroutineScheduler.f13637g.b(iD);
                if (bVarB != null && bVarB != this) {
                    l lVar = this.f13641a;
                    l lVar2 = bVarB.f13641a;
                    if (z10) {
                        jF = lVar.e(lVar2);
                    } else {
                        lVar.getClass();
                        f fVarD = lVar2.d();
                        if (fVarD != null) {
                            lVar.a(fVarD, false);
                            jF = -1;
                        } else {
                            jF = lVar.f(lVar2, false);
                        }
                    }
                    if (jF == -1) {
                        l lVar3 = this.f13641a;
                        lVar3.getClass();
                        f fVar = (f) l.f13661b.getAndSet(lVar3, null);
                        return fVar == null ? lVar3.d() : fVar;
                    }
                    if (jF > 0) {
                        jMin = Math.min(jMin, jF);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.d = jMin;
            return null;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    if (!CoroutineScheduler.this.isTerminated()) {
                        WorkerState workerState = this.f13642b;
                        WorkerState workerState2 = WorkerState.TERMINATED;
                        if (workerState == workerState2) {
                            break loop0;
                        }
                        f fVarA = a(this.f13645f);
                        if (fVarA != null) {
                            this.d = 0L;
                            int iB = fVarA.f13651b.b();
                            this.f13643c = 0L;
                            if (this.f13642b == WorkerState.PARKING) {
                                this.f13642b = WorkerState.BLOCKING;
                            }
                            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
                            if (iB != 0 && h(WorkerState.BLOCKING) && !coroutineScheduler.r() && !coroutineScheduler.q(coroutineScheduler.controlState)) {
                                coroutineScheduler.r();
                            }
                            coroutineScheduler.getClass();
                            try {
                                fVarA.run();
                            } catch (Throwable th2) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                            }
                            if (iB != 0) {
                                CoroutineScheduler.f13629i.addAndGet(coroutineScheduler, -2097152L);
                                if (this.f13642b == workerState2) {
                                    break;
                                }
                                this.f13642b = WorkerState.DORMANT;
                                break;
                            }
                            break;
                        }
                        this.f13645f = false;
                        if (this.d == 0) {
                            if (this.nextParkedWorker != CoroutineScheduler.f13631k) {
                                this.workerCtl = -1;
                                while (true) {
                                    if (!(this.nextParkedWorker != CoroutineScheduler.f13631k) || this.workerCtl != -1 || CoroutineScheduler.this.isTerminated()) {
                                        break;
                                    }
                                    WorkerState workerState3 = this.f13642b;
                                    WorkerState workerState4 = WorkerState.TERMINATED;
                                    if (workerState3 == workerState4) {
                                        break;
                                    }
                                    h(WorkerState.PARKING);
                                    Thread.interrupted();
                                    if (this.f13643c == 0) {
                                        this.f13643c = System.nanoTime() + CoroutineScheduler.this.f13634c;
                                    }
                                    LockSupport.parkNanos(CoroutineScheduler.this.f13634c);
                                    if (System.nanoTime() - this.f13643c >= 0) {
                                        this.f13643c = 0L;
                                        CoroutineScheduler coroutineScheduler2 = CoroutineScheduler.this;
                                        synchronized (coroutineScheduler2.f13637g) {
                                            if (!coroutineScheduler2.isTerminated() && ((int) (coroutineScheduler2.controlState & 2097151)) > coroutineScheduler2.f13632a && f13640h.compareAndSet(this, -1, 1)) {
                                                int i10 = this.indexInArray;
                                                f(0);
                                                coroutineScheduler2.m(this, i10, 0);
                                                int andDecrement = (int) (CoroutineScheduler.f13629i.getAndDecrement(coroutineScheduler2) & 2097151);
                                                if (andDecrement != i10) {
                                                    b bVarB = coroutineScheduler2.f13637g.b(andDecrement);
                                                    kotlin.jvm.internal.f.c(bVarB);
                                                    b bVar = bVarB;
                                                    coroutineScheduler2.f13637g.c(i10, bVar);
                                                    bVar.f(i10);
                                                    coroutineScheduler2.m(bVar, andDecrement, i10);
                                                }
                                                coroutineScheduler2.f13637g.c(andDecrement, null);
                                                eh.d dVar = eh.d.f10775a;
                                                this.f13642b = workerState4;
                                            }
                                        }
                                    }
                                }
                            } else {
                                CoroutineScheduler.this.h(this);
                            }
                        } else {
                            if (z10) {
                                h(WorkerState.PARKING);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.d);
                                this.d = 0L;
                                break;
                            }
                            z10 = true;
                        }
                    } else {
                        break loop0;
                    }
                }
            }
            h(WorkerState.TERMINATED);
        }
    }

    public CoroutineScheduler(int i10, int i11, long j10, String str) {
        this.f13632a = i10;
        this.f13633b = i11;
        this.f13634c = j10;
        this.d = str;
        if (!(i10 >= 1)) {
            throw new IllegalArgumentException(a.j.h("Core pool size ", i10, " should be at least 1").toString());
        }
        if (!(i11 >= i10)) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.c("Max pool size ", i11, " should be greater than or equals to core pool size ", i10).toString());
        }
        if (!(i11 <= 2097150)) {
            throw new IllegalArgumentException(a.j.h("Max pool size ", i11, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (!(j10 > 0)) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.f13635e = new c();
        this.f13636f = new c();
        this.parkedWorkersStack = 0L;
        this.f13637g = new kotlinx.coroutines.internal.l<>(i10 + 1);
        this.controlState = ((long) i10) << 42;
        this._isTerminated = 0;
    }

    public final int a() {
        synchronized (this.f13637g) {
            if (this._isTerminated != 0) {
                return -1;
            }
            long j10 = this.controlState;
            int i10 = (int) (j10 & 2097151);
            int i11 = i10 - ((int) ((j10 & 4398044413952L) >> 21));
            if (i11 < 0) {
                i11 = 0;
            }
            if (i11 >= this.f13632a) {
                return 0;
            }
            if (i10 >= this.f13633b) {
                return 0;
            }
            int i12 = ((int) (this.controlState & 2097151)) + 1;
            if (!(i12 > 0 && this.f13637g.b(i12) == null)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            b bVar = new b(i12);
            this.f13637g.c(i12, bVar);
            if (!(i12 == ((int) (2097151 & f13629i.incrementAndGet(this))))) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            bVar.start();
            return i11 + 1;
        }
    }

    public final void b(Runnable runnable, g gVar, boolean z10) {
        f iVar;
        f fVarA;
        j.f13657e.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof f) {
            iVar = (f) runnable;
            iVar.f13650a = jNanoTime;
            iVar.f13651b = gVar;
        } else {
            iVar = new i(runnable, jNanoTime, gVar);
        }
        Thread threadCurrentThread = Thread.currentThread();
        b bVar = null;
        b bVar2 = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
        if (bVar2 != null && kotlin.jvm.internal.f.a(CoroutineScheduler.this, this)) {
            bVar = bVar2;
        }
        if (bVar == null || bVar.f13642b == WorkerState.TERMINATED || (iVar.f13651b.b() == 0 && bVar.f13642b == WorkerState.BLOCKING)) {
            fVarA = iVar;
        } else {
            bVar.f13645f = true;
            fVarA = bVar.f13641a.a(iVar, z10);
        }
        if (fVarA != null) {
            if (!(fVarA.f13651b.b() == 1 ? this.f13636f : this.f13635e).a(fVarA)) {
                throw new RejectedExecutionException(alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder(), this.d, " was terminated"));
            }
        }
        boolean z11 = z10 && bVar != null;
        if (iVar.f13651b.b() == 0) {
            if (z11 || r() || q(this.controlState)) {
                return;
            }
            r();
            return;
        }
        long jAddAndGet = f13629i.addAndGet(this, 2097152L);
        if (z11 || r() || q(jAddAndGet)) {
            return;
        }
        r();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i10;
        f fVarD;
        boolean z10;
        if (f13630j.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            b bVar = threadCurrentThread instanceof b ? (b) threadCurrentThread : null;
            if (bVar == null || !kotlin.jvm.internal.f.a(CoroutineScheduler.this, this)) {
                bVar = null;
            }
            synchronized (this.f13637g) {
                i10 = (int) (this.controlState & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    b bVarB = this.f13637g.b(i11);
                    kotlin.jvm.internal.f.c(bVarB);
                    b bVar2 = bVarB;
                    if (bVar2 != bVar) {
                        while (bVar2.isAlive()) {
                            LockSupport.unpark(bVar2);
                            bVar2.join(10000L);
                        }
                        l lVar = bVar2.f13641a;
                        c cVar = this.f13636f;
                        lVar.getClass();
                        f fVar = (f) l.f13661b.getAndSet(lVar, null);
                        if (fVar != null) {
                            cVar.a(fVar);
                        }
                        do {
                            f fVarD2 = lVar.d();
                            if (fVarD2 == null) {
                                z10 = false;
                            } else {
                                cVar.a(fVarD2);
                                z10 = true;
                            }
                        } while (z10);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f13636f.b();
            this.f13635e.b();
            while (true) {
                if (bVar != null) {
                    fVarD = bVar.a(true);
                    if (fVarD == null) {
                        fVarD = this.f13635e.d();
                        if (fVarD == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    fVarD = this.f13635e.d();
                    if (fVarD == null && (fVarD = this.f13636f.d()) == null) {
                        break;
                    }
                }
                try {
                    fVarD.run();
                } catch (Throwable th2) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                }
            }
            if (bVar != null) {
                bVar.h(WorkerState.TERMINATED);
            }
            this.parkedWorkersStack = 0L;
            this.controlState = 0L;
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable, j.f13658f, false);
    }

    public final void h(b bVar) {
        long j10;
        int iB;
        if (bVar.c() != f13631k) {
            return;
        }
        do {
            j10 = this.parkedWorkersStack;
            iB = bVar.b();
            bVar.g(this.f13637g.b((int) (2097151 & j10)));
        } while (!f13628h.compareAndSet(this, j10, ((long) iB) | ((2097152 + j10) & (-2097152))));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final boolean isTerminated() {
        return this._isTerminated;
    }

    public final void m(b bVar, int i10, int i11) {
        while (true) {
            long j10 = this.parkedWorkersStack;
            int iB = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iB == i10) {
                if (i11 == 0) {
                    b bVar2 = bVar;
                    do {
                        Object objC = bVar2.c();
                        if (objC == f13631k) {
                            iB = -1;
                            break;
                        } else if (objC == null) {
                            iB = 0;
                            break;
                        } else {
                            bVar2 = (b) objC;
                            iB = bVar2.b();
                        }
                    } while (iB == 0);
                } else {
                    iB = i11;
                }
            }
            if (iB >= 0 && f13628h.compareAndSet(this, j10, j11 | ((long) iB))) {
                return;
            }
        }
    }

    public final boolean q(long j10) {
        int i10 = ((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = this.f13632a;
        if (i10 < i11) {
            int iA = a();
            if (iA == 1 && i11 > 1) {
                a();
            }
            if (iA > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean r() {
        xg.b bVar;
        int iB;
        while (true) {
            long j10 = this.parkedWorkersStack;
            b bVarB = this.f13637g.b((int) (2097151 & j10));
            if (bVarB == null) {
                bVarB = null;
            } else {
                long j11 = (2097152 + j10) & (-2097152);
                b bVar2 = bVarB;
                do {
                    Object objC = bVar2.c();
                    bVar = f13631k;
                    if (objC == bVar) {
                        iB = -1;
                        break;
                    }
                    if (objC == null) {
                        iB = 0;
                        break;
                    }
                    bVar2 = (b) objC;
                    iB = bVar2.b();
                } while (iB == 0);
                if (iB >= 0 && f13628h.compareAndSet(this, j10, ((long) iB) | j11)) {
                    bVarB.g(bVar);
                }
            }
            if (bVarB == null) {
                return false;
            }
            if (b.f13640h.compareAndSet(bVarB, -1, 0)) {
                LockSupport.unpark(bVarB);
                return true;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2;
        char c4;
        ArrayList arrayList = new ArrayList();
        int iA = this.f13637g.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            b bVarB = this.f13637g.b(i15);
            if (bVarB != null) {
                int iC = bVarB.f13641a.c();
                int i16 = a.f13639a[bVarB.f13642b.ordinal()];
                if (i16 != 1) {
                    if (i16 == 2) {
                        i11++;
                        sb2 = new StringBuilder();
                        sb2.append(iC);
                        c4 = 'b';
                    } else if (i16 == 3) {
                        i10++;
                        sb2 = new StringBuilder();
                        sb2.append(iC);
                        c4 = 'c';
                    } else if (i16 == 4) {
                        i13++;
                        if (iC > 0) {
                            sb2 = new StringBuilder();
                            sb2.append(iC);
                            c4 = 'd';
                        }
                    } else if (i16 == 5) {
                        i14++;
                    }
                    sb2.append(c4);
                    arrayList.add(sb2.toString());
                } else {
                    i12++;
                }
            }
        }
        long j10 = this.controlState;
        return this.d + '@' + u.c(this) + "[Pool Size {core = " + this.f13632a + ", max = " + this.f13633b + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f13635e.c() + ", global blocking queue size = " + this.f13636f.c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f13632a - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }
}
