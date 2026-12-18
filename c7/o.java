package c7;

/* JADX INFO: loaded from: classes.dex */
public final class o implements com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g7.n.a f5051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.load.engine.i f5052b;

    public o(com.bumptech.glide.load.engine.i iVar, g7.n.a aVar) {
        this.f5052b = iVar;
        this.f5051a = aVar;
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void c(Exception exc) {
        com.bumptech.glide.load.engine.i iVar = this.f5052b;
        g7.n.a<?> aVar = this.f5051a;
        g7.n.a<?> aVar2 = iVar.f5546f;
        if (aVar2 != null && aVar2 == aVar) {
            c cVar = iVar.f5547g;
            com.bumptech.glide.load.data.d<?> dVar = aVar.f11516c;
            iVar.f5543b.a(cVar, exc, dVar, dVar.d());
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void f(Object obj) {
        com.bumptech.glide.load.engine.i iVar = this.f5052b;
        g7.n.a<?> aVar = this.f5051a;
        g7.n.a<?> aVar2 = iVar.f5546f;
        if (aVar2 != null && aVar2 == aVar) {
            f fVar = iVar.f5542a.f5471p;
            if (obj != null && fVar.c(aVar.f11516c.d())) {
                iVar.f5545e = obj;
                iVar.f5543b.c();
            } else {
                com.bumptech.glide.load.engine.c.a aVar3 = iVar.f5543b;
                a7.b bVar = aVar.f11514a;
                com.bumptech.glide.load.data.d<?> dVar = aVar.f11516c;
                aVar3.d(bVar, obj, dVar, dVar.d(), iVar.f5547g);
            }
        }
    }
}
