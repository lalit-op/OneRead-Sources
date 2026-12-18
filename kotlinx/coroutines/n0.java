package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes2.dex */
public interface n0 extends CoroutineContext.a {
    public static final /* synthetic */ int U = 0;

    public static final class a {
        public static /* synthetic */ b0 a(n0 n0Var, boolean z10, q0 q0Var, int i10) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            return n0Var.I(z10, (i10 & 2) != 0, q0Var);
        }
    }

    public static final class b implements CoroutineContext.b<n0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ b f13614a = new b();
    }

    b0 I(boolean z10, boolean z11, q0 q0Var);

    void N(CancellationException cancellationException);

    boolean a();

    Object m(kotlin.coroutines.c<? super eh.d> cVar);

    CancellationException q();

    boolean start();

    j u(r0 r0Var);
}
