package kotlinx.coroutines;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes2.dex */
public enum CoroutineStart {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f13537a;

        static {
            int[] iArr = new int[CoroutineStart.values().length];
            iArr[CoroutineStart.DEFAULT.ordinal()] = 1;
            iArr[CoroutineStart.ATOMIC.ordinal()] = 2;
            iArr[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
            iArr[CoroutineStart.LAZY.ordinal()] = 4;
            f13537a = iArr;
        }
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public final <T> void invoke(lh.l<? super kotlin.coroutines.c<? super T>, ? extends Object> lVar, kotlin.coroutines.c<? super T> completion) {
        Object objS;
        int i10 = a.f13537a[ordinal()];
        if (i10 == 1) {
            try {
                a.m.o0(a0.a.E(a0.a.p(lVar, completion)), Result.m11constructorimpl(eh.d.f10775a), null);
                return;
            } catch (Throwable th2) {
                completion.resumeWith(Result.m11constructorimpl(rb.a.s(th2)));
                throw th2;
            }
        }
        if (i10 == 2) {
            kotlin.jvm.internal.f.f(lVar, "<this>");
            kotlin.jvm.internal.f.f(completion, "completion");
            a0.a.E(a0.a.p(lVar, completion)).resumeWith(Result.m11constructorimpl(eh.d.f10775a));
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        kotlin.jvm.internal.f.f(completion, "completion");
        try {
            CoroutineContext context = completion.getContext();
            Object objB = ThreadContextKt.b(context, null);
            try {
                kotlin.jvm.internal.j.a(1, lVar);
                objS = lVar.invoke(completion);
                ThreadContextKt.a(context, objB);
                if (objS == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return;
                }
            } catch (Throwable th3) {
                ThreadContextKt.a(context, objB);
                throw th3;
            }
        } catch (Throwable th4) {
            objS = rb.a.s(th4);
        }
        completion.resumeWith(Result.m11constructorimpl(objS));
    }

    public final boolean isLazy() {
        return this == LAZY;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R, T> void invoke(lh.p<? super R, ? super kotlin.coroutines.c<? super T>, ? extends Object> pVar, R r3, kotlin.coroutines.c<? super T> completion) {
        Object objS;
        int i10 = a.f13537a[ordinal()];
        if (i10 == 1) {
            rb.a.j0(pVar, r3, completion);
            return;
        }
        if (i10 == 2) {
            kotlin.jvm.internal.f.f(pVar, "<this>");
            kotlin.jvm.internal.f.f(completion, "completion");
            a0.a.E(a0.a.r(pVar, r3, completion)).resumeWith(Result.m11constructorimpl(eh.d.f10775a));
            return;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        kotlin.jvm.internal.f.f(completion, "completion");
        try {
            CoroutineContext context = completion.getContext();
            Object objB = ThreadContextKt.b(context, null);
            try {
                kotlin.jvm.internal.j.a(2, pVar);
                objS = pVar.invoke(r3, completion);
                ThreadContextKt.a(context, objB);
                if (objS == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return;
                }
            } catch (Throwable th2) {
                ThreadContextKt.a(context, objB);
                throw th2;
            }
        } catch (Throwable th3) {
            objS = rb.a.s(th3);
        }
        completion.resumeWith(Result.m11constructorimpl(objS));
    }
}
