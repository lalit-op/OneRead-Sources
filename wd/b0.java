package wd;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f18547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicLong f18548b;

    public class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f18549a;

        public a(Runnable runnable) {
            this.f18549a = runnable;
        }

        @Override // wd.c
        public final void a() {
            this.f18549a.run();
        }
    }

    public b0(String str, AtomicLong atomicLong) {
        this.f18547a = str;
        this.f18548b = atomicLong;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = Executors.defaultThreadFactory().newThread(new a(runnable));
        threadNewThread.setName(this.f18547a + this.f18548b.getAndIncrement());
        return threadNewThread;
    }
}
