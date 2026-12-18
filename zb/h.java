package zb;

/* JADX INFO: loaded from: classes2.dex */
public final class h<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f19910a = new x();

    public h() {
    }

    public h(k2.c cVar) {
        l8.c cVar2 = new l8.c(this);
        ((x) cVar.f13208a).f(i.f19911a, new k(cVar2));
    }

    public final void a(Exception exc) {
        this.f19910a.r(exc);
    }

    public final void b(TResult tresult) {
        this.f19910a.s(tresult);
    }

    public final void c(Exception exc) {
        x xVar = this.f19910a;
        xVar.getClass();
        if (exc == null) {
            throw new NullPointerException("Exception must not be null");
        }
        synchronized (xVar.f19944a) {
            if (xVar.f19946c) {
                return;
            }
            xVar.f19946c = true;
            xVar.f19948f = exc;
            xVar.f19945b.b(xVar);
        }
    }

    public final void d(Object obj) {
        x xVar = this.f19910a;
        synchronized (xVar.f19944a) {
            if (xVar.f19946c) {
                return;
            }
            xVar.f19946c = true;
            xVar.f19947e = obj;
            xVar.f19945b.b(xVar);
        }
    }
}
