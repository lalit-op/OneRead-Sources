package wb;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w4 extends v4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18439b;

    public w4(l4 l4Var) {
        super(l4Var);
        this.f18367a.E++;
    }

    public abstract boolean c();

    public final void e() {
        if (!this.f18439b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void f() {
        if (this.f18439b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (c()) {
            return;
        }
        this.f18367a.b();
        this.f18439b = true;
    }
}
