package kotlinx.coroutines.scheduling;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.h0;
import kotlinx.coroutines.internal.n;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends h0 implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13647c = new a();
    public static final kotlinx.coroutines.internal.d d;

    static {
        k kVar = k.f13660c;
        int i10 = n.f13598a;
        if (64 >= i10) {
            i10 = 64;
        }
        int iM0 = rb.a.m0("kotlinx.coroutines.io.parallelism", i10, 0, 0, 12);
        kVar.getClass();
        if (!(iM0 >= 1)) {
            throw new IllegalArgumentException(alldocumentreader.office.viewer.filereader.utils.d.b("Expected positive parallelism level, but got ", iM0).toString());
        }
        d = new kotlinx.coroutines.internal.d(kVar, iM0);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final void W(CoroutineContext coroutineContext, Runnable runnable) {
        d.W(coroutineContext, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        W(EmptyCoroutineContext.INSTANCE, runnable);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    public final String toString() {
        return "Dispatchers.IO";
    }
}
