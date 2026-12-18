package j8;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f12969a;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f12970a;

        public a(Runnable runnable) {
            this.f12970a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.f12970a.run();
            } catch (Exception e4) {
                n8.a.b("Executor", "Background execution failure.", e4);
            }
        }
    }

    public p(ExecutorService executorService) {
        this.f12969a = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f12969a.execute(new a(runnable));
    }
}
