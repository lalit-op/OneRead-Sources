package z5;

import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f19758e = p5.h.e("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f19759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f19760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f19761c;
    public final Object d;

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19762a = 0;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f19762a);
            this.f19762a = this.f19762a + 1;
            return threadNewThread;
        }
    }

    public interface b {
        void a(String str);
    }

    public static class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s f19763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f19764b;

        public c(s sVar, String str) {
            this.f19763a = sVar;
            this.f19764b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this.f19763a.d) {
                if (((c) this.f19763a.f19760b.remove(this.f19764b)) != null) {
                    b bVar = (b) this.f19763a.f19761c.remove(this.f19764b);
                    if (bVar != null) {
                        bVar.a(this.f19764b);
                    }
                } else {
                    p5.h.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f19764b), new Throwable[0]);
                }
            }
        }
    }

    public s() {
        a aVar = new a();
        this.f19760b = new HashMap();
        this.f19761c = new HashMap();
        this.d = new Object();
        this.f19759a = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    public final void a(String str, b bVar) {
        synchronized (this.d) {
            p5.h.c().a(f19758e, String.format("Starting timer for %s", str), new Throwable[0]);
            b(str);
            c cVar = new c(this, str);
            this.f19760b.put(str, cVar);
            this.f19761c.put(str, bVar);
            this.f19759a.schedule(cVar, 600000L, TimeUnit.MILLISECONDS);
        }
    }

    public final void b(String str) {
        synchronized (this.d) {
            if (((c) this.f19760b.remove(str)) != null) {
                p5.h.c().a(f19758e, String.format("Stopping timer for %s", str), new Throwable[0]);
                this.f19761c.remove(str);
            }
        }
    }
}
