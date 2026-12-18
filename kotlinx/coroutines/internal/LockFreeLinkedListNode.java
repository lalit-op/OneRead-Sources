package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.u;

/* JADX INFO: loaded from: classes2.dex */
public class LockFreeLinkedListNode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13569a = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_next");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13570b = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_prev");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13571c = AtomicReferenceFieldUpdater.newUpdater(LockFreeLinkedListNode.class, Object.class, "_removedRef");
    volatile /* synthetic */ Object _next = this;
    volatile /* synthetic */ Object _prev = this;
    private volatile /* synthetic */ Object _removedRef = null;

    public static abstract class a extends kotlinx.coroutines.internal.a<LockFreeLinkedListNode> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LockFreeLinkedListNode f13572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public LockFreeLinkedListNode f13573c;

        public a(LockFreeLinkedListNode lockFreeLinkedListNode) {
            this.f13572b = lockFreeLinkedListNode;
        }

        @Override // kotlinx.coroutines.internal.a
        public final void b(LockFreeLinkedListNode lockFreeLinkedListNode, Object obj) {
            LockFreeLinkedListNode lockFreeLinkedListNode2 = lockFreeLinkedListNode;
            boolean z10 = false;
            boolean z11 = obj == null;
            LockFreeLinkedListNode lockFreeLinkedListNode3 = this.f13572b;
            LockFreeLinkedListNode lockFreeLinkedListNode4 = z11 ? lockFreeLinkedListNode3 : this.f13573c;
            if (lockFreeLinkedListNode4 != null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode.f13569a;
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(lockFreeLinkedListNode2, this, lockFreeLinkedListNode4)) {
                        z10 = true;
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(lockFreeLinkedListNode2) == this);
                if (z10 && z11) {
                    LockFreeLinkedListNode lockFreeLinkedListNode5 = this.f13573c;
                    kotlin.jvm.internal.f.c(lockFreeLinkedListNode5);
                    lockFreeLinkedListNode3.e(lockFreeLinkedListNode5);
                }
            }
        }
    }

    public final LockFreeLinkedListNode d() {
        Object obj;
        boolean z10;
        while (true) {
            LockFreeLinkedListNode lockFreeLinkedListNode = (LockFreeLinkedListNode) this._prev;
            LockFreeLinkedListNode lockFreeLinkedListNode2 = lockFreeLinkedListNode;
            while (true) {
                LockFreeLinkedListNode lockFreeLinkedListNode3 = null;
                while (true) {
                    obj = lockFreeLinkedListNode2._next;
                    z10 = true;
                    if (obj == this) {
                        if (lockFreeLinkedListNode == lockFreeLinkedListNode2) {
                            return lockFreeLinkedListNode2;
                        }
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13570b;
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, lockFreeLinkedListNode, lockFreeLinkedListNode2)) {
                            if (atomicReferenceFieldUpdater.get(this) != lockFreeLinkedListNode) {
                                z10 = false;
                                break;
                            }
                        }
                        if (!z10) {
                            break;
                        }
                        return lockFreeLinkedListNode2;
                    }
                    if (i()) {
                        return null;
                    }
                    if (obj == null) {
                        return lockFreeLinkedListNode2;
                    }
                    if (obj instanceof j) {
                        ((j) obj).a(lockFreeLinkedListNode2);
                        break;
                    }
                    if (!(obj instanceof k)) {
                        lockFreeLinkedListNode3 = lockFreeLinkedListNode2;
                        lockFreeLinkedListNode2 = (LockFreeLinkedListNode) obj;
                    } else {
                        if (lockFreeLinkedListNode3 != null) {
                            break;
                        }
                        lockFreeLinkedListNode2 = (LockFreeLinkedListNode) lockFreeLinkedListNode2._prev;
                    }
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f13569a;
                LockFreeLinkedListNode lockFreeLinkedListNode4 = ((k) obj).f13596a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(lockFreeLinkedListNode3, lockFreeLinkedListNode2, lockFreeLinkedListNode4)) {
                    if (atomicReferenceFieldUpdater2.get(lockFreeLinkedListNode3) != lockFreeLinkedListNode2) {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    break;
                }
                lockFreeLinkedListNode2 = lockFreeLinkedListNode3;
            }
        }
    }

    public final void e(LockFreeLinkedListNode lockFreeLinkedListNode) {
        boolean z10;
        do {
            LockFreeLinkedListNode lockFreeLinkedListNode2 = (LockFreeLinkedListNode) lockFreeLinkedListNode._prev;
            if (f() != lockFreeLinkedListNode) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13570b;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(lockFreeLinkedListNode, lockFreeLinkedListNode2, this)) {
                    z10 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(lockFreeLinkedListNode) != lockFreeLinkedListNode2) {
                    z10 = false;
                    break;
                }
            }
        } while (!z10);
        if (i()) {
            lockFreeLinkedListNode.d();
        }
    }

    public final Object f() {
        while (true) {
            Object obj = this._next;
            if (!(obj instanceof j)) {
                return obj;
            }
            ((j) obj).a(this);
        }
    }

    public final LockFreeLinkedListNode g() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Object objF = f();
        k kVar = objF instanceof k ? (k) objF : null;
        return (kVar == null || (lockFreeLinkedListNode = kVar.f13596a) == null) ? (LockFreeLinkedListNode) objF : lockFreeLinkedListNode;
    }

    public final LockFreeLinkedListNode h() {
        LockFreeLinkedListNode lockFreeLinkedListNodeD = d();
        if (lockFreeLinkedListNodeD == null) {
            Object obj = this._prev;
            while (true) {
                lockFreeLinkedListNodeD = (LockFreeLinkedListNode) obj;
                if (!lockFreeLinkedListNodeD.i()) {
                    break;
                }
                obj = lockFreeLinkedListNodeD._prev;
            }
        }
        return lockFreeLinkedListNodeD;
    }

    public boolean i() {
        return f() instanceof k;
    }

    public final void j() {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        boolean z10;
        do {
            Object objF = f();
            if (objF instanceof k) {
                LockFreeLinkedListNode lockFreeLinkedListNode2 = ((k) objF).f13596a;
                return;
            }
            if (objF == this) {
                return;
            }
            lockFreeLinkedListNode = (LockFreeLinkedListNode) objF;
            k kVar = (k) lockFreeLinkedListNode._removedRef;
            if (kVar == null) {
                kVar = new k(lockFreeLinkedListNode);
                f13571c.lazySet(lockFreeLinkedListNode, kVar);
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13569a;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, objF, kVar)) {
                    z10 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(this) != objF) {
                    z10 = false;
                    break;
                }
            }
        } while (!z10);
        lockFreeLinkedListNode.d();
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode.toString.1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.jvm.internal.PropertyReference0
            public Object get() {
                return this.receiver.getClass().getSimpleName();
            }
        } + '@' + u.c(this);
    }
}
