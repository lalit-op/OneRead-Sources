package zb;

import java.util.concurrent.ExecutionException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class m<T> implements e, d, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f19915a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f19917c;

    @GuardedBy("mLock")
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @GuardedBy("mLock")
    public int f19918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @GuardedBy("mLock")
    public int f19919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @GuardedBy("mLock")
    public Exception f19920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @GuardedBy("mLock")
    public boolean f19921h;

    public m(int i10, x xVar) {
        this.f19916b = i10;
        this.f19917c = xVar;
    }

    @GuardedBy("mLock")
    public final void a() {
        int i10 = this.d + this.f19918e + this.f19919f;
        int i11 = this.f19916b;
        if (i10 == i11) {
            Exception exc = this.f19920g;
            x xVar = this.f19917c;
            if (exc == null) {
                if (this.f19921h) {
                    xVar.t();
                    return;
                } else {
                    xVar.s(null);
                    return;
                }
            }
            xVar.r(new ExecutionException(this.f19918e + " out of " + i11 + " underlying tasks failed", this.f19920g));
        }
    }

    @Override // zb.b
    public final void b() {
        synchronized (this.f19915a) {
            this.f19919f++;
            this.f19921h = true;
            a();
        }
    }

    @Override // zb.d
    public final void onFailure(Exception exc) {
        synchronized (this.f19915a) {
            this.f19918e++;
            this.f19920g = exc;
            a();
        }
    }

    @Override // zb.e
    public final void onSuccess(T t) {
        synchronized (this.f19915a) {
            this.d++;
            a();
        }
    }
}
