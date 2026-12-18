package kotlinx.coroutines;

import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<r> f13626a;

    static {
        Iterator itK = a.j.k();
        kotlin.jvm.internal.f.f(itK, "<this>");
        rh.h hVar = new rh.h(itK);
        boolean z10 = hVar instanceof rh.a;
        rh.c aVar = hVar;
        if (!z10) {
            aVar = new rh.a(hVar);
        }
        f13626a = rh.f.V(aVar);
    }

    public static final void a(CoroutineContext coroutineContext, Throwable th2) {
        Throwable runtimeException;
        Iterator<r> it = f13626a.iterator();
        while (it.hasNext()) {
            try {
                it.next().R(coroutineContext, th2);
            } catch (Throwable th3) {
                Thread threadCurrentThread = Thread.currentThread();
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = threadCurrentThread.getUncaughtExceptionHandler();
                if (th2 == th3) {
                    runtimeException = th2;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    rb.a.g(runtimeException, th2);
                }
                uncaughtExceptionHandler.uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            rb.a.g(th2, new DiagnosticCoroutineContextException(coroutineContext));
            Result.m11constructorimpl(eh.d.f10775a);
        } catch (Throwable th4) {
            Result.m11constructorimpl(rb.a.s(th4));
        }
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
    }
}
