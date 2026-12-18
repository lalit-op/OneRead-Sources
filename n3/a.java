package n3;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.appcompat.widget.wps.system.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile a f14707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ExecutorC0166a f14708c = new ExecutorC0166a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f14709a = new b();

    /* JADX INFO: renamed from: n3.a$a, reason: collision with other inner class name */
    public static class ExecutorC0166a implements Executor {
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            a.H().G(runnable);
        }
    }

    public static a H() {
        if (f14707b != null) {
            return f14707b;
        }
        synchronized (a.class) {
            if (f14707b == null) {
                f14707b = new a();
            }
        }
        return f14707b;
    }

    public final void G(Runnable runnable) {
        this.f14709a.H(runnable);
    }

    public final boolean I() {
        return this.f14709a.I();
    }

    public final void J(Runnable runnable) {
        this.f14709a.J(runnable);
    }
}
