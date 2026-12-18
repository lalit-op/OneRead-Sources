package i2;

/* JADX INFO: loaded from: classes.dex */
public final class c extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public n2.e f12270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f12272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f12273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12274i;

    public c(n2.a aVar, int i10, int i11) {
        super(null);
        this.f12270e = aVar.f14660a.f14675a;
        this.f12271f = aVar.i();
        this.f12272g = i10;
        this.f12273h = i11;
    }

    @Override // i2.h, i2.a, i2.g
    public final void dispose() {
        this.f12270e = null;
    }

    @Override // i2.h, i2.a, i2.g
    public final String getText() {
        boolean z10 = this.f12274i;
        int i10 = this.f12273h;
        int i11 = this.f12272g;
        int i12 = this.f12271f;
        if (!z10) {
            return this.f12270e.j(i12).substring(i11, i10);
        }
        return this.f12270e.j(i12).substring(i11, i10) + "\n";
    }
}
