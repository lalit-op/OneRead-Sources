package j8;

/* JADX INFO: loaded from: classes.dex */
public final class x implements l8.b<v> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dh.a<s8.a> f12982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dh.a<s8.a> f12983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dh.a<o8.e> f12984c;
    public final dh.a<p8.i> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dh.a<p8.k> f12985e;

    public x(o8.d dVar, p8.j jVar, i6.h hVar) {
        s8.b bVar = s8.b.a.f16043a;
        s8.c cVar = s8.c.a.f16044a;
        this.f12982a = bVar;
        this.f12983b = cVar;
        this.f12984c = dVar;
        this.d = jVar;
        this.f12985e = hVar;
    }

    @Override // dh.a
    public final Object get() {
        return new v(this.f12982a.get(), this.f12983b.get(), this.f12984c.get(), this.d.get(), this.f12985e.get());
    }
}
