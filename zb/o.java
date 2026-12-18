package zb;

import java.util.concurrent.Executor;
import mb.j0;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements e, d, b, t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f19926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f19927c;
    public final Object d;

    public /* synthetic */ o(Executor executor, Object obj, x xVar, int i10) {
        this.f19925a = i10;
        this.f19926b = executor;
        this.d = obj;
        this.f19927c = xVar;
    }

    @Override // zb.t
    public final void a(g gVar) {
        int i10 = this.f19925a;
        Executor executor = this.f19926b;
        switch (i10) {
            case 0:
                executor.execute(new j0(7, this, gVar));
                break;
            default:
                executor.execute(new j0(8, this, gVar));
                break;
        }
    }

    @Override // zb.b
    public final void b() {
        int i10 = this.f19925a;
        x xVar = this.f19927c;
        switch (i10) {
            case 0:
                xVar.t();
                break;
            default:
                xVar.t();
                break;
        }
    }

    @Override // zb.d
    public final void onFailure(Exception exc) {
        int i10 = this.f19925a;
        x xVar = this.f19927c;
        switch (i10) {
            case 0:
                xVar.r(exc);
                break;
            default:
                xVar.r(exc);
                break;
        }
    }

    @Override // zb.e
    public final void onSuccess(Object obj) {
        int i10 = this.f19925a;
        x xVar = this.f19927c;
        switch (i10) {
            case 0:
                xVar.s(obj);
                break;
            default:
                xVar.s(obj);
                break;
        }
    }
}
