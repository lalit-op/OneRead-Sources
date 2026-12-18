package o8;

import java.util.concurrent.Executor;
import p8.l;

/* JADX INFO: loaded from: classes.dex */
public final class d implements l8.b<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dh.a<Executor> f15008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dh.a<k8.d> f15009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh.a<l> f15010c;
    public final dh.a<q8.d> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dh.a<r8.a> f15011e;

    public d(dh.a aVar, dh.a aVar2, f fVar, dh.a aVar3, dh.a aVar4) {
        this.f15008a = aVar;
        this.f15009b = aVar2;
        this.f15010c = fVar;
        this.d = aVar3;
        this.f15011e = aVar4;
    }

    @Override // dh.a
    public final Object get() {
        return new c(this.f15008a.get(), this.f15009b.get(), this.f15010c.get(), this.d.get(), this.f15011e.get());
    }
}
