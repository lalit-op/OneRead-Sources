package ue;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f16745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f16746b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f16747c;

    public /* synthetic */ d(e eVar, f fVar) {
        this.f16745a = eVar;
        this.f16747c = fVar;
    }

    @Override // zb.f
    public final zb.g h(Object obj) {
        e eVar = this.f16745a;
        boolean z10 = this.f16746b;
        f fVar = this.f16747c;
        if (z10) {
            synchronized (eVar) {
                eVar.f16751c = zb.j.e(fVar);
            }
        } else {
            eVar.getClass();
        }
        return zb.j.e(fVar);
    }
}
