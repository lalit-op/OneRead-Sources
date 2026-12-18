package ka;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13382a;

    public final synchronized void a() {
        while (!this.f13382a) {
            wait();
        }
    }

    public final synchronized void b() {
        this.f13382a = false;
    }

    public final synchronized boolean c() {
        if (this.f13382a) {
            return false;
        }
        this.f13382a = true;
        notifyAll();
        return true;
    }
}
