package kotlin.coroutines.jvm.internal;

import gh.a;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.c;
import kotlin.coroutines.d;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ContinuationImpl extends BaseContinuationImpl {
    private final CoroutineContext _context;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient c<Object> f13506a;

    public ContinuationImpl(c<Object> cVar) {
        this(cVar, cVar != null ? cVar.getContext() : null);
    }

    public ContinuationImpl(c<Object> cVar, CoroutineContext coroutineContext) {
        super(cVar);
        this._context = coroutineContext;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl, kotlin.coroutines.c
    public CoroutineContext getContext() {
        CoroutineContext coroutineContext = this._context;
        f.c(coroutineContext);
        return coroutineContext;
    }

    public final c<Object> intercepted() {
        c<Object> cVarH = this.f13506a;
        if (cVarH == null) {
            d dVar = (d) getContext().get(d.a.f13502a);
            if (dVar == null || (cVarH = dVar.h(this)) == null) {
                cVarH = this;
            }
            this.f13506a = cVarH;
        }
        return cVarH;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public void releaseIntercepted() {
        c<?> cVar = this.f13506a;
        if (cVar != null && cVar != this) {
            CoroutineContext context = getContext();
            int i10 = d.T;
            CoroutineContext.a aVar = context.get(d.a.f13502a);
            f.c(aVar);
            ((d) aVar).b(cVar);
        }
        this.f13506a = a.f11641a;
    }
}
