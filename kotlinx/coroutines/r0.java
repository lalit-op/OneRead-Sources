package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;

/* JADX INFO: loaded from: classes2.dex */
public class r0 implements n0, l, x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13619a = AtomicReferenceFieldUpdater.newUpdater(r0.class, Object.class, "_state");
    private volatile /* synthetic */ Object _parentHandle;
    private volatile /* synthetic */ Object _state;

    public static final class a extends q0 {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final r0 f13620e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b f13621f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final k f13622g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f13623h;

        public a(r0 r0Var, b bVar, k kVar, Object obj) {
            this.f13620e = r0Var;
            this.f13621f = bVar;
            this.f13622g = kVar;
            this.f13623h = obj;
        }

        @Override // lh.l
        public final /* bridge */ /* synthetic */ eh.d invoke(Throwable th2) {
            k(th2);
            return eh.d.f10775a;
        }

        @Override // kotlinx.coroutines.p
        public final void k(Throwable th2) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r0.f13619a;
            r0 r0Var = this.f13620e;
            r0Var.getClass();
            k kVarE = r0.E(this.f13622g);
            b bVar = this.f13621f;
            Object obj = this.f13623h;
            if (kVarE == null || !r0Var.U(bVar, kVarE, obj)) {
                r0Var.e(r0Var.n(bVar, obj));
            }
        }
    }

    public static final class b implements j0 {
        private volatile /* synthetic */ Object _rootCause;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u0 f13624a;
        private volatile /* synthetic */ int _isCompleting = 0;
        private volatile /* synthetic */ Object _exceptionsHolder = null;

        public b(u0 u0Var, Throwable th2) {
            this.f13624a = u0Var;
            this._rootCause = th2;
        }

        @Override // kotlinx.coroutines.j0
        public final boolean a() {
            return ((Throwable) this._rootCause) == null;
        }

        public final void b(Throwable th2) {
            Throwable th3 = (Throwable) this._rootCause;
            if (th3 == null) {
                this._rootCause = th2;
                return;
            }
            if (th2 == th3) {
                return;
            }
            Object obj = this._exceptionsHolder;
            if (obj == null) {
                this._exceptionsHolder = th2;
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (obj instanceof ArrayList) {
                    ((ArrayList) obj).add(th2);
                    return;
                } else {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
            }
            if (th2 == obj) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(obj);
            arrayList.add(th2);
            this._exceptionsHolder = arrayList;
        }

        @Override // kotlinx.coroutines.j0
        public final u0 c() {
            return this.f13624a;
        }

        public final Throwable d() {
            return (Throwable) this._rootCause;
        }

        public final boolean e() {
            return ((Throwable) this._rootCause) != null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
        public final boolean f() {
            return this._isCompleting;
        }

        public final boolean g() {
            return this._exceptionsHolder == a.m.f36s;
        }

        public final ArrayList h(Throwable th2) {
            ArrayList arrayList;
            Object obj = this._exceptionsHolder;
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
                arrayList = (ArrayList) obj;
            }
            Throwable th3 = (Throwable) this._rootCause;
            if (th3 != null) {
                arrayList.add(0, th3);
            }
            if (th2 != null && !kotlin.jvm.internal.f.a(th2, th3)) {
                arrayList.add(th2);
            }
            this._exceptionsHolder = a.m.f36s;
            return arrayList;
        }

        public final void i() {
            this._isCompleting = 1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
        public final String toString() {
            return "Finishing[cancelling=" + e() + ", completing=" + ((boolean) this._isCompleting) + ", rootCause=" + ((Throwable) this._rootCause) + ", exceptions=" + this._exceptionsHolder + ", list=" + this.f13624a + ']';
        }
    }

    public static final class c extends LockFreeLinkedListNode.a {
        public final /* synthetic */ r0 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Object f13625e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(LockFreeLinkedListNode lockFreeLinkedListNode, r0 r0Var, Object obj) {
            super(lockFreeLinkedListNode);
            this.d = r0Var;
            this.f13625e = obj;
        }

        @Override // kotlinx.coroutines.internal.a
        public final xg.b c(Object obj) {
            if (this.d.w() == this.f13625e) {
                return null;
            }
            return fd.b.f11337k;
        }
    }

    public r0(boolean z10) {
        this._state = z10 ? a.m.f37u : a.m.t;
        this._parentHandle = null;
    }

    public static k E(LockFreeLinkedListNode lockFreeLinkedListNode) {
        while (lockFreeLinkedListNode.i()) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.h();
        }
        while (true) {
            lockFreeLinkedListNode = lockFreeLinkedListNode.g();
            if (!lockFreeLinkedListNode.i()) {
                if (lockFreeLinkedListNode instanceof k) {
                    return (k) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof u0) {
                    return null;
                }
            }
        }
    }

    public static String Q(Object obj) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (bVar.e()) {
                return "Cancelling";
            }
            if (bVar.f()) {
                return "Completing";
            }
        } else {
            if (!(obj instanceof j0)) {
                return obj instanceof n ? "Cancelled" : "Completed";
            }
            if (!((j0) obj).a()) {
                return "New";
            }
        }
        return "Active";
    }

    public boolean A() {
        return false;
    }

    public final Object B(Object obj) {
        Object objT;
        do {
            objT = T(w(), obj);
            if (objT == a.m.f32o) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                n nVar = obj instanceof n ? (n) obj : null;
                throw new IllegalStateException(str, nVar != null ? nVar.f13613a : null);
            }
        } while (objT == a.m.f34q);
        return objT;
    }

    public String C() {
        return getClass().getSimpleName();
    }

    public final void F(u0 u0Var, Throwable th2) {
        CompletionHandlerException completionHandlerException = null;
        for (LockFreeLinkedListNode lockFreeLinkedListNodeG = (LockFreeLinkedListNode) u0Var.f(); !kotlin.jvm.internal.f.a(lockFreeLinkedListNodeG, u0Var); lockFreeLinkedListNodeG = lockFreeLinkedListNodeG.g()) {
            if (lockFreeLinkedListNodeG instanceof o0) {
                q0 q0Var = (q0) lockFreeLinkedListNodeG;
                try {
                    q0Var.k(th2);
                } catch (Throwable th3) {
                    if (completionHandlerException != null) {
                        rb.a.g(completionHandlerException, th3);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + q0Var + " for " + this, th3);
                        eh.d dVar = eh.d.f10775a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            y(completionHandlerException);
        }
        g(th2);
    }

    public void H(Object obj) {
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:96:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00ba A[SYNTHETIC] */
    @Override // kotlinx.coroutines.n0
    public final b0 I(boolean z10, boolean z11, q0 q0Var) {
        q0 m0Var;
        boolean z12;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thD;
        if (z10) {
            m0Var = q0Var instanceof o0 ? (o0) q0Var : null;
            if (m0Var == null) {
                m0Var = new m0(q0Var);
            }
        } else {
            m0Var = q0Var;
        }
        m0Var.d = this;
        while (true) {
            Object objW = w();
            if (objW instanceof d0) {
                d0 d0Var = (d0) objW;
                if (d0Var.f13550a) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13619a;
                    while (true) {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, objW, m0Var)) {
                            z12 = true;
                            break;
                        }
                        if (atomicReferenceFieldUpdater2.get(this) != objW) {
                            z12 = false;
                            break;
                        }
                    }
                    if (z12) {
                        return m0Var;
                    }
                } else {
                    u0 u0Var = new u0();
                    Object i0Var = u0Var;
                    if (!d0Var.f13550a) {
                        i0Var = new i0(u0Var);
                    }
                    do {
                        atomicReferenceFieldUpdater = f13619a;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, d0Var, i0Var)) {
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == d0Var);
                }
            } else {
                if (!(objW instanceof j0)) {
                    if (z11) {
                        n nVar = objW instanceof n ? (n) objW : null;
                        q0Var.invoke(nVar != null ? nVar.f13613a : null);
                    }
                    return v0.f13667a;
                }
                u0 u0VarC = ((j0) objW).c();
                if (u0VarC != null) {
                    b0 b0Var = v0.f13667a;
                    if (z10 && (objW instanceof b)) {
                        synchronized (objW) {
                            thD = ((b) objW).d();
                            if (thD == null || ((q0Var instanceof k) && !((b) objW).f())) {
                                if (d(objW, u0VarC, m0Var)) {
                                    if (thD == null) {
                                        return m0Var;
                                    }
                                    b0Var = m0Var;
                                }
                            }
                            eh.d dVar = eh.d.f10775a;
                        }
                        if (thD != null) {
                            if (z11) {
                                q0Var.invoke(thD);
                            }
                            return b0Var;
                        }
                        if (d(objW, u0VarC, m0Var)) {
                            return m0Var;
                        }
                    } else {
                        thD = null;
                        if (thD != null) {
                            if (z11) {
                                q0Var.invoke(thD);
                            }
                            return b0Var;
                        }
                        if (d(objW, u0VarC, m0Var)) {
                            return m0Var;
                        }
                    }
                } else {
                    if (objW == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    }
                    L((q0) objW);
                }
            }
        }
    }

    @Override // kotlinx.coroutines.x0
    public final CancellationException J() {
        Throwable thD;
        Object objW = w();
        if (objW instanceof b) {
            thD = ((b) objW).d();
        } else if (objW instanceof n) {
            thD = ((n) objW).f13613a;
        } else {
            if (objW instanceof j0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objW).toString());
            }
            thD = null;
        }
        CancellationException cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        return cancellationException == null ? new JobCancellationException("Parent job is ".concat(Q(objW)), thD, this) : cancellationException;
    }

    public void K() {
    }

    public final void L(q0 q0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        boolean z10;
        u0 u0Var = new u0();
        q0Var.getClass();
        LockFreeLinkedListNode.f13570b.lazySet(u0Var, q0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = LockFreeLinkedListNode.f13569a;
        atomicReferenceFieldUpdater2.lazySet(u0Var, q0Var);
        while (q0Var.f() == q0Var) {
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(q0Var, q0Var, u0Var)) {
                    z10 = true;
                    break;
                } else if (atomicReferenceFieldUpdater2.get(q0Var) != q0Var) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                u0Var.e(q0Var);
                break;
            }
        }
        LockFreeLinkedListNode lockFreeLinkedListNodeG = q0Var.g();
        do {
            atomicReferenceFieldUpdater = f13619a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, q0Var, lockFreeLinkedListNodeG)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == q0Var);
    }

    @Override // kotlinx.coroutines.l
    public final void M(r0 r0Var) {
        f(r0Var);
    }

    @Override // kotlinx.coroutines.n0
    public final void N(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(i(), null, this);
        }
        f(cancellationException);
    }

    public final int O(Object obj) {
        boolean z10 = obj instanceof d0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13619a;
        boolean z11 = false;
        if (z10) {
            if (((d0) obj).f13550a) {
                return 0;
            }
            d0 d0Var = a.m.f37u;
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, d0Var)) {
                    z11 = true;
                    break;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
            if (!z11) {
                return -1;
            }
            K();
            return 1;
        }
        if (!(obj instanceof i0)) {
            return 0;
        }
        u0 u0Var = ((i0) obj).f13568a;
        do {
            if (atomicReferenceFieldUpdater.compareAndSet(this, obj, u0Var)) {
                z11 = true;
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == obj);
        if (!z11) {
            return -1;
        }
        K();
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [T, java.lang.Throwable] */
    public final Object T(Object obj, Object obj2) {
        boolean z10;
        xg.b bVar;
        if (!(obj instanceof j0)) {
            return a.m.f32o;
        }
        boolean z11 = false;
        if (((obj instanceof d0) || (obj instanceof q0)) && !(obj instanceof k) && !(obj2 instanceof n)) {
            j0 j0Var = (j0) obj;
            Object k0Var = obj2 instanceof j0 ? new k0((j0) obj2) : obj2;
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13619a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, j0Var, k0Var)) {
                    z10 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(this) != j0Var) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                H(obj2);
                k(j0Var, obj2);
                z11 = true;
            }
            return z11 ? obj2 : a.m.f34q;
        }
        j0 j0Var2 = (j0) obj;
        u0 u0VarS = s(j0Var2);
        if (u0VarS == null) {
            return a.m.f34q;
        }
        k kVarE = null;
        b bVar2 = j0Var2 instanceof b ? (b) j0Var2 : null;
        if (bVar2 == null) {
            bVar2 = new b(u0VarS, null);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        synchronized (bVar2) {
            if (!bVar2.f()) {
                bVar2.i();
                if (bVar2 != j0Var2) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13619a;
                    do {
                        if (atomicReferenceFieldUpdater2.compareAndSet(this, j0Var2, bVar2)) {
                            z11 = true;
                            break;
                        }
                    } while (atomicReferenceFieldUpdater2.get(this) == j0Var2);
                    if (!z11) {
                        bVar = a.m.f34q;
                    }
                }
                boolean zE = bVar2.e();
                n nVar = obj2 instanceof n ? (n) obj2 : null;
                if (nVar != null) {
                    bVar2.b(nVar.f13613a);
                }
                ?? D = Boolean.valueOf(zE ^ true).booleanValue() ? bVar2.d() : 0;
                ref$ObjectRef.element = D;
                eh.d dVar = eh.d.f10775a;
                if (D != 0) {
                    F(u0VarS, D);
                }
                k kVar = j0Var2 instanceof k ? (k) j0Var2 : null;
                if (kVar == null) {
                    u0 u0VarC = j0Var2.c();
                    if (u0VarC != null) {
                        kVarE = E(u0VarC);
                    }
                } else {
                    kVarE = kVar;
                }
                return (kVarE == null || !U(bVar2, kVarE, obj2)) ? n(bVar2, obj2) : a.m.f33p;
            }
            bVar = a.m.f32o;
            return bVar;
        }
    }

    public final boolean U(b bVar, k kVar, Object obj) {
        while (n0.a.a(kVar.f13603e, false, new a(this, bVar, kVar, obj), 1) == v0.f13667a) {
            kVar = E(kVar);
            if (kVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // kotlinx.coroutines.n0
    public boolean a() {
        Object objW = w();
        return (objW instanceof j0) && ((j0) objW).a();
    }

    public final boolean d(Object obj, u0 u0Var, q0 q0Var) {
        boolean z10;
        char c4;
        c cVar = new c(q0Var, this, obj);
        do {
            LockFreeLinkedListNode lockFreeLinkedListNodeH = u0Var.h();
            LockFreeLinkedListNode.f13570b.lazySet(q0Var, lockFreeLinkedListNodeH);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode.f13569a;
            atomicReferenceFieldUpdater.lazySet(q0Var, u0Var);
            cVar.f13573c = u0Var;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(lockFreeLinkedListNodeH, u0Var, cVar)) {
                    z10 = true;
                    break;
                }
                if (atomicReferenceFieldUpdater.get(lockFreeLinkedListNodeH) != u0Var) {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                c4 = cVar.a(lockFreeLinkedListNodeH) == null ? (char) 1 : (char) 2;
            } else {
                c4 = 0;
            }
            if (c4 == 1) {
                return true;
            }
        } while (c4 != 2);
        return false;
    }

    public void e(Object obj) {
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    public final boolean f(Object obj) {
        xg.b bVar;
        boolean z10;
        boolean z11;
        Object objT = a.m.f32o;
        if (r()) {
            do {
                Object objW = w();
                if (!(objW instanceof j0) || ((objW instanceof b) && ((b) objW).f())) {
                    objT = a.m.f32o;
                    break;
                }
                objT = T(objW, new n(false, l(obj)));
            } while (objT == a.m.f34q);
            if (objT == a.m.f33p) {
                return true;
            }
        }
        if (objT == a.m.f32o) {
            Throwable thL = null;
            while (true) {
                Object objW2 = w();
                if (objW2 instanceof b) {
                    synchronized (objW2) {
                        if (((b) objW2).g()) {
                            bVar = a.m.f35r;
                        } else {
                            boolean zE = ((b) objW2).e();
                            if (obj != null || !zE) {
                                if (thL == null) {
                                    thL = l(obj);
                                }
                                ((b) objW2).b(thL);
                            }
                            Throwable thD = zE ^ true ? ((b) objW2).d() : null;
                            if (thD != null) {
                                F(((b) objW2).f13624a, thD);
                            }
                            bVar = a.m.f32o;
                        }
                    }
                    objT = bVar;
                } else if (objW2 instanceof j0) {
                    if (thL == null) {
                        thL = l(obj);
                    }
                    j0 j0Var = (j0) objW2;
                    if (j0Var.a()) {
                        u0 u0VarS = s(j0Var);
                        if (u0VarS == null) {
                            z10 = false;
                        } else {
                            b bVar2 = new b(u0VarS, thL);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13619a;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, j0Var, bVar2)) {
                                    z11 = true;
                                    break;
                                }
                                if (atomicReferenceFieldUpdater.get(this) != j0Var) {
                                    z11 = false;
                                    break;
                                }
                            }
                            if (z11) {
                                F(u0VarS, thL);
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        }
                        if (z10) {
                            bVar = a.m.f32o;
                            objT = bVar;
                        }
                    } else {
                        Object objT2 = T(objW2, new n(false, thL));
                        if (objT2 == a.m.f32o) {
                            throw new IllegalStateException(("Cannot happen in " + objW2).toString());
                        }
                        if (objT2 != a.m.f34q) {
                            objT = objT2;
                        }
                    }
                } else {
                    bVar = a.m.f35r;
                    objT = bVar;
                }
            }
        }
        if (objT != a.m.f32o && objT != a.m.f33p) {
            if (objT == a.m.f35r) {
                return false;
            }
            e(objT);
        }
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r3, lh.p<? super R, ? super CoroutineContext.a, ? extends R> operation) {
        kotlin.jvm.internal.f.f(operation, "operation");
        return operation.invoke(r3, this);
    }

    public final boolean g(Throwable th2) {
        if (A()) {
            return true;
        }
        boolean z10 = th2 instanceof CancellationException;
        j jVar = (j) this._parentHandle;
        if (jVar == null || jVar == v0.f13667a) {
            return z10;
        }
        return jVar.b(th2) || z10;
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.a> E get(CoroutineContext.b<E> bVar) {
        return (E) CoroutineContext.a.C0153a.a(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.a
    public final CoroutineContext.b<?> getKey() {
        return n0.b.f13614a;
    }

    public String i() {
        return "Job was cancelled";
    }

    public boolean j(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return f(th2) && p();
    }

    public final void k(j0 j0Var, Object obj) {
        j jVar = (j) this._parentHandle;
        if (jVar != null) {
            jVar.dispose();
            this._parentHandle = v0.f13667a;
        }
        CompletionHandlerException completionHandlerException = null;
        n nVar = obj instanceof n ? (n) obj : null;
        Throwable th2 = nVar != null ? nVar.f13613a : null;
        if (j0Var instanceof q0) {
            try {
                ((q0) j0Var).k(th2);
                return;
            } catch (Throwable th3) {
                y(new CompletionHandlerException("Exception in completion handler " + j0Var + " for " + this, th3));
                return;
            }
        }
        u0 u0VarC = j0Var.c();
        if (u0VarC != null) {
            for (LockFreeLinkedListNode lockFreeLinkedListNodeG = (LockFreeLinkedListNode) u0VarC.f(); !kotlin.jvm.internal.f.a(lockFreeLinkedListNodeG, u0VarC); lockFreeLinkedListNodeG = lockFreeLinkedListNodeG.g()) {
                if (lockFreeLinkedListNodeG instanceof q0) {
                    q0 q0Var = (q0) lockFreeLinkedListNodeG;
                    try {
                        q0Var.k(th2);
                    } catch (Throwable th4) {
                        if (completionHandlerException != null) {
                            rb.a.g(completionHandlerException, th4);
                        } else {
                            completionHandlerException = new CompletionHandlerException("Exception in completion handler " + q0Var + " for " + this, th4);
                            eh.d dVar = eh.d.f10775a;
                        }
                    }
                }
            }
            if (completionHandlerException != null) {
                y(completionHandlerException);
            }
        }
    }

    public final Throwable l(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            return th2 == null ? new JobCancellationException(i(), null, this) : th2;
        }
        if (obj != null) {
            return ((x0) obj).J();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
    }

    @Override // kotlinx.coroutines.n0
    public final Object m(kotlin.coroutines.c<? super eh.d> cVar) {
        boolean z10;
        while (true) {
            Object objW = w();
            if (!(objW instanceof j0)) {
                z10 = false;
                break;
            }
            if (O(objW) >= 0) {
                z10 = true;
                break;
            }
        }
        if (!z10) {
            n0 n0Var = (n0) cVar.getContext().get(n0.b.f13614a);
            if (n0Var == null || n0Var.a()) {
                return eh.d.f10775a;
            }
            throw n0Var.q();
        }
        g gVar = new g(a0.a.E(cVar));
        gVar.n();
        gVar.p(new c0(I(false, true, new y0(gVar))));
        Object objM = gVar.m();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objM != coroutineSingletons) {
            objM = eh.d.f10775a;
        }
        return objM == coroutineSingletons ? objM : eh.d.f10775a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.b<?> bVar) {
        return CoroutineContext.a.C0153a.b(this, bVar);
    }

    public final Object n(b bVar, Object obj) {
        Throwable thO;
        n nVar = obj instanceof n ? (n) obj : null;
        Throwable th2 = nVar != null ? nVar.f13613a : null;
        synchronized (bVar) {
            bVar.e();
            ArrayList<Throwable> arrayListH = bVar.h(th2);
            thO = o(bVar, arrayListH);
            if (thO != null && arrayListH.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListH.size()));
                for (Throwable th3 : arrayListH) {
                    if (th3 != thO && th3 != thO && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                        rb.a.g(thO, th3);
                    }
                }
            }
        }
        if (thO != null && thO != th2) {
            obj = new n(false, thO);
        }
        if (thO != null) {
            if (g(thO) || x(thO)) {
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
                }
                n.f13612b.compareAndSet((n) obj, 0, 1);
            }
        }
        H(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13619a;
        Object k0Var = obj instanceof j0 ? new k0((j0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, bVar, k0Var) && atomicReferenceFieldUpdater.get(this) == bVar) {
        }
        k(bVar, obj);
        return obj;
    }

    public final Throwable o(b bVar, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (bVar.e()) {
                return new JobCancellationException(i(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(!(((Throwable) next) instanceof CancellationException)));
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = (Throwable) arrayList.get(0);
        if (th3 instanceof TimeoutCancellationException) {
            for (Object obj2 : arrayList) {
                Throwable th4 = (Throwable) obj2;
                if (th4 != th3 && (th4 instanceof TimeoutCancellationException)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    public boolean p() {
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext context) {
        kotlin.jvm.internal.f.f(context, "context");
        return CoroutineContext.DefaultImpls.a(this, context);
    }

    @Override // kotlinx.coroutines.n0
    public final CancellationException q() {
        CancellationException cancellationException;
        Object objW = w();
        if (!(objW instanceof b)) {
            if (objW instanceof j0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objW instanceof n)) {
                return new JobCancellationException(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th2 = ((n) objW).f13613a;
            cancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            return cancellationException == null ? new JobCancellationException(i(), th2, this) : cancellationException;
        }
        Throwable thD = ((b) objW).d();
        if (thD == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = i();
        }
        return new JobCancellationException(strConcat, thD, this);
    }

    public boolean r() {
        return false;
    }

    public final u0 s(j0 j0Var) {
        u0 u0VarC = j0Var.c();
        if (u0VarC != null) {
            return u0VarC;
        }
        if (j0Var instanceof d0) {
            return new u0();
        }
        if (j0Var instanceof q0) {
            L((q0) j0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + j0Var).toString());
    }

    @Override // kotlinx.coroutines.n0
    public final boolean start() {
        int iO;
        do {
            iO = O(w());
            if (iO == 0) {
                return false;
            }
        } while (iO != 1);
        return true;
    }

    public final j t() {
        return (j) this._parentHandle;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(C() + '{' + Q(w()) + '}');
        sb2.append('@');
        sb2.append(u.c(this));
        return sb2.toString();
    }

    @Override // kotlinx.coroutines.n0
    public final j u(r0 r0Var) {
        return (j) n0.a.a(this, true, new k(r0Var), 2);
    }

    public final Object w() {
        while (true) {
            Object obj = this._state;
            if (!(obj instanceof kotlinx.coroutines.internal.j)) {
                return obj;
            }
            ((kotlinx.coroutines.internal.j) obj).a(this);
        }
    }

    public boolean x(Throwable th2) {
        return false;
    }

    public void y(CompletionHandlerException completionHandlerException) {
        throw completionHandlerException;
    }

    public final void z(n0 n0Var) {
        v0 v0Var = v0.f13667a;
        if (n0Var == null) {
            this._parentHandle = v0Var;
            return;
        }
        n0Var.start();
        j jVarU = n0Var.u(this);
        this._parentHandle = jVarU;
        if (!(w() instanceof j0)) {
            jVarU.dispose();
            this._parentHandle = v0Var;
        }
    }
}
