package c6;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public final class s<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ExecutorService f5004e = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f5005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f5006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f5007c;
    public volatile q<T> d;

    public class a extends FutureTask<q<T>> {
        public a(Callable<q<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            s sVar = s.this;
            if (isCancelled()) {
                return;
            }
            try {
                sVar.d(get());
            } catch (InterruptedException | ExecutionException e4) {
                sVar.d(new q<>(e4));
            }
        }
    }

    public s() {
        throw null;
    }

    public s(Callable<q<T>> callable, boolean z10) {
        this.f5005a = new LinkedHashSet(1);
        this.f5006b = new LinkedHashSet(1);
        this.f5007c = new Handler(Looper.getMainLooper());
        this.d = null;
        if (!z10) {
            f5004e.execute(new a(callable));
            return;
        }
        try {
            d(callable.call());
        } catch (Throwable th2) {
            d(new q<>(th2));
        }
    }

    public static void a(s sVar, Object obj) {
        synchronized (sVar) {
            Iterator it = new ArrayList(sVar.f5005a).iterator();
            while (it.hasNext()) {
                ((n) it.next()).onResult(obj);
            }
        }
    }

    public final synchronized void b(n nVar) {
        if (this.d != null && this.d.f5002b != null) {
            nVar.onResult(this.d.f5002b);
        }
        this.f5006b.add(nVar);
    }

    public final synchronized void c(n nVar) {
        this.f5006b.remove(nVar);
    }

    public final void d(q<T> qVar) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = qVar;
        this.f5007c.post(new r(this));
    }
}
