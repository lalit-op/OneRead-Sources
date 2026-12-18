package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class g<T> extends z<T> implements f<T>, gh.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13561g = AtomicIntegerFieldUpdater.newUpdater(g.class, "_decision");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13562h = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_state");
    private volatile /* synthetic */ int _decision;
    private volatile /* synthetic */ Object _state;
    public final kotlin.coroutines.c<T> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CoroutineContext f13563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b0 f13564f;

    public g(kotlin.coroutines.c cVar) {
        super(1);
        this.d = cVar;
        this.f13563e = cVar.getContext();
        this._decision = 0;
        this._state = b.f13546a;
    }

    public static void r(Object obj, lh.l lVar) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + lVar + ", already has " + obj).toString());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0035  */
    public static void s(g gVar, Object obj, int i10) {
        boolean z10;
        Object mVar;
        b0 b0Var;
        do {
            lh.l lVar = null;
            Object obj2 = gVar._state;
            z10 = true;
            if (!(obj2 instanceof w0)) {
                if (obj2 instanceof h) {
                    h hVar = (h) obj2;
                    hVar.getClass();
                    if (h.f13566c.compareAndSet(hVar, 0, 1)) {
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            w0 w0Var = (w0) obj2;
            if (obj instanceof n) {
                mVar = obj;
            } else {
                if ((i10 == 1 || i10 == 2) && (w0Var instanceof d)) {
                    mVar = new m(obj, w0Var instanceof d ? (d) w0Var : null, lVar, (CancellationException) null, 16);
                } else {
                    mVar = obj;
                }
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13562h;
            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj2, mVar)) {
                if (atomicReferenceFieldUpdater.get(gVar) != obj2) {
                    z10 = false;
                    break;
                }
            }
        } while (!z10);
        if (!gVar.q() && (b0Var = gVar.f13564f) != null) {
            b0Var.dispose();
            gVar.f13564f = v0.f13667a;
        }
        gVar.l(i10);
    }

    @Override // kotlinx.coroutines.z
    public final void a(Object obj, CancellationException cancellationException) {
        while (true) {
            Object obj2 = this._state;
            if (obj2 instanceof w0) {
                throw new IllegalStateException("Not completed".toString());
            }
            if (obj2 instanceof n) {
                return;
            }
            boolean z10 = false;
            if (obj2 instanceof m) {
                m mVar = (m) obj2;
                if (!(!(mVar.f13609e != null))) {
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                m mVarA = m.a(mVar, null, cancellationException, 15);
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13562h;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, mVarA)) {
                        z10 = true;
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
                if (z10) {
                    d dVar = mVar.f13607b;
                    if (dVar != null) {
                        h(dVar, cancellationException);
                    }
                    lh.l<Throwable, eh.d> lVar = mVar.f13608c;
                    if (lVar != null) {
                        j(lVar, cancellationException);
                        return;
                    }
                    return;
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13562h;
                m mVar2 = new m(obj2, (d) null, (lh.l) null, cancellationException, 14);
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj2, mVar2)) {
                        z10 = true;
                        break;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj2);
                if (z10) {
                    return;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.z
    public final kotlin.coroutines.c<T> b() {
        return this.d;
    }

    @Override // kotlinx.coroutines.f
    public final void c(CoroutineDispatcher coroutineDispatcher, eh.d dVar) {
        kotlin.coroutines.c<T> cVar = this.d;
        kotlinx.coroutines.internal.c cVar2 = cVar instanceof kotlinx.coroutines.internal.c ? (kotlinx.coroutines.internal.c) cVar : null;
        s(this, dVar, (cVar2 != null ? cVar2.d : null) == coroutineDispatcher ? 4 : this.f13670c);
    }

    @Override // kotlinx.coroutines.z
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.z
    public final <T> T e(Object obj) {
        return obj instanceof m ? (T) ((m) obj).f13606a : obj;
    }

    @Override // kotlinx.coroutines.z
    public final Object g() {
        return this._state;
    }

    @Override // gh.b
    public final gh.b getCallerFrame() {
        kotlin.coroutines.c<T> cVar = this.d;
        if (cVar instanceof gh.b) {
            return (gh.b) cVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.c
    public final CoroutineContext getContext() {
        return this.f13563e;
    }

    public final void h(d dVar, Throwable th2) {
        try {
            dVar.a(th2);
        } catch (Throwable th3) {
            fd.b.I(this.f13563e, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final void i(lh.l<? super Throwable, eh.d> lVar, Throwable th2) {
        try {
            lVar.invoke(th2);
        } catch (Throwable th3) {
            fd.b.I(this.f13563e, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final void j(lh.l<? super Throwable, eh.d> lVar, Throwable th2) {
        try {
            lVar.invoke(th2);
        } catch (Throwable th3) {
            fd.b.I(this.f13563e, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    public final void k(Throwable th2) {
        Object obj;
        boolean z10;
        boolean z11;
        b0 b0Var;
        do {
            obj = this._state;
            if (!(obj instanceof w0)) {
                return;
            }
            z10 = obj instanceof d;
            h hVar = new h(this, th2, z10);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13562h;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, hVar)) {
                    z11 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                    z11 = false;
                    break;
                }
            }
        } while (!z11);
        d dVar = z10 ? (d) obj : null;
        if (dVar != null) {
            h(dVar, th2);
        }
        if (!q() && (b0Var = this.f13564f) != null) {
            b0Var.dispose();
            this.f13564f = v0.f13667a;
        }
        l(this.f13670c);
    }

    public final void l(int i10) {
        boolean z10;
        while (true) {
            int i11 = this._decision;
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                z10 = false;
                break;
            } else if (f13561g.compareAndSet(this, 0, 2)) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            return;
        }
        kotlin.coroutines.c<T> cVar = this.d;
        boolean z11 = i10 == 4;
        if (!z11 && (cVar instanceof kotlinx.coroutines.internal.c)) {
            boolean z12 = i10 == 1 || i10 == 2;
            int i12 = this.f13670c;
            if (z12 == (i12 == 1 || i12 == 2)) {
                CoroutineDispatcher coroutineDispatcher = ((kotlinx.coroutines.internal.c) cVar).d;
                CoroutineContext context = cVar.getContext();
                if (coroutineDispatcher.X()) {
                    coroutineDispatcher.W(context, this);
                    return;
                }
                e0 e0VarA = c1.a();
                if (e0VarA.f13552c >= 4294967296L) {
                    e0VarA.Z(this);
                    return;
                }
                e0VarA.a0(true);
                try {
                    a0.a.O(this, this.d, true);
                    do {
                    } while (e0VarA.b0());
                } catch (Throwable th2) {
                    try {
                        f(th2, null);
                    } finally {
                        e0VarA.Y();
                    }
                }
                return;
            }
        }
        a0.a.O(this, cVar, z11);
    }

    public final Object m() {
        boolean z10;
        n0 n0Var;
        kotlinx.coroutines.internal.c cVar;
        Throwable thK;
        Throwable thK2;
        boolean zQ = q();
        while (true) {
            int i10 = this._decision;
            if (i10 != 0) {
                if (i10 != 2) {
                    throw new IllegalStateException("Already suspended".toString());
                }
                z10 = false;
                break;
            }
            if (f13561g.compareAndSet(this, 0, 1)) {
                z10 = true;
                break;
            }
        }
        v0 v0Var = v0.f13667a;
        if (z10) {
            if (this.f13564f == null) {
                o();
            }
            if (zQ) {
                kotlin.coroutines.c<T> cVar2 = this.d;
                cVar = cVar2 instanceof kotlinx.coroutines.internal.c ? (kotlinx.coroutines.internal.c) cVar2 : null;
                if (cVar != null && (thK2 = cVar.k(this)) != null) {
                    b0 b0Var = this.f13564f;
                    if (b0Var != null) {
                        b0Var.dispose();
                        this.f13564f = v0Var;
                    }
                    k(thK2);
                }
            }
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        if (zQ) {
            kotlin.coroutines.c<T> cVar3 = this.d;
            cVar = cVar3 instanceof kotlinx.coroutines.internal.c ? (kotlinx.coroutines.internal.c) cVar3 : null;
            if (cVar != null && (thK = cVar.k(this)) != null) {
                b0 b0Var2 = this.f13564f;
                if (b0Var2 != null) {
                    b0Var2.dispose();
                    this.f13564f = v0Var;
                }
                k(thK);
            }
        }
        Object obj = this._state;
        if (obj instanceof n) {
            throw ((n) obj).f13613a;
        }
        int i11 = this.f13670c;
        if (!(i11 == 1 || i11 == 2) || (n0Var = (n0) this.f13563e.get(n0.b.f13614a)) == null || n0Var.a()) {
            return e(obj);
        }
        CancellationException cancellationExceptionQ = n0Var.q();
        a(obj, cancellationExceptionQ);
        throw cancellationExceptionQ;
    }

    public final void n() {
        b0 b0VarO = o();
        if (b0VarO != null && (!(this._state instanceof w0))) {
            b0VarO.dispose();
            this.f13564f = v0.f13667a;
        }
    }

    public final b0 o() {
        n0 n0Var = (n0) this.f13563e.get(n0.b.f13614a);
        if (n0Var == null) {
            return null;
        }
        b0 b0VarA = n0.a.a(n0Var, true, new i(this), 2);
        this.f13564f = b0VarA;
        return b0VarA;
    }

    public final void p(lh.l<? super Throwable, eh.d> lVar) {
        d l0Var = lVar instanceof d ? (d) lVar : new l0(lVar);
        while (true) {
            Object obj = this._state;
            boolean z10 = false;
            if (obj instanceof b) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13562h;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, l0Var)) {
                        z10 = true;
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
                if (z10) {
                    return;
                }
            } else {
                if (obj instanceof d) {
                    r(obj, lVar);
                    throw null;
                }
                boolean z11 = obj instanceof n;
                if (z11) {
                    n nVar = (n) obj;
                    nVar.getClass();
                    if (!n.f13612b.compareAndSet(nVar, 0, 1)) {
                        r(obj, lVar);
                        throw null;
                    }
                    if (obj instanceof h) {
                        if (!z11) {
                            nVar = null;
                        }
                        i(lVar, nVar != null ? nVar.f13613a : null);
                        return;
                    }
                    return;
                }
                if (obj instanceof m) {
                    m mVar = (m) obj;
                    if (mVar.f13607b != null) {
                        r(obj, lVar);
                        throw null;
                    }
                    Throwable th2 = mVar.f13609e;
                    if (th2 != null) {
                        i(lVar, th2);
                        return;
                    }
                    m mVarA = m.a(mVar, l0Var, null, 29);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13562h;
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, mVarA)) {
                            z10 = true;
                            break;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == obj);
                    if (z10) {
                        return;
                    }
                } else {
                    m mVar2 = new m(obj, l0Var, (lh.l) null, (CancellationException) null, 28);
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = f13562h;
                    do {
                        if (atomicReferenceFieldUpdater3.compareAndSet(this, obj, mVar2)) {
                            z10 = true;
                            break;
                        }
                    } while (atomicReferenceFieldUpdater3.get(this) == obj);
                    if (z10) {
                        return;
                    }
                }
            }
        }
    }

    public final boolean q() {
        return (this.f13670c == 2) && ((kotlinx.coroutines.internal.c) this.d).h();
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        Throwable thM14exceptionOrNullimpl = Result.m14exceptionOrNullimpl(obj);
        if (thM14exceptionOrNullimpl != null) {
            obj = new n(false, thM14exceptionOrNullimpl);
        }
        s(this, obj, this.f13670c);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("CancellableContinuation(");
        sb2.append(u.d(this.d));
        sb2.append("){");
        Object obj = this._state;
        if (obj instanceof w0) {
            str = "Active";
        } else {
            str = obj instanceof h ? "Cancelled" : "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(u.c(this));
        return sb2.toString();
    }
}
