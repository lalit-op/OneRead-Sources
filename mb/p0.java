package mb;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public abstract class p0<T> extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zb.h<T> f14535b;

    public p0(int i10, zb.h<T> hVar) {
        super(i10);
        this.f14535b = hVar;
    }

    @Override // mb.t0
    public final void a(Status status) {
        this.f14535b.c(new ApiException(status));
    }

    @Override // mb.t0
    public final void b(RuntimeException runtimeException) {
        this.f14535b.c(runtimeException);
    }

    @Override // mb.t0
    public final void c(a0<?> a0Var) throws DeadObjectException {
        try {
            h(a0Var);
        } catch (DeadObjectException e4) {
            a(t0.e(e4));
            throw e4;
        } catch (RemoteException e10) {
            a(t0.e(e10));
        } catch (RuntimeException e11) {
            this.f14535b.c(e11);
        }
    }

    public abstract void h(a0<?> a0Var);
}
