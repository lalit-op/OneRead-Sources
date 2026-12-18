package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes2.dex */
public final class e1<T> extends kotlinx.coroutines.internal.m<T> {
    public final ThreadLocal<Pair<CoroutineContext, Object>> d;

    /* JADX WARN: Illegal instructions before constructor call */
    public e1(kotlin.coroutines.c cVar, CoroutineContext coroutineContext) {
        f1 f1Var = f1.f13560a;
        super(cVar, coroutineContext.get(f1Var) == null ? coroutineContext.plus(f1Var) : coroutineContext);
        ThreadLocal<Pair<CoroutineContext, Object>> threadLocal = new ThreadLocal<>();
        this.d = threadLocal;
        if (cVar.getContext().get(kotlin.coroutines.d.a.f13502a) instanceof CoroutineDispatcher) {
            return;
        }
        Object objB = ThreadContextKt.b(coroutineContext, null);
        ThreadContextKt.a(coroutineContext, objB);
        threadLocal.set(new Pair<>(coroutineContext, objB));
    }

    @Override // kotlinx.coroutines.internal.m, kotlinx.coroutines.a
    public final void V(Object obj) {
        ThreadLocal<Pair<CoroutineContext, Object>> threadLocal = this.d;
        Pair<CoroutineContext, Object> pair = threadLocal.get();
        if (pair != null) {
            ThreadContextKt.a(pair.component1(), pair.component2());
            threadLocal.set(null);
        }
        Object objM = a0.a.M(obj);
        kotlin.coroutines.c<T> cVar = this.f13597c;
        CoroutineContext context = cVar.getContext();
        Object objB = ThreadContextKt.b(context, null);
        e1<?> e1VarC = objB != ThreadContextKt.f13574a ? CoroutineContextKt.c(cVar, context, objB) : null;
        try {
            cVar.resumeWith(objM);
            eh.d dVar = eh.d.f10775a;
        } finally {
            if (e1VarC == null || e1VarC.W()) {
                ThreadContextKt.a(context, objB);
            }
        }
    }

    public final boolean W() {
        ThreadLocal<Pair<CoroutineContext, Object>> threadLocal = this.d;
        if (threadLocal.get() == null) {
            return false;
        }
        threadLocal.set(null);
        return true;
    }
}
