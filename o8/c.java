package o8;

import j8.h;
import j8.j;
import j8.v;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p8.l;

/* JADX INFO: loaded from: classes.dex */
public final class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Logger f15003f = Logger.getLogger(v.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f15004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f15005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k8.d f15006c;
    public final q8.d d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r8.a f15007e;

    public c(Executor executor, k8.d dVar, l lVar, q8.d dVar2, r8.a aVar) {
        this.f15005b = executor;
        this.f15006c = dVar;
        this.f15004a = lVar;
        this.d = dVar2;
        this.f15007e = aVar;
    }

    @Override // o8.e
    public final void a(h hVar, j jVar, ce.b bVar) {
        this.f15005b.execute(new a(0, this, jVar, bVar, hVar));
    }
}
