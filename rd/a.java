package rd;

import android.os.StrictMode;
import h.o;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadFactory f15854e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f15855a = new AtomicLong();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15857c;
    public final StrictMode.ThreadPolicy d;

    public a(String str, int i10, @Nullable StrictMode.ThreadPolicy threadPolicy) {
        this.f15856b = str;
        this.f15857c = i10;
        this.d = threadPolicy;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = f15854e.newThread(new o(5, this, runnable));
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f15856b, Long.valueOf(this.f15855a.getAndIncrement())));
        return threadNewThread;
    }
}
