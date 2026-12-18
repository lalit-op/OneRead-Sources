package wb;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n3 extends q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18218b;

    public n3(l4 l4Var) {
        super(l4Var);
        this.f18367a.E++;
    }

    public final void c() {
        if (!this.f18218b) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void e() {
        if (this.f18218b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (f()) {
            return;
        }
        this.f18367a.b();
        this.f18218b = true;
    }

    public abstract boolean f();
}
