package q8;

/* JADX INFO: loaded from: classes.dex */
public final class q implements l8.b<p> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dh.a<s8.a> f15499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dh.a<s8.a> f15500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh.a<e> f15501c;
    public final dh.a<w> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dh.a<String> f15502e;

    public q(dh.a aVar, dh.a aVar2) {
        s8.b bVar = s8.b.a.f16043a;
        s8.c cVar = s8.c.a.f16044a;
        h hVar = h.a.f15478a;
        this.f15499a = bVar;
        this.f15500b = cVar;
        this.f15501c = hVar;
        this.d = aVar;
        this.f15502e = aVar2;
    }

    @Override // dh.a
    public final Object get() {
        s8.a aVar = this.f15499a.get();
        s8.a aVar2 = this.f15500b.get();
        e eVar = this.f15501c.get();
        return new p(aVar, aVar2, eVar, this.d.get(), this.f15502e);
    }
}
