package p5;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f15188a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f15189b;

    public a(boolean z10) {
        this.f15189b = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        StringBuilder sbH = a.a.h(this.f15189b ? "WM.task-" : "androidx.work-");
        sbH.append(this.f15188a.incrementAndGet());
        return new Thread(runnable, sbH.toString());
    }
}
