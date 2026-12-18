package wb;

/* JADX INFO: loaded from: classes2.dex */
public abstract class z6 extends y6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18503c;

    public z6(d7 d7Var) {
        super(d7Var);
        this.f18495b.f17941q++;
    }

    public final void c() {
        if (!this.f18503c) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void e() {
        if (this.f18503c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        f();
        this.f18495b.f17942r++;
        this.f18503c = true;
    }

    public abstract void f();
}
