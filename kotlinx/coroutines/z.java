package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z<T> extends kotlinx.coroutines.scheduling.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13670c;

    public z(int i10) {
        this.f13670c = i10;
    }

    public void a(Object obj, CancellationException cancellationException) {
    }

    public abstract kotlin.coroutines.c<T> b();

    public Throwable d(Object obj) {
        n nVar = obj instanceof n ? (n) obj : null;
        if (nVar != null) {
            return nVar.f13613a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T e(Object obj) {
        return obj;
    }

    public final void f(Throwable th2, Throwable th3) {
        if (th2 == null && th3 == null) {
            return;
        }
        if (th2 != null && th3 != null) {
            rb.a.g(th2, th3);
        }
        if (th2 == null) {
            th2 = th3;
        }
        kotlin.jvm.internal.f.c(th2);
        fd.b.I(b().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    public abstract Object g();

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM11constructorimpl;
        n0 n0Var;
        Object objS;
        Object objM11constructorimpl2;
        kotlinx.coroutines.scheduling.g gVar = this.f13651b;
        try {
            kotlinx.coroutines.internal.c cVar = (kotlinx.coroutines.internal.c) b();
            kotlin.coroutines.c<T> cVar2 = cVar.f13580e;
            Object obj = cVar.f13582g;
            CoroutineContext context = cVar2.getContext();
            Object objB = ThreadContextKt.b(context, obj);
            e1<?> e1VarC = objB != ThreadContextKt.f13574a ? CoroutineContextKt.c(cVar2, context, objB) : null;
            try {
                CoroutineContext context2 = cVar2.getContext();
                Object objG = g();
                Throwable thD = d(objG);
                if (thD == null) {
                    int i10 = this.f13670c;
                    boolean z10 = true;
                    if (i10 != 1 && i10 != 2) {
                        z10 = false;
                    }
                    if (z10) {
                        n0Var = (n0) context2.get(n0.b.f13614a);
                    } else {
                        n0Var = null;
                    }
                } else {
                    n0Var = null;
                }
                if (n0Var == null || n0Var.a()) {
                    objS = thD != null ? rb.a.s(thD) : e(objG);
                } else {
                    CancellationException cancellationExceptionQ = n0Var.q();
                    a(objG, cancellationExceptionQ);
                    objS = rb.a.s(cancellationExceptionQ);
                }
                cVar2.resumeWith(Result.m11constructorimpl(objS));
                eh.d dVar = eh.d.f10775a;
                if (e1VarC == null || e1VarC.W()) {
                    ThreadContextKt.a(context, objB);
                }
                try {
                    gVar.a();
                    objM11constructorimpl2 = Result.m11constructorimpl(eh.d.f10775a);
                } catch (Throwable th2) {
                    objM11constructorimpl2 = Result.m11constructorimpl(rb.a.s(th2));
                }
                f(null, Result.m14exceptionOrNullimpl(objM11constructorimpl2));
            } catch (Throwable th3) {
                if (e1VarC == null || e1VarC.W()) {
                    ThreadContextKt.a(context, objB);
                }
                throw th3;
            }
        } catch (Throwable th4) {
            try {
                gVar.a();
                objM11constructorimpl = Result.m11constructorimpl(eh.d.f10775a);
            } catch (Throwable th5) {
                objM11constructorimpl = Result.m11constructorimpl(rb.a.s(th5));
            }
            f(th4, Result.m14exceptionOrNullimpl(objM11constructorimpl));
        }
    }
}
