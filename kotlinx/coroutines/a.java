package kotlinx.coroutines;

import kotlin.Result;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<T> extends r0 implements kotlin.coroutines.c<T>, t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineContext f13538b;

    public a(CoroutineContext coroutineContext, boolean z10) {
        super(z10);
        z((n0) coroutineContext.get(n0.b.f13614a));
        this.f13538b = coroutineContext.plus(this);
    }

    @Override // kotlinx.coroutines.r0
    public final String C() {
        return super.C();
    }

    @Override // kotlinx.coroutines.r0
    public final void H(Object obj) {
        if (obj instanceof n) {
            Throwable th2 = ((n) obj).f13613a;
        }
    }

    public void V(Object obj) {
        e(obj);
    }

    @Override // kotlinx.coroutines.r0, kotlinx.coroutines.n0
    public final boolean a() {
        return super.a();
    }

    @Override // kotlin.coroutines.c
    public final CoroutineContext getContext() {
        return this.f13538b;
    }

    @Override // kotlinx.coroutines.r0
    public final String i() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kotlin.coroutines.c
    public final void resumeWith(Object obj) {
        Throwable thM14exceptionOrNullimpl = Result.m14exceptionOrNullimpl(obj);
        if (thM14exceptionOrNullimpl != null) {
            obj = new n(false, thM14exceptionOrNullimpl);
        }
        Object objB = B(obj);
        if (objB == a.m.f33p) {
            return;
        }
        V(objB);
    }

    @Override // kotlinx.coroutines.t
    public final CoroutineContext v() {
        return this.f13538b;
    }

    @Override // kotlinx.coroutines.r0
    public final void y(CompletionHandlerException completionHandlerException) {
        fd.b.I(this.f13538b, completionHandlerException);
    }
}
