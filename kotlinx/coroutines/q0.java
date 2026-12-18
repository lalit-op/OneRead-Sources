package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q0 extends p implements b0, j0 {
    public r0 d;

    @Override // kotlinx.coroutines.j0
    public final boolean a() {
        return true;
    }

    @Override // kotlinx.coroutines.j0
    public final u0 c() {
        return null;
    }

    @Override // kotlinx.coroutines.b0
    public final void dispose() {
        boolean z10;
        r0 r0VarL = l();
        do {
            Object objW = r0VarL.w();
            if (!(objW instanceof q0)) {
                if (!(objW instanceof j0) || ((j0) objW).c() == null) {
                    return;
                }
                j();
                return;
            }
            if (objW != this) {
                return;
            }
            d0 d0Var = a.m.f37u;
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r0.f13619a;
                if (atomicReferenceFieldUpdater.compareAndSet(r0VarL, objW, d0Var)) {
                    z10 = true;
                    break;
                } else if (atomicReferenceFieldUpdater.get(r0VarL) != objW) {
                    z10 = false;
                    break;
                }
            }
        } while (!z10);
    }

    public final r0 l() {
        r0 r0Var = this.d;
        if (r0Var != null) {
            return r0Var;
        }
        kotlin.jvm.internal.f.k("job");
        throw null;
    }

    @Override // kotlinx.coroutines.internal.LockFreeLinkedListNode
    public final String toString() {
        return getClass().getSimpleName() + '@' + u.c(this) + "[job@" + u.c(l()) + ']';
    }
}
