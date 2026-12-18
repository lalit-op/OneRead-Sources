package vc;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f17227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f17228b;

    public h(f fVar, float f10) {
        this.f17227a = fVar;
        this.f17228b = f10;
    }

    @Override // vc.e
    public final boolean a() {
        return this.f17227a.a();
    }

    @Override // vc.e
    public final void b(float f10, float f11, float f12, n nVar) {
        this.f17227a.b(f10, f11 - this.f17228b, f12, nVar);
    }
}
