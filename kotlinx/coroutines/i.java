package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends o0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g<?> f13567e;

    public i(g<?> gVar) {
        this.f13567e = gVar;
    }

    @Override // lh.l
    public final /* bridge */ /* synthetic */ eh.d invoke(Throwable th2) {
        k(th2);
        return eh.d.f10775a;
    }

    @Override // kotlinx.coroutines.p
    public final void k(Throwable th2) {
        b0 b0Var;
        r0 r0VarL = l();
        g<?> gVar = this.f13567e;
        gVar.getClass();
        CancellationException cancellationExceptionQ = r0VarL.q();
        if (!gVar.q() ? false : ((kotlinx.coroutines.internal.c) gVar.d).i(cancellationExceptionQ)) {
            return;
        }
        gVar.k(cancellationExceptionQ);
        if (gVar.q() || (b0Var = gVar.f13564f) == null) {
            return;
        }
        b0Var.dispose();
        gVar.f13564f = v0.f13667a;
    }
}
