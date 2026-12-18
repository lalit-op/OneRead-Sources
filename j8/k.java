package j8;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class k extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dh.a<Executor> f12960a = l8.a.a(n.a.f12967a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l8.c f12961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dh.a f12962c;
    public t2.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dh.a<q8.p> f12963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dh.a<v> f12964f;

    public k(Context context) {
        if (context == null) {
            throw new NullPointerException("instance cannot be null");
        }
        l8.c cVar = new l8.c(context);
        this.f12961b = cVar;
        s8.b bVar = s8.b.a.f16043a;
        this.f12962c = l8.a.a(new a5.l(cVar, new k8.h(cVar)));
        l8.c cVar2 = this.f12961b;
        this.d = new t2.c(cVar2, q8.f.a.f15476a, q8.g.a.f15477a);
        dh.a<q8.p> aVarA = l8.a.a(new q8.q(this.d, l8.a.a(new k2.c(cVar2))));
        this.f12963e = aVarA;
        r1.b bVar2 = new r1.b(bVar);
        l8.c cVar3 = this.f12961b;
        o8.f fVar = new o8.f(cVar3, aVarA, bVar2);
        dh.a<Executor> aVar = this.f12960a;
        dh.a aVar2 = this.f12962c;
        this.f12964f = l8.a.a(new x(new o8.d(aVar, aVar2, fVar, aVarA, aVarA), new p8.j(cVar3, aVar2, aVarA, fVar, aVar, aVarA, aVarA), new i6.h(aVar, aVarA, fVar, aVarA)));
    }
}
