package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f13578a;

    public b(CoroutineContext coroutineContext) {
        this.f13578a = coroutineContext;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f13578a + ')';
    }

    @Override // kotlinx.coroutines.t
    public final CoroutineContext v() {
        return this.f13578a;
    }
}
