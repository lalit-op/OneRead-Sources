package mb;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.a;

/* JADX INFO: loaded from: classes.dex */
public final class q0<A extends com.google.android.gms.common.api.internal.a<? extends com.google.android.gms.common.api.g, Object>> extends t0 {
    public q0(int i10, A a4) {
        super(i10);
        if (a4 == null) {
            throw new NullPointerException("Null methods are not runnable.");
        }
    }

    @Override // mb.t0
    public final void a(Status status) {
        throw null;
    }

    @Override // mb.t0
    public final void b(RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        StringBuilder sb2 = new StringBuilder(simpleName.length() + 2 + String.valueOf(localizedMessage).length());
        sb2.append(simpleName);
        sb2.append(": ");
        sb2.append(localizedMessage);
        new Status(10, sb2.toString());
        throw null;
    }

    @Override // mb.t0
    public final void c(a0<?> a0Var) {
        try {
            com.google.android.gms.common.api.a.e eVar = a0Var.f14456b;
            throw null;
        } catch (RuntimeException e4) {
            b(e4);
        }
    }

    @Override // mb.t0
    public final void d(r rVar, boolean z10) {
        rVar.f14538a.put(null, Boolean.valueOf(z10));
        new p(rVar, null);
        throw null;
    }
}
