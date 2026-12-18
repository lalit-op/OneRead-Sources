package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes2.dex */
public final class y<T> extends kotlinx.coroutines.internal.m<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(y.class, "_decision");
    private volatile /* synthetic */ int _decision;

    public y(kotlin.coroutines.c cVar, CoroutineContext coroutineContext) {
        super(cVar, coroutineContext);
        this._decision = 0;
    }

    @Override // kotlinx.coroutines.internal.m, kotlinx.coroutines.a
    public final void V(Object obj) {
        boolean z10;
        do {
            int i10 = this._decision;
            z10 = true;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("Already resumed".toString());
                }
                z10 = false;
                break;
            }
        } while (!d.compareAndSet(this, 0, 2));
        if (z10) {
            return;
        }
        a.m.o0(a0.a.E(this.f13597c), a0.a.M(obj), null);
    }

    public final Object W() throws Throwable {
        boolean z10;
        j0 j0Var;
        while (true) {
            int i10 = this._decision;
            z10 = false;
            if (i10 != 0) {
                if (i10 == 2) {
                    break;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
            if (d.compareAndSet(this, 0, 1)) {
                z10 = true;
                break;
            }
        }
        if (z10) {
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
        Object objW = w();
        k0 k0Var = objW instanceof k0 ? (k0) objW : null;
        if (k0Var != null && (j0Var = k0Var.f13604a) != null) {
            objW = j0Var;
        }
        if (objW instanceof n) {
            throw ((n) objW).f13613a;
        }
        return objW;
    }

    @Override // kotlinx.coroutines.internal.m, kotlinx.coroutines.r0
    public final void e(Object obj) {
        V(obj);
    }
}
