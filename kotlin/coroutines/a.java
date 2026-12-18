package kotlin.coroutines;

import kotlin.jvm.internal.f;
import lh.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements CoroutineContext.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext.b<?> f13499a;

    public a(CoroutineContext.b<?> bVar) {
        this.f13499a = bVar;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r3, p<? super R, ? super CoroutineContext.a, ? extends R> operation) {
        f.f(operation, "operation");
        return operation.invoke(r3, this);
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.a> E get(CoroutineContext.b<E> bVar) {
        return (E) CoroutineContext.a.C0153a.a(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.a
    public final CoroutineContext.b<?> getKey() {
        return this.f13499a;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.b<?> bVar) {
        return CoroutineContext.a.C0153a.b(this, bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext context) {
        f.f(context, "context");
        return CoroutineContext.DefaultImpls.a(this, context);
    }
}
