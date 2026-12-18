package kotlin.coroutines;

import kotlin.coroutines.CoroutineContext.a;
import kotlin.jvm.internal.f;
import lh.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<B extends CoroutineContext.a, E extends B> implements CoroutineContext.b<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<CoroutineContext.a, E> f13500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CoroutineContext.b<?> f13501b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.CoroutineContext$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, lh.l<? super kotlin.coroutines.CoroutineContext$a, ? extends E extends B>, lh.l<kotlin.coroutines.CoroutineContext$a, E extends B>] */
    public b(CoroutineContext.b<B> baseKey, l<? super CoroutineContext.a, ? extends E> safeCast) {
        f.f(baseKey, "baseKey");
        f.f(safeCast, "safeCast");
        this.f13500a = safeCast;
        this.f13501b = baseKey instanceof b ? (CoroutineContext.b<B>) ((b) baseKey).f13501b : baseKey;
    }
}
