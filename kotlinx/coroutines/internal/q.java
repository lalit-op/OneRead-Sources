package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.b1;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f13600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f13601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b1<Object>[] f13602c;
    public int d;

    public q(CoroutineContext coroutineContext, int i10) {
        this.f13600a = coroutineContext;
        this.f13601b = new Object[i10];
        this.f13602c = new b1[i10];
    }
}
