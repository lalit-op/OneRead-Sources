package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.e0;
import kotlinx.coroutines.u;
import kotlinx.coroutines.v0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes2.dex */
public final class c<T> extends z<T> implements gh.b, kotlin.coroutines.c<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13579h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_reusableCancellableContinuation");
    private volatile /* synthetic */ Object _reusableCancellableContinuation;
    public final CoroutineDispatcher d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.coroutines.c<T> f13580e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f13581f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f13582g;

    /* JADX WARN: Multi-variable type inference failed */
    public c(CoroutineDispatcher coroutineDispatcher, kotlin.coroutines.c<? super T> cVar) {
        super(-1);
        this.d = coroutineDispatcher;
        this.f13580e = cVar;
        this.f13581f = a.m.f38v;
        Object objFold = getContext().fold(0, ThreadContextKt.f13575b);
        kotlin.jvm.internal.f.c(objFold);
        this.f13582g = objFold;
        this._reusableCancellableContinuation = null;
    }

    @Override // kotlinx.coroutines.z
    public final void a(Object obj, CancellationException cancellationException) {
        if (obj instanceof kotlinx.coroutines.o) {
            ((kotlinx.coroutines.o) obj).f13616b.invoke(cancellationException);
        }
    }

    @Override // kotlinx.coroutines.z
    public final kotlin.coroutines.c<T> b() {
        return this;
    }

    @Override // kotlinx.coroutines.z
    public final Object g() {
        Object obj = this.f13581f;
        this.f13581f = a.m.f38v;
        return obj;
    }

    @Override // gh.b
    public final gh.b getCallerFrame() {
        kotlin.coroutines.c<T> cVar = this.f13580e;
        if (cVar instanceof gh.b) {
            return (gh.b) cVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.c
    public final CoroutineContext getContext() {
        return this.f13580e.getContext();
    }

    public final boolean h() {
        return this._reusableCancellableContinuation != null;
    }

    public final boolean i(CancellationException cancellationException) {
        while (true) {
            Object obj = this._reusableCancellableContinuation;
            xg.b bVar = a.m.f39w;
            boolean z10 = true;
            boolean z11 = false;
            if (kotlin.jvm.internal.f.a(obj, bVar)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13579h;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, bVar, cancellationException)) {
                        z11 = true;
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == bVar);
                if (z11) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13579h;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, null)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    return false;
                }
            }
        }
    }

    public final void j() {
        b0 b0Var;
        Object obj = this._reusableCancellableContinuation;
        kotlinx.coroutines.g gVar = obj instanceof kotlinx.coroutines.g ? (kotlinx.coroutines.g) obj : null;
        if (gVar == null || (b0Var = gVar.f13564f) == null) {
            return;
        }
        b0Var.dispose();
        gVar.f13564f = v0.f13667a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0032  */
    /* JADX WARN: Code duplicated, block: B:23:0x0035  */
    public final Throwable k(kotlinx.coroutines.f<?> fVar) {
        boolean z10;
        do {
            Object obj = this._reusableCancellableContinuation;
            xg.b bVar = a.m.f39w;
            z10 = false;
            if (obj != bVar) {
                if (!(obj instanceof Throwable)) {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13579h;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        if (z10) {
                            return (Throwable) obj;
                        }
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                z10 = true;
                if (z10) {
                    return (Throwable) obj;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13579h;
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(this, bVar, fVar)) {
                    z10 = true;
                    break;
                }
            } while (atomicReferenceFieldUpdater2.get(this) == bVar);
        } while (!z10);
        return null;
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        kotlin.coroutines.c<T> cVar = this.f13580e;
        CoroutineContext context = cVar.getContext();
        Throwable thM14exceptionOrNullimpl = Result.m14exceptionOrNullimpl(obj);
        Object nVar = thM14exceptionOrNullimpl == null ? obj : new kotlinx.coroutines.n(false, thM14exceptionOrNullimpl);
        CoroutineDispatcher coroutineDispatcher = this.d;
        if (coroutineDispatcher.X()) {
            this.f13581f = nVar;
            this.f13670c = 0;
            coroutineDispatcher.W(context, this);
            return;
        }
        e0 e0VarA = c1.a();
        if (e0VarA.f13552c >= 4294967296L) {
            this.f13581f = nVar;
            this.f13670c = 0;
            e0VarA.Z(this);
            return;
        }
        e0VarA.a0(true);
        try {
            CoroutineContext context2 = getContext();
            Object objB = ThreadContextKt.b(context2, this.f13582g);
            try {
                cVar.resumeWith(obj);
                eh.d dVar = eh.d.f10775a;
                ThreadContextKt.a(context2, objB);
                while (e0VarA.b0()) {
                }
            } catch (Throwable th2) {
                ThreadContextKt.a(context2, objB);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                f(th3, null);
            } finally {
                e0VarA.Y();
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + u.d(this.f13580e) + ']';
    }
}
