package mb;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class r0<ResultT> extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n<Object, ResultT> f14540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final zb.h<ResultT> f14541c;
    public final m d;

    public r0(int i10, n<Object, ResultT> nVar, zb.h<ResultT> hVar, m mVar) {
        super(i10);
        this.f14541c = hVar;
        this.f14540b = nVar;
        this.d = mVar;
        if (i10 == 2 && nVar.f14521b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // mb.t0
    public final void a(Status status) {
        ((a0.a) this.d).getClass();
        this.f14541c.c(status.d != null ? new ResolvableApiException(status) : new ApiException(status));
    }

    @Override // mb.t0
    public final void b(RuntimeException runtimeException) {
        this.f14541c.c(runtimeException);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // mb.t0
    public final void c(a0<?> a0Var) throws DeadObjectException {
        zb.h<ResultT> hVar = this.f14541c;
        try {
            ((o0) this.f14540b).d.f14523a.accept((A) a0Var.f14456b, hVar);
        } catch (DeadObjectException e4) {
            throw e4;
        } catch (RemoteException e10) {
            a(t0.e(e10));
        } catch (RuntimeException e11) {
            hVar.c(e11);
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // mb.t0
    public final void d(r rVar, boolean z10) {
        Map<zb.h<?>, Boolean> map = rVar.f14539b;
        Boolean boolValueOf = Boolean.valueOf(z10);
        zb.h<ResultT> hVar = this.f14541c;
        map.put((zb.h<?>) hVar, boolValueOf);
        zb.x xVar = hVar.f19910a;
        q qVar = new q(rVar, hVar);
        xVar.getClass();
        xVar.f19945b.a(new zb.q(zb.i.f19911a, qVar));
        xVar.u();
    }

    @Override // mb.g0
    public final boolean f(a0<?> a0Var) {
        return this.f14540b.f14521b;
    }

    @Override // mb.g0
    public final lb.d[] g(a0<?> a0Var) {
        return this.f14540b.f14520a;
    }
}
