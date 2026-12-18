package a6;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import z5.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f164b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f165c = new a();

    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            b.this.f164b.post(runnable);
        }
    }

    public b(ExecutorService executorService) {
        this.f163a = new j(executorService);
    }

    public final void a(Runnable runnable) {
        this.f163a.execute(runnable);
    }
}
