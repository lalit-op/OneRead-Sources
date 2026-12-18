package p8;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class j implements l8.b<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dh.a<Context> f15282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dh.a<k8.d> f15283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh.a<q8.d> f15284c;
    public final dh.a<l> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dh.a<Executor> f15285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dh.a<r8.a> f15286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dh.a<s8.a> f15287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dh.a<s8.a> f15288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dh.a<q8.c> f15289i;

    public j(dh.a aVar, dh.a aVar2, dh.a aVar3, o8.f fVar, dh.a aVar4, dh.a aVar5, dh.a aVar6) {
        s8.b bVar = s8.b.a.f16043a;
        s8.c cVar = s8.c.a.f16044a;
        this.f15282a = aVar;
        this.f15283b = aVar2;
        this.f15284c = aVar3;
        this.d = fVar;
        this.f15285e = aVar4;
        this.f15286f = aVar5;
        this.f15287g = bVar;
        this.f15288h = cVar;
        this.f15289i = aVar6;
    }

    @Override // dh.a
    public final Object get() {
        return new i(this.f15282a.get(), this.f15283b.get(), this.f15284c.get(), this.d.get(), this.f15285e.get(), this.f15286f.get(), this.f15287g.get(), this.f15288h.get(), this.f15289i.get());
    }
}
