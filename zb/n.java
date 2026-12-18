package zb;

import java.util.concurrent.Executor;
import wa.p2;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f19922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f19923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f19924c;

    public n(Executor executor, a aVar, x xVar) {
        this.f19922a = executor;
        this.f19923b = aVar;
        this.f19924c = xVar;
    }

    @Override // zb.t
    public final void a(g gVar) {
        this.f19922a.execute(new p2(this, gVar, 4));
    }
}
