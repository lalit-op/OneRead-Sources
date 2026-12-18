package kotlinx.coroutines;

import kotlin.Result;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements p7.h {
    public static final String c(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String d(kotlin.coroutines.c cVar) {
        Object objM11constructorimpl;
        if (cVar instanceof kotlinx.coroutines.internal.c) {
            return cVar.toString();
        }
        try {
            objM11constructorimpl = Result.m11constructorimpl(cVar + '@' + c(cVar));
        } catch (Throwable th2) {
            objM11constructorimpl = Result.m11constructorimpl(rb.a.s(th2));
        }
        if (Result.m14exceptionOrNullimpl(objM11constructorimpl) != null) {
            objM11constructorimpl = cVar.getClass().getName() + '@' + c(cVar);
        }
        return (String) objM11constructorimpl;
    }

    @Override // p7.h
    public final void a(p7.i iVar) {
        iVar.onStart();
    }

    @Override // p7.h
    public final void b(p7.i iVar) {
    }
}
