package a8;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final Object d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static g f184e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExecutorService f187c;

    public g(ThreadPoolExecutor threadPoolExecutor, ThreadPoolExecutor threadPoolExecutor2, ThreadPoolExecutor threadPoolExecutor3) {
        this.f185a = threadPoolExecutor;
        this.f186b = threadPoolExecutor2;
        this.f187c = threadPoolExecutor3;
    }

    public static g a(Context context) {
        if (f184e == null) {
            synchronized (d) {
                TimeUnit timeUnit = TimeUnit.MINUTES;
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 5L, timeUnit, new LinkedBlockingQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
                if (a0.a.f44b == null) {
                    a0.a.f44b = new a0.a();
                }
                a0.a.f44b.getClass();
                int[] iArr = {1, 1};
                wg.b.c().getClass();
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
                int i10 = ((int) ((memoryInfo.availMem / 1024) / 1024)) - 200;
                if (i10 >= 1000) {
                    if (i10 < 2000) {
                        iArr[0] = 2;
                        iArr[1] = 2;
                    } else if (i10 < 4000) {
                        iArr[0] = 3;
                        iArr[1] = 4;
                    } else {
                        iArr[0] = 4;
                        iArr[1] = 6;
                    }
                }
                ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(iArr[0], iArr[1], 5L, timeUnit, new LinkedBlockingQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
                ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(iArr[0], iArr[1], 5L, timeUnit, new LinkedBlockingQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
                new Handler(Looper.getMainLooper());
                f184e = new g(threadPoolExecutor, threadPoolExecutor2, threadPoolExecutor3);
            }
        }
        return f184e;
    }
}
