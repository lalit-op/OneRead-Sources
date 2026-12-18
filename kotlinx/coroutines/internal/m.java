package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
public class m<T> extends kotlinx.coroutines.a<T> implements gh.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.coroutines.c<T> f13597c;

    public m(kotlin.coroutines.c cVar, CoroutineContext coroutineContext) {
        super(coroutineContext, true);
        this.f13597c = cVar;
    }

    @Override // kotlinx.coroutines.r0
    public final boolean A() {
        return true;
    }

    @Override // kotlinx.coroutines.a
    public void V(Object obj) {
        this.f13597c.resumeWith(a0.a.M(obj));
    }

    @Override // kotlinx.coroutines.r0
    public void e(Object obj) {
        a.m.o0(a0.a.E(this.f13597c), a0.a.M(obj), null);
    }

    @Override // gh.b
    public final gh.b getCallerFrame() {
        kotlin.coroutines.c<T> cVar = this.f13597c;
        if (cVar instanceof gh.b) {
            return (gh.b) cVar;
        }
        return null;
    }
}
