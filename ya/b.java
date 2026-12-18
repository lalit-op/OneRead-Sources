package ya;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19109a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f19110b = 1.0f;

    public final synchronized float a() {
        if (!e()) {
            return 1.0f;
        }
        return this.f19110b;
    }

    public final synchronized void b(boolean z10) {
        this.f19109a = z10;
    }

    public final synchronized void c(float f10) {
        this.f19110b = f10;
    }

    public final synchronized boolean d() {
        return this.f19109a;
    }

    public final synchronized boolean e() {
        return this.f19110b >= 0.0f;
    }
}
